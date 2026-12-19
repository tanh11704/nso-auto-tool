"""Đối chiếu tĩnh website với NativeApp và profile mặc định."""
import argparse
import ast
import json
import re
import subprocess
from pathlib import Path

root = Path(__file__).resolve().parents[1]
farm = root / 'poc/farm'
src = farm / 'src/nso/farm'
app = (farm / 'resources/farm/app.js').read_text()
native = (src / 'NativeApp.java').read_text()
bridge = (src / 'LegacyBridge.java').read_text()
policy = (src / 'FarmPolicy.java').read_text()
target = root / 'docs/roadmap/review-2026-12/I-doi-chieu-website.md'


def extract(pattern, source):
    return re.search(pattern, source, re.S).group(1)


def fields(data, prefix=''):
    for key, value in data.items():
        path = prefix + key
        if isinstance(value, dict) and value:
            yield from fields(value, path + '.')
        else:
            yield path


def report():
    tabs = ast.literal_eval(extract(r'const tabs=(.*?);', app))
    groups = ast.literal_eval(extract(r'const featureGroups=(.*?);', app))
    editors = json.loads(extract(r'const nativeEditors=(.*?);', app))
    client_groups = ast.literal_eval(extract(r'const clientGroups=(.*?);', app))
    client = {key: name for name, ids in client_groups for key in ids}
    if set(client) != {key for key, tab in editors.items() if not tab and key != 'game'}:
        raise ValueError('Thiếu nhóm cài đặt client')
    entries = re.findall(r'entry\("([^"]+)","([^"]+)"\)', native)
    grouped = [item for _, items in groups for item in items]
    if sorted(grouped) != sorted(tabs) or len(set(tabs)) != len(tabs):
        raise ValueError('Tab trùng hoặc thiếu nhóm')
    if sorted(editors) != sorted(key for key, _ in entries) or set(editors.values()) - set(tabs) - {''}:
        raise ValueError('Sai đối chiếu NativeApp')
    defaults = json.loads(extract('"""(.*?)"""', (src / 'Profiles.java').read_text()).replace('%s', '01'))
    rendered = json.loads(subprocess.check_output(['node', str(farm / 'tests/UIProfilePaths.js'), '--json']))
    keys = sorted(fields(defaults))
    extra = set(rendered) - set(keys)
    if extra:
        raise ValueError(f'Web có trường ngoài profile mặc định: {sorted(extra)}')
    flags = json.loads('[' + extract(r'AUTO_FLAGS=List.of\((.*?)\)', native) + ']')
    names = ['HP', 'MP', 'Thức ăn', 'Kỹ năng hỗ trợ'] + json.loads(
        '[' + extract(r'names.addAll\(List.of\((.*?)\)\)', native) + ']')
    if len(names) != len(flags):
        raise ValueError('Thiếu tên công tắc')
    lines = ['# I — Đối chiếu website', '',
             'Tạo lại bằng `python3 tooling/audit_web_mapping.py --write`. Đây là kiểm tra mã nguồn. '
             'Cần xác nhận hành vi trong game riêng cho từng server.', '',
             f'## {len(entries)} mục NativeApp và {len(tabs)} tab web', '',
             'Tab gần nhất có thể chỉ hỗ trợ một phần. Cài đặt client cần ô đang chạy và quyền điều khiển app.', '',
             '| ID | Menu client | Nơi thao tác gần nhất |', '|---|---|---|']
    for key, name in entries:
        where = editors[key] or ('Xem game' if key == 'game' else 'Cài đặt client → ' + client[key])
        lines.append(f'| {key} | {name} | {where} |')
    lines += ['', f'## {len(flags)} công tắc của NativeApp.automation', '',
              'Bốn tên đầu được diễn giải theo LegacyBridge. Các hàng ghi qua profile có thể phụ thuộc vai trò và bộ lọc.', '',
              '| aM | Chức năng | Khi áp dụng profile |', '|---|---|---|']
    loot = dict(re.findall(r'"(\w+)","(\w+)"', extract(r'GROUPS=Map.of\((.*?)\)', policy)))
    for flag, name in zip(flags, names):
        write = re.search(r'writes.put\("aM\.' + flag + r'",(.*?)\);', bridge)
        if flag in loot.values():
            status = 'loot.' + next(k for k, v in loot.items() if v == flag)
        elif write:
            status = 'Tắt cờ gốc' if write[1] == 'false' else 'LegacyBridge ghi theo cấu hình'
        else:
            status = 'Chưa thấy ghi trực tiếp trong LegacyBridge'
        lines.append(f'| {flag} | {name} | {status} |')
    lines += ['', '## Giới hạn đối chiếu desktop', '',
              'FarmMenu và DayMenu có các chức năng tương ứng ở nhóm Farm và Hoạt động. '
              'Nhặt đá, luyện đá theo client PC và đập đồ có cấu hình riêng. Lộ trình theo vũ khí của StoneRoute vẫn chỉ có trên desktop. '
              'Dữ liệu cấp quái chỉ phản ánh mẫu đã thấy. Chưa kiểm chứng toàn bộ menu desktop.', '',
              f'## {len(keys)} đường dẫn mặc định trong Profiles', '',
              'Đối chiếu data-path khi dựng giao diện cho cả hai vai trò bằng UIProfilePaths.js và ghi chú thủ công cho các trường đặc biệt. '
              'Có chuỗi chưa chứng minh có ô chỉnh sửa hoặc thao tác thành công.', '',
              '| Đường dẫn | Tab hoặc bằng chứng tĩnh |', '|---|---|']
    # Custom widgets and internal fields do not always have a single data-path.
    notes = {
        'account.passwordRef': 'Tham chiếu mật khẩu nội bộ',
        'slot': 'Mã ô nhân vật',
        'schemaVersion': 'Phiên bản cấu hình nội bộ',
        'owner': 'Phân quyền tài khoản',
        'buff.idleGrindRange': 'Đánh khi rảnh chưa hỗ trợ',
        'buff.targetSlot': 'Trường đơn cũ, cần kiểm tra chuyển đổi',
        'buff.targetSlots': 'Nhóm / Buff · targetCheckboxes',
        'buff.perTarget': 'Nhóm / Buff · cấu hình từng mục tiêu',
        'buff.skills': 'Nhóm / Buff · danh sách kỹ năng',
        'buff.selfSkills': 'Nhóm / Buff · buff bản thân',
        'combat.books': 'Lên cấp · danh sách sách',
        'combat.skillBar': 'Lên cấp · chọn kỹ năng',
        'forge.itemKinds': 'Đập đồ · loại trang bị',
        'limits.restWindows': 'Giới hạn · khung giờ nghỉ',
        'progression.bands': 'Lên cấp · khung cấp',
        'schedule.generated': 'Lịch tạo tự động',
        'schedule.items': 'Lịch ngày · từng mục',
        'schedule.legacy': 'Lịch ngày · dùng giờ trong từng tab',
        'loot.filter': 'Nhặt / Lọc · chọn theo ID',
    }
    for field in ('keep', 'sellIds', 'storeIds', 'dropIds'):
        notes['inventory.' + field] = 'Nhặt / Lọc · dọn hành trang'
    for key in keys:
        found = bool(re.search(r"""['"]""" + re.escape(key) + r"""['"]""", app))
        evidence = rendered.get(key) or notes.get(key) or ('Có chuỗi trong app.js' if found else 'Cần rà thêm')
        lines.append(f'| `{key}` | {evidence} |')
    return '\n'.join(lines) + '\n'


if __name__ == '__main__':
    parser = argparse.ArgumentParser()
    mode = parser.add_mutually_exclusive_group(required=True)
    mode.add_argument('--write', action='store_true')
    mode.add_argument('--check', action='store_true')
    args = parser.parse_args()
    result = report()
    if args.write:
        target.write_text(result)
    elif result != target.read_text():
        raise SystemExit('Bảng mapping web đã cũ. Kiểm tra thay đổi rồi chạy --write.')
    print('PASS web mapping')
