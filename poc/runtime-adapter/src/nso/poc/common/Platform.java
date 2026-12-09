package nso.poc.common;

import java.io.File;
import java.nio.file.Path;
import java.util.*;
import java.util.concurrent.TimeUnit;

/**
 * Host-platform boundary: runtime root (short private paths for UDS), the OS network-deny layer that wraps every real
 * worker, and the in-worker isolation self-check. Supported: macOS (sandbox-exec) and Linux (unprivileged user + network
 * namespace via util-linux/busybox {@code unshare -rn}). Anything else, or a missing deny layer, fails closed.
 */
public final class Platform {
    public enum Os { MACOS, LINUX, OTHER }

    private static final Path MAC_ROOT = Path.of("/private/tmp/nso-poc");
    private static final Path LINUX_DEFAULT_ROOT = Path.of("/tmp/nso-poc");
    /** Leaves room under sun_path (104 macOS / 108 Linux) for {@code farm-<10 hex>/<slot>/control.sock}. */
    static final int MAX_ROOT_LENGTH = 48;
    private static volatile Boolean unshareWorks;

    private Platform() {}

    public static Os os() {
        return os(System.getProperty("os.name", ""));
    }

    public static Os os(String name) {
        String n = name.toLowerCase(Locale.ROOT);
        if (n.startsWith("mac os x") || n.equals("darwin")) return Os.MACOS;
        if (n.startsWith("linux")) return Os.LINUX;
        return Os.OTHER;
    }

    /** Root of every runtime state dir, worker socket and relay socket. Env NSO_POC_ROOT (Linux only). */
    public static Path runtimeRoot() {
        return runtimeRoot(os(), System.getenv("NSO_POC_ROOT"));
    }

    public static Path runtimeRoot(Os os, String override) {
        String value = override == null ? "" : override.trim();
        switch (os) {
            case MACOS:
                // The sandbox profiles only allow AF_UNIX under this prefix: another root would silently break workers.
                if (!value.isEmpty() && !Path.of(value).normalize().equals(MAC_ROOT)) throw new IllegalArgumentException("NSO_POC_ROOT_UNSUPPORTED_ON_MACOS");
                return MAC_ROOT;
            case LINUX:
                if (value.isEmpty()) return LINUX_DEFAULT_ROOT;
                Path p = Path.of(value);
                if (!p.isAbsolute() || !p.normalize().equals(p) || p.getNameCount() < 2) throw new IllegalArgumentException("INVALID_NSO_POC_ROOT");
                if (value.length() > MAX_ROOT_LENGTH) throw new IllegalArgumentException("NSO_POC_ROOT_TOO_LONG");
                return p;
            default:
                throw new IllegalStateException("UNSUPPORTED_PLATFORM");
        }
    }

    public static boolean underRuntimeRoot(Path p) {
        Path abs = p.toAbsolutePath().normalize();
        Path root = runtimeRoot();
        // macOS: /tmp is a symlink to /private/tmp and the sandbox profiles accept both spellings.
        if (os() == Os.MACOS && abs.startsWith("/tmp/nso-poc")) root = Path.of("/tmp/nso-poc");
        return abs.startsWith(root) && !abs.equals(root);
    }

    /** True when the OS network-deny layer can wrap a worker on this host. */
    public static boolean networkDenyAvailable() {
        switch (os()) {
            case MACOS: return new File("/usr/bin/sandbox-exec").exists();
            case LINUX: return unshareWorks();
            default: return false;
        }
    }

    /**
     * Command prefix that runs the following argv with no network except AF_UNIX on the filesystem.
     * macOS: sandbox-exec with the given profile. Linux: a fresh network namespace (only a down 'lo'); pathname UDS
     * are not namespaced, so the control and relay sockets keep working. Both exec in place: the worker keeps the PID.
     */
    public static List<String> networkDenyPrefix(Path macProfile) {
        switch (os()) {
            case MACOS:
                if (!new File("/usr/bin/sandbox-exec").exists()) throw new IllegalStateException("OS_NETWORK_DENY_REQUIRED");
                return List.of("/usr/bin/sandbox-exec", "-f", macProfile.toString());
            case LINUX:
                if (!unshareWorks()) throw new IllegalStateException("LINUX_NETNS_UNAVAILABLE");
                return List.of(unshareBinary(), "-r", "-n", "--");
            default:
                throw new IllegalStateException("UNSUPPORTED_PLATFORM");
        }
    }

    static String unshareBinary() {
        return unshareBinary(System.getenv("NSO_POC_UNSHARE"));
    }

    /**
     * {@code NSO_POC_UNSHARE} names a dedicated copy (the deploy installs /opt/nso/bin/unshare and an AppArmor profile
     * that allows user namespaces for that path only, Ubuntu 24.04+). It must be an absolute, root-owned regular file
     * that group/others cannot write; anything else is refused (null: no deny layer, workers do not start).
     */
    public static String unshareBinary(String override) {
        if (override != null && !override.isEmpty()) {
            try {
                Path p = Path.of(override);
                if (!p.isAbsolute() || !java.nio.file.Files.isRegularFile(p, java.nio.file.LinkOption.NOFOLLOW_LINKS) || !java.nio.file.Files.isExecutable(p)) return null;
                Object uid = java.nio.file.Files.getAttribute(p, "unix:uid", java.nio.file.LinkOption.NOFOLLOW_LINKS);
                Set<java.nio.file.attribute.PosixFilePermission> perms = java.nio.file.Files.getPosixFilePermissions(p, java.nio.file.LinkOption.NOFOLLOW_LINKS);
                if (!Integer.valueOf(0).equals(uid) || perms.contains(java.nio.file.attribute.PosixFilePermission.GROUP_WRITE)
                    || perms.contains(java.nio.file.attribute.PosixFilePermission.OTHERS_WRITE)) return null;
                return p.toString();
            } catch (Exception e) {
                return null;
            }
        }
        for (String c : new String[] {"/usr/bin/unshare", "/bin/unshare"}) if (new File(c).canExecute()) return c;
        return null;
    }

    /** Probes once: unprivileged user namespaces can be disabled by sysctl, AppArmor (Ubuntu 24.04+) or seccomp. */
    private static boolean unshareWorks() {
        Boolean cached = unshareWorks;
        if (cached != null) return cached;
        boolean ok = false;
        String bin = unshareBinary();
        if (bin != null) {
            try {
                Process p = new ProcessBuilder(bin, "-r", "-n", "--", "/bin/sh", "-c", "exit 0")
                    .redirectOutput(ProcessBuilder.Redirect.DISCARD).redirectError(ProcessBuilder.Redirect.DISCARD).start();
                ok = p.waitFor(5, TimeUnit.SECONDS) && p.exitValue() == 0;
                if (p.isAlive()) p.destroyForcibly();
            } catch (Exception e) {
                ok = false;
            }
        }
        unshareWorks = ok;
        return ok;
    }

    /**
     * Linux: every interface of the caller's network namespace except 'lo', up or down, from /proc/self/net/dev.
     * (JDK NetworkInterface lists only addressed interfaces and throws when there are none, as in a fresh netns.)
     */
    public static List<String> nonLoopbackInterfaces() throws java.io.IOException {
        return nonLoopbackInterfaces(java.nio.file.Files.readAllLines(Path.of("/proc/self/net/dev")));
    }

    public static List<String> nonLoopbackInterfaces(List<String> procNetDev) {
        if (procNetDev.size() < 2 || !procNetDev.get(0).contains("|")) throw new IllegalStateException("PROC_NET_DEV_UNREADABLE");
        List<String> out = new ArrayList<>();
        for (String line : procNetDev.subList(2, procNetDev.size())) {
            int colon = line.indexOf(':');
            if (colon < 0) throw new IllegalStateException("PROC_NET_DEV_UNREADABLE");
            String name = line.substring(0, colon).trim();
            if (!name.equals("lo")) out.add(name);
        }
        return out;
    }

    /**
     * Worker self-check (second layer behind the launcher): on Linux the worker refuses to run in a network namespace
     * that has any interface besides loopback, or whose interface list cannot be read. macOS relies on sandbox-exec, verified by the network audit.
     */
    public static void requireIsolatedNetwork() throws Exception {
        if (os() != Os.LINUX) return;
        List<String> present = nonLoopbackInterfaces();
        if (!present.isEmpty()) throw new IllegalStateException("WORKER_NETWORK_NOT_ISOLATED " + present);
    }

    /** Default persistent farm state (profiles, tokens, catalogs). */
    public static Path defaultFarmState() {
        String home = System.getProperty("user.home");
        switch (os()) {
            case MACOS: return Path.of(home, "Library/Application Support/NSO/farm");
            case LINUX: {
                String xdg = System.getenv("XDG_STATE_HOME");
                Path base = xdg != null && xdg.startsWith("/") ? Path.of(xdg) : Path.of(home, ".local/state");
                return base.resolve("nso-farm");
            }
            default: throw new IllegalStateException("UNSUPPORTED_PLATFORM");
        }
    }
}
