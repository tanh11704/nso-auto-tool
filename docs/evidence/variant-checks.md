# Variant checks — bằng chứng offline

Ngày kiểm tra: 2026-11-30 (Asia/Ho_Chi_Minh). Không chạy game, không kết nối mạng, không thay source. Output dưới đây không chứa config/credentials.

## Môi trường
```text
javac 21.0.13
```

## Syntax probes

Mỗi lệnh dưới dùng `tempfile.TemporaryDirectory(prefix="nso-build-audit-")` làm output; thư mục tự dọn sau kiểm tra. `-proc:none` không chạy annotation processor. Đây là syntax probe entry, không phải full dependency build.

```sh
javac -proc:none -Xmaxerrs 3 -d <temporary-directory> legacy/NST_APK_V1/game/nso/GameMidlet.java
```
```text
exit_code=1
legacy/NST_APK_V1/game/nso/GameMidlet.java:22: error: illegal start of expression
      .y.ao();
      ^
legacy/NST_APK_V1/game/nso/GameMidlet.java:23: error: illegal start of expression
      .cj.a = new .cj();
      ^
legacy/NST_APK_V1/game/nso/GameMidlet.java:23: error: <identifier> expected
      .cj.a = new .cj();
                 ^
3 errors
only showing the first 3 errors, of 21 total; use -Xmaxerrs if you would like to see more
```

```sh
javac -proc:none -Xmaxerrs 3 -d <temporary-directory> legacy/NST_PC_V1/game/nso/GameMidlet.java
```
```text
exit_code=1
legacy/NST_PC_V1/game/nso/GameMidlet.java:22: error: illegal start of expression
      .y.ao();
      ^
legacy/NST_PC_V1/game/nso/GameMidlet.java:23: error: illegal start of expression
      .cj.a = new .cj();
      ^
legacy/NST_PC_V1/game/nso/GameMidlet.java:23: error: <identifier> expected
      .cj.a = new .cj();
                 ^
3 errors
only showing the first 3 errors, of 21 total; use -Xmaxerrs if you would like to see more
```

```sh
javac -proc:none -Xmaxerrs 3 -d <temporary-directory> legacy/NST_X1/game/nso/GameMidlet.java
```
```text
exit_code=1
legacy/NST_X1/game/nso/GameMidlet.java:22: error: illegal start of expression
      .y.ap();
      ^
legacy/NST_X1/game/nso/GameMidlet.java:23: error: illegal start of expression
      .ci.a = new .ci();
      ^
legacy/NST_X1/game/nso/GameMidlet.java:23: error: <identifier> expected
      .ci.a = new .ci();
                 ^
3 errors
only showing the first 3 errors, of 21 total; use -Xmaxerrs if you would like to see more
```

## Archive comparison

Lệnh tái lập (Python standard library, chỉ đọc):
```python
import zipfile, io, struct, collections, hashlib
from pathlib import Path
with zipfile.ZipFile('legacy/NST_APK_V1.apk') as apk:
    embedded = apk.read('assets/game.jar')
cli = Path('NSO-CLI/lib/game.jar').read_bytes()
print('APK embedded == CLI game:', embedded == cli)
for name, raw in [('APK embedded game', embedded), ('CLI game', cli),
                  ('X1 game', Path('legacy/NST_X1.jar').read_bytes())]:
    with zipfile.ZipFile(io.BytesIO(raw)) as archive:
        versions = collections.Counter(struct.unpack('>H', archive.read(n)[6:8])[0]
            for n in archive.namelist() if n.endswith('.class'))
        print(name, 'sha256', hashlib.sha256(raw).hexdigest(),
              'entries', len(archive.namelist()), 'class_major_versions', dict(versions))
for left, right in [('NST_APK_V1', 'NST_PC_V1'), ('NST_X1', 'NST_PC_V1')]:
    def sources(project):
        root = Path('legacy') / project / 'game'
        return {p.relative_to(root).as_posix(): p.read_bytes() for p in root.rglob('*.java')}
    a, b = sources(left), sources(right)
    common = a.keys() & b.keys()
    print(left, right, 'same_relative_paths', len(common),
          'byte_identical_sources', sum(a[k] == b[k] for k in common))
```

Kết quả thực tế:
```text
APK embedded == CLI game: False
APK embedded game sha256 06dbfc29aec868f4da719a69fe24032a081199328307fdd1570b7ce200c88c86 entries 534 class_major_versions {52: 193}
CLI game sha256 aaf40eba6793fd1ad23c0acf81e73cd7b2fc5eca98ecc85b1a3677c06057d3de entries 534 class_major_versions {52: 193}
X1 game sha256 990eec91849372df93a9b845502baf13ab761c11bd8c1c6d2247a4831fc50acc entries 534 class_major_versions {52: 193}
NST_APK_V1 NST_PC_V1 same_relative_paths 192 byte_identical_sources 12
NST_X1 NST_PC_V1 same_relative_paths 191 byte_identical_sources 1
```

Không suy ra semantic parity từ byte equality/difference. Manifest main attributes và native entries tái lập bằng `python3 tooling/audit_snapshot.py`; không xuất per-entry manifest digests. Xem [build report](../discovery/buildability-report.md) và [cross-version](../reverse-engineering/cross-version-comparison.md).
