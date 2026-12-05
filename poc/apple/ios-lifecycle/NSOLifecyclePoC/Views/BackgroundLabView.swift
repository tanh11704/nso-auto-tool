import SwiftUI

struct BackgroundLabView: View {
    @EnvironmentObject private var bgCoordinator: BackgroundTaskCoordinator
    @EnvironmentObject private var transferManager: BackgroundTransferManager

    @State private var requiresNetwork = true
    @State private var requiresExternalPower = false

    var body: some View {
        NavigationStack {
            ScrollView {
                VStack(spacing: 12) {
                    GroupBox("BGTaskScheduler (BackgroundTasks)") {
                        VStack(alignment: .leading, spacing: 6) {
                            HStack {
                                Text("Registered IDs: \(bgCoordinator.registeredIdentifiers.count)")
                                    .font(.caption.monospaced())
                                Spacer()
                                Text(bgCoordinator.continuedProcessingSupported ? "iOS 26+ Continued: OK" : "iOS <26")
                                    .font(.caption.monospaced())
                            }
                            Text("Last Schedule: \(bgCoordinator.lastScheduleResult)")
                                .font(.caption)
                                .foregroundStyle(.secondary)
                                .accessibilityIdentifier("bgScheduleResultText")
                            Text("Last Execution: \(bgCoordinator.lastExecutedTaskSummary)")
                                .font(.caption)
                                .foregroundStyle(.blue)

                            HStack(spacing: 8) {
                                Button("Schedule Refresh") {
                                    bgCoordinator.scheduleAppRefresh()
                                }
                                .buttonStyle(.bordered)
                                .accessibilityIdentifier("scheduleRefreshButton")

                                Button("Schedule Processing") {
                                    bgCoordinator.scheduleProcessingTask(
                                        requiresNetwork: requiresNetwork,
                                        requiresExternalPower: requiresExternalPower
                                    )
                                }
                                .buttonStyle(.bordered)
                                .accessibilityIdentifier("scheduleProcessingButton")
                            }

                            HStack(spacing: 8) {
                                Button("Continued (.queue)") {
                                    bgCoordinator.scheduleContinuedProcessingTask(useFailStrategy: false)
                                }
                                .buttonStyle(.bordered)
                                .accessibilityIdentifier("scheduleContinuedQueueButton")

                                Button("Continued (.fail)") {
                                    bgCoordinator.scheduleContinuedProcessingTask(useFailStrategy: true)
                                }
                                .buttonStyle(.bordered)
                                .accessibilityIdentifier("scheduleContinuedFailButton")
                            }

                            Toggle("Processing: Requires Network", isOn: $requiresNetwork).font(.caption)
                            Toggle("Processing: Requires External Power", isOn: $requiresExternalPower).font(.caption)

                            HStack {
                                Button("Refresh Pending") {
                                    bgCoordinator.refreshPendingRequests()
                                }
                                .buttonStyle(.bordered)
                                Spacer()
                                Button("Cancel All Pending") {
                                    bgCoordinator.cancelAllPendingTasks()
                                }
                                .buttonStyle(.bordered)
                                .tint(.red)
                            }
                            ForEach(bgCoordinator.pendingRequestDescriptions, id: \.self) { desc in
                                Text(desc).font(.caption2.monospaced())
                            }
                        }
                        .frame(maxWidth: .infinity, alignment: .leading)
                    }

                    GroupBox("Background URLSession (Local Fixture)") {
                        VStack(alignment: .leading, spacing: 8) {
                            TextField("Local Fixture URL", text: $transferManager.fixtureURLString)
                                .textInputAutocapitalization(.never)
                                .autocorrectionDisabled()
                                .textFieldStyle(.roundedBorder)
                                .font(.caption.monospaced())
                                .accessibilityIdentifier("fixtureURLField")

                            HStack(spacing: 8) {
                                Button("Preset /fixture.bin") {
                                    transferManager.fixtureURLString = "http://127.0.0.1:8765/fixture.bin"
                                }
                                .buttonStyle(.bordered)
                                .font(.caption)
                                .accessibilityIdentifier("presetFixtureButton")

                                Button("Preset /slow.bin") {
                                    transferManager.fixtureURLString = "http://127.0.0.1:8765/slow.bin"
                                }
                                .buttonStyle(.bordered)
                                .font(.caption)
                                .accessibilityIdentifier("presetSlowButton")

                                Button("Preset /flaky.bin") {
                                    transferManager.fixtureURLString = "http://127.0.0.1:8765/flaky.bin"
                                }
                                .buttonStyle(.bordered)
                                .font(.caption)
                                .accessibilityIdentifier("presetFlakyButton")
                            }

                            Toggle("isDiscretionary", isOn: $transferManager.isDiscretionary)
                                .font(.caption)

                            Text(transferManager.transferStatus)
                                .font(.caption.monospaced())
                                .accessibilityIdentifier("transferStatusText")

                            Text("Bytes: \(transferManager.bytesWritten) / \(transferManager.totalBytesExpected)")
                                .font(.caption.monospacedDigit())

                            HStack(spacing: 8) {
                                Button("Start Download") {
                                    transferManager.startDownload()
                                }
                                .buttonStyle(.borderedProminent)
                                .accessibilityIdentifier("startTransferButton")

                                Button("Interrupt") {
                                    transferManager.cancelWithResumeData()
                                }
                                .buttonStyle(.bordered)
                                .disabled(transferManager.transferStatus == "Idle")
                                .accessibilityIdentifier("interruptTransferButton")

                                Button("Resume") {
                                    transferManager.resumeInterruptedDownload()
                                }
                                .buttonStyle(.bordered)
                                .disabled(!transferManager.hasResumeData)
                                .accessibilityIdentifier("resumeTransferButton")
                            }
                        }
                        .frame(maxWidth: .infinity, alignment: .leading)
                    }
                }
                .padding()
            }
            .navigationTitle("Background APIs Lab")
        }
    }
}
