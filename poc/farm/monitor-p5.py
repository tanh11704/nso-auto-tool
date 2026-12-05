#!/usr/bin/env python3
"""Observe an already approved/running P5; no login, start, approval or renewal actions."""
import argparse
import datetime as dt
import hashlib
import json
import os
from pathlib import Path
import socket
import tempfile
import time
import urllib.request


def utc():
    return dt.datetime.now(dt.timezone.utc)


def save(path, data):
    with tempfile.NamedTemporaryFile(mode="w", dir=path.parent, delete=False) as out:
        os.fchmod(out.fileno(), 0o600)
        json.dump(data, out, ensure_ascii=False, indent=2)
        name = out.name
    os.replace(name, path)


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--state", type=Path, required=True)
    parser.add_argument("--port", type=int, default=8787)
    args = parser.parse_args()
    root = args.state.absolute()
    policy = json.loads((root / "p5-allowlist/slot-01.json").read_text())
    assert policy["approved"] is True and policy["slot"] == "01"
    deadline = dt.datetime.fromisoformat(policy["expiresAt"].replace("Z", "+00:00"))
    assert utc() < deadline, "P5 window already expired"
    evidence = root / "p5-evidence"
    evidence.mkdir(mode=0o700, exist_ok=True)
    evidence.chmod(0o700)
    namespace = hashlib.sha256(str(root).encode()).hexdigest()[:10]
    worker = Path("/private/tmp/nso-poc") / ("farm-" + namespace) / "01/control.sock"

    def api(path, binary=False):
        token = (root / "token").read_text().strip()
        request = urllib.request.Request("http://127.0.0.1:%d/api/%s" % (args.port, path),
                                         headers={"Authorization": "Bearer " + token})
        with urllib.request.urlopen(request, timeout=8) as response:
            payload = response.read(4 * 1024 * 1024)
        return payload if binary else json.loads(payload)

    def control(command):
        with socket.socket(socket.AF_UNIX, socket.SOCK_STREAM) as client:
            client.settimeout(6)
            client.connect(str(worker))
            client.sendall(command.encode() + b"\n")
            with client.makefile("rb") as incoming:
                return json.loads(incoming.readline(1024 * 1024))

    assert api("info")["mode"] == "p5", "Only observe P5 daemon"
    result = {"startedAt": utc().isoformat(), "expiresAt": policy["expiresAt"],
              "slot": "01", "targetMap": policy.get("targetMap"), "status": "OBSERVING",
              "samples": 0, "longestRunningSeconds": 0, "expDelta": 0, "yenDelta": 0,
              "liveAcceptance": "PENDING_OPERATOR_REVIEW",
              "notes": ["Buff effects and proxy not validated by this grinder observation.",
                        "No automatic approval, login, start, renewal or PASS verdict."]}
    baseline = None
    running_since = None
    last_seen = None
    last_detail = 0
    errors = 0
    file = evidence / "monitor-observations.jsonl"
    fd = os.open(file, os.O_CREAT | os.O_WRONLY | os.O_APPEND, 0o600)
    with os.fdopen(fd, "a") as log:
        while utc() < deadline + dt.timedelta(seconds=8):
            now = utc()
            try:
                row = next(r for r in api("slots") if r["id"] == "01")
                snapshot = row.get("snapshot", {})
                # Only own character telemetry; omit other players' identifiers.
                selected = {k: snapshot[k] for k in ("inGame", "characterName", "map", "zone", "hp", "maxHp",
                            "mp", "maxMp", "level", "exp", "yen", "loginPhase", "fatalError", "grindActive",
                            "buffActive", "buffReason", "skills") if k in snapshot}
                sample = {"at": now.isoformat(), **{k: row[k] for k in ("state", "reason", "error", "retries")},
                          "snapshot": selected}
                errors = 0
                result["samples"] += 1
                result["lastObservation"] = sample
                active = (row["state"] == "RUNNING" and snapshot.get("inGame") and snapshot.get("grindActive")
                          and (policy.get("targetMap") is None or snapshot.get("map") == policy["targetMap"]))
                if active:
                    if baseline is None:
                        baseline = selected
                    if running_since is None or last_seen is None or (now - last_seen).total_seconds() > 20:
                        running_since = now
                    result["longestRunningSeconds"] = max(result["longestRunningSeconds"], int((now - running_since).total_seconds()))
                    result["expDelta"] = snapshot.get("exp", 0) - baseline.get("exp", 0)
                    result["yenDelta"] = snapshot.get("yen", 0) - baseline.get("yen", 0)
                else:
                    running_since = None
                last_seen = now
                if time.monotonic() - last_detail >= 60 and worker.exists():
                    for command in ("metrics", "net"):
                        try:
                            sample[command] = control(command)
                        except (OSError, ValueError):
                            sample[command] = {"available": False}
                    try:
                        image = api("slots/01/frame", binary=True)
                        with open(evidence / "frame-latest.png", "wb") as out:
                            os.fchmod(out.fileno(), 0o600)
                            out.write(image)
                    except OSError:
                        pass
                    last_detail = time.monotonic()
                    print(json.dumps({k: result[k] for k in ("status", "samples", "longestRunningSeconds", "expDelta", "yenDelta")}), flush=True)
                log.write(json.dumps(sample, ensure_ascii=False) + "\n")
                log.flush()
                if not row["desired"] and row["state"] in ("CONFIGURED", "ERROR"):
                    result["status"] = "EXPIRED" if row["error"] == "P5_WINDOW_EXPIRED" else "STOPPED"
                    break
                if row["state"] == "ERROR":
                    result["status"] = "ERROR"
                    break
            except (OSError, ValueError, StopIteration) as error:
                errors += 1
                result["monitorError"] = type(error).__name__
                running_since = None
                if errors >= 6:
                    result["status"] = "MONITOR_UNAVAILABLE"
                    break
            save(evidence / "monitor-summary.json", result)
            time.sleep(max(0, min(5, (deadline + dt.timedelta(seconds=8) - utc()).total_seconds())))
    if result["status"] == "OBSERVING":
        result["status"] = "WINDOW_ENDED"
    result["finishedAt"] = utc().isoformat()
    save(evidence / "monitor-summary.json", result)
    print(json.dumps({k: result[k] for k in ("status", "samples", "longestRunningSeconds", "expDelta", "yenDelta")}), flush=True)


if __name__ == "__main__":
    main()
