#!/usr/bin/env bash
# Integration test: real temporary Git origin/checkout, mocked Docker CLI.
set -Eeuo pipefail
script="$(cd "$(dirname "$0")" && pwd)/autodeploy.sh"
tmp="$(mktemp -d)"
trap 'rm -rf "$tmp"' EXIT
export MOCK="$tmp/mock"
mkdir -p "$MOCK" "$tmp/bin"
cat > "$tmp/bin/docker" <<'MOCK'
#!/usr/bin/env bash
set -eu
printf '%s\n' "$*" >> "$MOCK/calls"
case "$1 $2" in
  'compose ps') echo container ;;
  'compose build') [[ ! -e "$MOCK/fail-build" ]] ;;
  'compose up')
    if [[ -e "$MOCK/fail-up" ]]; then rm "$MOCK/fail-up"; exit 1; fi
    touch "$MOCK/recreated"; rm -f "$MOCK/connected" ;;
  'compose config') echo riffanmovies-web ;;
  'inspect --format')
    case "$3" in
      '{{.Image}}') echo sha256:old ;;
      '{{.Config.Image}}') echo riffanmovies-web ;;
      *printf*) printf 'riffanmovies_default web\ndokploy-network movies-alias\n' ;;
      *) printf 'riffanmovies_default\n'; if [[ -e "$MOCK/connected" ]]; then echo dokploy-network; fi ;;
    esac ;;
  'network connect') touch "$MOCK/connected" ;;
  'image tag') : ;;
  *) echo "Unexpected command: $*" >&2; exit 1 ;;
esac
MOCK
chmod +x "$tmp/bin/docker"
export PATH="$tmp/bin:$PATH"
git init -q --bare --initial-branch=main "$tmp/origin"
git init -q --initial-branch=main "$tmp/author"
git -C "$tmp/author" config user.email test@example.com
git -C "$tmp/author" config user.name test
echo initial > "$tmp/author/app"
git -C "$tmp/author" add app
git -C "$tmp/author" commit -qm initial
git -C "$tmp/author" remote add origin "$tmp/origin"
git -C "$tmp/author" push -q origin main
git clone -q "$tmp/origin" "$tmp/checkout"
run() { bash "$script" "$tmp/checkout" "$tmp/state"; }
change() { echo "$1" > "$tmp/author/app"; git -C "$tmp/author" commit -qam "$1"; git -C "$tmp/author" push -q origin main; }
sha() { git -C "$tmp/author" rev-parse HEAD; }
deployed() { cat "$tmp/state/deployed-sha"; }
expect_failure() { if run; then echo 'Expected failure' >&2; exit 1; fi; }

run
[[ "$(deployed)" == "$(sha)" ]]
grep -q 'network connect --alias movies-alias dokploy-network container' "$MOCK/calls"
: > "$MOCK/calls"
run
[[ ! -s "$MOCK/calls" ]]
change second
touch "$MOCK/fail-build"
prior="$(deployed)"
expect_failure
[[ "$(deployed)" == "$prior" ]]
! grep -q '^compose up' "$MOCK/calls"
rm "$MOCK/fail-build"
touch "$MOCK/fail-up"
expect_failure
[[ "$(deployed)" == "$prior" ]]
grep -q '^image tag sha256:old riffanmovies-web' "$MOCK/calls"
run
[[ "$(deployed)" == "$(sha)" ]]
echo local >> "$tmp/checkout/app"
: > "$MOCK/calls"
expect_failure
[[ ! -s "$MOCK/calls" ]]
echo 'OK: despliegue, no-op, redes, fallo de build, rollback, reintento y protección de cambios locales.'
