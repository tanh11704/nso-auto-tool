"""Đo CPU và FD của đúng các worker offline đang đo tải trên macOS."""
import json, pathlib, subprocess, sys, time
files = [f for arg in sys.argv[1:] for f in pathlib.Path(arg).glob('[0-9][0-9]/worker.json')]
while files:
    for f in files.copy():
        if not f.exists():
            files.remove(f)
            continue
        pid = str(int(json.loads(f.read_text())['pid']))
        cpu = subprocess.run(['ps','-p',pid,'-o','%cpu='],capture_output=True,text=True)
        if cpu.returncode:
            files.remove(f)
            continue
        fds = subprocess.run(['lsof','-nP','-a','-p',pid,'-Ff'],capture_output=True,text=True)
        count = sum(x.startswith('f') and x[1:].isdigit() for x in fds.stdout.splitlines())
        print(f.parents[1].name,f.parent.name,round(time.time()),cpu.stdout.strip(),count,flush=True)
    if files:
        time.sleep(30)
