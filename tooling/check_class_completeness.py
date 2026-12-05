#!/usr/bin/env python3
"""Offline lexical top-level type declarations compared with game archive classes."""
from pathlib import Path
import collections
import io
import json
import re
import zipfile

ROOT = Path(__file__).resolve().parents[1]

def main():
    result = {}
    for variant, jar in [('NST_PC_V1', 'NSO-CLI/lib/game.jar'),
                         ('NST_X1', 'legacy/NST_X1.jar'), ('NST_APK_V1', None)]:
        declarations = collections.defaultdict(list)
        for path in sorted((ROOT / 'legacy' / variant / 'game').rglob('*.java')):
            text = path.read_text(errors='replace')
            package = re.search(r'^package\s+([\w.]+)\s*;', text, re.M)
            kind = re.search(r'^(?:public\s+)?(?:(?:abstract|final)\s+)?(?:class|interface|enum)\s+(\w+)', text, re.M)
            if kind:
                name = (package[1] + '.' if package else '') + kind[1]
                declarations[name].append(path.relative_to(ROOT).as_posix())
        if jar:
            archive = zipfile.ZipFile(ROOT / jar)
        else:
            with zipfile.ZipFile(ROOT / 'legacy/NST_APK_V1.apk') as apk:
                archive = zipfile.ZipFile(io.BytesIO(apk.read('assets/game.jar')))
        with archive:
            binary = {n[:-6].replace('/', '.') for n in archive.namelist() if n.endswith('.class')}
        result[variant] = {
            'method': 'lexical top-level package/type declaration vs binary ZIP class names; not Java AST or runtime linkage',
            'source_declarations': len(declarations), 'binary_classes': len(binary),
            'binary_without_top_level_source': sorted(binary - declarations.keys()),
            'source_without_binary': sorted(declarations.keys() - binary),
            'duplicate_source_declarations': {k: v for k, v in declarations.items() if len(v) > 1}}
    print(json.dumps(result, indent=2, ensure_ascii=False))

if __name__ == '__main__':
    main()
