#!/usr/bin/env python3
"""Pure policy model for review/tests. Emits decisions; never controls a runtime."""
from dataclasses import dataclass

@dataclass
class ThermalPolicy:
    level: int = 0
    recovery_since: float | None = None
    last_time: float = -1
    stopped: bool = False
    recovery_hold_s: float = 120  # proposed experiment parameter, not calibrated target

    def update(self, now, thermal, *, low_power=False, suspended=False, base="interactive"):
        if now < self.last_time: raise ValueError("monotonic time required")
        if base not in ("interactive", "passive", "headless-macos"): raise ValueError("base mode")
        self.last_time = now
        severity = {"nominal": 0, "fair": 1, "serious": 2, "critical": 3}.get(thermal)
        if severity is None:
            # Missing sensor does not establish recovery; retain current restriction.
            self.recovery_since = None
        elif severity >= self.level:
            self.level = severity; self.recovery_since = None
        elif severity <= 1:
            if self.recovery_since is None: self.recovery_since = now
            if now - self.recovery_since >= self.recovery_hold_s:
                self.level -= 1; self.recovery_since = now
        else:
            self.recovery_since = None
        if self.level == 3: self.stopped = True
        if self.stopped: action = "safe-stop-latched"
        elif suspended: action = "ios-suspended"
        elif self.level >= 2: action = "thermal-protection"
        elif low_power: action = "low-power"
        elif self.level == 1: action = "defer-optional"
        else: action = base
        return {"action": action, "base": base, "thermal_level": self.level,
                "low_power": low_power, "suspended": suspended,
                "simulation_tick_change_allowed": False, "restart_requires_revalidation": self.stopped}

    def revalidate_restart(self, *, nominal, checkpoint_valid, explicit_request):
        if not (self.level == 0 and nominal and checkpoint_valid and explicit_request):
            return False
        self.stopped = False
        return True
