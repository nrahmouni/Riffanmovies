#!/usr/bin/env bash
# Switch a single APKSim deployment to an ARM64 image, preserving AMD64 rollback.
set -Eeuo pipefail
umask 077
TARGET=${1:-movie}
ACTION=${2:-switch}
case "$TARGET" in
 movie) NAME=riffanmovies-apksim; BASE=/opt/riffanmovies-apksim; NETWORK=riffanmovies-private; PORT=8096; PREFIX=/riffanmovies-apk; ROLE=movie-apksim; MEM=2g; CPUS=1.5; ALIAS=/seccion/riffanmovies ;;
 clipbox) NAME=clipbox-apksim; BASE=/opt/clipbox-apksim; NETWORK=clipbox-private; PORT=8097; PREFIX=/clipbox-apk; ROLE=clipbox-apksim; MEM=1536m; CPUS=1.25; ALIAS=/seccion/clipbox-apk ;;
 *) echo "Uso: $0 movie|clipbox [switch|rollback]"; exit 1 ;;
esac
BACKUP="$NAME-amd64-backup"
[[ $EUID = 0 ]] || { echo 'Ejecuta como root.'; exit 1; }
for c in docker curl python3; do command -v "$c" >/dev/null; done
label() { docker inspect "$1" --format '{{index .Config.Labels "io.riffan.role"}}'; }
exists() { docker inspect "$1" >/dev/null 2>&1; }
if [ "$ACTION" = rollback ]; then
  exists "$BACKUP" && [[ $(label "$BACKUP") = "$ROLE" ]] || { echo 'No existe la copia AMD64 esperada.'; exit 1; }
  if exists "$NAME"; then
    [[ $(label "$NAME") = "$ROLE" ]] || { echo 'Contenedor ajeno; no se elimina.'; exit 1; }
    docker rm -f "$NAME" >/dev/null
  fi
  docker rename "$BACKUP" "$NAME"
  docker start "$NAME" >/dev/null
  echo "Restaurado: $NAME (AMD64)."
  exit 0
fi
[[ "$ACTION" = switch ]] || { echo 'Acción desconocida'; exit 1; }
[[ $(label "$NAME") = "$ROLE" ]] || { echo 'Contenedor no reconocido; no se modifica.'; exit 1; }
OLD_IMAGE=$(docker inspect "$NAME" --format '{{.Image}}')
ARCH=$(docker image inspect "$OLD_IMAGE" --format '{{.Architecture}}')
if [[ "$ARCH" = arm64 ]]; then echo "$NAME ya usa ARM64."; exit 0; fi
[[ "$ARCH" = amd64 ]] || { echo "Arquitectura previa inesperada: $ARCH"; exit 1; }
if exists "$BACKUP"; then echo "Existe una copia previa: $BACKUP. No se sobrescribe."; exit 1; fi
WORK=$(mktemp -d "$BASE/.arm64-test.XXXXXX")
STOPPED=0 RENAMED=0 NEW=0
cleanup() {
  code=$?
  set +e
  if (( code != 0 )); then
    echo "La prueba ARM64 no ha terminado correctamente."
    if (( NEW )); then
      docker logs --tail 30 "$NAME" 2>&1 | sed -E 's/(token=)[^ &]+/\1OCULTO/g;s/(Bearer )[A-Za-z0-9._-]+/\1OCULTO/g'
    fi
    if (( RENAMED )); then
      if exists "$NAME"; then docker rm -f "$NAME" >/dev/null 2>&1; fi
      docker rename "$BACKUP" "$NAME" && docker start "$NAME" >/dev/null
      echo "Configuración AMD64 restaurada."
    elif (( STOPPED )); then
      docker start "$NAME" >/dev/null
    fi
  fi
  rm -rf "$WORK"
  exit "$code"
}
trap cleanup EXIT
trap 'exit 130' INT
trap 'exit 143' TERM
echo '=== COMPROBANDO EMULACIÓN ARM64 ==='
RES=$(docker run --rm --platform linux/arm64 --network none --memory 128m --cpus .5 alpine:3.22 uname -m)
[[ "$RES" = aarch64 ]] || { echo "Resultado inesperado: $RES"; exit 1; }
free -h
AVAIL=$(awk '/^MemAvailable:/ {print $2}' /proc/meminfo)
(( AVAIL >= 1572864 )) || { echo 'Menos de 1.5 GiB disponibles; no se modifica el servicio.'; exit 1; }
echo '=== BUSCANDO IMAGEN ARM64 OFICIAL ==='
docker manifest inspect ghcr.io/aglose/apksim:latest > "$WORK/manifest.json"
DIGEST=$(python3 - "$WORK/manifest.json" <<'PY'
import json,re,sys
d=json.load(open(sys.argv[1]))
for m in d.get('manifests',[]):
    p=m.get('platform',{})
    if p.get('os')=='linux' and p.get('architecture')=='arm64':
        s=m.get('digest','')
        if re.fullmatch(r'sha256:[a-f0-9]{64}',s):
            print(s)
            break
else:
    raise SystemExit('No se encuentra imagen Linux ARM64 en el manifiesto.')
PY
)
IMAGE="ghcr.io/aglose/apksim@$DIGEST"
docker pull --platform linux/arm64 "$IMAGE"
[[ $(docker image inspect "$IMAGE" --format '{{.Architecture}}') = arm64 ]] || { echo 'La imagen no es ARM64'; exit 1; }
echo '=== COMPROBANDO EJECUTABLE ARM64 ==='
docker run --rm --platform linux/arm64 --network none --memory "$MEM" --cpus "$CPUS" --entrypoint /bin/uname "$IMAGE" -m | grep -qx aarch64
# Conserva exactamente los parámetros de serve del contenedor anterior.
docker inspect "$NAME" --format '{{json .Config.Cmd}}' > "$WORK/args.json"
python3 - "$WORK/args.json" "$PREFIX" > "$WORK/args.nul" <<'PY'
import json,sys
a=json.load(open(sys.argv[1]))
if not isinstance(a,list) or not a or a[0]!='serve' or '--base-path' not in a:
    raise SystemExit('Comando del contenedor anterior inesperado')
if a[a.index('--base-path')+1]!=sys.argv[2]:
    raise SystemExit('Ruta base inesperada')
if '--token' not in a or '--no-shell' not in a:
    raise SystemExit('No se confirma la configuración de seguridad')
if any(not isinstance(x,str) or '\x00' in x for x in a):
    raise SystemExit('Argumentos inválidos')
for x in a: sys.stdout.buffer.write(x.encode()+b'\0')
PY
mapfile -d '' -t ARGS < "$WORK/args.nul"
(( ${#ARGS[@]} > 5 ))
TOKEN=$(cat "$BASE/config/token")
[[ "$TOKEN" =~ ^[0-9a-f]{64}$ ]] || { echo 'Token interno no válido.'; exit 1; }
printf 'header = "Authorization: Bearer %s"\n' "$TOKEN" > "$WORK/auth.curl"
LOCAL="http://127.0.0.1:$PORT$PREFIX"
curl -fsS --max-time 15 -K "$WORK/auth.curl" "$LOCAL/api/apps" -o "$WORK/old-apps.json"
echo "=== GUARDANDO $NAME AMD64 ==="
docker stop "$NAME" >/dev/null
STOPPED=1
docker rename "$NAME" "$BACKUP"
RENAMED=1
echo '=== INICIANDO APKSim ARM64 ==='
docker run -d --platform linux/arm64 --name "$NAME" --label "io.riffan.role=$ROLE" \
 --restart unless-stopped --network "$NETWORK" --memory "$MEM" --cpus "$CPUS" \
 --pids-limit=384 --cap-drop=ALL --security-opt=no-new-privileges:true \
 -p "127.0.0.1:$PORT:8080" \
 -v "$BASE/apks:/apks:ro" -v "$BASE/config:/config:ro" \
 "$IMAGE" "${ARGS[@]}" >/dev/null
NEW=1
echo '=== ESPERANDO API ARM64 ==='
READY=0
for i in $(seq 1 60); do
  if [ "$(curl -fsS --max-time 3 "$LOCAL/api/health" 2>/dev/null || true)" = ok ]; then
    READY=1; break
  fi
  if (( i % 10 == 0 )); then echo "Esperando inicialización ARM64: intento $i/60"; fi
  sleep 3
done
[[ "$READY" = 1 ]] || { echo 'La API ARM64 no arrancó a tiempo.'; exit 1; }
CODE=$(curl -sS -o /dev/null -w '%{http_code}' "$LOCAL/")
[[ "$CODE" = 401 || "$CODE" = 403 ]] || { echo "Seguridad no confirmada: $CODE"; exit 1; }
curl -fsS --max-time 15 -K "$WORK/auth.curl" "$LOCAL/api/apps" -o "$WORK/new-apps.json"
python3 - "$WORK/old-apps.json" "$WORK/new-apps.json" <<'PY'
import json,sys
old=json.load(open(sys.argv[1]));new=json.load(open(sys.argv[2]))
if len(old)!=1 or len(new)!=1 or old[0].get('id')!=new[0].get('id'):
    raise SystemExit('El catálogo cambió; se restaura el contenedor anterior')
print('APK reconocido en ARM64:',new[0].get('id'))
PY
echo '=== RESULTADO ==='
docker ps --filter "name=$NAME"
docker stats --no-stream "$NAME"
echo "API ARM64 operativa. Aún falta probar arranque y reproducción real."
echo "Abre: https://riffantv.duckdns.org$ALIAS"
echo "La copia anterior se conserva: $BACKUP"
echo "Para restaurar: bash /tmp/apksim-arm64-migrate.sh $TARGET rollback"
