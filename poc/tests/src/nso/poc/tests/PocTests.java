package nso.poc.tests;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import nso.poc.common.ControlClient;
import nso.poc.common.Json;
import nso.poc.launcher.NsoPoc;
import nso.poc.rms.RmsStoreInspector;

/**
 * Dependency-free test runner (no JUnit available offline).
 *   java -cp build/test-classes:build/nso-poc.jar:MICRO_NST.jar nso.poc.tests.PocTests [unit|integration|all]
 * Integration tests spawn real worker JVMs (Fake MIDlet, sandboxed on macOS). Never the real server.
 */
public final class PocTests {
    interface T { void run() throws Exception; }

    private static final List<String> results = new ArrayList<>();
    private static int pass, fail;
    static final Path ROOT = Paths.get(nso.poc.common.Platform.runtimeRoot()+"/tests");
    static Path pocHome;

    public static void main(String[] a) throws Exception {
        String which = a.length > 0 ? a[0] : "all";
        pocHome = Paths.get(System.getProperty("nso.poc.home", "poc")).toAbsolutePath();
        if (!which.equals("integration")) unit();
        if (!which.equals("unit")) integration();
        System.out.println();
        for (String r : results) System.out.println(r);
        System.out.println("TOTAL pass=" + pass + " fail=" + fail);
        Path report = Paths.get(System.getProperty("nso.poc.results", pocHome.resolve("tests/results").toString())).resolve("last-run.txt");
        Files.createDirectories(report.getParent());
        Files.write(report, results);
        Files.writeString(report, "TOTAL pass=" + pass + " fail=" + fail + "\n", java.nio.file.StandardOpenOption.APPEND);
        System.exit(fail == 0 ? 0 : 1);
    }

    static void test(String name, T t) {
        long t0 = System.nanoTime();
        try {
            t.run();
            pass++;
            results.add("PASS  " + name + " (" + (System.nanoTime() - t0) / 1_000_000 + " ms)");
        } catch (Throwable e) {
            fail++;
            results.add("FAIL  " + name + " -> " + e);
        }
        System.out.println(results.get(results.size() - 1));
    }

    static void check(boolean c, String msg) { if (!c) throw new AssertionError(msg); }

    // ===================================================================== unit

    static void unit() {
        test("unit.json.roundtrip-escapes", () -> {
            String s = Json.obj().put("a", "x\"y\n").put("n", 3).put("b", true).put("o", Json.obj().put("k", 1)).toString();
            Map<String, String> m = Json.readFlat(s);
            check(m.get("a").equals("x\"y\n"), "string escape");
            check(m.get("n").equals("3") && m.get("b").equals("true"), "scalars");
            check(Json.readFlat(m.get("o")).get("k").equals("1"), "nested raw");
        });
        test("unit.json.nan-is-null", () -> check(Json.write(Double.NaN).equals("null"), "NaN"));
        test("unit.config.defaults-and-options", () -> {
            NsoPoc.Config c = NsoPoc.Config.parse(new String[] {"runtime", "start", "--state", nso.poc.common.Platform.runtimeRoot()+"/x", "--rms", "memory", "--grace-ms", "500"}, 2);
            check(c.rms.equals("memory") && c.graceMs == 500 && c.state.toString().endsWith("x"), "parsed");
        });
        test("unit.config.rejects-bad-rms", () -> {
            try { NsoPoc.Config.parse(new String[] {"runtime", "start", "--rms", "sqlite"}, 2); check(false, "accepted"); }
            catch (IllegalArgumentException expected) {}
        });
        test("unit.config.rejects-unknown-option", () -> {
            try { NsoPoc.Config.parse(new String[] {"runtime", "start", "--bogus"}, 2); check(false, "accepted"); }
            catch (IllegalArgumentException expected) {}
        });
        test("unit.rms.parse-valid", () -> {
            RmsStoreInspector.Store s = RmsStoreInspector.parse(rs("st", 3, new int[] {1, 2}, new byte[][] {{1}, {2, 3}}), "f");
            check(s.error == null && s.records.size() == 2 && s.name.equals("st") && s.nextRecordId == 3, "valid " + s.error);
        });
        test("unit.rms.parse-empty-store", () -> {
            RmsStoreInspector.Store s = RmsStoreInspector.parse(rs("e", 1, new int[0], new byte[0][]), "f");
            check(s.error == null && s.records.isEmpty(), "empty");
        });
        test("unit.rms.detect-truncated-record", () -> {
            byte[] b = rs("st", 2, new int[] {1}, new byte[][] {{1, 2, 3, 4}});
            byte[] t = java.util.Arrays.copyOf(b, b.length - 2);
            check(RmsStoreInspector.parse(t, "f").error != null, "truncated must be invalid (legacy read() would accept)");
        });
        test("unit.rms.detect-huge-length", () -> {
            ByteArrayOutputStream bo = new ByteArrayOutputStream();
            DataOutputStream o = new DataOutputStream(bo);
            o.writeUTF("st"); o.writeInt(0); o.writeLong(0); o.writeInt(2); o.writeInt(1); o.writeInt(Integer.MAX_VALUE);
            check(RmsStoreInspector.parse(bo.toByteArray(), "f").error.contains("length"), "huge len");
        });
        test("unit.rms.detect-id-out-of-range", () -> {
            check(RmsStoreInspector.parse(rs("st", 2, new int[] {5}, new byte[][] {{1}}), "f").error != null, "id>=next");
        });
        test("unit.rms.detect-duplicate-id", () -> {
            check(RmsStoreInspector.parse(rs("st", 3, new int[] {1, 1}, new byte[][] {{1}, {2}}), "f").error.contains("duplicate"), "dup");
        });
        test("unit.rms.detect-garbage-header", () -> {
            check(RmsStoreInspector.parse(new byte[] {0x7f, 0x7f, 1}, "f").error != null, "garbage");
        });
        test("unit.rms.preflight-quarantines-not-deletes", () -> {
            Path home = fresh("unit-preflight").resolve("home");
            Path suite = home.resolve(".microemulator/suite-x");
            Files.createDirectories(suite);
            Files.write(suite.resolve("good.rs"), rs("good", 2, new int[] {1}, new byte[][] {{9}}));
            Files.write(suite.resolve("bad.rs"), new byte[] {0, 5, 'a'});
            RmsStoreInspector.Preflight pf = RmsStoreInspector.preflight(home, true);
            check(!pf.ok && pf.valid.size() == 1 && pf.quarantined.size() == 1, "preflight " + pf.toMap());
            check(!Files.exists(suite.resolve("bad.rs")) && Files.exists(Paths.get(pf.quarantined.get(0))), "moved");
            check(Files.exists(suite.resolve("good.rs")), "good kept");
        });
        test("unit.rms.backup-skips-corrupt", () -> {
            Path home = fresh("unit-backup").resolve("home");
            Path suite = home.resolve(".microemulator/suite-x");
            Files.createDirectories(suite);
            Files.write(suite.resolve("good.rs"), rs("good", 2, new int[] {1}, new byte[][] {{9}}));
            Files.write(suite.resolve("bad.rs"), new byte[] {1});
            List<String> b = RmsStoreInspector.backup(home, home.getParent().resolve("backup"));
            check(b.size() == 1 && b.get(0).endsWith("good.rs"), "backup " + b);
        });
        test("unit.launcher.pinned-hashes-match-artifacts", () -> {
            NsoPoc.Config c = cfg("unit-probe");
            Map<String, Object> p = new NsoPoc.Runtime(c).probe();
            check(Boolean.TRUE.equals(p.get("ok")), "probe " + p);
        });
        test("unit.launcher.probe-detects-hash-mismatch", () -> {
            Path d = fresh("unit-mismatch");
            Path copy = d.resolve("game.jar");
            Files.copy(pocHome.resolve("../NSO-CLI/lib/game.jar"), copy);
            Files.write(copy, new byte[] {0}, java.nio.file.StandardOpenOption.APPEND); // copy only; original untouched
            NsoPoc.Config c = cfg("unit-mismatch");
            c.game = copy;
            Map<String, Object> p = new NsoPoc.Runtime(c).probe();
            check(Boolean.FALSE.equals(p.get("ok")) && p.get("problems").toString().contains("hash mismatch"), "mismatch " + p);
        });
    }

    static byte[] rs(String name, int next, int[] ids, byte[][] data) throws Exception {
        ByteArrayOutputStream bo = new ByteArrayOutputStream();
        DataOutputStream o = new DataOutputStream(bo);
        o.writeUTF(name); o.writeInt(0); o.writeLong(0); o.writeInt(next);
        for (int i = 0; i < ids.length; i++) { o.writeInt(ids[i]); o.writeInt(data[i].length); o.write(data[i]); }
        return bo.toByteArray();
    }

    // ===================================================================== integration (real JVM children)

    static NsoPoc.Config cfg(String name) throws Exception {
        NsoPoc.Config c = NsoPoc.Config.parse(new String[] {"runtime", "x"}, 2);
        c.state = ROOT.resolve(name);
        c.game = pocHome.resolve("build/fake-midlet.jar");
        c.micro = pocHome.resolve("../NSO-CLI/lib/MICRO_NST.jar").normalize();
        c.pocJar = pocHome.resolve("build/nso-poc.jar");
        c.sandboxProfile = pocHome.resolve("scripts/deny-network.sb");
        c.startupTimeoutMs = 15000;
        c.graceMs = 1500;
        return c;
    }

    static Path fresh(String name) throws Exception {
        Path p = ROOT.resolve(name);
        if (Files.exists(p)) {
            try (var w = Files.walk(p)) { w.sorted(java.util.Comparator.reverseOrder()).forEach(f -> f.toFile().delete()); }
        }
        Files.createDirectories(p);
        return p;
    }

    static NsoPoc.Runtime rt(String name, String mode) throws Exception {
        fresh(name);
        NsoPoc.Config c = cfg(name);
        if (mode != null) c.extraProps.add("nso.fake.mode=" + mode);
        return new NsoPoc.Runtime(c);
    }

    static String call(NsoPoc.Runtime r, String cmd) throws Exception { return r.call(cmd); }

    static void ensureStopped(NsoPoc.Runtime r) {
        try { r.stop(); } catch (Exception ignored) {}
    }

    static void integration() throws Exception {
        test("it.lifecycle.start-ready-status-stop (fake game-like)", () -> {
            NsoPoc.Runtime r = rt("it-basic", "game-like");
            try {
                Map<String, Object> s = r.start();
                check(Boolean.TRUE.equals(s.get("ok")), "start " + s);
                check(Json.readFlat(call(r, "status")).get("state").equals("READY"), "status READY");
                Map<String, String> h = Json.readFlat(Json.readFlat(call(r, "health")).get("health"));
                check("true".equals(h.get("progress")) && "true".equals(h.get("event_thread_responsive")), "health " + h);
                Map<String, Object> st = r.stop();
                check(Boolean.TRUE.equals(st.get("ok")), "stop " + st);
                check(((List<?>) st.get("orphans")).isEmpty(), "orphans");
                String probe = Json.readFlat((String) st.get("worker_stop_response")).get("probe");
                check("false".equals(Json.readFlat(probe).get("graceful_in_jvm")), "legacy-like destroyApp must NOT be reported graceful");
                check(r.status().get("state").equals("STOPPED"), "STOPPED after stop");
            } finally { ensureStopped(r); }
        });
        test("it.lifecycle.cooperative-midlet-is-graceful (reference)", () -> {
            NsoPoc.Runtime r = rt("it-coop", "cooperative");
            try {
                check(Boolean.TRUE.equals(r.start().get("ok")), "start");
                Map<String, Object> st = r.stop();
                String probe = Json.readFlat((String) st.get("worker_stop_response")).get("probe");
                check("true".equals(Json.readFlat(probe).get("graceful_in_jvm")), "cooperative should be graceful: " + probe);
            } finally { ensureStopped(r); }
        });
        test("it.lifecycle.pause-not-faked", () -> {
            NsoPoc.Runtime r = rt("it-pause", "game-like");
            try {
                check(Boolean.TRUE.equals(r.start().get("ok")), "start");
                String p = Json.readFlat(call(r, "pause")).get("result");
                check("false".equals(Json.readFlat(p).get("pause_effective")), "no-op pause must report not effective: " + p);
                check(Json.readFlat(call(r, "resume")).get("ok").equals("false"), "resume must not claim success");
            } finally { ensureStopped(r); }
        });
        test("it.lifecycle.restart", () -> {
            NsoPoc.Runtime r = rt("it-restart", "game-like");
            try {
                check(Boolean.TRUE.equals(r.start().get("ok")), "start1");
                long pid1 = r.livePid().get().pid();
                r.stop();
                check(Boolean.TRUE.equals(r.start().get("ok")), "start2");
                check(r.livePid().get().pid() != pid1, "new pid");
            } finally { ensureStopped(r); }
        });
        test("it.lifecycle.double-start-rejected", () -> {
            NsoPoc.Runtime r = rt("it-double", "game-like");
            try {
                check(Boolean.TRUE.equals(r.start().get("ok")), "start");
                check(Boolean.FALSE.equals(r.start().get("ok")), "second start must be rejected");
            } finally { ensureStopped(r); }
        });
        test("it.fault.startup-hang-times-out-and-contained", () -> {
            NsoPoc.Runtime r = rt("it-hang", "hang-startup");
            r.c.startupTimeoutMs = 3000;
            try {
                long t0 = System.nanoTime();
                Map<String, Object> s = r.start();
                check(Boolean.FALSE.equals(s.get("ok")), "must fail");
                check((System.nanoTime() - t0) / 1_000_000 < 20000, "bounded");
                check(!r.livePid().isPresent(), "no live child");
                check(r.status().get("state").equals("STOPPED"), "status after containment");
            } finally { ensureStopped(r); }
        });
        test("it.fault.startup-exception-fails-fast", () -> {
            NsoPoc.Runtime r = rt("it-throw", "throw-startup");
            r.c.startupTimeoutMs = 5000;
            try {
                Map<String, Object> s = r.start();
                check(Boolean.FALSE.equals(s.get("ok")), "must fail: " + s);
            } finally { ensureStopped(r); }
        });
        test("it.fault.crash-detected-then-restart", () -> {
            NsoPoc.Runtime r = rt("it-crash", "game-like");
            try {
                check(Boolean.TRUE.equals(r.start().get("ok")), "start");
                try { call(r, "crash"); } catch (Exception expected) {}
                Thread.sleep(500);
                check(r.status().get("state").toString().startsWith("DEAD"), "DEAD after crash: " + r.status());
                check(Boolean.TRUE.equals(r.start().get("ok")), "restart after crash");
            } finally { ensureStopped(r); }
        });
        test("it.fault.sigkill-detected-then-restart", () -> {
            NsoPoc.Runtime r = rt("it-kill9", "game-like");
            try {
                check(Boolean.TRUE.equals(r.start().get("ok")), "start");
                ProcessHandle h = r.livePid().get();
                h.destroyForcibly();
                h.onExit().get();
                check(r.status().get("state").toString().startsWith("DEAD"), "DEAD");
                check(Boolean.TRUE.equals(r.start().get("ok")), "restart");
            } finally { ensureStopped(r); }
        });
        test("it.fault.unresponsive-control-escalates-to-signal", () -> {
            NsoPoc.Runtime r = rt("it-sigstop", "game-like");
            try {
                check(Boolean.TRUE.equals(r.start().get("ok")), "start");
                long pid = r.livePid().get().pid();
                new ProcessBuilder("kill", "-STOP", String.valueOf(pid)).start().waitFor();
                r.c.graceMs = 500;
                Map<String, Object> st = r.stop();
                String by = String.valueOf(((Map<?, ?>) st.get("termination")).get("ended_by"));
                check(Boolean.TRUE.equals(st.get("ok")) && by.equals("SIGKILL"), "stopped process must be SIGKILLed: " + st);
            } finally { ensureStopped(r); }
        });
        test("it.fault.invalid-config-missing-game", () -> {
            NsoPoc.Runtime r = rt("it-missing", null);
            r.c.game = ROOT.resolve("does-not-exist.jar");
            Map<String, Object> s = r.start();
            check(Boolean.FALSE.equals(s.get("ok")) && s.get("error").toString().contains("invalid configuration"), "fail fast " + s);
            check(!Files.exists(r.c.pidFile()), "no pid file");
        });
        test("it.net.canary-all-layers-denied-and-recorded", () -> {
            NsoPoc.Runtime r = rt("it-canary", "game-like");
            try {
                check(Boolean.TRUE.equals(r.start().get("ok")), "start");
                Map<String, String> c = Json.readFlat(Json.readFlat(call(r, "canary")).get("canary"));
                check(c.get("gcf").startsWith("denied") && c.get("dns").startsWith("denied") && c.get("java_socket").startsWith("denied"), "denied " + c);
                check(Integer.parseInt(c.get("recorded")) >= 3, "recorded " + c);
                Map<String, String> n = Json.readFlat(call(r, "net"));
                check(n.get("gcf_unhooked_schemes").equals("[]") && n.get("proxy_selector_hooked").equals("true"), "hooks " + n);
            } finally { ensureStopped(r); }
        });
        test("it.rms.contract-in-process (create/read/update/delete/invalid/close-reopen)", () -> {
            NsoPoc.Runtime r = rt("it-rms", "game-like");
            try {
                check(Boolean.TRUE.equals(r.start().get("ok")), "start");
                Map<String, String> m = Json.readFlat(Json.readFlat(call(r, "rms-selftest")).get("result"));
                for (String k : new String[] {"create", "read", "update", "delete", "invalid_record", "use_after_close", "close_reopen",
                    "record_id_monotonic_after_reopen", "open_missing_no_create"}) {
                    check(m.get(k) != null && m.get(k).startsWith("PASS"), k + "=" + m.get(k));
                }
                check("true".equals(m.get("file_backed")), "file backed");
            } finally { ensureStopped(r); }
        });
        test("it.rms.survives-process-restart (file)", () -> {
            NsoPoc.Runtime r = rt("it-rms-restart", "game-like");
            try {
                check(Boolean.TRUE.equals(r.start().get("ok")), "start");
                String id = Json.readFlat(call(r, "rms-put poc-persist 0badc0de")).get("id");
                r.stop();
                check(Boolean.TRUE.equals(r.start().get("ok")), "restart");
                check("0badc0de".equals(Json.readFlat(call(r, "rms-get poc-persist " + id)).get("hex")), "roundtrip after JVM restart");
            } finally { ensureStopped(r); }
        });
        test("it.rms.memory-mode-loses-data (baseline behaviour confirmed)", () -> {
            NsoPoc.Runtime r = rt("it-rms-mem", "game-like");
            r.c.rms = "memory";
            try {
                check(Boolean.TRUE.equals(r.start().get("ok")), "start");
                call(r, "rms-put poc-persist 01");
                r.stop();
                check(Boolean.TRUE.equals(r.start().get("ok")), "restart");
                String o = Json.readFlat(call(r, "rms-open poc-persist")).get("result");
                check("false".equals(Json.readFlat(o).get("opened")), "memory RMS must be empty after restart: " + o);
            } finally { ensureStopped(r); }
        });
        test("it.rms.isolation-between-processes", () -> {
            NsoPoc.Runtime a = rt("it-iso-a", "game-like");
            NsoPoc.Runtime b = rt("it-iso-b", "game-like");
            try {
                check(Boolean.TRUE.equals(a.start().get("ok")) && Boolean.TRUE.equals(b.start().get("ok")), "both start");
                String ia = Json.readFlat(call(a, "rms-put shared-name aaaa")).get("id");
                String ib = Json.readFlat(call(b, "rms-put shared-name bbbb")).get("id");
                check("aaaa".equals(Json.readFlat(call(a, "rms-get shared-name " + ia)).get("hex")), "a sees own");
                check("bbbb".equals(Json.readFlat(call(b, "rms-get shared-name " + ib)).get("hex")), "b sees own");
                check(ia.equals("1") && ib.equals("1"), "independent id sequences");
                check(!Json.readFlat(call(a, "status")).get("pid").equals(Json.readFlat(call(b, "status")).get("pid")), "separate processes");
            } finally { ensureStopped(a); ensureStopped(b); }
        });
        test("it.rms.corrupted-store-legacy-behaviour-and-preflight", () -> {
            NsoPoc.Runtime r = rt("it-rms-corrupt", "game-like");
            try {
                check(Boolean.TRUE.equals(r.start().get("ok")), "start");
                call(r, "rms-put poc-c 0102");
                Path suite = Paths.get(Json.readFlat(Json.readFlat(call(r, "rms-selftest")).get("result")).get("suite_folder"));
                r.stop();
                Path f = suite.resolve("poc-c.rs");
                Files.write(f, new byte[] {0, 4, 'p', 'o'}); // truncated header
                // 1) legacy behaviour without adapter (preflight disabled): observe what openRecordStore does
                r.c.quarantineCorruptRms = false;
                Map<String, Object> s = r.start();
                check(Boolean.FALSE.equals(s.get("ok")) && s.get("error").toString().contains("corrupt"), "strict mode refuses: " + s);
                // 2) direct legacy observation: start with preflight bypassed by renaming check -> use --no-quarantine + raw worker
                r.c.quarantineCorruptRms = true;
                Map<String, Object> s2 = r.start();
                check(Boolean.TRUE.equals(s2.get("ok")), "quarantine mode starts: " + s2);
                check(s2.get("rms_preflight").toString().contains("quarantined"), "reported");
                String o = Json.readFlat(call(r, "rms-open poc-c")).get("result");
                check("false".equals(Json.readFlat(o).get("opened")), "store gone after quarantine: " + o);
            } finally { ensureStopped(r); }
        });
        test("it.rms.corrupted-store-raw-legacy-open", () -> {
            // Bypass the adapter: write corrupt file while runtime is running, then open via the real RecordStore API.
            NsoPoc.Runtime r = rt("it-rms-raw", "game-like");
            try {
                check(Boolean.TRUE.equals(r.start().get("ok")), "start");
                Path suite = Paths.get(Json.readFlat(Json.readFlat(call(r, "rms-selftest")).get("result")).get("suite_folder"));
                Files.write(suite.resolve("poc-raw.rs"), new byte[] {0, 4, 'p', 'o'});
                String o = Json.readFlat(call(r, "rms-open poc-raw")).get("result");
                Map<String, String> m = Json.readFlat(o);
                check("false".equals(m.get("opened")), "corrupt open must fail: " + o);
                results.add("INFO  legacy corrupt-open error = " + m.get("error"));
            } finally { ensureStopped(r); }
        });
    }
}
