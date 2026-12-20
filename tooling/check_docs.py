#!/usr/bin/env python3
"""Validate required research Markdown paths, relative file links and placeholders."""
import argparse
import json
from pathlib import Path
import re
import sys
import urllib.parse

ROOT = Path(__file__).resolve().parents[1]
REQUIRED = {
    '': 'README.md',
    'discovery': 'repository-audit nso-cli-audit dependency-inventory buildability-report risk-register',
    'reverse-engineering': 'application-lifecycle game-architecture game-loop-analysis class-mapping method-mapping feature-inventory cross-version-comparison compatibility-matrix',
    'architecture': 'system-overview headless-feasibility architecture-options target-architecture module-design domain-model concurrency-model runtime-lifecycle automation-engine plugin-architecture persistence-design cli-design technology-stack',
    'reliability': 'failure-mode-analysis recovery-strategy resource-management observability performance-benchmark',
    'testing': 'testing-strategy simulator-design fault-injection soak-test-plan',
    'deployment': 'deployment-architecture local-development production-deployment security',
    'roadmap': 'proof-of-concept implementation-roadmap backlog acceptance-criteria technical-debt',
    'progress': 'current-status investigation-log open-questions next-actions',
}

def matrix_check(path):
    errors = []
    rows = [[cell.strip() for cell in line.strip().strip('|').split('|')]
            for line in path.read_text().splitlines() if line.startswith('|')]
    start = next((i for i, row in enumerate(rows) if len(row) == 7 and row[1] == 'Trọng số'), None)
    if start is None:
        return ['Weighted matrix header not found']
    data, total = [], None
    for row in rows[start + 2:]:
        if row[0].startswith('Tổng'):
            total = row
            break
        if len(row) == 7:
            data.append([float(c.replace(',', '.')) for c in row[1:]])
    if total is None:
        return ['Weighted matrix total row not found']
    weight = sum(row[0] for row in data)
    if weight != 100:
        errors.append(f'Weighted matrix weights sum {weight}, expected 100')
    for col, option in enumerate('ABCDE', 1):
        computed = sum(row[0] * row[col] for row in data) / 100
        shown = float(total[col + 1].replace(',', '.'))
        if abs(computed - shown) > .0051:
            errors.append(f'Matrix {option}: shown {shown}, computed {computed:.4f}')
    return errors

def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--matrix', action='store_true', help='Also validate weighted decision table arithmetic')
    args = parser.parse_args()
    errors, files, links = [], sorted((ROOT / 'docs').rglob('*.md')), 0
    guides = sorted((ROOT / 'poc/farm/huong-dan').glob('*.md'))
    files.extend(guides)
    for index in (ROOT / 'README.md', ROOT / 'poc/farm/README.md'):
        if not index.is_file():
            errors.append(f'Missing index: {index.relative_to(ROOT)}')
            continue
        files.append(index)
        content = index.read_text()
        for guide in guides:
            if f']({guide.relative_to(index.parent).as_posix()})' not in content:
                errors.append(f'{index.relative_to(ROOT)}: missing guide {guide.name}')
    for folder, names in REQUIRED.items():
        for name in names.split():
            filename = name if name.endswith('.md') else name + '.md'
            path = ROOT / 'docs' / folder / filename
            if not path.is_file():
                errors.append('Missing required path: ' + str(path.relative_to(ROOT)))
    for directory in ('adr', 'runbooks'):
        path = ROOT / 'docs' / directory
        if not path.is_dir() or not any(path.glob('*.md')):
            errors.append('Missing/nonpopulated docs/' + directory)
    for path in files:
        content = path.read_text()
        # Ignore examples in fenced blocks; real documentation links remain checked.
        outside = re.sub(r'^```[^\n]*\n.*?^```\s*$', '', content, flags=re.M | re.S)
        for match in re.finditer(r'(?<!!)\[[^\]\n]*\]\((<[^>]+>|[^)\s]+)(?:\s+"[^"]*")?\)', outside):
            target = match[1].strip('<>')
            if target.startswith('#') or urllib.parse.urlsplit(target).scheme:
                continue
            target = urllib.parse.unquote(target.split('#', 1)[0].split('?', 1)[0])
            target = re.sub(r':\d+(?::\d+)?$', '', target)
            if not target:
                continue
            links += 1
            if not (path.parent / target).exists():
                errors.append(f'{path.relative_to(ROOT)}: broken link {match[1]}')
        for number, line in enumerate(content.splitlines(), 1):
            # Explicit unfinished-writing markers; Unknown/Proposed are valid research states.
            if re.search(r'\b(?:TODO|FIXME|TBD|PLACEHOLDER|LOREM IPSUM)\b|\[INSERT[^\]]*\]|<insert\b', line, re.I):
                errors.append(f'{path.relative_to(ROOT)}:{number}: placeholder marker')
    if args.matrix:
        try:
            errors += matrix_check(ROOT / 'docs/architecture/architecture-options.md')
        except (ValueError, OSError, IndexError) as exc:
            errors.append('Matrix parse error: ' + str(exc))
    print(json.dumps({'markdown_files': len(files), 'relative_links_checked': links,
                      'ok': not errors, 'errors': errors}, ensure_ascii=False, indent=2))
    return bool(errors)

if __name__ == '__main__':
    sys.exit(main())
