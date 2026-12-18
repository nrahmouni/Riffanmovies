#!/usr/bin/env bash
set -Eeuo pipefail
export GIT_TERMINAL_PROMPT=0
project=/root/Riffanmovies
[[ "$EUID" == 0 ]] || { echo 'Ejecuta este instalador como root.' >&2; exit 1; }
cd "$project"
[[ "$(git branch --show-current)" == main ]] || { echo 'Se requiere la rama main.' >&2; exit 1; }
[[ -z "$(git status --porcelain --untracked-files=no)" ]] || { echo 'Hay cambios locales sin guardar.' >&2; exit 1; }
command -v flock >/dev/null
command -v systemctl >/dev/null
docker compose version
help="$(docker compose up --help)"
[[ "$help" == *--wait-timeout* ]] || { echo 'Actualiza Docker Compose antes de instalar el autodeploy.' >&2; exit 1; }
# Verify noninteractive Git access before creating the service.
git ls-remote --exit-code origin refs/heads/main >/dev/null
docker compose config --quiet
install -m 0755 deploy/autodeploy.sh /usr/local/sbin/riffanmovies-autodeploy
install -m 0644 deploy/riffanmovies-autodeploy.service /etc/systemd/system/riffanmovies-autodeploy.service
install -m 0644 deploy/riffanmovies-autodeploy.timer /etc/systemd/system/riffanmovies-autodeploy.timer
install -d -m 0700 /var/lib/riffanmovies-autodeploy
systemctl daemon-reload
systemctl enable --now riffanmovies-autodeploy.timer
systemctl start --no-block riffanmovies-autodeploy.service
echo 'Autodeploy instalado. Consulta el primer despliegue con:'
echo 'journalctl -u riffanmovies-autodeploy.service -n 40 --no-pager'
systemctl list-timers riffanmovies-autodeploy.timer --no-pager
