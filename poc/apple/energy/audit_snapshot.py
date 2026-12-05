#!/usr/bin/env python3
"""Pin reviewed evidence without touching owners' sources."""
import argparse
import datetime as dt
import hashlib
import json
from measure import ROOT

REPO = ROOT.parents[2]
FILES = {
    "legacy/NST_PC_V1/game/a.java": [(883, 1008)],
    "legacy/NST_PC_V1/game/B.case.java": [(1684, 1708), (1940, 1952), (2670, 2738)],
    "legacy/NST_PC_V1/game/bC.case.java": [(45, 67)],
    "legacy/NST_PC_V1/game/bD.case.java": [(129, 194), (212, 255)],
    "legacy/NST_PC_V1/game/bz.java": [(107, 175)],
    "legacy/NST_PC_V1/game/cv.java": [(22, 57)],
    "legacy/NST_PC_V1/game/i.java": [(125, 154)],
    "legacy/NST_PC_V1/game/y.java": [(343, 352)],
    "legacy/NST_PC_V1/game/bv.java": [(236, 274)],
    "legacy/NST_PC_V1/game/J.case.java": [(213, 233)],
    "legacy/NST_PC_V1/game/ap.java": [(126, 147), (262, 285), (320, 341)],
    "legacy/NST_PC_V1/game/bJ.case.java": [(123, 145)],
    "legacy/NST_PC_V1/game/av.java": [(186, 202)],
    "legacy/NST_PC_V1/microemu/org/microemu/app/ui/noui/NoUiDisplayComponent.java": [(34, 62)],
    "legacy/NST_PC_V1/microemu/org/microemu/device/j2se/J2SEDisplayGraphics.java": [(19, 25), (67, 81)],
    "legacy/NST_PC_V1/microemu/org/microemu/app/util/FileRecordStoreManager.java": [(149, 152), (237, 251)],
    "legacy/NST_PC_V1/microemu/org/microemu/util/RecordStoreImpl.java": [(176, 198), (257, 277)],
    "legacy/NST_PC_V1/microemu/org/microemu/midp/media/audio/PCTone.java": [(10, 32)],
    "legacy/NST_PC_V1/microemu/org/microemu/midp/media/audio/PCTonePlayer.java": [(23, 43)],
    "NSO-CLI/src/NsoCli.java": [(207, 262)],
    "poc/runtime-launcher/src/nso/poc/launcher/Bench.java": [(14, 44)],
    "poc/runtime-adapter/src/nso/poc/worker/WorkerMain.java": [(485, 537)],
    "docs/reverse-engineering/game-loop-analysis.md": [],
    "docs/discovery/repository-audit.md": [],
    "docs/reliability/resource-management.md": [],
    "docs/poc/headless-experiment-report.md": [],
}

def main():
    p = argparse.ArgumentParser(); p.add_argument("--out", required=True); args = p.parse_args()
    dest = __import__("pathlib").Path(args.out).resolve(); dest.relative_to(ROOT)
    data = {}
    for name, ranges in FILES.items():
        blob = (REPO / name).read_bytes(); lines = blob.decode().splitlines()
        data[name] = {"sha256": hashlib.sha256(blob).hexdigest(), "lines": len(lines), "excerpts": [
            {"first": start, "last": end, "text": "\n".join(f"{i+1}: {lines[i]}" for i in range(start-1, min(end, len(lines))))}
            for start, end in ranges]}
    dest.write_text(json.dumps({"captured_at": dt.datetime.now(dt.timezone.utc).isoformat(), "sources": data}, ensure_ascii=False, indent=2))

if __name__ == "__main__": main()
