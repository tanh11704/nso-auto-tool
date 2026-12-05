#!/usr/bin/env python3
"""Summarize raw PoC benchmark CSVs into results/summary.json (stdlib only). Usage: python3 -I summarize.py [results_dir]"""
import csv, json, os, statistics, sys

res = sys.argv[1] if len(sys.argv) > 1 else os.path.join(os.path.dirname(os.path.abspath(__file__)), "results")


def rows(name):
    p = os.path.join(res, name)
    if not os.path.exists(p):
        return []
    with open(p, newline="") as f:
        return list(csv.DictReader(f))


def num(rs, k):
    out = []
    for r in rs:
        try:
            out.append(float(r[k]))
        except (KeyError, ValueError, TypeError):
            pass
    return out


def stats(v):
    if not v:
        return None
    s = sorted(v)
    pct = lambda q: s[min(len(s) - 1, int(round(q * (len(s) - 1))))]
    return {"n": len(v), "min": s[0], "p50": pct(0.5), "p95": pct(0.95), "max": s[-1],
            "mean": round(statistics.mean(v), 2), "stdev": round(statistics.pstdev(v), 2)}


def slope_per_hour(xs_ms, ys):
    """Least-squares slope of y per hour (memory growth indicator)."""
    if len(xs_ms) < 3:
        return None
    xs = [x / 3_600_000 for x in xs_ms]
    mx, my = statistics.mean(xs), statistics.mean(ys)
    den = sum((x - mx) ** 2 for x in xs)
    return None if den == 0 else round(sum((x - mx) * (y - my) for x, y in zip(xs, ys)) / den, 2)


out = {}
b = rows("baseline-nso-cli.csv")
if b:
    out["baseline_nso_cli"] = {
        "workload": "original NsoCli, script 'wait 10000; quit', sandboxed, rms memory",
        "wall_s": stats(num(b, "wall_s")), "cpu_user_s": stats(num(b, "user_s")), "cpu_sys_s": stats(num(b, "sys_s")),
        "max_rss_mb": stats([x / 1048576 for x in num(b, "max_rss_bytes")]),
        "exit_codes": sorted({r["exit"] for r in b})}

c = rows("cycles-game.csv")
if c:
    ended = {}
    for r in c:
        ended[r["ended_by"]] = ended.get(r["ended_by"], 0) + 1
    out["cycles_game"] = {
        "cycles": len(c), "start_ok": sum(r["start_ok"] == "true" for r in c), "stop_ok": sum(r["stop_ok"] == "true" for r in c),
        "restart_success_rate": round(sum(r["start_ok"] == "true" and r["stop_ok"] == "true" for r in c) / len(c), 4),
        "graceful_in_jvm_true": sum(r["graceful_in_jvm"] == "true" for r in c), "ended_by": ended,
        "orphans_total": int(sum(num(c, "orphans"))),
        "launcher_startup_ms": stats(num(c, "launcher_startup_ms")), "worker_startup_ms": stats(num(c, "worker_startup_ms")),
        "stop_ms": stats(num(c, "stop_ms")), "rss_mb_at_ready": stats([x / 1024 for x in num(c, "rss_kb_at_ready")]),
        "threads_at_ready": stats(num(c, "threads_at_ready")), "frames_progress_500ms": stats(num(c, "frames_progress"))}

s = rows("soak-game.csv")
if s:
    up = num(s, "uptime_ms")
    rss = [x / 1024 for x in num(s, "parent_rss_kb")]
    heap = [x / 1048576 for x in num(s, "heap_used")]
    cpu = num(s, "process_cpu_ms")
    frames = num(s, "frames")
    dur_s = (up[-1] - up[0]) / 1000 if len(up) > 1 else 0
    out["soak_game"] = {
        "samples": len(s), "duration_s": round(dur_s, 1),
        "rss_mb": stats(rss), "rss_slope_mb_per_h": slope_per_hour(up[:len(rss)], rss) if rss else None,
        "heap_used_mb": stats(heap), "heap_slope_mb_per_h": slope_per_hour(up, heap),
        "threads_live": stats(num(s, "threads_live")), "fd_open": stats(num(s, "fd_open")),
        "gc_count_end": num(s, "gc_count")[-1] if s else None, "gc_time_ms_end": num(s, "gc_time_ms")[-1] if s else None,
        "avg_cpu_pct_of_one_core": round((cpu[-1] - cpu[0]) / (up[-1] - up[0]) * 100, 2) if len(cpu) > 1 else None,
        "parent_ps_cpu_pct": stats(num(s, "parent_cpu_pct")),
        "avg_fps": round((frames[-1] - frames[0]) / dur_s, 2) if dur_s else None,
        "net_attempts_end": num(s, "net_attempts")[-1] if s else None}

multi = sorted(f for f in os.listdir(res) if f.startswith("multi-") and f.endswith(".csv"))
if multi:
    per = {}
    for f in multi:
        r = rows(f)
        per[f] = {"rss_mb": stats([x / 1024 for x in num(r, "parent_rss_kb")]), "threads_live": stats(num(r, "threads_live")),
                  "heap_used_mb": stats([x / 1048576 for x in num(r, "heap_used")])}
    out["multi_process"] = per

env = os.path.join(res, "environment.json")
if os.path.exists(env):
    out["environment"] = json.load(open(env))
json.dump(out, open(os.path.join(res, "summary.json"), "w"), indent=2)
print(json.dumps(out, indent=2))
