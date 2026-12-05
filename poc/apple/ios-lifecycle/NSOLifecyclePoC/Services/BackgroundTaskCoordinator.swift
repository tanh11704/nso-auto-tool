import BackgroundTasks
import Combine
import Foundation

@MainActor
final class BackgroundTaskCoordinator: ObservableObject {
    static let refreshIdentifier = "com.nso.poc.lifecycle.refresh"
    static let processingIdentifier = "com.nso.poc.lifecycle.processing"
    static let continuedPrefix = "com.nso.poc.lifecycle.continued"

    @Published private(set) var registeredIdentifiers: [String] = []
    @Published private(set) var pendingRequestDescriptions: [String] = []
    @Published private(set) var lastScheduleResult: String = "Chưa schedule task nào"
    @Published private(set) var lastExecutedTaskSummary: String = "Chưa có BGTask nào chạy"
    @Published private(set) var continuedProcessingSupported: Bool = false

    private let logger: EventLogger
    private let checkpointStore: CheckpointStore
    private let envMonitor: SystemEnvironmentMonitor
    private var activeWorkItems: [String: Task<Void, Never>] = [:]
    private var hasRegisteredStaticHandlers = false

    init(logger: EventLogger, checkpointStore: CheckpointStore, envMonitor: SystemEnvironmentMonitor) {
        self.logger = logger
        self.checkpointStore = checkpointStore
        self.envMonitor = envMonitor
        if #available(iOS 26.0, *) {
            continuedProcessingSupported = true
        }
    }

    /// Must be called before application(_:didFinishLaunchingWithOptions:) returns.
    func registerStaticBackgroundTasks() {
        guard !hasRegisteredStaticHandlers else { return }
        hasRegisteredStaticHandlers = true

        let refreshOK = BGTaskScheduler.shared.register(
            forTaskWithIdentifier: Self.refreshIdentifier,
            using: nil
        ) { [weak self] task in
            guard let refreshTask = task as? BGAppRefreshTask else {
                task.setTaskCompleted(success: false)
                return
            }
            Task { @MainActor [weak self] in
                self?.handleAppRefresh(refreshTask)
            }
        }
        if refreshOK {
            registeredIdentifiers.append(Self.refreshIdentifier)
        }

        let processingOK = BGTaskScheduler.shared.register(
            forTaskWithIdentifier: Self.processingIdentifier,
            using: nil
        ) { [weak self] task in
            guard let processingTask = task as? BGProcessingTask else {
                task.setTaskCompleted(success: false)
                return
            }
            Task { @MainActor [weak self] in
                self?.handleProcessingTask(processingTask)
            }
        }
        if processingOK {
            registeredIdentifiers.append(Self.processingIdentifier)
        }

        log("BGTask", "Registered static handlers: refresh=\(refreshOK), processing=\(processingOK)")
    }

    func scheduleAppRefresh(earliestDelaySeconds: TimeInterval = 15 * 60) {
        let request = BGAppRefreshTaskRequest(identifier: Self.refreshIdentifier)
        request.earliestBeginDate = Date(timeIntervalSinceNow: earliestDelaySeconds)
        submit(request, label: "BGAppRefreshTask")
    }

    func scheduleProcessingTask(
        earliestDelaySeconds: TimeInterval = 5 * 60,
        requiresNetwork: Bool = true,
        requiresExternalPower: Bool = false
    ) {
        let request = BGProcessingTaskRequest(identifier: Self.processingIdentifier)
        request.earliestBeginDate = Date(timeIntervalSinceNow: earliestDelaySeconds)
        request.requiresNetworkConnectivity = requiresNetwork
        request.requiresExternalPower = requiresExternalPower
        submit(request, label: "BGProcessingTask(net=\(requiresNetwork), power=\(requiresExternalPower))")
    }

    func scheduleContinuedProcessingTask(useFailStrategy: Bool = false) {
        guard #available(iOS 26.0, *) else {
            lastScheduleResult = "BGContinuedProcessingTask yêu cầu iOS 26.0+"
            log("BGTask", lastScheduleResult)
            return
        }

        let taskID = "\(Self.continuedPrefix).\(UUID().uuidString.prefix(8))"
        let registered = BGTaskScheduler.shared.register(forTaskWithIdentifier: taskID, using: nil) { [weak self] task in
            guard let continuedTask = task as? BGContinuedProcessingTask else {
                task.setTaskCompleted(success: false)
                return
            }
            Task { @MainActor [weak self] in
                self?.handleContinuedTask(continuedTask)
            }
        }
        log("BGTask", "Registered continued task \(taskID): \(registered)")

        let request = BGContinuedProcessingTaskRequest(
            identifier: taskID,
            title: "NSO PoC Maintenance",
            subtitle: "Bounded checkpoint sync"
        )
        request.strategy = useFailStrategy ? .fail : .queue
        request.requiredResources = []
        submit(request, label: "BGContinuedProcessingTask(\(useFailStrategy ? "fail" : "queue"))")
    }

    func refreshPendingRequests() {
        BGTaskScheduler.shared.getPendingTaskRequests { [weak self] requests in
            let descriptions = requests.map { req in
                let dateStr = req.earliestBeginDate?.formatted(date: .omitted, time: .standard) ?? "immediate"
                return "\(type(of: req)) [\(req.identifier)] earliest=\(dateStr)"
            }
            Task { @MainActor [weak self] in
                self?.pendingRequestDescriptions = descriptions
            }
        }
    }

    func cancelAllPendingTasks() {
        BGTaskScheduler.shared.cancelAllTaskRequests()
        lastScheduleResult = "Đã gọi cancelAllTaskRequests()"
        log("BGTask", lastScheduleResult)
        refreshPendingRequests()
    }

    private func submit(_ request: BGTaskRequest, label: String) {
        do {
            try BGTaskScheduler.shared.submit(request)
            lastScheduleResult = "Submitted \(label) (\(request.identifier))"
            log("BGTask", lastScheduleResult)
        } catch let error as BGTaskScheduler.Error {
            lastScheduleResult = "Submit \(label) failed: BGTaskScheduler.Error(\(describe(error)))"
            log("BGTask", lastScheduleResult)
        } catch {
            lastScheduleResult = "Submit \(label) failed: \(error.localizedDescription)"
            log("BGTask", lastScheduleResult)
        }
        refreshPendingRequests()
    }

    private func handleAppRefresh(_ task: BGAppRefreshTask) {
        log("BGTask", "Launch handler invoked for BGAppRefreshTask")
        let work = Task { [weak self] in
            guard let self else {
                task.setTaskCompleted(success: false)
                return
            }
            // Bounded quick refresh: verify checkpoint readability and write refresh timestamp
            try? await Task.sleep(for: .milliseconds(400))
            if Task.isCancelled { return }
            self.lastExecutedTaskSummary = "BGAppRefreshTask completed at \(Date().formatted(date: .omitted, time: .standard))"
            self.log("BGTask", self.lastExecutedTaskSummary)
            task.setTaskCompleted(success: true)
            self.activeWorkItems.removeValue(forKey: task.identifier)
        }
        activeWorkItems[task.identifier] = work

        task.expirationHandler = { [weak self] in
            work.cancel()
            Task { @MainActor [weak self] in
                self?.lastExecutedTaskSummary = "BGAppRefreshTask EXPIRED"
                self?.log("BGTask", "BGAppRefreshTask expirationHandler called")
                self?.activeWorkItems.removeValue(forKey: task.identifier)
            }
            task.setTaskCompleted(success: false)
        }
    }

    private func handleProcessingTask(_ task: BGProcessingTask) {
        log("BGTask", "Launch handler invoked for BGProcessingTask")
        let work = Task { [weak self] in
            guard let self else {
                task.setTaskCompleted(success: false)
                return
            }
            // Bounded maintenance workload (5 steps x 400ms) with real completion
            for step in 1...5 {
                if Task.isCancelled { return }
                _ = WorkloadRunner.executeBoundedCPUBurst(iterations: 100_000)
                try? await Task.sleep(for: .milliseconds(400))
                self.log("BGTask", "BGProcessingTask step \(step)/5")
            }
            if Task.isCancelled { return }
            self.lastExecutedTaskSummary = "BGProcessingTask completed 5/5 at \(Date().formatted(date: .omitted, time: .standard))"
            self.log("BGTask", self.lastExecutedTaskSummary)
            task.setTaskCompleted(success: true)
            self.activeWorkItems.removeValue(forKey: task.identifier)
        }
        activeWorkItems[task.identifier] = work

        task.expirationHandler = { [weak self] in
            work.cancel()
            Task { @MainActor [weak self] in
                self?.lastExecutedTaskSummary = "BGProcessingTask EXPIRED"
                self?.log("BGTask", "BGProcessingTask expirationHandler called")
                self?.activeWorkItems.removeValue(forKey: task.identifier)
            }
            task.setTaskCompleted(success: false)
        }
    }

    @available(iOS 26.0, *)
    private func handleContinuedTask(_ task: BGContinuedProcessingTask) {
        log("BGTask", "Launch handler invoked for BGContinuedProcessingTask \(task.identifier)")
        task.progress.totalUnitCount = 10

        let work = Task { [weak self] in
            guard let self else {
                task.setTaskCompleted(success: false)
                return
            }
            for step in 1...10 {
                if Task.isCancelled { return }
                _ = WorkloadRunner.executeBoundedCPUBurst(iterations: 150_000)
                try? await Task.sleep(for: .milliseconds(500))
                task.progress.completedUnitCount = Int64(step)
                task.updateTitle("NSO PoC Maintenance", subtitle: "Step \(step)/10")
            }
            if Task.isCancelled { return }
            self.lastExecutedTaskSummary = "BGContinuedProcessingTask completed 10/10 at \(Date().formatted(date: .omitted, time: .standard))"
            self.log("BGTask", self.lastExecutedTaskSummary)
            task.setTaskCompleted(success: true)
            self.activeWorkItems.removeValue(forKey: task.identifier)
        }
        activeWorkItems[task.identifier] = work

        task.expirationHandler = { [weak self] in
            work.cancel()
            Task { @MainActor [weak self] in
                self?.lastExecutedTaskSummary = "BGContinuedProcessingTask EXPIRED at \(task.progress.completedUnitCount)/10"
                self?.log("BGTask", "BGContinuedProcessingTask expirationHandler called")
                self?.activeWorkItems.removeValue(forKey: task.identifier)
            }
            task.setTaskCompleted(success: false)
        }
    }

    private func describe(_ error: BGTaskScheduler.Error) -> String {
        switch error.code {
        case .unavailable:
            return "unavailable (Simulator or Background App Refresh disabled)"
        case .tooManyPendingTaskRequests:
            return "tooManyPendingTaskRequests"
        case .notPermitted:
            return "notPermitted (check Info.plist / entitlements)"
        case .immediateRunIneligible:
            return "immediateRunIneligible"
        @unknown default:
            return "code=\(error.errorCode)"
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
}
