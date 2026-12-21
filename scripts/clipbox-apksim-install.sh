#!/usr/bin/env bash
# Instala exclusivamente ClipBox.apk en un servicio aislado. Conserva RBTV+.
set -Eeuo pipefail
umask 077
BASE=/opt/clipbox-apksim
DOMAIN=riffantv.duckdns.org
PREFIX=/clipbox-apk
NAME=clipbox-apksim
NETWORK=clipbox-private
PROXY=clipbox-apksim-proxy
ROUTE=/etc/dokploy/traefik/dynamic/clipbox-apksim.yml
PORT=8097
SHA=071e795dfa56a567c895d7346ba0215fddc9b1cc7298c8f57cd65678c954e93e
REF=${1:-}
[[ $EUID = 0 ]] || { echo "Ejecuta como root."; exit 1; }
[[ $REF =~ ^[0-9a-f]{40}$ ]] || { echo "Falta el commit exacto del APK."; exit 1; }
for c in docker curl python3 sha256sum openssl; do command -v "$c" >/dev/null || { echo "Falta: $c"; exit 1; }; done
test -d /etc/dokploy/traefik/dynamic
docker network inspect dokploy-network >/dev/null
SSH_INFO=${SSH_CONNECTION:-}
IP=${SSH_INFO%% *}
[[ -n "$IP" ]] || { echo "Ejecuta esta comanda en tu sesión SSH para autorizar tu IP."; exit 1; }
CIDR=$(python3 - "$IP" <<'PY'
import ipaddress,sys
ip=ipaddress.ip_address(sys.argv[1])
print(str(ip)+('/32' if ip.version==4 else '/128'))
PY
)
mkdir -p "$BASE"/{apks,config,backups}
WORK=$(mktemp -d "$BASE/.download.XXXXXX")
CREATED=0 PROXY_CREATED=0 NETWORK_CREATED=0 ROUTE_WRITTEN=0
rollback() {
  code=$?
  set +e
  if (( code != 0 )); then
    echo "Instalación incompleta. Se conservan el APK y los servicios anteriores."
    if (( ROUTE_WRITTEN )); then
      if [ -f "$WORK/previous-route.yml" ]; then
        install -m 600 "$WORK/previous-route.yml" "$ROUTE"
      else
        rm -f "$ROUTE"
      fi
    fi
    if (( PROXY_CREATED )); then docker rm -f "$PROXY" >/dev/null 2>&1; fi
    if (( CREATED )); then
      docker logs --tail 20 "$NAME" 2>&1 | sed -E 's/(token=)[^ &]+/\1OCULTO/g'
      docker rm -f "$NAME" >/dev/null 2>&1
    fi
    if (( NETWORK_CREATED )); then docker network rm "$NETWORK" >/dev/null 2>&1; fi
  fi
  rm -rf "$WORK"
  exit "$code"
}
trap rollback EXIT
echo "=== RECONSTRUYENDO CLIPBOX.APK ==="
if ! [ -f "$BASE/apks/ClipBox.apk" ] || ! printf '%s  %s\n' "$SHA" "$BASE/apks/ClipBox.apk" | sha256sum -c --status; then
  for i in $(seq -w 0 11); do
    curl -fsSL --retry 3 --connect-timeout 10 --max-time 120 \
      "https://raw.githubusercontent.com/nrahmouni/Riffanmovies/$REF/apks/ClipBox.apk.part$i" \
      -o "$WORK/part$i"
    printf 'Parte %s/11 descargada\n' "$i"
  done
  cat "$WORK"/part* > "$WORK/ClipBox.apk"
  printf '%s  %s\n' "$SHA" "$WORK/ClipBox.apk" | sha256sum -c -
  python3 - "$WORK/ClipBox.apk" <<'PY'
import sys,zipfile
with zipfile.ZipFile(sys.argv[1]) as z:
    assert 'AndroidManifest.xml' in z.namelist() and 'classes.dex' in z.namelist()
    assert z.testzip() is None
PY
  install -m 644 "$WORK/ClipBox.apk" "$BASE/apks/ClipBox.apk"
else
  echo "APK ya descargado y SHA-256 correcto."
fi
echo "=== COMPROBANDO RECURSOS ==="
free -h
df -h "$BASE"
if ! docker inspect "$NAME" >/dev/null 2>&1; then
  AVAILABLE=$(awk '/^MemAvailable:/ {print $2}' /proc/meminfo)
  if (( AVAILABLE < 1572864 )); then echo "Memoria disponible insuficiente para otro contenedor; no se inicia."; exit 1; fi
fi
IMAGE=$(docker inspect rbtv-apksim --format '{{.Image}}')
test -n "$IMAGE"
if [ ! -s "$BASE/config/token" ]; then openssl rand -hex 32 > "$BASE/config/token"; fi
chmod 600 "$BASE/config/token"
TOKEN=$(cat "$BASE/config/token")
[[ $TOKEN =~ ^[0-9a-f]{64}$ ]] || { echo 'Token interno no válido.'; exit 1; }
if ! docker network inspect "$NETWORK" >/dev/null 2>&1; then
  docker network create "$NETWORK" >/dev/null
  NETWORK_CREATED=1
fi
echo "=== INICIANDO APKSIM INDEPENDIENTE ==="
if ! docker inspect "$NAME" >/dev/null 2>&1; then
  docker run -d --name "$NAME" --label io.riffan.role=clipbox-apksim \
    --restart unless-stopped --network "$NETWORK" \
    --memory=1536m --cpus=1.25 --pids-limit=384 --cap-drop=ALL \
    --security-opt=no-new-privileges:true \
    -p "127.0.0.1:$PORT:8080" \
    -v "$BASE/apks:/apks:ro" -v "$BASE/config:/config:ro" \
    "$IMAGE" serve --bind 0.0.0.0 --port 8080 \
    --base-path "$PREFIX" --public-origin "https://$DOMAIN" \
    --token /config/token --no-shell --max 1 --max-upload 1 --max-push 1 \
    --idle 600 --warm-standby 0 --apps /apks/ClipBox.apk >/dev/null
  CREATED=1
else
  [[ $(docker inspect "$NAME" --format '{{index .Config.Labels "io.riffan.role"}}') = clipbox-apksim ]] || { echo "Nombre de contenedor ocupado; no se modifica."; exit 1; }
  docker start "$NAME" >/dev/null
fi
LOCAL="http://127.0.0.1:$PORT$PREFIX"
READY=0
for i in $(seq 1 40); do
  if [ "$(curl -fsS --max-time 3 "$LOCAL/api/health" 2>/dev/null || true)" = ok ]; then READY=1; break; fi
  sleep 3
done
[[ $READY = 1 ]] || { echo "APKSIM no arranca."; exit 1; }
CODE=$(curl -sS -o /dev/null -w '%{http_code}' "$LOCAL/")
[[ "$CODE" = 401 || "$CODE" = 403 ]] || { echo "Autenticación interna no confirmada: $CODE"; exit 1; }
# Usa archivo de configuración curl privado para no pasar el token en la URL.
printf 'header = "Authorization: Bearer %s"\n' "$TOKEN" > "$WORK/auth.curl"
curl -fsS --max-time 15 -K "$WORK/auth.curl" "$LOCAL/api/apps" -o "$WORK/apps.json"
APP_ID=$(python3 - "$WORK/apps.json" <<'PY'
import json,re,sys
data=json.load(open(sys.argv[1]))
if not isinstance(data,list) or len(data)!=1:
    raise SystemExit("Catálogo inesperado: se esperaba un único APK")
a=data[0]
id=a.get('id','')
if not isinstance(id,str) or not re.fullmatch(r'[A-Za-z0-9_-]+',id):
    raise SystemExit('ID de APK no válido')
print(id)
PY
)
echo "ClipBox.apk catalogado: $APP_ID (no prueba reproducción)"
# El APK NO se conecta directamente a la red de Dokploy.
if ! docker inspect "$PROXY" >/dev/null 2>&1; then
  docker run -d --name "$PROXY" --label io.riffan.role=clipbox-proxy \
    --restart unless-stopped --network "$NETWORK" \
    --memory=64m --cpus=.25 --cap-drop=ALL --security-opt=no-new-privileges:true \
    alpine/socat TCP-LISTEN:8080,fork,reuseaddr TCP:"$NAME":8080 >/dev/null
  PROXY_CREATED=1
else
  [[ $(docker inspect "$PROXY" --format '{{index .Config.Labels "io.riffan.role"}}') = clipbox-proxy ]] || { echo "Nombre de proxy ocupado; no se modifica."; exit 1; }
  docker start "$PROXY" >/dev/null
fi
if ! docker inspect "$PROXY" --format '{{json .NetworkSettings.Networks}}' | grep -q '"dokploy-network"'; then
  docker network connect dokploy-network "$PROXY"
fi
echo "=== CONFIGURANDO SECCIÓN HTTPS ==="
if [ -f "$ROUTE" ]; then
  grep -q '# Managed by clipbox-apksim-install' "$ROUTE" || { echo "Conflicto de configuración: $ROUTE"; exit 1; }
  cp -p "$ROUTE" "$WORK/previous-route.yml"
  cp -p "$ROUTE" "$BASE/backups/route-$(date +%s).yml"
fi
cat > "$WORK/route.yml" <<YAML
# Managed by clipbox-apksim-install
http:
  routers:
    clipbox-apksim:
      rule: "Host(\`$DOMAIN\`) && (Path(\`$PREFIX\`) || PathPrefix(\`$PREFIX/\`) || Path(\`/seccion/clipbox-apk\`) || Path(\`/seccion/clipbox-apk/\`))"
      entryPoints:
        - websecure
      priority: 10020
      middlewares:
        - clipbox-private
        - clipbox-entry
        - clipbox-token
      service: clipbox-apksim
      tls: {}
    clipbox-no-upload:
      rule: "Host(\`$DOMAIN\`) && (PathPrefix(\`$PREFIX/api/upload\`) || (PathPrefix(\`$PREFIX/api/apps\`) && !Method(\`GET\`)))"
      entryPoints:
        - websecure
      priority: 10030
      middlewares:
        - clipbox-private
      service: noop@internal
      tls: {}
  middlewares:
    clipbox-private:
      ipAllowList:
        sourceRange:
          - "$CIDR"
    clipbox-entry:
      redirectRegex:
        regex: "^https://riffantv[.]duckdns[.]org/(clipbox-apk/?([?]utm_[^#]*)?|seccion/clipbox-apk/?([?].*)?)$"
        replacement: "https://$DOMAIN$PREFIX/?embed=1&app=$APP_ID&device=tv&orientation=landscape&skin=off&beam=0"
        permanent: false
    clipbox-token:
      headers:
        customRequestHeaders:
          Authorization: "Bearer $TOKEN"
  services:
    clipbox-apksim:
      loadBalancer:
        servers:
          - url: "http://$PROXY:8080"
YAML
# Instala en el directorio vigilado únicamente el router nuevo.
install -m 600 "$WORK/route.yml" "$ROUTE.tmp"
mv "$ROUTE.tmp" "$ROUTE"
ROUTE_WRITTEN=1
sleep 5
echo "=== ESTADO FINAL ==="
docker ps --filter "name=$NAME" --filter "name=$PROXY"
docker stats --no-stream "$NAME"
echo "Local: APKSIM operativo y catálogo disponible."
echo "Abre: https://$DOMAIN/seccion/clipbox-apk"
echo "Alternativa: https://$DOMAIN$PREFIX/"
echo "Acceso limitado a la IP de tu conexión SSH: $CIDR."
echo "Aún hay que probar el arranque real, imagen y sonido del APK."
