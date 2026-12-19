"""Cập nhật catalog và mã ghim của farm. Không truy cập mạng."""
import argparse
import difflib
import hashlib
import json
import os
from pathlib import Path
import re
import tempfile

ROOT = Path(__file__).resolve().parents[1] / "poc/farm/resources/farm"


def fields(pairs):
    result = dict(pairs)
    if len(result) != len(pairs):
        raise ValueError("Trùng trường JSON")
    return result


def validate(raw):
    rows = json.loads(raw.decode("utf-8"), object_pairs_hook=fields)
    if not isinstance(rows, list) or not 1 <= len(rows) <= 32:
        raise ValueError("Cần từ 1 đến 32 server")
    names = set()
    for i, row in enumerate(rows, 1):
        if not isinstance(row, dict) or set(row) != {"name", "host", "port", "index", "verified"}:
            raise ValueError(f"Dòng {i} thiếu hoặc thừa trường")
        name = row["name"]
        if not isinstance(name, str) or not name.strip() or name in names or not name.isprintable():
            raise ValueError(f"Tên server không hợp lệ hoặc trùng ở dòng {i}")
        names.add(name)
        if not isinstance(row["host"], str) or not re.fullmatch(r"[a-zA-Z0-9.-]+", row["host"]):
            raise ValueError(f"Host không hợp lệ ở dòng {i}")
        for k, lo, hi in (("port", 1, 65535), ("index", 0, 127)):
            if type(row[k]) is not int or not lo <= row[k] <= hi:
                raise ValueError(f"{k} ngoài khoảng {lo}–{hi} ở dòng {i}")
        if type(row["verified"]) is not bool:
            raise ValueError(f"verified phải là true hoặc false ở dòng {i}")
    return rows


def summary(rows):
    return ["{name} {host}:{port} index={index} verified={verified}".format(**row) for row in rows]


def update(root, source=None):
    catalog, pin = root / "servers.json", root / "servers.sha256"
    old = catalog.read_bytes()
    if source is None:
        rows = validate(old)
        if pin.read_text().strip() != hashlib.sha256(old).hexdigest():
            raise ValueError("SHA-256 không khớp servers.json")
        print(f"PASS {len(rows)} server, đúng schema và SHA-256")
        return
    rows = validate(source.read_bytes())
    raw = (json.dumps(rows, ensure_ascii=False, indent=2) + "\n").encode()
    if len(raw) > 65536:
        raise ValueError("Catalog vượt 64 KiB")
    digest = (hashlib.sha256(raw).hexdigest() + "\n").encode()
    print("\n".join(difflib.unified_diff(summary(validate(old)), summary(rows), "hiện tại", "mới", lineterm="")))
    # Stage on the same filesystem. Readers reject any transient digest mismatch.
    with tempfile.TemporaryDirectory(dir=root) as work:
        staging = Path(work)
        (staging / "old").write_bytes(old)
        (staging / "catalog").write_bytes(raw)
        (staging / "pin").write_bytes(digest)
        os.replace(staging / "catalog", catalog)
        try:
            os.replace(staging / "pin", pin)
        except OSError:
            os.replace(staging / "old", catalog)
            raise
    update(root)


if __name__ == "__main__":
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("file", type=Path, nargs="?")
    parser.add_argument("--check", action="store_true")
    args = parser.parse_args()
    if args.check == (args.file is not None):
        parser.error("Chọn --check hoặc đường dẫn tệp JSON mới")
    try:
        update(ROOT, args.file)
    except (OSError, ValueError) as exc:
        parser.error(str(exc))
