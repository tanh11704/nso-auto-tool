#!/usr/bin/env python3
"""Offline descriptor gate for the farm's reflection boundary (backlog B02).

Scans poc/farm and the worker sources for every literal legacy member reference made through LegacyAccess and its
helpers (get/put/field/number/method/invoke/call/set with an owner and a member name), converts the Java type
expression to a JVM descriptor, and checks each one against `javap -p -s` of the pinned game.jar (SHA-256 verified
first). It also pins the DataInputStream read order of the two client loaders that GameCatalog re-implements.

Fails (exit 1) on: hash mismatch, a missing class/member, a wrong descriptor, or changed loader read order.
References whose type cannot be read statically are listed as UNCHECKED (they stay guarded at runtime by LegacyAccess,
which resolves by name AND type and throws MAPPING_MISMATCH). No class is loaded; nothing is downloaded or modified.
Usage: python3 tooling/check_legacy_descriptors.py [--json] [--emit-manifest PATH] [--check-manifest PATH]
"""
import hashlib
import json
import re
import subprocess
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
GAME = ROOT / 'NSO-CLI/lib/game.jar'
PINNED = 'aaf40eba6793fd1ad23c0acf81e73cd7b2fc5eca98ecc85b1a3677c06057d3de'
SOURCES = sorted((ROOT / 'poc/farm/src').rglob('*.java')) + sorted((ROOT / 'poc/runtime-adapter/src').rglob('*.java'))
PRIMITIVE = {'int': 'I', 'long': 'J', 'boolean': 'Z', 'byte': 'B', 'short': 'S', 'char': 'C', 'float': 'F', 'double': 'D', 'void': 'V'}
KNOWN = {'TextField': 'javax/microedition/lcdui/TextField', 'ChoiceGroup': 'javax/microedition/lcdui/ChoiceGroup', 'Command': 'javax/microedition/lcdui/Command', 'Displayable': 'javax/microedition/lcdui/Displayable', 'String': 'java/lang/String', 'Object': 'java/lang/Object', 'Vector': 'java/util/Vector', 'Hashtable': 'java/util/Hashtable'}
# Field-style helpers: (owner, name, TYPE, ...). Method-style: (owner, name, RETURN, [receiver,] PARAMS).
FIELD_CALLS = ('get', 'put', 'field', 'number', 'set')
LOADERS = {  # bH.c / bH.a, mirrored by nso.farm.GameCatalog.parseMaps / parseItems
    'c': 'readByte readUnsignedByte readUTF readByte readUTF readShort readShort readShort readByte readByte readUTF readShort readByte readUTF readInt readByte readByte',
    'a': 'readByte readUnsignedByte readUTF readByte readShort readByte readByte readUTF readUTF readByte readShort readShort readBoolean',
}


def split_args(text, start):
    """Arguments of the call whose '(' is at text[start-1]; respects brackets and string literals."""
    args, depth, cur, i, quote = [], 0, '', start, None
    while i < len(text):
        ch = text[i]
        if quote:
            cur += ch
            if ch == '\\':
                cur += text[i + 1]; i += 1
            elif ch == quote:
                quote = None
        elif ch in '"\'':
            quote = ch; cur += ch
        elif ch in '([{':
            depth += 1; cur += ch
        elif ch in ')]}':
            if depth == 0:
                args.append(cur.strip()); return args
            depth -= 1; cur += ch
        elif ch == ',' and depth == 0:
            args.append(cur.strip()); cur = ''
        else:
            cur += ch
        i += 1
    return None


def class_desc(name):
    name = name.strip()
    if name.startswith('['):
        return name.replace('.', '/')
    return 'L' + KNOWN.get(name, name).replace('.', '/') + ';'


def descriptor(expr):
    """JVM descriptor of a Java type expression as written in the farm code, or None when not statically known."""
    e = expr.strip()
    m = re.fullmatch(r'(?:java\.lang\.)?(\w+)((?:\[\])*)\.class', e) or re.fullmatch(r'([\w.]+)((?:\[\])*)\.class', e)
    if m:
        base, dims = m.group(1), m.group(2).count('[]')
        d = PRIMITIVE.get(base) or class_desc(base.split('.')[-1] if base.split('.')[-1] in KNOWN else base)
        return '[' * dims + d
    m = re.fullmatch(r'(?:r\.)?(?:type|cls)\("([^"]+)"\)', e) or re.fullmatch(r'"([\w.$\[;]+)"', e)
    if m:
        return class_desc(m.group(1))
    m = re.fullmatch(r'java\.lang\.reflect\.Array\.newInstance\((?:r\.)?(?:type|cls)\("([\w.$]+)"\),0\)\.getClass\(\)', e)
    if m:
        return '[' + class_desc(m.group(1))
    if e == 'null':
        return 'V'
    return None


def params(expr):
    e = expr.strip()
    m = re.fullmatch(r'new Class<\?>\[(?:0)?\](?:\{(.*)\})?', e, re.S)
    if not m:
        return None
    inner = (m.group(1) or '').strip()
    if not inner:
        return ''
    parts = split_args(inner + ')', 0)
    ds = [descriptor(p) for p in parts]
    return None if None in ds else ''.join(ds)


def references():
    out = []
    pattern = re.compile(r'\b(get|put|field|number|set|method|invoke|call)\("([\w.]+)","([\w$]+)"\s*,')
    for path in SOURCES:
        text = path.read_text(encoding='utf-8')
        for m in pattern.finditer(text):
            args = split_args(text, m.start() + len(m.group(1)) + 1)
            if not args or len(args) < 3:
                continue
            kind, owner, name = m.group(1), m.group(2), m.group(3)
            line = text.count('\n', 0, m.start()) + 1
            ref = {'file': str(path.relative_to(ROOT)), 'line': line, 'owner': owner, 'name': name}
            if kind in FIELD_CALLS:
                d = descriptor(args[2])
                if d is None and kind == 'number' and path.name == 'ForgeModel.java' and len(args) == 3:
                    d = 'I'  # ForgeModel.number(owner, field, object) reads an int field
                ref.update(kind='field', descriptor=d, expr=args[2])
            else:
                ret = descriptor(args[2])
                if ret is None and kind == 'invoke' and len(args) >= 5:
                    args = args[:2] + args[3:4] + args[2:3] + args[4:]  # NativeApp.invoke(owner, name, receiver, result, types)
                    ret = descriptor(args[2])
                plist = None
                if kind == 'method':
                    ds = [descriptor(a) for a in args[3:]]
                    plist = None if None in ds else ''.join(ds)
                else:  # call(owner,name,ret,PARAMS,...) / invoke(owner,name,ret,receiver,PARAMS,...)
                    for a in args[3:5]:
                        p = params(a)
                        if p is not None:
                            plist = p
                            break
                d = None if ret is None or plist is None else '(' + plist + ')' + ret
                ref.update(kind='method', descriptor=d, expr=', '.join(args[2:5]))
            out.append(ref)
    return out


def javap(classes):
    result = subprocess.run(['javap', '-p', '-s', '-cp', str(GAME)] + sorted(classes), capture_output=True, text=True)
    members, current = {}, None
    for line in result.stdout.splitlines():
        m = re.match(r'^(?:[\w ]+ )?(?:class|interface) ([\w.$]+)', line)
        if m and not line.startswith(' '):
            current = m.group(1); members.setdefault(current, {}); continue
        if current is None:
            continue
        s = line.strip()
        if s.startswith('descriptor:'):
            members[current].setdefault(pending, set()).add(s.split(':', 1)[1].strip())
            continue
        if s.endswith(';') and not s.startswith('descriptor'):
            decl = s[:-1]
            if '(' in decl:
                pending = re.sub(r'.*\s', '', decl.split('(')[0])
            else:
                pending = decl.split('=')[0].split()[-1]
            if decl.startswith('static {}'):
                pending = '<clinit>'
    return members, result.returncode


def loader_order():
    out = subprocess.run(['javap', '-p', '-c', '-cp', str(GAME), 'bH'], capture_output=True, text=True).stdout
    found, current = {}, None
    for line in out.splitlines():
        m = re.match(r'^  (?:private |public )?static void ([ac])\(java\.io\.DataInputStream\);$', line)
        if m:
            current = m.group(1); found[current] = []; continue
        if current and re.match(r'^  \S.*\);$', line):
            current = None
        if current:
            r = re.search(r'Method java/io/DataInputStream\.(read\w+)', line)
            if r:
                found[current].append(r.group(1))
    return {k: ' '.join(v) for k, v in found.items()}


def self_test():
    """Negative fixtures: a wrong field type, a wrong method signature and a missing member must all be reported."""
    import tempfile
    global SOURCES
    with tempfile.TemporaryDirectory() as tmp:
        src = Path(tmp) / 'Fixture.java'
        src.write_text('class F{void x()throws Exception{get("aM","cz",long.class,ch);invoke("aM","f",void.class,null,new Class<?>[0]);'
                       'get("aM","noSuchField",int.class,ch);get("aM","cz",int.class,ch);}}', encoding='utf-8')
        saved, SOURCES = SOURCES, [src]
        global ROOT
        saved_root, ROOT = ROOT, Path(tmp)
        try:
            refs = references()
            members, _ = javap({r['owner'] for r in refs})
        finally:
            SOURCES, ROOT = saved, saved_root
    verdict = []
    for r in refs:
        found = members.get(r['owner'], {}).get(r['name'], set())
        verdict.append('MISSING' if not found else 'OK' if r['descriptor'] in found else 'MISMATCH')
    expected = ['MISMATCH', 'MISMATCH', 'MISSING', 'OK']
    print(('PASS' if verdict == expected else 'FAIL') + f' self-test wrong type / wrong signature / missing member / correct -> {verdict}')
    return 0 if verdict == expected else 1


def build_manifest(digest, checked):
    unique = sorted({
        (r['owner'], '<init>' if r['kind'] == 'method' and r['name'] == r['owner'].split('.')[-1] else r['name'], r['descriptor'], r['kind'])
        for r in checked
    })
    members = [{'owner': o, 'name': n, 'descriptor': d, 'kind': k} for o, n, d, k in unique]
    return json.dumps({'gameSha256': digest, 'members': members}, ensure_ascii=False, indent=2) + '\n'


def arg_value(flag):
    if flag not in sys.argv:
        return None
    idx = sys.argv.index(flag)
    if idx + 1 >= len(sys.argv):
        raise SystemExit(f'Missing path after {flag}')
    return Path(sys.argv[idx + 1])


def main():
    if '--self-test' in sys.argv:
        return self_test()
    as_json = '--json' in sys.argv
    emit_path = arg_value('--emit-manifest')
    check_path = arg_value('--check-manifest')
    digest = hashlib.sha256(GAME.read_bytes()).hexdigest()
    report = {'game_sha256': digest, 'pinned': digest == PINNED, 'checked': [], 'mismatch': [], 'unchecked': [], 'loaders': {}}
    if digest != PINNED:
        print('FAIL game.jar hash mismatch', digest); return 1
    refs = references()
    # Plan A: revive API and UI busy guard must remain explicitly pinned even if callers are refactored.
    for owner, name, desc, kind in [('bK', 'di', '()V', 'method'), ('a', 'e', 'Z', 'field')]:
        refs.append(dict(owner=owner, name=name, descriptor=desc, kind=kind, file='Plan A revive preflight', expr='pinned', line=0))
    # Plan B: native Auto 20 constructors (school 0 uses r(), school 1..6 uses r(int)).
    for desc in ('()V', '(I)V'):
        refs.append(dict(owner='r', name='r', descriptor=desc, kind='method', file='Plan B main quest constructor', expr='pinned', line=0))
    # In-memory observation wrappers and dynamic shop-array lookups are pinned even when literals move into a table.
    for name, desc in [('Q', '(I)V'), ('F', '(I)V'), ('b', '(III)V'), ('a', '(BIII)V')]:
        refs.append(dict(owner='bK', name=name, descriptor=desc, kind='method', file='ObservedPatch native wrappers', expr='pinned', line=0))
    for name in ['v','w','x','y','z','A','D','r','s','t','u','h','i','j','k','l','m','n','o','p','q','E','C','B','J']:
        refs.append(dict(owner='bP', name=name, descriptor='[LaT;', kind='field', file='LegacyInventory shop arrays', expr='pinned', line=0))
    refs.append(dict(owner='aM', name='eE', descriptor='I', kind='field', file='LegacyBridge stone level', expr='pinned', line=0))
    for owner, names in [('B', 'aq aw'), ('aM', 'bG bH bI bK bM bL bJ bN bY bR bP bQ bS bT bU bV')]:
        for name in names.split():
            refs.append(dict(owner=owner, name=name, descriptor='Z', kind='field', file='Plan C', expr='pinned', line=0))
    owners = {r['owner'] for r in refs}
    members, code = javap(owners)
    for r in refs:
        cls = members.get(r['owner'])
        if cls is None:
            r['problem'] = 'CLASS_NOT_FOUND'; report['mismatch'].append(r); continue
        found = cls.get(r['name'], set())
        if not found:
            r['problem'] = 'MEMBER_NOT_FOUND'; report['mismatch'].append(r); continue
        if r['descriptor'] is None:
            report['unchecked'].append(r); continue
        if r['kind'] == 'field' and r['descriptor'] == 'V':
            report['unchecked'].append(r); continue
        if r['descriptor'] in found:
            report['checked'].append(r)
        else:
            r['problem'] = 'DESCRIPTOR_MISMATCH'; r['available'] = sorted(found); report['mismatch'].append(r)
    order = loader_order()
    for key, expected in LOADERS.items():
        ok = order.get(key) == expected
        report['loaders']['bH.' + key] = 'PINNED' if ok else 'CHANGED'
        if not ok:
            report['mismatch'].append({'owner': 'bH', 'name': key, 'problem': 'LOADER_READ_ORDER_CHANGED', 'available': [order.get(key)]})
    unique = {(r['owner'], r['name'], r['descriptor']) for r in report['checked']}
    if report['mismatch'] or code != 0:
        if as_json:
            print(json.dumps(report, ensure_ascii=False, indent=1))
        else:
            for r in report['mismatch']:
                print(f"FAIL {r.get('problem')} {r.get('file', '')}:{r.get('line', '')} {r['owner']}.{r['name']} {r.get('descriptor', '')} available={r.get('available', [])}")
        return 1
    manifest_text = build_manifest(digest, report['checked'])
    if emit_path is not None:
        emit_path.parent.mkdir(parents=True, exist_ok=True)
        emit_path.write_text(manifest_text, encoding='utf-8')
        print(f"EMITTED {emit_path} ({len(unique)} distinct members)")
    if check_path is not None:
        if not check_path.is_file() or check_path.read_text(encoding='utf-8') != manifest_text:
            print(f"FAIL manifest mismatch: {check_path}")
            return 1
        print(f"PASS manifest matches ({len(unique)} distinct members): {check_path}")
    if emit_path is None and check_path is None:
        if as_json:
            print(json.dumps(report, ensure_ascii=False, indent=1))
        else:
            print(f"game.jar {digest[:12]}… pinned: {report['pinned']}")
            print(f"PASS {len(report['checked'])} references ({len(unique)} distinct members) match the pinned binary by descriptor")
            for name, state in report['loaders'].items():
                print(f"{'PASS' if state == 'PINNED' else 'FAIL'} loader {name}(DataInputStream) read order {state.lower()} (GameCatalog)")
            for r in report['unchecked']:
                print(f"UNCHECKED {r['file']}:{r['line']} {r['owner']}.{r['name']} type={r['expr']!r} (runtime LegacyAccess still matches by type)")
            print(f"TOTAL checked={len(report['checked'])} mismatch={len(report['mismatch'])} unchecked={len(report['unchecked'])}")
    return 0


if __name__ == '__main__':
    sys.exit(main())
