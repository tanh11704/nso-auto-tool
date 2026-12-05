import Foundation

// System-level status only. This executable never changes device power settings.
let info = ProcessInfo.processInfo
let names = ["nominal", "fair", "serious", "critical"]
let raw = info.thermalState.rawValue
let result: [String: Any] = [
    "thermal_state": names.indices.contains(raw) ? names[raw] : "unknown",
    "low_power_mode": info.isLowPowerModeEnabled,
    "scope": "system",
    "physical_temperature_celsius": NSNull()
]
let data = try JSONSerialization.data(withJSONObject: result, options: [.sortedKeys])
print(String(decoding: data, as: UTF8.self))
