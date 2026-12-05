#!/usr/bin/env python3
"""Opt-in bounded diagnostics against one explicitly selected JVM."""
import argparse
import json
from measure import command, output_dir

def make_jfr_config(out):
    # Keep useful default diagnostics without environment values or unrelated process command lines.
    return command(["jfr", "configure", "--output", str(out / "energy.jfc"),
        "jdk.InitialEnvironmentVariable#enabled=false", "jdk.InitialSystemProperty#enabled=false",
        "jdk.SystemProcess#enabled=false"])

def main():
    p = argparse.ArgumentParser(description=__doc__)
    p.add_argument("--pid", type=int, required=True); p.add_argument("--out", required=True)
    p.add_argument("--kind", choices=["snapshot", "jfr"], default="snapshot")
    p.add_argument("--seconds", type=int, default=30)
    args = p.parse_args()
    if args.pid < 1 or not 1 <= args.seconds <= 300: p.error("bounded pid/duration")
    out = output_dir(args.out); results = []
    available = command(["jcmd", str(args.pid), "help"])
    results.append(available)
    help_text = available.get("stdout", "") if available.get("returncode") == 0 else ""
    if args.kind == "snapshot":
        for name in ("VM.version", "VM.uptime", "GC.heap_info", "Thread.print"):
            if name in help_text: results.append(command(["jcmd", str(args.pid), name]))
    elif "JFR.start" in help_text:
        config = make_jfr_config(out); results.append(config)
        if config.get("returncode") == 0:
            results.append(command(["jcmd", str(args.pid), "JFR.start", "name=NSOEnergy",
                f"settings={out / 'energy.jfc'}", f"duration={args.seconds}s", "maxsize=32m", f"filename={out / 'recording.jfr'}"]))
    (out / "diagnostics.json").write_text(json.dumps(results, ensure_ascii=False, indent=2))
    if not help_text: raise SystemExit("Attach/tool unavailable; see diagnostics.json")
    if args.kind == "jfr" and not any("JFR.start" in r["command"] and r.get("returncode") == 0 for r in results):
        raise SystemExit("JFR unavailable or start failed; see diagnostics.json")
    if args.kind == "jfr": print("JFR scheduled; wait for duration and verify recording.jfr before analysis.")

if __name__ == "__main__": main()
