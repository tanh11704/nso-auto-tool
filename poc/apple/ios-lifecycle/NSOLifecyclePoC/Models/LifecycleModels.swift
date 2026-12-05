import Foundation
import SwiftUI

enum WorkloadMode: String, Codable, CaseIterable, Identifiable {
    case cpuBounded = "cpu_bounded"
    case eventDriven = "event_driven"

    var id: String { rawValue }

    var displayName: String {
        switch self {
        case .cpuBounded: return "Bounded CPU"
        case .eventDriven: return "Event-Driven Steps"
        }
    }
}

enum WorkloadStatus: String, Codable {
    case idle
    case running
    case pausedByBackground = "paused_by_background"
    case expired
    case cancelled
    case completed
    case throttled
}

struct WorkloadConfiguration: Codable, Equatable {
    var mode: WorkloadMode = .eventDriven
    var totalUnits: Int = 20
    var stepIntervalMs: Int = 500
    var cpuWorkIterationsPerUnit: Int = 250_000
    var maxDurationSeconds: Double = 45.0
    var pauseOnBackground: Bool = false
    var useBeginBackgroundTaskOnBackground: Bool = true
    var throttleOnThermalPressure: Bool = true
    var throttleOnLowPowerMode: Bool = true
}

struct CheckpointRecord: Codable, Equatable, Identifiable {
    var id: UUID
    var mode: WorkloadMode
    var completedUnits: Int
    var totalUnits: Int
    var accumulatedExecutionSeconds: Double
    var wallClockStartedAt: Date
    var lastUpdatedAt: Date
    var status: WorkloadStatus
    var lastLifecyclePhase: String
    var lastThermalState: String
    var lowPowerModeEnabled: Bool
    var notes: String
    var suspensionGapsObserved: Int
    var totalSuspensionGapSeconds: Double

    var progressFraction: Double {
        guard totalUnits > 0 else { return 0 }
        return min(1.0, Double(completedUnits) / Double(totalUnits))
    }
}

struct LifecycleEventEntry: Codable, Identifiable, Equatable {
    var id: UUID
    var wallTimestamp: Date
    var monotonicSeconds: Double
    var uptimeSeconds: Double
    var category: String
    var message: String
    var appState: String
    var thermalState: String
    var lowPowerMode: Bool
}

struct SuspensionGap: Codable, Identifiable, Equatable {
    var id: UUID
    var detectedAt: Date
    var monotonicDeltaSeconds: Double
    var executionDeltaSeconds: Double
    var inferredSuspendedSeconds: Double
}

enum ThermalLevel: String, Codable {
    case nominal
    case fair
    case serious
    case critical
    case unknown

    init(from state: ProcessInfo.ThermalState) {
        switch state {
        case .nominal: self = .nominal
        case .fair: self = .fair
        case .serious: self = .serious
        case .critical: self = .critical
        @unknown default: self = .unknown
        }
    }

    var color: Color {
        switch self {
        case .nominal: return .green
        case .fair: return .yellow
        case .serious: return .orange
        case .critical: return .red
        case .unknown: return .gray
        }
    }
}
