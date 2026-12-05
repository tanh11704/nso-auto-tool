import Combine
import Foundation
import SwiftUI
import UIKit

@MainActor
final class SystemEnvironmentMonitor: ObservableObject {
    @Published private(set) var scenePhaseLabel: String = "unknown"
    @Published private(set) var uiApplicationStateLabel: String = "unknown"
    @Published private(set) var thermalLevel: ThermalLevel = .nominal
    @Published private(set) var isLowPowerModeEnabled: Bool = false
    @Published private(set) var isProtectedDataAvailable: Bool = true
    @Published private(set) var memoryWarningCount: Int = 0
    @Published private(set) var memoryPressureEvents: Int = 0
    @Published private(set) var lastMemoryPressureSeverity: String = "normal"
    @Published private(set) var backgroundTimeRemaining: TimeInterval = 0

    private let logger: EventLogger
    private var cancellables = Set<AnyCancellable>()
    private var memoryPressureSource: (any DispatchSourceMemoryPressure)?
    var onEnteringBackground: (() -> Void)?
    var onEnteringForeground: (() -> Void)?
    var onWillTerminate: (() -> Void)?

    init(logger: EventLogger) {
        self.logger = logger

        // Access thermalState BEFORE observing thermalStateDidChangeNotification per Apple NSProcessInfo.h contract.
        let initialThermal = ProcessInfo.processInfo.thermalState
        self.thermalLevel = ThermalLevel(from: initialThermal)
        self.isLowPowerModeEnabled = ProcessInfo.processInfo.isLowPowerModeEnabled
        self.isProtectedDataAvailable = UIApplication.shared.isProtectedDataAvailable
        updateUIApplicationState()

        setupNotifications()
        setupMemoryPressureSource()
    }

    deinit {
        memoryPressureSource?.cancel()
    }

    func updateScenePhase(_ phase: ScenePhase) {
        let newLabel: String
        switch phase {
        case .active: newLabel = "active"
        case .inactive: newLabel = "inactive"
        case .background: newLabel = "background"
        @unknown default: newLabel = "unknown"
        }
        guard newLabel != scenePhaseLabel else { return }
        scenePhaseLabel = newLabel
        updateUIApplicationState()
        logEvent(category: "ScenePhase", message: "ScenePhase -> \(newLabel)")
    }

    func refreshBackgroundTimeRemaining() {
        let remaining = UIApplication.shared.backgroundTimeRemaining
        backgroundTimeRemaining = remaining.isFinite ? remaining : -1
    }

    private func updateUIApplicationState() {
        switch UIApplication.shared.applicationState {
        case .active: uiApplicationStateLabel = "active"
        case .inactive: uiApplicationStateLabel = "inactive"
        case .background: uiApplicationStateLabel = "background"
        @unknown default: uiApplicationStateLabel = "unknown"
        }
        refreshBackgroundTimeRemaining()
    }

    private func setupNotifications() {
        let center = NotificationCenter.default

        center.publisher(for: ProcessInfo.thermalStateDidChangeNotification)
            .receive(on: RunLoop.main)
            .sink { [weak self] _ in
                guard let self else { return }
                let level = ThermalLevel(from: ProcessInfo.processInfo.thermalState)
                self.thermalLevel = level
                self.logEvent(category: "Thermal", message: "Thermal state changed -> \(level.rawValue)")
            }
            .store(in: &cancellables)

        center.publisher(for: Notification.Name.NSProcessInfoPowerStateDidChange)
            .receive(on: RunLoop.main)
            .sink { [weak self] _ in
                guard let self else { return }
                let lpm = ProcessInfo.processInfo.isLowPowerModeEnabled
                self.isLowPowerModeEnabled = lpm
                self.logEvent(category: "Power", message: "Low Power Mode -> \(lpm ? "ENABLED" : "DISABLED")")
            }
            .store(in: &cancellables)

        center.publisher(for: UIApplication.willResignActiveNotification)
            .receive(on: RunLoop.main)
            .sink { [weak self] _ in
                guard let self else { return }
                self.updateUIApplicationState()
                self.logEvent(category: "UIApplication", message: "willResignActiveNotification")
            }
            .store(in: &cancellables)

        center.publisher(for: UIApplication.didEnterBackgroundNotification)
            .receive(on: RunLoop.main)
            .sink { [weak self] _ in
                guard let self else { return }
                self.updateUIApplicationState()
                self.logEvent(category: "UIApplication", message: "didEnterBackgroundNotification (bgRemaining=\(self.formattedRemaining()))")
                self.onEnteringBackground?()
            }
            .store(in: &cancellables)

        center.publisher(for: UIApplication.willEnterForegroundNotification)
            .receive(on: RunLoop.main)
            .sink { [weak self] _ in
                guard let self else { return }
                self.updateUIApplicationState()
                self.logEvent(category: "UIApplication", message: "willEnterForegroundNotification")
                self.onEnteringForeground?()
            }
            .store(in: &cancellables)

        center.publisher(for: UIApplication.didBecomeActiveNotification)
            .receive(on: RunLoop.main)
            .sink { [weak self] _ in
                guard let self else { return }
                self.updateUIApplicationState()
                self.logEvent(category: "UIApplication", message: "didBecomeActiveNotification")
            }
            .store(in: &cancellables)

        center.publisher(for: UIApplication.willTerminateNotification)
            .receive(on: RunLoop.main)
            .sink { [weak self] _ in
                guard let self else { return }
                self.logEvent(category: "UIApplication", message: "willTerminateNotification")
                self.onWillTerminate?()
            }
            .store(in: &cancellables)

        center.publisher(for: UIApplication.protectedDataWillBecomeUnavailableNotification)
            .receive(on: RunLoop.main)
            .sink { [weak self] _ in
                guard let self else { return }
                self.isProtectedDataAvailable = false
                self.logEvent(category: "DeviceLock", message: "protectedDataWillBecomeUnavailable (device locking)")
            }
            .store(in: &cancellables)

        center.publisher(for: UIApplication.protectedDataDidBecomeAvailableNotification)
            .receive(on: RunLoop.main)
            .sink { [weak self] _ in
                guard let self else { return }
                self.isProtectedDataAvailable = true
                self.logEvent(category: "DeviceLock", message: "protectedDataDidBecomeAvailable (device unlocked)")
            }
            .store(in: &cancellables)

        center.publisher(for: UIApplication.didReceiveMemoryWarningNotification)
            .receive(on: RunLoop.main)
            .sink { [weak self] _ in
                guard let self else { return }
                self.memoryWarningCount += 1
                self.logEvent(category: "Memory", message: "didReceiveMemoryWarning (#\(self.memoryWarningCount))")
            }
            .store(in: &cancellables)
    }

    private func setupMemoryPressureSource() {
        let source = DispatchSource.makeMemoryPressureSource(
            eventMask: [.warning, .critical, .normal],
            queue: DispatchQueue.global(qos: .utility)
        )
        source.setEventHandler { [weak self] in
            let data = source.data
            let severity: String
            if data.contains(.critical) {
                severity = "critical"
            } else if data.contains(.warning) {
                severity = "warning"
            } else {
                severity = "normal"
            }
            Task { @MainActor [weak self] in
                guard let self else { return }
                self.memoryPressureEvents += 1
                self.lastMemoryPressureSeverity = severity
                self.logEvent(category: "MemoryPressure", message: "DispatchSourceMemoryPressure -> \(severity)")
            }
        }
        source.activate()
        self.memoryPressureSource = source
    }

    func formattedRemaining() -> String {
        let remaining = UIApplication.shared.backgroundTimeRemaining
        if !remaining.isFinite || remaining > 10_000 {
            return "unlimited(fg)"
        }
        return String(format: "%.1fs", remaining)
    }

    private func logEvent(category: String, message: String) {
        logger.log(
            category: category,
            message: message,
            appState: uiApplicationStateLabel,
            thermalState: thermalLevel.rawValue,
            lowPowerMode: isLowPowerModeEnabled
        )
    }
}
