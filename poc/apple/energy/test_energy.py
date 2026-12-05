#!/usr/bin/env python3
"""Independent correctness/failure tests, never a live game test."""
import json
import subprocess
import resource
import os
import time
import unittest
from measure import ROOT, process_snapshot
from policy import ThermalPolicy
from run_bench import MODES, stats

class EnergyTests(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        (ROOT / "build").mkdir(exist_ok=True)
        subprocess.run(["javac", "--release", "17", "-d", str(ROOT / "build"), str(ROOT / "src/EnergyHarness.java")], check=True)

    def test_same_work_under_backpressure(self):
        checksums = set()
        for mode in MODES:
            # capacity=1, burst=4 forces producer/consumer contention; checks FIFO, loss, duplicates.
            result = subprocess.run(["java", "-Xms32m", "-Xmx128m", "-cp", str(ROOT / "build"),
                "EnergyHarness", mode, "12", "5", "4", "100", "1", "0"], capture_output=True, text=True, timeout=10, check=True)
            row = json.loads(result.stdout)
            self.assertTrue(row["correct"]); self.assertEqual(row["useful_operations"], 12)
            self.assertEqual([v[0] for v in row["timeline"]], list(range(12)))
            self.assertEqual(row["rendered_frames"], 12 if mode == "render" else 0)
            self.assertIsNone(row["os_timer_wakeups"]); checksums.add(row["checksum"])
        self.assertEqual(len(checksums), 1)

    def test_unbounded_rejected(self):
        result = subprocess.run(["java", "-cp", str(ROOT / "build"), "EnergyHarness", "busy",
            "5001", "1", "1", "1", "1", "0"], capture_output=True, timeout=10)
        self.assertNotEqual(result.returncode, 0)

    def test_missing_is_not_zero(self):
        self.assertIsNone(stats([None, None])); self.assertIsNone(stats([1])["stdev"])
        self.assertFalse(process_snapshot(2147483647)["available"])

    def test_mach_cpu_units_against_getrusage(self):
        a = process_snapshot(os.getpid())
        if not a["available"]: self.skipTest("libproc unavailable")
        r0 = resource.getrusage(resource.RUSAGE_SELF)
        until = time.monotonic() + .03
        while time.monotonic() < until: pass
        r1 = resource.getrusage(resource.RUSAGE_SELF)
        b = process_snapshot(os.getpid())
        cpu = (r1.ru_utime + r1.ru_stime) - (r0.ru_utime + r0.ru_stime)
        self.assertAlmostEqual(b["cpu_seconds"] - a["cpu_seconds"], cpu, delta=.01)

    def test_thermal_hysteresis_and_stop(self):
        p = ThermalPolicy()
        self.assertEqual(p.update(0, "serious")["action"], "thermal-protection")
        p.update(1, "nominal"); self.assertEqual(p.update(120, "nominal")["thermal_level"], 2)
        self.assertEqual(p.update(121, "nominal")["thermal_level"], 1)
        p.update(122, "serious"); p.update(123, "nominal"); p.update(200, "unknown")
        self.assertEqual(p.update(244, "nominal")["thermal_level"], 2)
        self.assertEqual(p.update(245, "critical")["action"], "safe-stop-latched")
        self.assertFalse(p.revalidate_restart(nominal=True, checkpoint_valid=True, explicit_request=True))
        for now in (246, 366, 486, 606): p.update(now, "nominal")
        self.assertTrue(p.revalidate_restart(nominal=True, checkpoint_valid=True, explicit_request=True))
        self.assertEqual(p.update(607, "nominal", low_power=True)["action"], "low-power")
        self.assertEqual(p.update(608, "nominal", low_power=True, suspended=True)["action"], "ios-suspended")
        with self.assertRaises(ValueError): p.update(600, "nominal")

if __name__ == "__main__": unittest.main()
