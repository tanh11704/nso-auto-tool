import Combine
import Foundation
import UIKit

@MainActor
final class WorkloadRunner: ObservableObject {
    @Published var config = WorkloadConfiguration()
    @Published private(set) var status: WorkloadStatus = .idle
    @Published private(set) var currentRunID: UUID?
    @Published private(set) var completedUnits: Int = 0
    @Published private(set) var wallElapsedSeconds: Double = 0
    @Published private(set) var monotonicElapsedSeconds: Double = 0
    @Published private(set) var accumulatedExecutionSeconds: Double = 0
    @Published private(set) var suspensionGaps: [SuspensionGap] = []
    @Published private(set) var restoredCheckpoint: CheckpointRecord?
    @Published private(set) var activeBackgroundTaskID: UIBackgroundTaskIdentifier = .invalid
    @Published private(set) var expirationTestActive: Bool = false
    @Published private(set) var lastExpirationTime: Date?
    @Published var sessionNote: String = "NSO iOS Lifecycle PoC Run"

    private let clockService: ClockService
    private let checkpointStore: CheckpointStore
    private let logger: EventLogger
    private let envMonitor: SystemEnvironmentMonitor

    private var runTask: Task<Void, Never>?
    private var uiClockTimer: Timer?
    private var runStartWall: Date?
    private var runStartMonotonic: Double = 0
    private var lastStepMonotonic: Double?
    private var accumulatedBaseExecution: Double = 0

    init(
        clockService: ClockService,
        checkpointStore: CheckpointStore,
        logger: EventLogger,
        envMonitor: SystemEnvironmentMonitor
    ) {
        self.clockService = clockService
        self.checkpointStore = checkpointStore
        self.logger = logger
        self.envMonitor = envMonitor

        self.restoredCheckpoint = checkpointStore.load()

        envMonitor.onEnteringBackground = { [weak self] in
            self?.handleEnteredBackground()
        }
        envMonitor.onEnteringForeground = { [weak self] in
            self?.handleEnteredForeground()
        }
        envMonitor.onWillTerminate = { [weak self] in
            self?.flushCheckpoint(statusOverride: nil, reason: "willTerminate")
        }
    }

    func startNewRun() {
        stopInternal(newStatus: .cancelled, reason: "Replaced by new run")
        let snap = clockService.snapshot()
        currentRunID = UUID()
        completedUnits = 0
        accumulatedBaseExecution = 0
        accumulatedExecutionSeconds = 0
        wallElapsedSeconds = 0
        monotonicElapsedSeconds = 0
        suspensionGaps = []
        runStartWall = snap.wallDate
        runStartMonotonic = snap.monotonicSeconds
        lastStepMonotonic = snap.monotonicSeconds
        status = .running

        log("Workload", "Started \(config.mode.displayName) run (totalUnits=\(config.totalUnits), maxDuration=\(Int(config.maxDurationSeconds))s)")
        flushCheckpoint(statusOverride: .running, reason: "run_started")
        launchLoop()
    }

    func resumeFromRestoredCheckpoint() {
        guard let cp = restoredCheckpoint ?? checkpointStore.load() else { return }
        stopInternal(newStatus: .cancelled, reason: "Replaced by checkpoint resume")
        config.mode = cp.mode
        config.totalUnits = cp.totalUnits
        currentRunID = cp.id
        completedUnits = cp.completedUnits
        accumulatedBaseExecution = cp.accumulatedExecutionSeconds
        accumulatedExecutionSeconds = cp.accumulatedExecutionSeconds
        sessionNote = cp.notes

        let snap = clockService.snapshot()
        runStartWall = cp.wallClockStartedAt
        runStartMonotonic = snap.monotonicSeconds
        lastStepMonotonic = snap.monotonicSeconds
        status = .running

        log("Checkpoint", "Resumed run \(cp.id.uuidString.prefix(8)) at unit \(completedUnits)/\(config.totalUnits)")
        launchLoop()
    }

    func stopAndCancel() {
        guard status == .running || status == .pausedByBackground || status == .throttled else { return }
        stopInternal(newStatus: .cancelled, reason: "User cancelled")
    }

    func clearSavedCheckpoint() {
        try? checkpointStore.clearActive()
        restoredCheckpoint = nil
        log("Checkpoint", "Cleared active checkpoint")
    }

    func reloadCheckpointFromDisk() {
        restoredCheckpoint = checkpointStore.load()
    }

    /// Starts a UIApplication background task extension explicitly to observe backgroundTimeRemaining and expirationHandler.
    func startUIApplicationBackgroundTaskTest() {
        endActiveUIApplicationBackgroundTask(reason: "Restarted manually")
        expirationTestActive = true
        let startSnap = clockService.snapshot()

        let taskID = UIApplication.shared.beginBackgroundTask(withName: "NSO-Expiration-Probe") { [weak self] in
            Task { @MainActor [weak self] in
                guard let self else { return }
                let endSnap = self.clockService.snapshot()
                let elapsed = endSnap.monotonicSeconds - startSnap.monotonicSeconds
                self.lastExpirationTime = endSnap.wallDate
                self.expirationTestActive = false
                self.log("Expiration", "UIApplication expirationHandler fired after \(String(format: "%.2f", elapsed))s monotonic")
                self.flushCheckpoint(statusOverride: self.status == .running ? .expired : nil, reason: "uiapplication_expiration")
                if self.status == .running {
                    self.runTask?.cancel()
                    self.runTask = nil
                    self.status = .expired
                }
                self.endActiveUIApplicationBackgroundTask(reason: "expirationHandler")
            }
        }

        activeBackgroundTaskID = taskID
        envMonitor.refreshBackgroundTimeRemaining()
        if taskID == .invalid {
            expirationTestActive = false
            log("Expiration", "beginBackgroundTask returned .invalid")
        } else {
            log("Expiration", "Started UIApplication beginBackgroundTask id=\(taskID.rawValue), remaining=\(envMonitor.formattedRemaining())")
        }
    }

    func endUIApplicationBackgroundTaskManually() {
        expirationTestActive = false
        endActiveUIApplicationBackgroundTask(reason: "Ended manually by user")
    }

    private func endActiveUIApplicationBackgroundTask(reason: String) {
        guard activeBackgroundTaskID != .invalid else { return }
        let idToEnd = activeBackgroundTaskID
        activeBackgroundTaskID = .invalid
        UIApplication.shared.endBackgroundTask(idToEnd)
        envMonitor.refreshBackgroundTimeRemaining()
        log("BackgroundTask", "Ended UIApplication backgroundTask id=\(idToEnd.rawValue) (\(reason))")
    }

    private func launchLoop() {
        startClockTimer()
        let snapshotConfig = config

        runTask = Task { [weak self] in
            guard let self else { return }
            while !Task.isCancelled {
                let currentCompleted = self.completedUnits
                if currentCompleted >= snapshotConfig.totalUnits {
                    self.completeRun()
                    return
                }

                let nowSnap = self.clockService.snapshot()
                if let prevMono = self.lastStepMonotonic {
                    let expectedStep = Double(snapshotConfig.stepIntervalMs) / 1000.0
                    if let gap = ClockService.evaluateGap(
                        previousMonotonic: prevMono,
                        currentMonotonic: nowSnap.monotonicSeconds,
                        expectedStepSeconds: expectedStep
                    ) {
                        let gapRecord = SuspensionGap(
                            id: UUID(),
                            detectedAt: nowSnap.wallDate,
                            monotonicDeltaSeconds: nowSnap.monotonicSeconds - prevMono,
                            executionDeltaSeconds: expectedStep,
                            inferredSuspendedSeconds: gap
                        )
                        self.suspensionGaps.insert(gapRecord, at: 0)
                        self.log(
                            "SuspensionGap",
                            "Detected execution gap of \(String(format: "%.2f", gap))s (monotonic delta=\(String(format: "%.2f", gapRecord.monotonicDeltaSeconds))s)"
                        )
                    }
                }
                self.lastStepMonotonic = nowSnap.monotonicSeconds

                let runMonotonic = nowSnap.monotonicSeconds - self.runStartMonotonic
                if runMonotonic >= snapshotConfig.maxDurationSeconds {
                    self.log("Workload", "Reached bounded maxDurationSeconds (\(Int(snapshotConfig.maxDurationSeconds))s)")
                    self.stopInternal(newStatus: .expired, reason: "Bounded maxDuration reached")
                    return
                }

                // Pause if configured to stop immediately on background
                if snapshotConfig.pauseOnBackground && self.envMonitor.uiApplicationStateLabel == "background" {
                    self.status = .pausedByBackground
                    self.flushCheckpoint(statusOverride: .pausedByBackground, reason: "paused_in_background")
                    try? await Task.sleep(for: .milliseconds(250))
                    continue
                } else if self.status == .pausedByBackground {
                    self.status = .running
                }

                // Thermal / Low Power Mode adaptive throttling
                var effectiveDelayMs = snapshotConfig.stepIntervalMs
                if snapshotConfig.throttleOnThermalPressure &&
                    (self.envMonitor.thermalLevel == .serious || self.envMonitor.thermalLevel == .critical) {
                    effectiveDelayMs = max(effectiveDelayMs * 3, 1500)
                }
                if snapshotConfig.throttleOnLowPowerMode && self.envMonitor.isLowPowerModeEnabled {
                    effectiveDelayMs = max(effectiveDelayMs * 2, 1000)
                }

                let unitStart = self.clockService.snapshot().monotonicSeconds
                if snapshotConfig.mode == .cpuBounded {
                    let iterations = snapshotConfig.cpuWorkIterationsPerUnit
                    let digest = await Task.detached(priority: .utility) {
                        Self.executeBoundedCPUBurst(iterations: iterations)
                    }.value
                    _ = digest
                }

                try? await Task.sleep(for: .milliseconds(effectiveDelayMs))
                if Task.isCancelled { return }

                let unitEnd = self.clockService.snapshot().monotonicSeconds
                let stepExec = min(unitEnd - unitStart, Double(effectiveDelayMs) / 1000.0 + 0.5)
                self.accumulatedExecutionSeconds += max(0, stepExec)
                self.completedUnits += 1
                self.updateClocks()
                self.flushCheckpoint(statusOverride: .running, reason: "unit_\(self.completedUnits)")
            }
        }
    }

    private func completeRun() {
        runTask = nil
        uiClockTimer?.invalidate()
        uiClockTimer = nil
        status = .completed
        updateClocks()
        flushCheckpoint(statusOverride: .completed, reason: "completed")
        if let cp = restoredCheckpoint {
            checkpointStore.archiveToHistory(cp)
        }
        endActiveUIApplicationBackgroundTask(reason: "Workload completed before expiration")
        log("Workload", "Completed \(completedUnits)/\(config.totalUnits) units (exec=\(String(format: "%.2f", accumulatedExecutionSeconds))s)")
    }

    private func stopInternal(newStatus: WorkloadStatus, reason: String) {
        runTask?.cancel()
        runTask = nil
        uiClockTimer?.invalidate()
        uiClockTimer = nil
        if status == .running || status == .pausedByBackground || status == .throttled {
            status = newStatus
            updateClocks()
            flushCheckpoint(statusOverride: newStatus, reason: reason)
            if let cp = restoredCheckpoint {
                checkpointStore.archiveToHistory(cp)
            }
            log("Workload", "Stopped (\(newStatus.rawValue)): \(reason)")
        }
        endActiveUIApplicationBackgroundTask(reason: reason)
    }

    private func handleEnteredBackground() {
        flushCheckpoint(statusOverride: nil, reason: "didEnterBackground")
        if status == .running && config.useBeginBackgroundTaskOnBackground && activeBackgroundTaskID == .invalid {
            startUIApplicationBackgroundTaskTest()
        }
    }

    private func handleEnteredForeground() {
        updateClocks()
        if let prev = lastStepMonotonic {
            let now = clockService.snapshot().monotonicSeconds
            let expectedStep = Double(config.stepIntervalMs) / 1000.0
            if status == .running,
               let gap = ClockService.evaluateGap(previousMonotonic: prev, currentMonotonic: now, expectedStepSeconds: expectedStep) {
                let gapRecord = SuspensionGap(
                    id: UUID(),
                    detectedAt: Date(),
                    monotonicDeltaSeconds: now - prev,
                    executionDeltaSeconds: expectedStep,
                    inferredSuspendedSeconds: gap
                )
                suspensionGaps.insert(gapRecord, at: 0)
                log("SuspensionGap", "Foreground return gap: \(String(format: "%.2f", gap))s suspended")
            }
        }
        if !expirationTestActive {
            endActiveUIApplicationBackgroundTask(reason: "Returned to foreground")
        }
    }

    private func startClockTimer() {
        uiClockTimer?.invalidate()
        uiClockTimer = Timer.scheduledTimer(withTimeInterval: 0.25, repeats: true) { [weak self] _ in
            Task { @MainActor [weak self] in
                self?.updateClocks()
                self?.envMonitor.refreshBackgroundTimeRemaining()
            }
        }
    }

    private func updateClocks() {
        let snap = clockService.snapshot()
        if let startWall = runStartWall {
            wallElapsedSeconds = snap.wallDate.timeIntervalSince(startWall)
        }
        if runStartMonotonic > 0 {
            monotonicElapsedSeconds = snap.monotonicSeconds - runStartMonotonic
        }
    }

    private func flushCheckpoint(statusOverride: WorkloadStatus?, reason: String) {
        guard let runID = currentRunID else { return }
        let record = CheckpointRecord(
            id: runID,
            mode: config.mode,
            completedUnits: completedUnits,
            totalUnits: config.totalUnits,
            accumulatedExecutionSeconds: accumulatedExecutionSeconds,
            wallClockStartedAt: runStartWall ?? Date(),
            lastUpdatedAt: Date(),
            status: statusOverride ?? status,
            lastLifecyclePhase: envMonitor.scenePhaseLabel,
            lastThermalState: envMonitor.thermalLevel.rawValue,
            lowPowerModeEnabled: envMonitor.isLowPowerModeEnabled,
            notes: "\(sessionNote) [\(reason)]",
            suspensionGapsObserved: suspensionGaps.count,
            totalSuspensionGapSeconds: suspensionGaps.reduce(0) { $0 + $1.inferredSuspendedSeconds }
        )
        do {
            try checkpointStore.save(record)
            restoredCheckpoint = record
        } catch {
            log("Checkpoint", "Save failed: \(error.localizedDescription)")
        }
    }

    private func log(_ category: String, _ message: String) {
        logger.log(
            category: category,
            message: message,
            appState: envMonitor.uiApplicationStateLabel,
            thermalState: envMonitor.thermalLevel.rawValue,
            lowPowerMode: envMonitor.isLowPowerModeEnabled
        )
    }

    nonisolated static func executeBoundedCPUBurst(iterations: Int) -> UInt64 {
        var acc: UInt64 = 0x9E37_79B9_7F4A_7C15
        let bounded = min(max(iterations, 1_000), 5_000_000)
        for i in 0..<bounded {
            acc = acc &* 6364136223846793005 &+ UInt64(i)
            acc ^= (acc >> 31)
        }
        return acc
    }
}
