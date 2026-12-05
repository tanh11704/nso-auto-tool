#!/usr/bin/env python3
"""Read-only offline inventory; stdout JSON. --check never rewrites baseline."""
import argparse
import collections
import datetime
import hashlib
import json
import platform
from pathlib import Path
import re
import struct
import sys
import zipfile

ROOT = Path(__file__).resolve().parents[1]
PROJECTS = ('NSO-CLI', 'legacy/NST_PC_V1', 'legacy/NST_APK_V1', 'legacy/NST_X1')

def files_under(path):
    return sorted(p for p in path.rglob('*') if p.is_file() and p.name != '.DS_Store')

def sha256(path):
    digest = hashlib.sha256()
    with path.open('rb') as source:
        for block in iter(lambda: source.read(1024 * 1024), b''):
            digest.update(block)
    return digest.hexdigest()

def source_files():
    return sorted(p for name in ('NSO-CLI', 'legacy') for p in files_under(ROOT / name))

def inventory():
    result = {'date': datetime.datetime.now(datetime.timezone(datetime.timedelta(hours=7))).date().isoformat(),
              'host': platform.system() + ' ' + platform.machine(), 'projects': {}, 'archives': {}}
    for name in PROJECTS:
        paths = files_under(ROOT / name)
        java = [p for p in paths if p.suffix == '.java']
        imports, groups = collections.Counter(), collections.defaultdict(list)
        for path in java:
            imports.update(re.findall(r'^import\s+([^;]+);', path.read_text(errors='replace'), re.M))
            groups[sha256(path)].append(path.relative_to(ROOT).as_posix())
        result['projects'][name] = {
            'files': len(paths), 'java_files': len(java), 'bytes': sum(p.stat().st_size for p in paths),
            'extensions': dict(collections.Counter(p.suffix for p in paths)), 'imports': dict(imports),
            'identical_source_groups': sorted(v for v in groups.values() if len(v) > 1)}
    for path in source_files():
        if path.suffix.lower() not in ('.jar', '.apk', '.exe') or not zipfile.is_zipfile(path):
            continue
        with zipfile.ZipFile(path) as archive:
            names, versions = archive.namelist(), collections.Counter()
            for name in names:
                if name.endswith('.class'):
                    with archive.open(name) as entry:
                        header = entry.read(8)
                    if header[:4] == b'\xca\xfe\xba\xbe' and len(header) == 8:
                        versions[str(struct.unpack('>H', header[6:8])[0])] += 1
            manifest = None
            if 'META-INF/MANIFEST.MF' in names:
                # Exclude per-entry digest/signature sections, preserving main attributes.
                raw = archive.read('META-INF/MANIFEST.MF').decode('utf-8', errors='replace')
                manifest = re.split(r'\r?\n\r?\n', raw, maxsplit=1)[0] + '\r\n'
            result['archives'][path.relative_to(ROOT).as_posix()] = {
                'bytes': path.stat().st_size, 'sha256': sha256(path), 'entries': len(names),
                'class_major_versions': dict(versions),
                'native_entries': [n for n in names if n.lower().endswith(('.so', '.dll', '.dylib', '.jnilib'))],
                'license_entries': [n for n in names if any(s in n.lower() for s in ('license', 'copying', 'notice'))],
                'manifest': manifest}
    return result

def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--check', action='store_true', help='Compare originals against baseline; no output file writes')
    parser.add_argument('--baseline', type=Path, default=ROOT / 'docs/evidence/source-hashes.json')
    args = parser.parse_args()
    if args.check:
        baseline = json.loads(args.baseline.read_text())
        current = {p.relative_to(ROOT).as_posix(): sha256(p) for p in source_files()}
        report = {'baseline_files': len(baseline), 'current_files': len(current),
                  'missing': sorted(baseline.keys() - current.keys()),
                  'added': sorted(current.keys() - baseline.keys()),
                  'changed': sorted(k for k in baseline.keys() & current.keys() if baseline[k] != current[k])}
        report['ok'] = not any(report[k] for k in ('missing', 'added', 'changed'))
        print(json.dumps(report, ensure_ascii=False, indent=2))
        return 0 if report['ok'] else 1
    print(json.dumps(inventory(), ensure_ascii=False, indent=2))
    return 0

if __name__ == '__main__':
    sys.exit(main())
