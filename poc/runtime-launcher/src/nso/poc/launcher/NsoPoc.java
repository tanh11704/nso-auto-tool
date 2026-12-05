package nso.poc.launcher;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.security.MessageDigest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.jar.JarFile;
import nso.poc.common.ControlClient;
import nso.poc.common.Json;
import nso.poc.rms.RmsStoreInspector;

/**
 * PoC launcher for ONE local offline test runtime. Not a daemon: state lives in --state DIR
 * (worker.json + control.sock + logs). The worker JVM survives the launcher process.
 *
 *   nso-poc runtime probe|doctor|start|status|stop|restart|logs|metrics|health|call|sample|cycle
 */
public final class NsoPoc {
    public static final Map<String, String> PINNED = Map.of(
        "game.jar", "aaf40eba6793fd1ad23c0acf81e73cd7b2fc5eca98ecc85b1a3677c06057d3de",
        "MICRO_NST.jar", "400a19ae08919bba072ea8b0afb6dbbd7a32416c2f41d396adae44fa331867fd");

    public static void main(String[] args) {
        int code;
        try {
            code = run(args);
        } catch (IllegalArgumentException e) {
            System.out.println(Json.obj().put("ok", false).put("error", e.getMessage()));
            code = 2;
        } catch (Exception e) {
            System.out.println(Json.obj().put("ok", false).put("error", e.toString()));
            code = 1;
        }
        System.exit(code);
    }

    public static int run(String[] args) throws Exception {
        if (args.length < 2 || !"runtime".equals(args[0])) {
            System.out.println("usage: nso-poc runtime <probe|doctor|start|status|stop|restart|logs|metrics|health|call|sample|cycle> [--state DIR] [options]");
            return 2;
        }
        Config c = Config.parse(args, 2);
        Runtime r = new Runtime(c);
        Object out;
        switch (args[1]) {
            case "probe": out = r.probe(); break;
            case "doctor": out = r.doctor(); break;
            case "start": out = r.start(); break;
            case "status": out = r.status(); break;
            case "stop": out = r.stop(); break;
            case "restart": {
                Map<String, Object> m = new LinkedHashMap<>();
                m.put("stop", r.stop());
                m.put("start", r.start());
                m.put("ok", Boolean.TRUE.equals(((Map<?, ?>) m.get("start")).get("ok")));
                out = m;
                break;
            }
            case "logs": out = r.logs(c.lines); break;
            case "metrics": out = r.call("metrics"); break;
            case "health": out = r.call("health"); break;
            case "call": out = r.call(String.join(" ", c.rest)); break;
            case "sample": out = Bench.sample(r, c); break;
            case "cycle": out = Bench.cycle(r, c); break;
            default: throw new IllegalArgumentException("unknown runtime command " + args[1]);
        }
        String s = out instanceof String ? (String) out : Json.write(out);
        System.out.println(s);
        return s.contains("\"ok\":false") ? 1 : 0;
    }

    // ------------------------------------------------------------------ configuration

    public static final class Config {
        public Path state = Paths.get("/private/tmp/nso-poc/default");
        public Path game;
        public Path micro;
        public Path pocJar;
        public String rms = "file";
        public boolean sandbox = new File("/usr/bin/sandbox-exec").exists();
        public Path sandboxProfile;
        public long startupTimeoutMs = 30000;
        public long graceMs = 2000;
        public long killWaitMs = 3000;
        public int lines = 40;
        public boolean canary = true;
        public boolean farmGuard;
        public String java = Paths.get(System.getProperty("java.home"), "bin", "java").toString();
        public List<String> jvmOpts = new ArrayList<>();
        public List<String> extraProps = new ArrayList<>();
        public List<String> rest = new ArrayList<>();
        public long intervalMs = 5000, durationS = 60;
        public int count = 10;
        public Path outFile;
        public boolean quarantineCorruptRms = true;

        public static Config parse(String[] a, int from) {
            Config c = new Config();
            Path pocHome = locatePocHome();
            c.game = pocHome.resolve("../NSO-CLI/lib/game.jar").normalize();
            c.micro = pocHome.resolve("../NSO-CLI/lib/MICRO_NST.jar").normalize();
            c.pocJar = pocHome.resolve("build/nso-poc.jar");
            c.sandboxProfile = pocHome.resolve("scripts/deny-network.sb");
            for (int i = from; i < a.length; i++) {
                switch (a[i]) {
                    case "--state": c.state = Paths.get(a[++i]).toAbsolutePath(); break;
                    case "--game": c.game = Paths.get(a[++i]).toAbsolutePath(); break;
                    case "--micro": c.micro = Paths.get(a[++i]).toAbsolutePath(); break;
                    case "--rms": c.rms = a[++i]; break;
                    case "--no-sandbox": c.sandbox = false; break;
                    case "--no-canary": c.canary = false; break;
                    case "--startup-timeout-ms": c.startupTimeoutMs = Long.parseLong(a[++i]); break;
                    case "--grace-ms": c.graceMs = Long.parseLong(a[++i]); break;
                    case "-n": c.lines = Integer.parseInt(a[++i]); break;
                    case "--java": c.java = a[++i]; break;
                    case "--jvm-opt": c.jvmOpts.add(a[++i]); break;
                    case "--prop": c.extraProps.add(a[++i]); break;
                    case "--interval-ms": c.intervalMs = Long.parseLong(a[++i]); break;
                    case "--duration-s": c.durationS = Long.parseLong(a[++i]); break;
                    case "--count": c.count = Integer.parseInt(a[++i]); break;
                    case "--out": c.outFile = Paths.get(a[++i]).toAbsolutePath(); break;
                    case "--no-quarantine": c.quarantineCorruptRms = false; break;
                    case "--": for (i++; i < a.length; i++) c.rest.add(a[i]); break;
                    default:
                        if (a[i].startsWith("--")) throw new IllegalArgumentException("unknown option " + a[i]);
                        c.rest.add(a[i]);
                }
            }
            if (!c.rms.equals("file") && !c.rms.equals("memory")) throw new IllegalArgumentException("--rms must be file|memory");
            return c;
        }

        static Path locatePocHome() {
            String p = System.getProperty("nso.poc.home");
            if (p != null) return Paths.get(p).toAbsolutePath();
            try {
                Path jar = Paths.get(NsoPoc.class.getProtectionDomain().getCodeSource().getLocation().toURI());
                return jar.getParent().getParent(); // poc/build/nso-poc.jar -> poc
            } catch (Exception e) {
                return Paths.get("poc").toAbsolutePath();
            }
        }

        public Path socket() { return state.resolve("control.sock"); }
        public Path pidFile() { return state.resolve("worker.json"); }
        public Path log() { return state.resolve("logs/worker.log"); }
        public Path home() { return state.resolve("home"); }
    }

    // ------------------------------------------------------------------ runtime management

    public static final class Runtime {
        public final Config c;
        public Runtime(Config c) { this.c = c; }

        public Map<String, Object> probe() throws Exception {
            Map<String, Object> m = new LinkedHashMap<>();
            List<String> problems = new ArrayList<>();
            m.put("java_home", System.getProperty("java.home"));
            m.put("java_version", System.getProperty("java.version"));
            m.put("os", System.getProperty("os.name") + " " + System.getProperty("os.arch"));
            Map<String, Object> art = new LinkedHashMap<>();
            for (Path p : new Path[] {c.game, c.micro}) {
                Map<String, Object> a = new LinkedHashMap<>();
                a.put("path", p.toString());
                if (!Files.isRegularFile(p)) {
                    a.put("exists", false);
                    problems.add("missing artifact " + p);
                } else {
                    String h = sha256(p);
                    String pin = PINNED.get(p.getFileName().toString());
                    a.put("sha256", h);
                    a.put("pinned_match", pin == null ? "no-pin" : String.valueOf(pin.equals(h)));
                    if (pin != null && !pin.equals(h)) problems.add("hash mismatch " + p.getFileName());
                }
                art.put(p.getFileName().toString(), a);
            }
            m.put("artifacts", art);
            if (Files.isRegularFile(c.game)) {
                try (JarFile j = new JarFile(c.game.toFile())) {
                    String midlet = j.getManifest() == null ? null : j.getManifest().getMainAttributes().getValue("MIDlet-1");
                    m.put("midlet_1", midlet);
                    if (midlet == null) problems.add("MIDlet-1 missing");
                    else {
                        String cls = midlet.substring(midlet.lastIndexOf(',') + 1).trim().replace('.', '/') + ".class";
                        if (j.getEntry(cls) == null) problems.add("MIDlet class entry missing: " + cls);
                    }
                    m.put("classes", j.stream().filter(e -> e.getName().endsWith(".class")).count());
                }
            }
            if (Files.isRegularFile(c.micro)) {
                try (JarFile j = new JarFile(c.micro.toFile())) {
                    for (String req : new String[] {"org/microemu/app/Headless.class", "org/microemu/app/util/FileRecordStoreManager.class",
                        "org/microemu/app/ui/noui/NoUiDisplayComponent.class"}) {
                        if (j.getEntry(req) == null) problems.add("emulator class missing: " + req);
                    }
                }
            }
            m.put("poc_jar", Files.isRegularFile(c.pocJar));
            if (!Files.isRegularFile(c.pocJar)) problems.add("poc jar missing; run poc/build.sh");
            m.put("problems", problems);
            m.put("ok", problems.isEmpty());
            return m;
        }

        public Map<String, Object> doctor() throws Exception {
            Map<String, Object> m = probe();
            @SuppressWarnings("unchecked") List<String> problems = (List<String>) m.get("problems");
            m.put("sandbox_exec", new File("/usr/bin/sandbox-exec").exists());
            m.put("sandbox_enabled", c.sandbox);
            boolean linux = System.getProperty("os.name").toLowerCase().contains("linux");
            if (linux) {
                // Inside `docker --network none` only 'lo' exists.
                List<String> ifaces = new ArrayList<>();
                for (java.net.NetworkInterface ni : java.util.Collections.list(java.net.NetworkInterface.getNetworkInterfaces())) {
                    if (ni.isUp()) ifaces.add(ni.getName());
                }
                m.put("up_interfaces", ifaces);
                boolean onlyLo = ifaces.stream().allMatch(n -> n.equals("lo"));
                m.put("os_network_isolated", onlyLo);
                if (!onlyLo) problems.add("Linux host has non-loopback interfaces; run inside `docker run --network none`");
            } else if (!c.sandbox) {
                problems.add("no OS network deny layer (sandbox disabled)");
            }
            m.put("socket_path_length", c.socket().toString().length());
            if (c.socket().toString().length() > 100) problems.add("UDS path too long (>100)");
            if (c.sandbox && !c.state.toString().startsWith("/private/tmp/nso-poc/") && !c.state.toString().startsWith("/tmp/nso-poc/")) {
                problems.add("sandbox profile only allows UDS under /private/tmp/nso-poc/");
            }
            Optional<ProcessHandle> live = livePid();
            m.put("worker_running", live.isPresent());
            if (!live.isPresent() && Files.exists(c.pidFile())) m.put("stale_pid_file", true);
            m.put("rms_files", RmsStoreInspector.scan(c.home()));
            m.put("ok", problems.isEmpty());
            return m;
        }

        public List<String> command() {
            List<String> cmd = new ArrayList<>();
            if (c.sandbox) {
                cmd.add("/usr/bin/sandbox-exec");
                cmd.add("-f");
                cmd.add(c.sandboxProfile.toString());
            }
            cmd.add(c.java);
            cmd.add("-Djava.awt.headless=true");
            if (c.farmGuard) cmd.add("-javaagent:" + c.pocJar + "=" + c.game);
            cmd.add("-Duser.home=" + c.home());
            cmd.add("-Xlog:gc:file=" + c.state.resolve("logs/gc.log") + ":uptime");
            cmd.addAll(c.jvmOpts);
            for (String p : c.extraProps) cmd.add("-D" + p);
            cmd.add("-cp");
            cmd.add(c.pocJar + File.pathSeparator + c.micro);
            cmd.add("nso.poc.worker.WorkerMain");
            cmd.add("--game"); cmd.add(c.game.toString());
            cmd.add("--state"); cmd.add(c.state.toString());
            cmd.add("--rms"); cmd.add(c.rms);
            cmd.add("--startup-timeout-ms"); cmd.add(String.valueOf(c.startupTimeoutMs));
            if (c.canary) cmd.add("--canary");
            return cmd;
        }

        public Map<String, Object> start() throws Exception {
            Map<String, Object> m = new LinkedHashMap<>();
            long t0 = System.nanoTime();
            Optional<ProcessHandle> live = livePid();
            if (live.isPresent()) {
                m.put("ok", false);
                m.put("error", "runtime already running pid=" + live.get().pid());
                return m;
            }
            if (!Files.isRegularFile(c.game)) {
                m.put("ok", false);
                m.put("error", "invalid configuration: game jar not found " + c.game);
                return m;
            }
            Files.createDirectories(c.state.resolve("logs"));
            Files.createDirectories(c.home());
            Files.deleteIfExists(c.socket());
            if ("file".equals(c.rms)) {
                RmsStoreInspector.Preflight pf = RmsStoreInspector.preflight(c.home(), c.quarantineCorruptRms);
                m.put("rms_preflight", pf.toMap());
                if (!pf.ok && !c.quarantineCorruptRms) {
                    m.put("ok", false);
                    m.put("error", "corrupt RMS store(s) found; refusing to start (use quarantine)");
                    return m;
                }
            }
            List<String> cmd = command();
            ProcessBuilder pb = new ProcessBuilder(cmd);
            pb.redirectErrorStream(true);
            pb.redirectOutput(ProcessBuilder.Redirect.appendTo(c.log().toFile()));
            pb.redirectInput(ProcessBuilder.Redirect.from(new File("/dev/null")));
            Process p = pb.start();
            ProcessHandle h = p.toHandle();
            Instant startInstant = h.info().startInstant().orElse(Instant.EPOCH);
            Files.writeString(c.pidFile(), Json.obj().put("pid", h.pid()).put("start_instant", startInstant.toString())
                .put("launched_at", Instant.now().toString()).put("rms", c.rms).put("sandbox", c.sandbox).toString());
            // Wait for READY/FAILED via control socket, with an overall startup deadline covering Headless.main.
            long deadline = t0 + (c.startupTimeoutMs + 5000) * 1_000_000L;
            String last = null;
            while (System.nanoTime() < deadline) {
                if (!p.isAlive()) {
                    m.put("ok", false);
                    m.put("error", "worker exited during startup, exit=" + p.exitValue());
                    m.put("log_tail", tail(c.log(), 15));
                    Files.deleteIfExists(c.pidFile());
                    return m;
                }
                if (Files.exists(c.socket())) {
                    try {
                        last = ControlClient.call(c.socket(), "status", 2000);
                        String st = Json.readFlat(last).get("state");
                        if ("READY".equals(st)) {
                            m.put("ok", true);
                            m.put("pid", h.pid());
                            m.put("launcher_observed_startup_ms", (System.nanoTime() - t0) / 1_000_000);
                            m.put("status", last);
                            return m;
                        }
                        if ("FAILED".equals(st)) break;
                    } catch (IOException ignored) {
                        // socket not accepting yet
                    }
                }
                Thread.sleep(50);
            }
            m.put("ok", false);
            m.put("error", last != null && last.contains("FAILED") ? "worker reported FAILED" : "startup deadline exceeded");
            m.put("last_status", last);
            m.put("containment", terminate(h, 0));
            Files.deleteIfExists(c.pidFile());
            m.put("log_tail", tail(c.log(), 15));
            return m;
        }

        public Map<String, Object> status() throws Exception {
            Map<String, Object> m = new LinkedHashMap<>();
            Optional<ProcessHandle> live = livePid();
            m.put("process_alive", live.isPresent());
            if (!live.isPresent()) {
                m.put("state", Files.exists(c.pidFile()) ? "DEAD (stale pid file: crashed or killed)" : "STOPPED");
                m.put("ok", true);
                return m;
            }
            m.put("pid", live.get().pid());
            try {
                m.put("worker", ControlClient.call(c.socket(), "status", 3000));
                m.put("ok", true);
            } catch (IOException e) {
                m.put("ok", false);
                m.put("state", "UNRESPONSIVE");
                m.put("error", e.toString());
            }
            return m;
        }

        public Map<String, Object> stop() throws Exception {
            Map<String, Object> m = new LinkedHashMap<>();
            long t0 = System.nanoTime();
            Optional<ProcessHandle> live = livePid();
            if (!live.isPresent()) {
                m.put("ok", true);
                m.put("result", "not running");
                Files.deleteIfExists(c.pidFile());
                Files.deleteIfExists(c.socket());
                return m;
            }
            ProcessHandle h = live.get();
            String path;
            try {
                String resp = ControlClient.call(c.socket(), "stop " + c.graceMs, c.graceMs + 5000);
                m.put("worker_stop_response", resp);
                path = "control:stop";
            } catch (IOException e) {
                m.put("control_error", e.toString());
                path = "control-unavailable";
            }
            Map<String, Object> term = terminate(h, c.graceMs + 3000);
            m.put("termination", term);
            m.put("path", path);
            m.put("stop_ms", (System.nanoTime() - t0) / 1_000_000);
            m.put("orphans", orphanCheck(h.pid()));
            Files.deleteIfExists(c.pidFile());
            Files.deleteIfExists(c.socket());
            m.put("ok", !h.isAlive());
            return m;
        }

        /** Wait for exit; escalate SIGTERM then SIGKILL. Reports which step actually ended the process. */
        Map<String, Object> terminate(ProcessHandle h, long waitMs) throws Exception {
            Map<String, Object> m = new LinkedHashMap<>();
            if (waitForExit(h, waitMs)) { m.put("ended_by", "self-exit"); return m; }
            List<ProcessHandle> kids = new ArrayList<>();
            h.descendants().forEach(kids::add);
            h.destroy();
            if (waitForExit(h, c.killWaitMs)) { m.put("ended_by", "SIGTERM"); }
            else {
                h.destroyForcibly();
                m.put("ended_by", waitForExit(h, c.killWaitMs) ? "SIGKILL" : "STILL_ALIVE");
            }
            for (ProcessHandle k : kids) if (k.isAlive()) k.destroyForcibly();
            return m;
        }

        static boolean waitForExit(ProcessHandle h, long ms) throws InterruptedException {
            long d = System.nanoTime() + ms * 1_000_000L;
            while (h.isAlive() && System.nanoTime() < d) Thread.sleep(20);
            return !h.isAlive();
        }

        static List<Long> orphanCheck(long pid) {
            List<Long> out = new ArrayList<>();
            ProcessHandle.allProcesses().filter(p -> p.parent().map(pp -> pp.pid() == pid).orElse(false))
                .filter(ProcessHandle::isAlive).forEach(p -> out.add(p.pid()));
            return out;
        }

        /** PID + start-instant identity check (guards against PID reuse after crash). */
        public Optional<ProcessHandle> livePid() throws IOException {
            if (!Files.exists(c.pidFile())) return Optional.empty();
            Map<String, String> j = Json.readFlat(Files.readString(c.pidFile()));
            Optional<ProcessHandle> h = ProcessHandle.of(Long.parseLong(j.get("pid")));
            if (!h.isPresent() || !h.get().isAlive()) return Optional.empty();
            String si = h.get().info().startInstant().map(Instant::toString).orElse(Instant.EPOCH.toString());
            if (!si.equals(j.get("start_instant"))) return Optional.empty();
            return h;
        }

        public String call(String cmd) throws IOException {
            if (!livePid().isPresent()) return Json.obj().put("ok", false).put("error", "runtime not running").toString();
            return ControlClient.call(c.socket(), cmd, 60000);
        }

        public Map<String, Object> logs(int n) throws IOException {
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("ok", true);
            m.put("file", c.log().toString());
            m.put("lines", tail(c.log(), n));
            return m;
        }
    }

    static List<String> tail(Path f, int n) throws IOException {
        if (!Files.exists(f)) return List.of();
        List<String> all = Files.readAllLines(f, StandardCharsets.UTF_8);
        return all.subList(Math.max(0, all.size() - n), all.size());
    }

    public static String sha256(Path p) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        try (InputStream in = Files.newInputStream(p)) {
            byte[] b = new byte[1 << 16];
            int n;
            while ((n = in.read(b)) > 0) md.update(b, 0, n);
        }
        StringBuilder sb = new StringBuilder();
        for (byte x : md.digest()) sb.append(String.format("%02x", x));
        return sb.toString();
    }

    static void append(Path f, String line) throws IOException {
        Files.createDirectories(f.getParent());
        Files.writeString(f, line + "\n", StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }
}
