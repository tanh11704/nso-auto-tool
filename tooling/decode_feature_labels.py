#!/usr/bin/env python3
"""Offline, source-only decoding of explicitly selected feature labels; no class loading."""
import json
import re
from pathlib import Path
rows = []
for variant in ('NST_APK_V1', 'NST_PC_V1', 'NST_X1'):
    for name in ('p.java', 'i.java', 'n.java', 'B.case.java'):
        path = Path('legacy') / variant / 'game' / name
        source = path.read_text()
        key_match = re.search(r'byte\[\] var7 = new byte\[\]\{([^}]+)', source)
        if not key_match:
            continue
        key = [int(n.strip()) & 255 for n in key_match[1].split(',')]
        for match in re.finditer(r'(\$s_\w+) = \$d_\w+\(new byte\[\]\{([^}]+)', source):
            encoded = [int(n.strip()) & 255 for n in match[2].split(',')]
            decoded = bytes(((v ^ (i*13 & 255) ^ key[(i*7+3) & 15]) - key[i & 15]) & 255 for i, v in enumerate(encoded[:-2]))
            check = 0
            for byte in decoded:
                check = (check * 31 + byte) & 65535
            if check != (encoded[-2] << 8 | encoded[-1]):
                continue
            try:
                label = decoded.decode('utf-8')
            except UnicodeError:
                continue
            if len(label) > 120 or any(ord(c) < 32 for c in label):
                continue
            # Keep only user-facing, non-address feature labels.
            if not any(term in label.lower() for term in ('auto buff', 'auto nhận đồ', 'đổi chữ', 'auto nv ', 'auto level ', 'item nhặt', 'kc nhặt', 'kc đánh', 'auto nhóm', 'auto săn', 'bán ở trường')):
                continue
            rows.append(dict(path=str(path), line=source[:match.start()].count('\n')+1, field=match[1], label=label, checksum_verified=True))
print(json.dumps(rows, ensure_ascii=False, indent=2))
