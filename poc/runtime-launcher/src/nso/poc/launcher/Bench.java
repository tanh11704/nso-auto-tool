package nso.poc.launcher;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import nso.poc.common.ControlClient;
import nso.poc.common.Json;

/** Benchmark helpers: periodic metric sampling of a running worker, and start/stop cycles. Raw CSV output. */
final class Bench {
    private Bench() {}

    static final String[] COLS = {"uptime_ms", "frames", "heap_used", "heap_committed", "nonheap_used", "threads_live",
        "threads_daemon", "threads_game", "gc_count", "gc_time_ms", "process_cpu_ms", "process_cpu_load", "fd_open", "rss_kb", "net_attempts"};

    static Map<String, Object> sample(NsoPoc.Runtime r, NsoPoc.Config c) throws Exception {
        Path out = c.outFile != null ? c.outFile : c.state.resolve("samples.csv");
        Files.createDirectories(out.getParent());
        Files.deleteIfExists(out);
        NsoPoc.append(out, "wall_ms," + String.join(",", COLS) + ",parent_rss_kb,parent_cpu_pct");
        long end = System.currentTimeMillis() + c.durationS * 1000;
        int n = 0, errors = 0;
        while (System.currentTimeMillis() < end) {
            long t = System.currentTimeMillis();
            try {
                String resp = ControlClient.call(c.socket(), "metrics", 10000);
                Map<String, String> m = Json.readFlat(Json.readFlat(resp).get("metrics"));
                StringBuilder sb = new StringBuilder().append(t);
                for (String k : COLS) sb.append(',').append(m.getOrDefault(k, ""));
                String[] ps = psRssCpu(r.livePid().map(ProcessHandle::pid).orElse(-1L));
                sb.append(',').append(ps[0]).append(',').append(ps[1]);
                NsoPoc.append(out, sb.toString());
                n++;
            } catch (Exception e) {
                errors++;
                if (!r.livePid().isPresent()) break;
            }
            long sleep = c.intervalMs - (System.currentTimeMillis() - t);
            if (sleep > 0) Thread.sleep(sleep);
        }
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("ok", errors == 0);
        m.put("samples", n);
        m.put("errors", errors);
        m.put("out", out.toString());
        return m;
    }

    /** N x (start -> READY -> health -> stop). Records startup/stop timings and termination path per cycle. */
    static Map<String, Object> cycle(NsoPoc.Runtime r, NsoPoc.Config c) throws Exception {
        Path out = c.outFile != null ? c.outFile : c.state.resolve("cycles.csv");
        Files.createDirectories(out.getParent());
        Files.deleteIfExists(out);
        NsoPoc.append(out, "cycle,start_ok,launcher_startup_ms,worker_startup_ms,frames_progress,stop_ok,stop_ms,ended_by,graceful_in_jvm,orphans,rss_kb_at_ready,threads_at_ready,error");
        int okStarts = 0, okStops = 0, graceful = 0;
        for (int i = 1; i <= c.count; i++) {
            String err = "";
            Map<String, Object> s = r.start();
            boolean sOk = Boolean.TRUE.equals(s.get("ok"));
            String wStartup = "", progress = "", rss = "", thr = "";
            if (sOk) {
                okStarts++;
                Map<String, String> st = Json.readFlat((String) s.get("status"));
                wStartup = st.get("startup_ms");
                try {
                    Map<String, String> h = Json.readFlat(Json.readFlat(ControlClient.call(c.socket(), "health", 10000)).get("health"));
                    progress = h.get("frames_progress");
                    Map<String, String> m = Json.readFlat(Json.readFlat(ControlClient.call(c.socket(), "metrics", 10000)).get("metrics"));
                    rss = psRssCpu(r.livePid().map(ProcessHandle::pid).orElse(-1L))[0];
                    thr = m.get("threads_live");
                } catch (Exception e) {
                    err = e.toString();
                }
            } else {
                err = String.valueOf(s.get("error"));
            }
            Map<String, Object> st = r.stop();
            boolean stOk = Boolean.TRUE.equals(st.get("ok"));
            if (stOk) okStops++;
            Object term = st.get("termination");
            String endedBy = term instanceof Map ? String.valueOf(((Map<?, ?>) term).get("ended_by")) : "";
            String g = "";
            Object resp = st.get("worker_stop_response");
            if (resp != null) {
                String probe = Json.readFlat((String) resp).get("probe");
                if (probe != null) g = Json.readFlat(probe).get("graceful_in_jvm");
            }
            if ("true".equals(g)) graceful++;
            Object orphans = st.get("orphans");
            NsoPoc.append(out, String.join(",", String.valueOf(i), String.valueOf(sOk), String.valueOf(s.getOrDefault("launcher_observed_startup_ms", "")),
                n(wStartup), n(progress), String.valueOf(stOk), String.valueOf(st.get("stop_ms")), endedBy, n(g),
                String.valueOf(orphans instanceof List ? ((List<?>) orphans).size() : ""), n(rss), n(thr), err.replace(',', ';')));
        }
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("ok", okStarts == c.count && okStops == c.count);
        m.put("cycles", c.count);
        m.put("start_ok", okStarts);
        m.put("stop_ok", okStops);
        m.put("graceful_in_jvm", graceful);
        m.put("out", out.toString());
        return m;
    }

    /** RSS (KB) and %CPU measured from outside the sandbox (worker-side `ps` is denied under sandbox-exec). */
    static String[] psRssCpu(long pid) {
        if (pid <= 0) return new String[] {"", ""};
        try {
            java.nio.file.Path st = java.nio.file.Paths.get("/proc/" + pid + "/status");
            if (Files.exists(st)) {
                for (String l : Files.readAllLines(st)) if (l.startsWith("VmRSS:")) return new String[] {l.replaceAll("[^0-9]", ""), ""};
            }
            Process p = new ProcessBuilder("ps", "-o", "rss=,%cpu=", "-p", String.valueOf(pid)).redirectErrorStream(true).start();
            String o = new String(p.getInputStream().readAllBytes()).trim();
            p.waitFor();
            String[] f = o.split("\\s+");
            return new String[] {f[0], f.length > 1 ? f[1] : ""};
        } catch (Exception e) {
            return new String[] {"", ""};
        }
    }

    private static String n(String s) { return s == null ? "" : s; }
}
