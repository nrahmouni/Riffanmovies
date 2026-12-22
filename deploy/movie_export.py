"""Find already exported Movie metadata offline. Does not launch Android or change the web service."""
from pathlib import Path
import hashlib
import json
import os
import re
import tempfile
import zipfile
from urllib.parse import urlsplit

LIMIT = 16 * 1024 * 1024
EXCLUDE = re.compile(r'example|sample|fixture|mock|demo|test|secret|token|password|credential|session|cookie|history|private|login|account|auth|user_info|profile|logcat|node_modules|/\.git/', re.I)
FIELDS = ('vod_name', 'name', 'vod_year', 'vod_tag', 'tag', 'vod_blurb', 'vod_actor',
          'vod_director', 'vod_area', 'vod_total', 'vod_serial', 'vod_douban_score', 'videoType')
CHILDREN = ('result','data','items','list','block_list','vod_info','vod_list','videoList',
            'hotVideos','recommandVideos','recommendVideos','videos','movies','series','results')


def records(obj):
    stack = [obj]
    while stack:
        row = stack.pop()
        if isinstance(row, list):
            stack.extend(row)
        if not isinstance(row, dict):
            continue
        stack.extend(row[k] for k in CHILDREN if k in row)
        key = next((str(row.get(k)) for k in ('id','videoId','vod_id')
                    if re.fullmatch('[1-9][0-9]{0,18}', str(row.get(k)))), None)
        title = row.get('vod_name') or row.get('name')
        if not key or not isinstance(title, str) or not title.strip():
            continue
        if not any(row.get(k) for k in ('vod_pic','coverUrl','vod_year','vod_blurb','vod_tag','series_info','vod_total')):
            continue
        item = {'id':key}
        for field in FIELDS:
            value = row.get(field)
            if isinstance(value, (str, int, float)) and not isinstance(value, bool):
                item[field] = str(value).strip()[:4096]
        pic = row.get('vod_pic') or row.get('coverUrl')
        if isinstance(pic, str):
            try:
                parts = urlsplit(pic)
                if parts.scheme == 'https' and parts.hostname and not (parts.username or parts.password or parts.query or parts.fragment):
                    item['vod_pic'] = pic[:4096]
            except ValueError:
                pass
        if row.get('series_info') or (str(row.get('vod_total')).isdigit() and len(str(row.get('vod_total')))<8 and int(row['vod_total'])>1):
            item['kind'] = 'series'
        yield item


def scan(source):
    rows = {}
    checked = skipped = 0
    budget = 128 * 1024 * 1024
    def parse(name, size, read):
        nonlocal checked, skipped, budget
        if not name.lower().endswith('.json') or EXCLUDE.search(name):
            return
        if size > min(LIMIT,budget):
            skipped += 1
            return
        budget -= size
        try:
            checked += 1
            for row in records(json.loads(read())):
                if len(rows) >= 20000:
                    skipped += 1
                    return
                rows.setdefault(row['id'],row)
        except (ValueError, RecursionError, RuntimeError, OSError, zipfile.BadZipFile):
            skipped += 1
    try:
        if source.is_dir():
            for current, dirs, names in os.walk(source):
                dirs[:] = [d for d in dirs if not d.startswith('.') and not EXCLUDE.search(d)]
                for name in names:
                    p = Path(current)/name
                    if name.lower().endswith('.json') and not p.is_symlink() and p.is_file():
                        parse(str(p),p.stat().st_size,p.read_bytes)
        elif source.suffix.lower() == '.json':
            parse(str(source),source.stat().st_size,source.read_bytes)
        else:
            with zipfile.ZipFile(source) as archive:
                for entry in archive.infolist():
                    parse(entry.filename,entry.file_size,lambda:archive.read(entry))
    except (OSError, zipfile.BadZipFile):
        skipped += 1
    return rows,checked,skipped


def main():
    os.umask(0o077)
    home = Path.home()
    apk = Path('/opt/riffanmovies-apksim/apks/Movie.apk')
    paths = [apk, *sorted(home.glob('MOVIE*.zip')), home/'movie-java',home/'movie-java-v2',
             Path('/opt/riffanmovies/deploy/catalog.json'), Path('/opt/riffanmovies/config/catalog.json')]
    found = False
    output = None
    if apk.is_file() and not apk.is_symlink():
        with apk.open('rb') as f:
            print('Movie.apk SHA256',hashlib.file_digest(f,'sha256').hexdigest())
    for i,source in enumerate(paths):
        if not source.exists() or source.is_symlink():
            continue
        found = True
        rows,checked,skipped = scan(source)
        print(f'{source.name} | JSON leídos {checked} | omitidos o errores {skipped} | fichas candidatas {len(rows)}')
        if rows:
            if output is None:
                output = Path(tempfile.mkdtemp(prefix='movie-fichas-',dir=home))
            target = output/f'fuente-{i}.json'
            with target.open('x') as out:
                json.dump({'items':list(rows.values())},out,ensure_ascii=False)
            print('Revisar antes de importar',target)
    if not found:
        print('No encontré los archivos del VPS en las rutas previstas.')
    elif output is None:
        print('Sin fichas exportables en los JSON revisados. Falta una fuente de catálogo.')
    print('La web sigue intacta. No se ha consultado ningún proveedor.')


if __name__ == '__main__':
    main()
