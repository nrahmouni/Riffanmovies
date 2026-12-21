#!/usr/bin/env bash
# Instala exclusivamente Movie.apk en un servicio aislado. Conserva RBTV+.
set -Eeuo pipefail
umask 077
BASE=/opt/riffanmovies-apksim
DOMAIN=riffantv.duckdns.org
PREFIX=/riffanmovies-apk
NAME=riffanmovies-apksim
NETWORK=riffanmovies-private
PROXY=riffanmovies-apksim-proxy
ROUTE=/etc/dokploy/traefik/dynamic/riffanmovies-apksim.yml
PORT=8096
SHA=ec74deb9240c030e7a4cfdf64485e86ea761e6a1920ea8aa14d70b9173789550
REF=${1:-}
[[ $EUID = 0 ]] || { echo "Ejecuta como root."; exit 1; }
[[ $REF =~ ^[0-9a-f]{40}$ ]] || { echo "Falta el commit exacto del APK."; exit 1; }
for c in docker curl python3 sha256sum openssl; do command -v "$c" >/dev/null || { echo "Falta: $c"; exit 1; }; done
test -d /etc/dokploy/traefik/dynamic
docker network inspect dokploy-network >/dev/null
IP=${SSH_CONNECTION%% *}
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
echo "=== RECONSTRUYENDO MOVIE.APK ==="
if ! printf '%s  %s\n' "$SHA" "$BASE/apks/Movie.apk" | sha256sum -c --status; then
  for i in $(seq -w 0 15); do
    curl -fsSL --retry 3 --connect-timeout 10 --max-time 120 \
      "https://raw.githubusercontent.com/nrahmouni/Riffanmovies/$REF/apks/Movie.apk.part$i" \
      -o "$WORK/part$i"
    printf 'Parte %s/15 descargada\n' "$i"
  done
  cat "$WORK"/part* > "$WORK/Movie.apk"
  printf '%s  %s\n' "$SHA" "$WORK/Movie.apk" | sha256sum -c -
  python3 - "$WORK/Movie.apk" <<'PY'
import sys,zipfile
with zipfile.ZipFile(sys.argv[1]) as z:
    assert 'AndroidManifest.xml' in z.namelist() and 'classes.dex' in z.namelist()
    assert z.testzip() is None
PY
  install -m 644 "$WORK/Movie.apk" "$BASE/apks/Movie.apk"
else
  echo "APK ya descargado y SHA-256 correcto."
fi
echo "=== COMPROBANDO RECURSOS ==="
free -h
df -h "$BASE"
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
  docker run -d --name "$NAME" --label io.riffan.role=movie-apksim \
    --restart unless-stopped --network "$NETWORK" \
    --memory=2g --cpus=1.5 --pids-limit=384 --cap-drop=ALL \
    --security-opt=no-new-privileges:true \
    -p "127.0.0.1:$PORT:8080" \
    -v "$BASE/apks:/apks:ro" -v "$BASE/config:/config:ro" \
    "$IMAGE" serve --bind 0.0.0.0 --port 8080 \
    --base-path "$PREFIX" --public-origin "https://$DOMAIN" \
    --token /config/token --no-shell --max 1 --max-upload 1 --max-push 1 \
    --idle 600 --warm-standby 0 --apps /apks/Movie.apk >/dev/null
  CREATED=1
else
  [[ $(docker inspect "$NAME" --format '{{index .Config.Labels "io.riffan.role"}}') = movie-apksim ]] || { echo "Nombre de contenedor ocupado; no se modifica."; exit 1; }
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
echo "Movie.apk catalogado: $APP_ID (no prueba reproducción)"
# El APK NO se conecta directamente a la red de Dokploy.
if ! docker inspect "$PROXY" >/dev/null 2>&1; then
  docker run -d --name "$PROXY" --label io.riffan.role=movie-proxy \
    --restart unless-stopped --network "$NETWORK" \
    --memory=64m --cpus=.25 --cap-drop=ALL --security-opt=no-new-privileges:true \
    alpine/socat TCP-LISTEN:8080,fork,reuseaddr TCP:"$NAME":8080 >/dev/null
  PROXY_CREATED=1
else
  [[ $(docker inspect "$PROXY" --format '{{index .Config.Labels "io.riffan.role"}}') = movie-proxy ]] || { echo "Nombre de proxy ocupado; no se modifica."; exit 1; }
  docker start "$PROXY" >/dev/null
fi
if ! docker inspect "$PROXY" --format '{{json .NetworkSettings.Networks}}' | grep -q '"dokploy-network"'; then
  docker network connect dokploy-network "$PROXY"
fi
echo "=== CONFIGURANDO SECCIÓN HTTPS ==="
if [ -f "$ROUTE" ]; then
  grep -q '# Managed by riffanmovies-apksim-install' "$ROUTE" || { echo "Conflicto de configuración: $ROUTE"; exit 1; }
  cp -p "$ROUTE" "$WORK/previous-route.yml"
  cp -p "$ROUTE" "$BASE/backups/route-$(date +%s).yml"
fi
cat > "$WORK/route.yml" <<YAML
# Managed by riffanmovies-apksim-install
http:
  routers:
    riffanmovies-apksim:
      rule: "Host(\`$DOMAIN\`) && (Path(\`$PREFIX\`) || PathPrefix(\`$PREFIX/\`) || Path(\`/seccion/riffanmovies\`) || Path(\`/seccion/riffanmovies/\`))"
      entryPoints:
        - websecure
      priority: 10020
      middlewares:
        - riffanmovies-private
        - riffanmovies-entry
        - riffanmovies-token
      service: riffanmovies-apksim
      tls: {}
    riffanmovies-no-upload:
      rule: "Host(\`$DOMAIN\`) && (PathPrefix(\`$PREFIX/api/upload\`) || (PathPrefix(\`$PREFIX/api/apps\`) && !Method(\`GET\`)))"
      entryPoints:
        - websecure
      priority: 10030
      middlewares:
        - riffanmovies-private
      service: noop@internal
      tls: {}
  middlewares:
    riffanmovies-private:
      ipAllowList:
        sourceRange:
          - "$CIDR"
    riffanmovies-entry:
      redirectRegex:
        regex: "^https://riffantv[.]duckdns[.]org/(riffanmovies-apk/?([?]utm_[^#]*)?|seccion/riffanmovies/?([?].*)?)$"
        replacement: "https://$DOMAIN$PREFIX/?embed=1&app=$APP_ID&skin=off&beam=0"
        permanent: false
    riffanmovies-token:
      headers:
        customRequestHeaders:
          Authorization: "Bearer $TOKEN"
  services:
    riffanmovies-apksim:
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
echo "Abre: https://$DOMAIN/seccion/riffanmovies"
echo "Alternativa: https://$DOMAIN$PREFIX/"
echo "Acceso limitado a la IP de tu conexión SSH: $CIDR."
echo "Aún hay que probar el arranque real, imagen y sonido del APK."
