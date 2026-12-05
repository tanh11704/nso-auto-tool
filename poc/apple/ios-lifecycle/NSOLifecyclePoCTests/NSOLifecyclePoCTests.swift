import XCTest
@testable import NSOLifecyclePoC

final class NSOLifecyclePoCTests: XCTestCase {
    func testSuspensionGapEvaluationDetectsGapAboveThreshold() {
        XCTAssertNil(ClockService.evaluateGap(previousMonotonic: 10.0, currentMonotonic: 10.5, expectedStepSeconds: 0.5))
        let gap = ClockService.evaluateGap(previousMonotonic: 10.0, currentMonotonic: 25.5, expectedStepSeconds: 0.5)
        XCTAssertNotNil(gap)
        XCTAssertEqual(gap ?? 0, 15.0, accuracy: 0.001)
    }

    func testCheckpointStoreAtomicSaveLoadAndArchive() throws {
        let tempDir = FileManager.default.temporaryDirectory.appendingPathComponent("nso_cp_\(UUID().uuidString)", isDirectory: true)
        defer { try? FileManager.default.removeItem(at: tempDir) }

        let store = CheckpointStore(baseDirectory: tempDir)
        let record = CheckpointRecord(
            id: UUID(),
            mode: .eventDriven,
            completedUnits: 7,
            totalUnits: 20,
            accumulatedExecutionSeconds: 3.5,
            wallClockStartedAt: Date(),
            lastUpdatedAt: Date(),
            status: .pausedByBackground,
            lastLifecyclePhase: "background",
            lastThermalState: "nominal",
            lowPowerModeEnabled: false,
            notes: "unit-test",
            suspensionGapsObserved: 1,
            totalSuspensionGapSeconds: 12.0
        )

        try store.save(record)
        let loaded = store.load()
        XCTAssertEqual(loaded?.id, record.id)
        XCTAssertEqual(loaded?.completedUnits, 7)
        XCTAssertEqual(loaded?.status, .pausedByBackground)

        store.archiveToHistory(record)
        XCTAssertEqual(store.loadHistory().count, 1)

        try store.clearActive()
        XCTAssertNil(store.load())
    }

    func testBoundedCPUBurstIsDeterministicAndBounded() {
        let a = WorkloadRunner.executeBoundedCPUBurst(iterations: 10_000)
        let b = WorkloadRunner.executeBoundedCPUBurst(iterations: 10_000)
        XCTAssertEqual(a, b)
        XCTAssertNotEqual(a, 0)
    }

    @MainActor
    func testEventLoggerPersistsAndReloadsJSONL() {
        let tempDir = FileManager.default.temporaryDirectory.appendingPathComponent("nso_log_\(UUID().uuidString)", isDirectory: true)
        defer { try? FileManager.default.removeItem(at: tempDir) }

        let clock = ClockService()
        let logger1 = EventLogger(clockService: clock, baseDirectory: tempDir)
        logger1.log(
            category: "Test",
            message: "Persisted event",
            appState: "active",
            thermalState: "nominal",
            lowPowerMode: false
        )
        XCTAssertEqual(logger1.entries.count, 1)

        let logger2 = EventLogger(clockService: clock, baseDirectory: tempDir)
        XCTAssertEqual(logger2.entries.count, 1)
        XCTAssertEqual(logger2.entries.first?.message, "Persisted event")
    }
}
