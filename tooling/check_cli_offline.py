#!/usr/bin/env python3
"""Offline CLI evidence. Never loads game.jar or invokes the game entry point."""
import hashlib
import json
import os
from pathlib import Path
import struct
import subprocess
import tempfile
import zipfile

ROOT = Path(__file__).resolve().parents[1]
CLI = ROOT / 'NSO-CLI'
HARNESS = r'''
import java.lang.reflect.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.List;
public final class ParserProbe {
  static void check(boolean ok) { if (!ok) throw new AssertionError(); }
  public static void main(String[] args) throws Exception {
    Class<?> cli = Class.forName("NsoCli", false, ParserProbe.class.getClassLoader());
    Method millis = cli.getDeclaredMethod("parseMillis", String.class);
    millis.setAccessible(true);
    check(((Long)millis.invoke(null,"0")) == 0L);
    check(((Long)millis.invoke(null,"100")) == 100L);
    for (String invalid : new String[]{"-1", "9223372036854775808"}) {
      try { millis.invoke(null, invalid); throw new AssertionError(); }
      catch (InvocationTargetException e) { check(e.getCause() instanceof IllegalArgumentException); }
    }
    Method read = cli.getDeclaredMethod("readScript", Path.class);
    read.setAccessible(true);
    Path script = Paths.get(args[0]);
    Files.write(script, "\uFEFFwait 0 # comment\nquit\ninvalid after quit\n".getBytes(StandardCharsets.UTF_8));
    check(((List<?>)read.invoke(null,script)).size() == 2);
    Files.write(script, "wait -1\n".getBytes(StandardCharsets.UTF_8));
    try { read.invoke(null,script); throw new AssertionError(); }
    catch(InvocationTargetException e) {
      check(e.getCause() instanceof IllegalArgumentException);
      check(e.getCause().getMessage().contains("dòng 1"));
    }
    System.out.println("PASS parser 6 assertions");
  }
}
'''

def run(args, *, timeout=30):
    return subprocess.run([str(a) for a in args], cwd=ROOT, text=True,
                          capture_output=True, timeout=timeout, check=False)

def require(result, label):
    if result.returncode:
        raise RuntimeError(label + ': exit ' + str(result.returncode))
    return result

def main():
    report = {'schemaVersion': 1, 'mode': 'offline-no-game-startup', 'checks': {}}
    try:
        for name in ('java', 'javac'):
            result = require(run([name, '-version']), name)
            report[name] = (result.stderr or result.stdout).splitlines()[0]
        emulator = CLI / 'lib/MICRO_NST.jar'
        packaged = CLI / 'lib/nso-cli.jar'
        with tempfile.TemporaryDirectory(prefix='nso-cli-check-') as tmp:
            temp = Path(tmp)
            compiled = temp / 'compiled'
            probe = temp / 'probe'
            compiled.mkdir()
            probe.mkdir()
            result = require(run(['javac', '-proc:none', '-encoding', 'UTF-8', '--release', '8',
                                  '-cp', emulator, '-d', compiled, CLI / 'src/NsoCli.java']), 'compile')
            report['checks']['compile'] = 'PASS'
            report['compileWarnings'] = result.stderr.count('warning:')
            original = require(run(['javap', '-p', '-c', '-classpath', packaged, 'NsoCli']), 'packaged javap')
            rebuilt = require(run(['javap', '-p', '-c', '-classpath', compiled, 'NsoCli']), 'rebuilt javap')
            if original.stdout != rebuilt.stdout:
                raise RuntimeError('NsoCli main class disassembly mismatch')
            report['checks']['mainClassDisassemblyParity'] = 'PASS'
            harness = temp / 'ParserProbe.java'
            harness.write_text(HARNESS, encoding='utf-8')
            require(run(['javac', '-proc:none', '-encoding', 'UTF-8', '-d', probe, harness]), 'probe compile')
            for name, target in [('packaged', packaged), ('rebuilt', compiled)]:
                cp = os.pathsep.join(map(str, [probe, target, emulator]))
                # game.jar is deliberately absent from the classpath; --help returns before any input is read.
                help_result = require(run(['java', '-Djava.awt.headless=true', '-cp', cp,
                                           'NsoCli', 'not-opened-game.jar', '--help']), name + ' help')
                if 'press' not in help_result.stdout or 'quit' not in help_result.stdout:
                    raise RuntimeError(name + ' help contract mismatch')
                report['checks'][name + 'Help'] = 'PASS'
                parsed = require(run(['java', '-Djava.awt.headless=true', '-cp', cp,
                                      'ParserProbe', temp / (name + '.nso')]), name + ' parser')
                if parsed.stdout.strip() != 'PASS parser 6 assertions':
                    raise RuntimeError(name + ' parser output mismatch')
                report['checks'][name + 'Parser'] = 'PASS'
        with zipfile.ZipFile(packaged) as archive:
            report['packagedClassMajor'] = struct.unpack('>H', archive.read('NsoCli.class')[6:8])[0]
        report['packagedCliSha256'] = hashlib.sha256(packaged.read_bytes()).hexdigest()
        report['verdict'] = 'PASS'
    except (OSError, RuntimeError, subprocess.TimeoutExpired, zipfile.BadZipFile) as error:
        # Suppress captured process output and paths; it may contain local configuration.
        report['verdict'] = 'FAIL'
        report['errorType'] = type(error).__name__
    print(json.dumps(report, ensure_ascii=False, indent=2))
    return 0 if report['verdict'] == 'PASS' else 1

if __name__ == '__main__':
    raise SystemExit(main())
