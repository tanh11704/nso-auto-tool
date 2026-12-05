#!/usr/bin/env python3
"""Sequential bounded synthetic runs. Smoke is the default; never launches NSO."""
import argparse
import datetime as dt
import hashlib
import json
import os
from pathlib import Path
import resource
import statistics
import subprocess
import time

from measure import ROOT, command, output_dir, preflight, process_snapshot, thermal_snapshot

MODES = ["busy", "fixed", "adaptive", "event", "render", "no-render"]

def stats(values):
    values = [v for v in values if v is not None]
    if not values: return None
    return {"n": len(values), "median": statistics.median(values), "min": min(values),
            "max": max(values), "range": max(values) - min(values),
            "stdev": statistics.stdev(values) if len(values) > 1 else None}

def summarize(rows):
    keys = ("process_cpu_seconds", "wall_seconds", "latency_p50_ms", "latency_p95_ms", "latency_max_ms",
            "sampled_heap_peak_bytes", "sampled_heap_mean_bytes", "timed_wait_calls", "empty_polls",
            "consumer_allocated_bytes", "gc_collections", "gc_ms")
    result = {}
    for mode in MODES:
        group = [r for r in rows if r["mode"] == mode]
        if group:
            result[mode] = {"all_correct": all(r["correct"] for r in group),
                            **{key: stats([r[key] for r in group]) for key in keys},
                            "whole_child_peak_rss_bytes": stats([r["whole_child_rusage"]["peak_rss_bytes"] for r in group]),
                            "sampled_whole_child_mean_rss_bytes": stats([r["sampled_whole_child_mean_rss_bytes"] for r in group])}
    return result

def run_one(argv, out, label):
    # wait4 returns this child's own usage, avoiding cumulative RUSAGE_CHILDREN peak RSS.
    stdout = out / (label + ".stdout.json")
    stderr = out / (label + ".stderr.txt")
    snapshots = []; thermal = []
    initial_thermal = thermal_snapshot()
    if initial_thermal.get("thermal_state") in ("serious", "critical"):
        raise RuntimeError("thermal gate before launch")
    start = time.monotonic(); deadline = start + 280
    with stdout.open("w") as so, stderr.open("w") as se:
        child = subprocess.Popen(argv, stdout=so, stderr=se)
        try:
            while True:
                waited, status, usage = os.wait4(child.pid, os.WNOHANG)
                if waited:
                    child.returncode = os.waitstatus_to_exitcode(status)
                    break
                snapshots.append({"elapsed_s": time.monotonic() - start, **process_snapshot(child.pid)})
                if not thermal or time.monotonic() - start - thermal[-1]["elapsed_s"] >= 1:
                    reading = {"elapsed_s": time.monotonic() - start, **thermal_snapshot()}
                    thermal.append(reading)
                    if reading.get("thermal_state") in ("serious", "critical"):
                        raise RuntimeError("thermal gate: abort synthetic benchmark")
                if time.monotonic() > deadline:
                    raise TimeoutError("child deadline")
                time.sleep(.05)
        except BaseException:
            child.kill(); child.wait(); raise
    (out / (label + ".process.json")).write_text(json.dumps({"samples": snapshots, "thermal": thermal}, indent=2))
    if child.returncode:
        raise RuntimeError(f"{label}: child exit {child.returncode}; see {stderr}")
    row = json.loads(stdout.read_text())
    rss = [(s["elapsed_s"], s["rss_bytes"]) for s in snapshots if s.get("available")]
    weighted = sum((b[0] - a[0]) * a[1] for a,b in zip(rss, rss[1:]))
    row.update(command=argv, whole_child_wall_seconds=time.monotonic() - start,
               whole_child_rusage={"user_seconds": usage.ru_utime, "system_seconds": usage.ru_stime,
                   "peak_rss_bytes": usage.ru_maxrss if os.uname().sysname == "Darwin" else usage.ru_maxrss * 1024,
                   "voluntary_context_switches": usage.ru_nvcsw, "involuntary_context_switches": usage.ru_nivcsw},
               sampled_whole_child_mean_rss_bytes=weighted / (rss[-1][0] - rss[0][0]) if len(rss) > 1 else None,
               process_samples_available=len(rss), measurement_window="MXBean: measured workload; wait4/libproc: entire child including warmup/startup")
    return row

def main():
    p = argparse.ArgumentParser(description=__doc__)
    p.add_argument("--profile", choices=["smoke", "controlled"], default="smoke")
    p.add_argument("--repeats", type=int, default=1); p.add_argument("--cooldown", type=float, default=0)
    p.add_argument("--out", required=True); p.add_argument("--modes", nargs="+", choices=MODES, default=MODES)
    p.add_argument("--quiet-host-confirmed", action="store_true", help="operator xác nhận không có benchmark/agent nặng chạy cùng")
    args = p.parse_args()
    if not 1 <= args.repeats <= 10 or not 0 <= args.cooldown <= 60: p.error("bounded repeats/cooldown")
    if args.profile == "controlled" and not args.quiet_host_confirmed:
        p.error("controlled requires --quiet-host-confirmed; unknown contention => use smoke")
    out = output_dir(args.out)
    build = ROOT / "build"; build.mkdir(exist_ok=True)
    compiled = command(["javac", "--release", "17", "-d", str(build), str(ROOT / "src/EnergyHarness.java")], timeout=30)
    (out / "compile.json").write_text(json.dumps(compiled, indent=2))
    if compiled.get("returncode") != 0: raise RuntimeError("javac failed; see compile.json")
    environment = preflight()
    environment.update(profile=args.profile, quiet_host_confirmed=args.quiet_host_confirmed,
        repeats=args.repeats, cooldown_s=args.cooldown, energy_conclusion_valid=False,
        source_sha256=hashlib.sha256((ROOT / "src/EnergyHarness.java").read_bytes()).hexdigest())
    environment["tool_source_sha256"] = {str(f.relative_to(ROOT)): hashlib.sha256(f.read_bytes()).hexdigest()
        for f in sorted(ROOT.glob("*.py"))}
    (out / "environment.json").write_text(json.dumps(environment, ensure_ascii=False, indent=2))
    # Fixed schedule per profile: same operation count/arrival pattern for every mode.
    params = ["48", "25", "4", "2000", "32", "1"] if args.profile == "smoke" else ["600", "200", "4", "2000", "32", "1"]
    rows = []
    with (out / "runs.jsonl").open("w") as stream:
        for repeat in range(args.repeats):
            # Rotated ordering reduces systematic first/last bias across repetitions; still sequential.
            modes = args.modes[repeat % len(args.modes):] + args.modes[:repeat % len(args.modes)]
            for mode in modes:
                label = f"{repeat + 1:02d}-{mode}"
                argv = ["java", "-Xms32m", "-Xmx128m", "-cp", str(build), "EnergyHarness", mode, *params]
                try:
                    row = run_one(argv, out, label)
                except BaseException as exc:
                    (out / (label + ".failure.json")).write_text(json.dumps({"label": label,
                        "command": argv, "error": str(exc), "type": type(exc).__name__,
                        "captured_at": dt.datetime.now(dt.timezone.utc).isoformat()}, indent=2))
                    raise
                row.update(repeat=repeat + 1, profile=args.profile)
                if not row["correct"] or row["useful_operations"] != int(params[0]): raise AssertionError("correctness")
                if rows and row["checksum"] != rows[0]["checksum"]: raise AssertionError("cross-mode checksum")
                rows.append(row); stream.write(json.dumps(row) + "\n"); stream.flush()
                print(f"{label}: correct; useful={row['useful_operations']}; smoke={args.profile == 'smoke'}", flush=True)
                time.sleep(args.cooldown)
    (out / "summary.json").write_text(json.dumps(summarize(rows), indent=2))

if __name__ == "__main__": main()
