# Sourced by build/test scripts (after setting $here = poc dir).
# Host runtime root and the OS network-deny wrapper: macOS sandbox-exec, Linux unprivileged user+network namespace.
: "${here:?platform.sh needs \$here = poc dir}"
case "$(uname -s)" in
  Darwin) NSO_POC_ROOT=/private/tmp/nso-poc ;;
  Linux) NSO_POC_ROOT=${NSO_POC_ROOT:-/tmp/nso-poc} ;;
  *) echo "unsupported platform: $(uname -s)" >&2; exit 2 ;;
esac
export NSO_POC_ROOT
mkdir -p "$NSO_POC_ROOT"
chmod 700 "$NSO_POC_ROOT"

# deny_network CMD...: run CMD with no network except AF_UNIX sockets; refuses (exit 3) when no deny layer exists.
deny_network() {
  case "$(uname -s)" in
    Darwin) /usr/bin/sandbox-exec -f "$here/scripts/deny-network.sb" "$@" ;;
    Linux)
      if ! unshare -r -n -- /bin/sh -c 'exit 0' 2>/dev/null; then
        echo "FAIL Linux network namespace unavailable (unshare -rn): enable unprivileged user namespaces" >&2
        return 3
      fi
      unshare -r -n -- "$@" ;;
  esac
}

sha256_of() {
  if command -v shasum >/dev/null 2>&1; then shasum -a 256 "$1"; else sha256sum "$1"; fi
}
