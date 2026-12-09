#!/bin/sh
# Deploy to a Linux VPS over SSH: build a bundle, copy it, run install.sh and check-host.sh with sudo.
#   poc/deploy/deploy.sh USER@HOST [--prefix /opt/nso] [--restart]
# Without --restart the running service keeps the old version until you restart it yourself (sudo systemctl restart
# nso-farmd): restarting stops every running slot, so it is never done implicitly.
set -eu
here=$(CDPATH= cd "$(dirname "$0")/.." && pwd -P)
[ $# -ge 1 ] || { echo "usage: deploy.sh USER@HOST [--prefix DIR] [--restart]" >&2; exit 2; }
target=$1; shift
prefix=/opt/nso; restart=0
while [ $# -gt 0 ]; do
  case "$1" in --prefix) prefix=$2; shift 2 ;; --restart) restart=1; shift ;; *) echo "unknown option $1" >&2; exit 2 ;; esac
done
bundle=$("$here/deploy/bundle.sh")
name=$(basename "$bundle")
echo "bundle: $bundle"
scp -q "$bundle" "$target:/tmp/$name"
# shellcheck disable=SC2029 # values are expanded locally on purpose
ssh -t "$target" "set -e; d=\$(mktemp -d); tar -C \"\$d\" -xzf /tmp/$name; rm -f /tmp/$name; \
  sudo \"\$d/nso-farm/poc/deploy/install.sh\" --prefix '$prefix'; \
  sudo '$prefix/poc/deploy/check-host.sh' --prefix '$prefix'; rm -rf \"\$d\"; \
  if [ $restart = 1 ]; then sudo systemctl restart nso-farmd && systemctl --no-pager status nso-farmd | head -5; fi"
