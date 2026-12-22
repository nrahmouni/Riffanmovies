"""One standalone Movie UI check inside APKSim. Filter app diagnostics in memory. Never print or save raw log lines."""
import collections
import json
import os
from pathlib import Path
import re
import secrets
import socket
import subprocess
import tempfile
import threading
import time

APK = '/apks/Movie.apk'
ACTIVITIES = {'MainActivity', 'SplashActivity', 'SplashWxActivity', 'SplashOpenSetActivity',
              'MJMainActivity', 'SearchContentVideoActivity', 'VideoMoreListActivity'}
TITLES = {'tv_vod_name', 'tv_name', 'tv_title'}
CARDS = ('item_home_recommend_multiple_list_item_', 'item_home_content_multiple_list_item_',
         'item_home_multiple_gallery_item_content', 'item_home_content_list', 'item_video_more_list')


def summary(tree):
    activity = str(tree.get('activity', '')).split('.')[-1]
    if activity not in ACTIVITIES:
        activity = 'Otra pantalla'
    stack = list(tree.get('windows', []))
    layouts = images = titles = lists = webviews = buttons = 0
    while stack:
        node = stack.pop()
        if not isinstance(node, dict) or node.get('visibility','visible')!='visible' or node.get('alpha')==0:
            continue
        stack.extend(node.get('children') or [])
        rid = str(node.get('resId', '')).split('/')[-1]
        layout = str(node.get('layout', '')).split('/')[-1]
        layouts += layout.startswith(CARDS)
        images += rid == 'item_img'
        titles += rid in TITLES and bool(str(node.get('text') or '').strip())
        lists += rid == 'rv_list'
        webviews += str(node.get('class','')).endswith('WebView')
        buttons += str(node.get('class','')).endswith('Button')
    return (f'{activity} | nodos de ficha={layouts} | espacios de imagen={images} | '
            f'etiquetas con texto={titles} | listas={lists} | WebView={webviews} | botones={buttons}')


def read_ui(port, password, command):
    with socket.create_connection(('127.0.0.1', port), timeout=3) as sock:
        sock.settimeout(15)
        with sock.makefile('rb') as lines:
            sock.sendall(('auth '+password+'\n').encode())
            if lines.readline(128).strip()!=b'ok':
                raise PermissionError()
            sock.sendall((command+'\n').encode())
            if command=='quit':
                return
            if command=='network failures':
                raw=lines.readline(16384)
                match=re.match(rb'(\d{1,8}) failed\b',raw)
                if not match:
                    return 'sin contador de red'
                return f'fallos de red generales={int(match[1])}'
            data=json.loads(lines.readline(8000000))
            if not isinstance(data, dict) or not isinstance(data.get('windows'),list):
                raise ValueError()
            return summary(data)


def events(stream, counts):
    # Movie V3 u9.c and u9.c$a log these markers. resp.isOk() prints
    # getCode(), not a boolean. Only emit fixed labels and small integer codes.
    for line in iter(lambda:stream.readline(65536),b''):
        if b'conftime' in line:
            if 'conf开始:'.encode() in line:
                counts['config_iniciada']+=1
            if 'conf完成:'.encode() in line:
                counts['config_callback']+=1
            match=re.search(rb'resp\.isOk\(\):\s*(-?\d{1,6})\s*$',line)
            if match:
                counts['codigo_config']=int(match[1])
            if b'resp.getResult()' in line:
                counts['config_aceptada']+=1
        for mark in ('apk-indexed','framework-ready','first-frame','WebView.loadDataWithBaseURL',
                     'UnknownHostException','SSLHandshakeException','SocketTimeoutException'):
            if mark.encode() in line:
                counts[mark]+=1


def main():
    if not os.path.isfile(APK):
        print('No se encontró Movie.apk en /apks.')
        return
    with tempfile.TemporaryDirectory(prefix='movie-screen-') as tmp:
        key=secrets.token_hex(32)
        auth=Path(tmp)/'control'
        auth.write_text(key+'\n')
        auth.chmod(0o600)
        with socket.socket() as reserve:
            reserve.bind(('127.0.0.1',0))
            port=reserve.getsockname()[1]
        command=['apksim','--headless','--anr-timeout','120','--timeout','420',
                 '--control',str(port),'--control-token-file',str(auth),APK]
        start=time.monotonic()
        print('Abriendo Movie sin emitir vídeo. Límite de prueba de 7 minutos.')
        proc=subprocess.Popen(command,env={**os.environ,'APKSIM_LOGCAT':'1'},
                              stdin=subprocess.DEVNULL,stdout=subprocess.PIPE,stderr=subprocess.STDOUT)
        counts=collections.Counter()
        reader=threading.Thread(target=events,args=(proc.stdout,counts),daemon=True)
        reader.start()
        network='sin lectura de red'
        samples=0
        ready=None
        last=-30
        try:
            while proc.poll() is None and time.monotonic()-start<390:
                elapsed=int(time.monotonic()-start)
                if counts['first-frame'] and ready is None:
                    ready=elapsed
                    print(f'{elapsed}s | Primer fotograma')
                if (ready is not None or elapsed>=90) and elapsed-last>=25:
                    try:
                        result=read_ui(port,key,'ui tree')
                        print(f'{int(time.monotonic()-start)}s | {result}')
                        samples+=1
                        try:
                            network=read_ui(port,key,'network failures')
                        except OSError:
                            pass
                        if samples>=4 and (not result.startswith('SplashActivity ') or
                                'codigo_config' in counts or samples>=6):
                            break
                    except PermissionError:
                        print('El canal local rechazó el acceso. Prueba inconclusa.')
                        break
                    except (OSError,ValueError):
                        print(f'{elapsed}s | Interfaz aún sin respuesta')
                    last=elapsed
                elif elapsed-last>=30:
                    print(f'{elapsed}s | Esperando el inicio')
                    last=elapsed
                time.sleep(2)
        finally:
            if proc.poll() is None:
                try:
                    read_ui(port,key,'quit')
                except OSError:
                    pass
                try:
                    proc.wait(10)
                except subprocess.TimeoutExpired:
                    proc.terminate()
                    try:
                        proc.wait(5)
                    except subprocess.TimeoutExpired:
                        proc.kill()
                        proc.wait()
            reader.join(2)
            print('Resumen de inicio |',network)
            if 'codigo_config' in counts:
                print('Configuración recibida | código de la app',counts['codigo_config'])
            elif counts['config_callback']:
                print('Fin de consulta sin código de aplicación observado.')
            elif counts['config_iniciada']:
                print('Consulta de configuración iniciada sin final observado.')
            else:
                print('No hay marcadores de configuración visibles. Resultado inconcluso.')
            print('Salida',proc.returncode,'| Lecturas válidas',samples)
            print('Eventos generales',dict(counts))
            if not samples:
                print('Sin lectura válida. No se puede determinar la pantalla.')


if __name__=='__main__':
    main()
