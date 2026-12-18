#!/usr/bin/env bash
# Installed outside the checkout by install-autodeploy.sh.
set -Eeuo pipefail
export GIT_TERMINAL_PROMPT=0
project="${1:-/root/Riffanmovies}"
state="${2:-/var/lib/riffanmovies-autodeploy}"
mkdir -p "$state"
exec 9>"$state/lock"
flock -n 9 || exit 0
cd "$project"

log() { printf '[riffanmovies-autodeploy] %s\n' "$*"; }
die() { log "$*" >&2; exit 1; }

[[ "$(git branch --show-current)" == main ]] || die 'Se requiere la rama main.'
[[ -z "$(git status --porcelain --untracked-files=no)" ]] || die 'Hay cambios locales; no se tocarán.'
# No force fetch, no reset, no stash, no merge commits.
git fetch --no-tags origin refs/heads/main:refs/remotes/origin/main
target="$(git rev-parse refs/remotes/origin/main)"
git merge-base --is-ancestor HEAD "$target" || die 'main local diverge de GitHub; se requiere revisión manual.'
git merge --ff-only "$target"
if [[ -f "$state/deployed-sha" && "$(cat "$state/deployed-sha")" == "$target" ]]; then
    if [[ -d "$state/pending" ]]; then
        rm -f -- "$state/pending/image" "$state/pending/ref" "$state/pending/networks"
        rmdir "$state/pending"
    fi
    log 'Sin cambios; no se reiniciará el contenedor.'
    exit 0
fi

# Save the running image and any manually connected proxy networks (including aliases).
# Retain the snapshot across failed attempts, not the failed container's metadata.
if [[ ! -d "$state/pending" ]]; then
    old_container="$(docker compose ps -a -q web)"
    old_image=''
    old_ref=''
    old_networks=''
    if [[ -n "$old_container" ]]; then
        old_image="$(docker inspect --format '{{.Image}}' "$old_container")"
        old_ref="$(docker inspect --format '{{.Config.Image}}' "$old_container")"
        old_networks="$(docker inspect --format '{{range $name, $network := .NetworkSettings.Networks}}{{printf "%s" $name}}{{range $network.Aliases}}{{printf " %s" .}}{{end}}{{println}}{{end}}' "$old_container")"
    fi
    snapshot="$(mktemp -d "$state/snapshot.XXXXXX")"
    printf '%s' "$old_image" > "$snapshot/image"
    printf '%s' "$old_ref" > "$snapshot/ref"
    printf '%s' "$old_networks" > "$snapshot/networks"
    mv "$snapshot" "$state/pending"
fi
old_image="$(cat "$state/pending/image")"
old_ref="$(cat "$state/pending/ref")"
old_networks="$(cat "$state/pending/networks")"

restore_networks() {
    local container current line network alias
    local -a words args
    [[ -n "$old_networks" ]] || return 0
    container="$(docker compose ps -q web)" || return 1
    [[ -n "$container" ]] || return 1
    current="$(docker inspect --format '{{range $name, $_ := .NetworkSettings.Networks}}{{println $name}}{{end}}' "$container")" || return 1
    while IFS= read -r line; do
        [[ -n "$line" ]] || continue
        read -r -a words <<<"$line"
        network="${words[0]}"
        if grep -Fxq -- "$network" <<<"$current"; then continue; fi
        args=()
        for alias in "${words[@]:1}"; do args+=(--alias "$alias"); done
        docker network connect "${args[@]}" "$network" "$container" || return 1
    done <<<"$old_networks"
}

rollback() {
    # Restore the previous image if the Compose image reference is unchanged.
    # This cannot undo incompatible changes to Compose configuration itself.
    local configured
    [[ -n "$old_image" && -n "$old_ref" ]] || return 1
    configured="$(docker compose config --images)" || return 1
    grep -Fxq -- "$old_ref" <<<"$configured" || return 1
    log 'Restaurando la imagen anterior.'
    docker image tag "$old_image" "$old_ref" || return 1
    docker compose up -d --no-build --force-recreate --wait --wait-timeout 120 web || return 1
    restore_networks || return 1
}

log "Construyendo $target."
# Build first; a failed build does not replace the running container.
docker compose build web || die 'La compilación falló; se mantiene el contenedor existente.'
if ! docker compose up -d --no-build --wait --wait-timeout 120 web || ! restore_networks; then
    if rollback; then
        die 'Despliegue fallido; imagen anterior restaurada. Se reintentará en el siguiente ciclo.'
    fi
    die 'Despliegue fallido y restauración no confirmada; revisar los registros.'
fi

# Only record success after Compose healthcheck and proxy network restoration.
printf '%s\n' "$target" > "$state/deployed-sha.tmp"
mv "$state/deployed-sha.tmp" "$state/deployed-sha"
if [[ -d "$state/pending" ]]; then
        rm -f -- "$state/pending/image" "$state/pending/ref" "$state/pending/networks"
        rmdir "$state/pending"
    fi
log "Despliegue correcto: $target."
