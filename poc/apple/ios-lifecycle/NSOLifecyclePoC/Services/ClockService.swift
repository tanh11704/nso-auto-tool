import Foundation

/// Provides wall-clock, monotonic continuous time, and system uptime measurements,
/// and detects suspension gaps where monotonic time advanced while active execution halted.
struct ClockSnapshot: Equatable {
    let wallDate: Date
    let monotonicSeconds: Double
    let systemUptimeSeconds: Double
}

final class ClockService {
    private let continuousClock = ContinuousClock()
    private let originInstant: ContinuousClock.Instant
    private let originWallDate: Date
    private let originUptime: TimeInterval

    init() {
        self.originInstant = continuousClock.now
        self.originWallDate = Date()
        self.originUptime = ProcessInfo.processInfo.systemUptime
    }

    func snapshot() -> ClockSnapshot {
        let elapsedDuration = originInstant.duration(to: continuousClock.now)
        let components = elapsedDuration.components
        let monotonicSec = Double(components.seconds) + Double(components.attoseconds) / 1e18
        return ClockSnapshot(
            wallDate: Date(),
            monotonicSeconds: monotonicSec,
            systemUptimeSeconds: ProcessInfo.processInfo.systemUptime
        )
    }

    var wallSecondsSinceLaunch: Double {
        Date().timeIntervalSince(originWallDate)
    }

    var uptimeSecondsSinceLaunch: Double {
        ProcessInfo.processInfo.systemUptime - originUptime
    }

    /// Evaluates whether a large monotonic gap occurred between two expected periodic heartbeats.
    /// Silence in logs is never treated as proof of execution; a gap exceeding `expectedInterval + tolerance`
    /// indicates process suspension or thread starvation.
    static func evaluateGap(
        previousMonotonic: Double,
        currentMonotonic: Double,
        expectedStepSeconds: Double,
        toleranceSeconds: Double = 1.5
    ) -> Double? {
        let delta = currentMonotonic - previousMonotonic
        let threshold = max(2.0, expectedStepSeconds + toleranceSeconds)
        if delta > threshold {
            return delta - expectedStepSeconds
        }
        return nil
    }
}
