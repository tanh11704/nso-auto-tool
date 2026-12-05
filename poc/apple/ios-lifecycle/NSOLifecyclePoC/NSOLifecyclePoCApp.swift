import SwiftUI
import UIKit

@MainActor
final class AppStateContainer: ObservableObject {
    let clockService: ClockService
    let checkpointStore: CheckpointStore
    let logger: EventLogger
    let envMonitor: SystemEnvironmentMonitor
    let workloadRunner: WorkloadRunner
    let bgCoordinator: BackgroundTaskCoordinator
    let transferManager: BackgroundTransferManager

    init() {
        let clock = ClockService()
        let store = CheckpointStore()
        let log = EventLogger(clockService: clock)
        let monitor = SystemEnvironmentMonitor(logger: log)
        let runner = WorkloadRunner(
            clockService: clock,
            checkpointStore: store,
            logger: log,
            envMonitor: monitor
        )
        let coordinator = BackgroundTaskCoordinator(
            logger: log,
            checkpointStore: store,
            envMonitor: monitor
        )
        let transfer = BackgroundTransferManager(logger: log, envMonitor: monitor)

        self.clockService = clock
        self.checkpointStore = store
        self.logger = log
        self.envMonitor = monitor
        self.workloadRunner = runner
        self.bgCoordinator = coordinator
        self.transferManager = transfer
    }
}

final class AppDelegate: NSObject, UIApplicationDelegate {
    weak var container: AppStateContainer?

    func application(
        _ application: UIApplication,
        didFinishLaunchingWithOptions launchOptions: [UIApplication.LaunchOptionsKey: Any]? = nil
    ) -> Bool {
        // BGTaskScheduler handlers must be registered before didFinishLaunching returns.
        if let container {
            MainActor.assumeIsolated {
                container.bgCoordinator.registerStaticBackgroundTasks()
                container.logger.log(
                    category: "AppDelegate",
                    message: "didFinishLaunching (keys=\(launchOptions?.keys.map(\.rawValue).joined(separator: ",") ?? "none"))",
                    appState: container.envMonitor.uiApplicationStateLabel,
                    thermalState: container.envMonitor.thermalLevel.rawValue,
                    lowPowerMode: container.envMonitor.isLowPowerModeEnabled
                )
            }
        }
        return true
    }

    func application(
        _ application: UIApplication,
        handleEventsForBackgroundURLSession identifier: String,
        completionHandler: @escaping () -> Void
    ) {
        if let container {
            MainActor.assumeIsolated {
                container.transferManager.backgroundCompletionHandler = completionHandler
                container.logger.log(
                    category: "BGURLSession",
                    message: "handleEventsForBackgroundURLSession(\(identifier))",
                    appState: container.envMonitor.uiApplicationStateLabel,
                    thermalState: container.envMonitor.thermalLevel.rawValue,
                    lowPowerMode: container.envMonitor.isLowPowerModeEnabled
                )
            }
        } else {
            completionHandler()
        }
    }
}

@main
struct NSOLifecyclePoCApp: App {
    @UIApplicationDelegateAdaptor(AppDelegate.self) private var appDelegate
    @StateObject private var container: AppStateContainer
    @Environment(\.scenePhase) private var scenePhase

    init() {
        let state = AppStateContainer()
        _container = StateObject(wrappedValue: state)
        // Register static background tasks early via delegate hook when ready
        state.bgCoordinator.registerStaticBackgroundTasks()
    }

    var body: some Scene {
        WindowGroup {
            RootTabView()
                .environmentObject(container)
                .environmentObject(container.envMonitor)
                .environmentObject(container.workloadRunner)
                .environmentObject(container.bgCoordinator)
                .environmentObject(container.transferManager)
                .environmentObject(container.logger)
                .onAppear {
                    appDelegate.container = container
                }
        }
        .onChange(of: scenePhase) { _, newPhase in
            container.envMonitor.updateScenePhase(newPhase)
        }
    }
}

struct RootTabView: View {
    @SceneStorage("nso.poc.selectedTab") private var selectedTab: Int = 0
    @SceneStorage("nso.poc.restoredNote") private var restoredNote: String = ""
    @EnvironmentObject private var workloadRunner: WorkloadRunner
    @EnvironmentObject private var logger: EventLogger
    @EnvironmentObject private var envMonitor: SystemEnvironmentMonitor

    var body: some View {
        TabView(selection: $selectedTab) {
            DashboardView(restoredNote: $restoredNote)
                .tabItem {
                    Label("Lifecycle", systemImage: "waveform.path.ecg")
                }
                .tag(0)

            BackgroundLabView()
                .tabItem {
                    Label("BG APIs", systemImage: "clock.arrow.circlepath")
                }
                .tag(1)

            LogAndCheckpointView(restoredNote: $restoredNote)
                .tabItem {
                    Label("Logs & State", systemImage: "doc.text.magnifyingglass")
                }
                .tag(2)
        }
        .onAppear {
            if ProcessInfo.processInfo.arguments.contains("-resetTab") {
                selectedTab = 0
            }
            if !restoredNote.isEmpty {
                workloadRunner.sessionNote = restoredNote
            }
        }
        .userActivity("com.nso.poc.lifecycle.session", isActive: true) { activity in
            activity.title = "NSO Lifecycle PoC Session"
            activity.isEligibleForHandoff = false
            activity.addUserInfoEntries(from: [
                "selectedTab": selectedTab,
                "restoredNote": restoredNote,
                "completedUnits": workloadRunner.completedUnits
            ])
        }
        .onContinueUserActivity("com.nso.poc.lifecycle.session") { activity in
            if let tab = activity.userInfo?["selectedTab"] as? Int {
                selectedTab = tab
            }
            if let note = activity.userInfo?["restoredNote"] as? String {
                restoredNote = note
            }
            logger.log(
                category: "StateRestoration",
                message: "Continued NSUserActivity (tab=\(selectedTab))",
                appState: envMonitor.uiApplicationStateLabel,
                thermalState: envMonitor.thermalLevel.rawValue,
                lowPowerMode: envMonitor.isLowPowerModeEnabled
            )
        }
    }
}
