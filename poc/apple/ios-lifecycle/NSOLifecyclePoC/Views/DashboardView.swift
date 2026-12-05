import SwiftUI

struct DashboardView: View {
    @Binding var restoredNote: String
    @EnvironmentObject private var envMonitor: SystemEnvironmentMonitor
    @EnvironmentObject private var workloadRunner: WorkloadRunner

    var body: some View {
        NavigationStack {
            ScrollView {
                VStack(spacing: 12) {
                    GroupBox("Controls & Expiration Probe") {
                        VStack(alignment: .leading, spacing: 8) {
                            HStack(spacing: 12) {
                                Button("Start Test") {
                                    workloadRunner.sessionNote = restoredNote.isEmpty ? "PoC Run" : restoredNote
                                    workloadRunner.startNewRun()
                                }
                                .buttonStyle(.borderedProminent)
                                .accessibilityIdentifier("startWorkloadButton")

                                Button("Stop / Cancel") {
                                    workloadRunner.stopAndCancel()
                                }
                                .buttonStyle(.bordered)
                                .tint(.red)
                                .accessibilityIdentifier("stopWorkloadButton")
                            }

                            if let cp = workloadRunner.restoredCheckpoint {
                                Button("Resume Checkpoint (\(cp.completedUnits)/\(cp.totalUnits) - \(cp.status.rawValue))") {
                                    workloadRunner.resumeFromRestoredCheckpoint()
                                }
                                .buttonStyle(.bordered)
                                .accessibilityIdentifier("resumeCheckpointButton")
                            }

                            Button(workloadRunner.expirationTestActive ? "End UIApplication BG Task Now" : "Start UIApplication Expiration Probe") {
                                if workloadRunner.expirationTestActive {
                                    workloadRunner.endUIApplicationBackgroundTaskManually()
                                } else {
                                    workloadRunner.startUIApplicationBackgroundTaskTest()
                                }
                            }
                            .buttonStyle(.bordered)
                            .accessibilityIdentifier("bgExpirationProbeButton")

                            if let expTime = workloadRunner.lastExpirationTime {
                                Text("Last expirationHandler fired: \(expTime.formatted(date: .omitted, time: .standard))")
                                    .font(.caption)
                                    .foregroundStyle(.orange)
                            }
                        }
                        .frame(maxWidth: .infinity, alignment: .leading)
                    }

                    GroupBox("Clocks & Suspension Evidence") {
                        VStack(spacing: 6) {
                            row("Workload Status", value: workloadRunner.status.rawValue, id: "workloadStatusValue")
                            row("Progress", value: "\(workloadRunner.completedUnits) / \(workloadRunner.config.totalUnits)", id: "workloadProgressValue")
                            ProgressView(
                                value: Double(workloadRunner.completedUnits),
                                total: Double(max(1, workloadRunner.config.totalUnits))
                            )
                            row("Wall-Clock Elapsed", value: String(format: "%.2f s", workloadRunner.wallElapsedSeconds))
                            row("Monotonic Elapsed", value: String(format: "%.2f s", workloadRunner.monotonicElapsedSeconds))
                            row("Actual Executed Time", value: String(format: "%.2f s", workloadRunner.accumulatedExecutionSeconds))
                            row("Suspension Gaps", value: "\(workloadRunner.suspensionGaps.count)", id: "suspensionGapCountValue")
                        }
                    }

                    GroupBox("System & Lifecycle State") {
                        VStack(spacing: 6) {
                            row("ScenePhase", value: envMonitor.scenePhaseLabel, id: "scenePhaseValue")
                            row("UIApplication.state", value: envMonitor.uiApplicationStateLabel, id: "appStateValue")
                            row("Thermal State", value: envMonitor.thermalLevel.rawValue.uppercased(), id: "thermalStateValue")
                            row("Low Power Mode", value: envMonitor.isLowPowerModeEnabled ? "ENABLED" : "OFF", id: "lowPowerModeValue")
                            row("Protected Data", value: envMonitor.isProtectedDataAvailable ? "Available (Unlocked)" : "Unavailable (Locked)", id: "protectedDataValue")
                            row("Memory Warn/Pressure", value: "\(envMonitor.memoryWarningCount) / \(envMonitor.memoryPressureEvents) (\(envMonitor.lastMemoryPressureSeverity))")
                            row("bgTimeRemaining", value: envMonitor.formattedRemaining(), id: "bgTimeRemainingValue")
                        }
                    }

                    GroupBox("Bounded Workload Configuration") {
                        VStack(alignment: .leading, spacing: 8) {
                            Picker("Workload Mode", selection: $workloadRunner.config.mode) {
                                ForEach(WorkloadMode.allCases) { mode in
                                    Text(mode.displayName).tag(mode)
                                }
                            }
                            .pickerStyle(.segmented)

                            Stepper("Total Units: \(workloadRunner.config.totalUnits)", value: $workloadRunner.config.totalUnits, in: 4...120, step: 4)
                            Stepper("Step Interval: \(workloadRunner.config.stepIntervalMs) ms", value: $workloadRunner.config.stepIntervalMs, in: 100...2000, step: 100)
                            Stepper("Max Bounded Duration: \(Int(workloadRunner.config.maxDurationSeconds))s", value: $workloadRunner.config.maxDurationSeconds, in: 10...120, step: 5)
                            if workloadRunner.config.mode == .cpuBounded {
                                Stepper("CPU Iterations/Unit: \(workloadRunner.config.cpuWorkIterationsPerUnit / 1000)k", value: $workloadRunner.config.cpuWorkIterationsPerUnit, in: 50_000...2_000_000, step: 50_000)
                            }
                            Toggle("Auto beginBackgroundTask on BG", isOn: $workloadRunner.config.useBeginBackgroundTaskOnBackground)
                            Toggle("Pause immediately in Background", isOn: $workloadRunner.config.pauseOnBackground)
                            Toggle("Throttle on Thermal Serious/Critical", isOn: $workloadRunner.config.throttleOnThermalPressure)
                            Toggle("Throttle on Low Power Mode", isOn: $workloadRunner.config.throttleOnLowPowerMode)
                        }
                        .font(.caption)
                    }
                }
                .padding()
            }
            .navigationTitle("NSO iOS Lifecycle PoC")
        }
    }

    @ViewBuilder
    private func row(_ label: String, value: String, id: String? = nil) -> some View {
        HStack {
            Text(label)
                .font(.caption)
                .foregroundStyle(.secondary)
            Spacer()
            if let id {
                Text(value)
                    .font(.caption.bold().monospaced())
                    .accessibilityIdentifier(id)
            } else {
                Text(value)
                    .font(.caption.monospaced())
            }
        }
    }
}
