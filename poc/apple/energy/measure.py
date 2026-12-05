#!/usr/bin/env python3
"""Read-only macOS probes; missing permissions are data, never zeroes."""
import argparse
import ctypes as C
import datetime as dt
import json
import os
from pathlib import Path
import platform
import shutil
import subprocess
import time

ROOT = Path(__file__).resolve().parent

def output_dir(value):
    path = Path(value).resolve()
    path.relative_to(ROOT)  # All artifacts stay within the user's authorized subtree.
    path.mkdir(parents=True, exist_ok=False)
    return path

def command(argv, timeout=8):
    try:
        p = subprocess.run(argv, capture_output=True, text=True, timeout=timeout)
        return {"command": argv, "returncode": p.returncode, "stdout": p.stdout, "stderr": p.stderr}
    except (OSError, subprocess.TimeoutExpired) as exc:
        return {"command": argv, "returncode": None, "error": str(exc)}

class RUsage(C.Structure):
    # macOS SDK sys/resource.h, rusage_info_v2. Keep Mach clock domain explicit.
    _fields_ = [("uuid", C.c_ubyte * 16)] + [(name, C.c_uint64) for name in (
        "user_abstime", "system_abstime", "package_idle_wakeups", "interrupt_wakeups", "pageins",
        "wired_bytes", "rss_bytes", "footprint_bytes", "start_abstime", "exit_abstime",
        "child_user_abstime", "child_system_abstime", "child_package_wakeups", "child_interrupt_wakeups",
        "child_pageins", "child_elapsed_abstime", "disk_read_bytes", "disk_written_bytes")]

def process_snapshot(pid):
    if platform.system() != "Darwin":
        return {"available": False, "reason": "libproc collector requires macOS"}
    try:
        lib = C.CDLL("/usr/lib/libproc.dylib", use_errno=True)
        lib.proc_pid_rusage.argtypes = [C.c_int, C.c_int, C.c_void_p]
        lib.proc_pid_rusage.restype = C.c_int
        usage = RUsage()
        if lib.proc_pid_rusage(pid, 2, C.byref(usage)) != 0:
            error = C.get_errno()
            return {"available": False, "errno": error, "reason": os.strerror(error)}
        result = {name: getattr(usage, name) for name, _ in usage._fields_ if name != "uuid"}
        class Timebase(C.Structure):
            _fields_ = [("numer", C.c_uint32), ("denom", C.c_uint32)]
        system = C.CDLL("/usr/lib/libSystem.B.dylib")
        system.mach_timebase_info.argtypes = [C.POINTER(Timebase)]
        info = Timebase()
        if system.mach_timebase_info(C.byref(info)) != 0 or not info.denom:
            raise OSError("mach_timebase_info unavailable")
        result["mach_timebase"] = {"numer": info.numer, "denom": info.denom}
        result["cpu_seconds"] = (usage.user_abstime + usage.system_abstime) * info.numer / info.denom / 1e9
        result.update(available=True, source="proc_pid_rusage RUSAGE_INFO_V2", pid=pid)
        return result
    except (OSError, AttributeError) as exc:
        return {"available": False, "reason": str(exc)}

def thermal_snapshot():
    probe = ROOT / "build" / "thermal-probe"
    if not probe.is_file():
        return {"available": False, "reason": "build/thermal-probe chưa build; xem README"}
    result = command([str(probe)])
    try:
        if result.get("returncode") == 0:
            return dict(available=True, **json.loads(result["stdout"]))
    except ValueError:
        pass
    return {"available": False, "diagnostic": result}

def preflight():
    names = ("java", "javac", "jcmd", "jstack", "jfr", "top", "ps", "sample", "vm_stat",
             "powermetrics", "xcrun", "swiftc", "clang", "nettop", "iostat")
    checks = [["uname", "-sm"], ["sw_vers"], ["java", "-version"], ["javac", "-version"],
              ["ps", "-p", str(os.getpid()), "-o", "pid=,pcpu=,rss=,etime="],
              ["ps", "-A", "-o", "pid=,pcpu=,comm="], ["sysctl", "hw.model", "hw.memsize", "machdep.cpu.brand_string"],
              ["vm_stat"], ["xcode-select", "-p"], ["xcrun", "--find", "xctrace"],
              ["xcrun", "--find", "swiftc"], ["powermetrics", "--help"]]
    return {"schema": 1, "captured_at": dt.datetime.now(dt.timezone.utc).isoformat(),
            "platform": platform.platform(), "machine": platform.machine(), "euid": os.geteuid(),
            "tools": {n: shutil.which(n) for n in names},
            "checks": [command(c) for c in checks], "self_process_probe": process_snapshot(os.getpid()),
            "system_thermal": thermal_snapshot(),
            "powermetrics_sampling": "not attempted; privileges must be arranged explicitly; no sudo",
            "contention": "unknown until process inventory succeeds; use smoke only if unknown",
            "metric_scope": {"libproc": "single process; children separate", "vm_stat": "whole system",
                             "thermal": "system pressure state, not physical temperature"}}

def collect(pid, seconds, interval, out):
    if pid < 1 or not 1 <= seconds <= 3600 or not .1 <= interval <= 60:
        raise ValueError("pid/duration/interval outside bounded limits")
    (out / "preflight.json").write_text(json.dumps(preflight(), ensure_ascii=False, indent=2))
    (out / "system-vm-start.json").write_text(json.dumps(command(["vm_stat"]), indent=2))
    start = time.monotonic()
    identity = None
    with (out / "samples.jsonl").open("w") as stream:
        while time.monotonic() - start < seconds:
            stamp = time.monotonic()
            row = {"elapsed_s": stamp - start, "pid": pid, "process": process_snapshot(pid),
                   "ps": command(["ps", "-p", str(pid), "-o", "pid=,pcpu=,rss=,etime=,time="]),
                   "system": thermal_snapshot()}
            if row["process"].get("available"):
                current = row["process"]["start_abstime"]
                if identity is not None and current != identity:
                    row["pid_reused"] = True
                identity = current
            stream.write(json.dumps(row, ensure_ascii=False) + "\n"); stream.flush()
            if row["process"].get("errno") == 3 or row.get("pid_reused"):
                break
            time.sleep(max(0, min(interval - (time.monotonic() - stamp), seconds - (time.monotonic() - start))))
    (out / "system-vm-end.json").write_text(json.dumps(command(["vm_stat"]), indent=2))

def main():
    p = argparse.ArgumentParser(description=__doc__)
    sub = p.add_subparsers(dest="action", required=True)
    sub.add_parser("preflight")
    c = sub.add_parser("collect"); c.add_argument("--pid", type=int, required=True)
    c.add_argument("--seconds", type=int, default=30); c.add_argument("--interval", type=float, default=1)
    c.add_argument("--out", required=True)
    args = p.parse_args()
    if args.action == "preflight": print(json.dumps(preflight(), ensure_ascii=False, indent=2))
    else: collect(args.pid, args.seconds, args.interval, output_dir(args.out))

if __name__ == "__main__": main()
