import Foundation
import os.signpost

// Reference component for the iOS PoC owner to adopt; not wired into their app.
// Target iOS 12+; MetricKit/XCTest setup remains in the profiling guide.
final class EnergyInstrumentation {
    private let log = OSLog(subsystem: "nso.energy.poc", category: .pointsOfInterest)
    private var tokens: [NSObjectProtocol] = []
    private var active: [OSSignpostID] = []
    var onState: ((ProcessInfo.ThermalState, Bool) -> Void)?

    func start() {
        guard tokens.isEmpty else { return }
        let info = ProcessInfo.processInfo
        _ = info.thermalState // Access before registering thermal notification.
        for name in [ProcessInfo.thermalStateDidChangeNotification, .NSProcessInfoPowerStateDidChange] {
            tokens.append(NotificationCenter.default.addObserver(forName: name, object: nil, queue: .main) { [weak self] _ in
                self?.onState?(info.thermalState, info.isLowPowerModeEnabled)
            })
        }
        onState?(info.thermalState, info.isLowPowerModeEnabled)
    }

    // Call these on one owner queue; IDs allow Instruments to match intervals correctly.
    func beginUsefulBatch() -> OSSignpostID {
        let id = OSSignpostID(log: log)
        active.append(id)
        os_signpost(.begin, log: log, name: "UsefulBatch", signpostID: id)
        return id
    }

    func endUsefulBatch(_ id: OSSignpostID, operations: Int) {
        guard let index = active.firstIndex(of: id) else { return }
        active.remove(at: index)
        os_signpost(.end, log: log, name: "UsefulBatch", signpostID: id, "operations=%d", operations)
    }

    func stop() {
        for token in tokens { NotificationCenter.default.removeObserver(token) }
        tokens.removeAll()
        for id in active { os_signpost(.end, log: log, name: "UsefulBatch", signpostID: id, "cancelled=1") }
        active.removeAll()
    }
    deinit { stop() }
}
