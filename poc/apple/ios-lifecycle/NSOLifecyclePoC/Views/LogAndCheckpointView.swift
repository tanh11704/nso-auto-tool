import SwiftUI

struct LogAndCheckpointView: View {
    @Binding var restoredNote: String
    @EnvironmentObject private var workloadRunner: WorkloadRunner
    @EnvironmentObject private var logger: EventLogger

    @State private var filterText: String = ""

    private var filteredEntries: [LifecycleEventEntry] {
        guard !filterText.isEmpty else { return logger.entries }
        return logger.entries.filter {
            $0.category.localizedCaseInsensitiveContains(filterText) ||
            $0.message.localizedCaseInsensitiveContains(filterText)
        }
    }

    var body: some View {
        NavigationStack {
            ScrollView {
                VStack(spacing: 12) {
                    GroupBox("SceneStorage & Checkpoint Restoration") {
                        VStack(alignment: .leading, spacing: 8) {
                            TextField("SceneStorage Note (persists across relaunch)", text: $restoredNote)
                                .textFieldStyle(.roundedBorder)
                                .accessibilityIdentifier("sceneStorageNoteField")

                            if let cp = workloadRunner.restoredCheckpoint {
                                VStack(alignment: .leading, spacing: 4) {
                                    Text("Active Checkpoint: \(cp.id.uuidString.prefix(8))")
                                        .font(.caption.bold().monospaced())
                                        .accessibilityIdentifier("activeCheckpointTitle")
                                    Text("Mode: \(cp.mode.displayName) | Units: \(cp.completedUnits)/\(cp.totalUnits)")
                                        .font(.caption.monospaced())
                                    Text("Status: \(cp.status.rawValue) | Phase: \(cp.lastLifecyclePhase)")
                                        .font(.caption.monospaced())
                                    Text("Exec: \(String(format: "%.2f", cp.accumulatedExecutionSeconds))s | Gaps: \(cp.suspensionGapsObserved) (\(String(format: "%.2f", cp.totalSuspensionGapSeconds))s)")
                                        .font(.caption.monospaced())
                                    Text("Updated: \(cp.lastUpdatedAt.formatted(date: .omitted, time: .standard))")
                                        .font(.caption2)
                                        .foregroundStyle(.secondary)
                                }

                                HStack {
                                    Button("Reload Disk") {
                                        workloadRunner.reloadCheckpointFromDisk()
                                    }
                                    .buttonStyle(.bordered)
                                    Spacer()
                                    Button("Clear Checkpoint") {
                                        workloadRunner.clearSavedCheckpoint()
                                    }
                                    .buttonStyle(.bordered)
                                    .tint(.red)
                                }
                            } else {
                                Text("No checkpoint persisted on disk")
                                    .font(.caption)
                                    .foregroundStyle(.secondary)
                                    .accessibilityIdentifier("noCheckpointLabel")
                            }
                        }
                        .frame(maxWidth: .infinity, alignment: .leading)
                    }

                    if !workloadRunner.suspensionGaps.isEmpty {
                        GroupBox("Detected Suspension Gaps") {
                            VStack(alignment: .leading, spacing: 6) {
                                ForEach(workloadRunner.suspensionGaps) { gap in
                                    VStack(alignment: .leading, spacing: 2) {
                                        Text("Suspended ~\(String(format: "%.2f", gap.inferredSuspendedSeconds))s")
                                            .font(.caption.bold().monospaced())
                                            .foregroundStyle(.red)
                                        Text("Monotonic delta: \(String(format: "%.2f", gap.monotonicDeltaSeconds))s at \(gap.detectedAt.formatted(date: .omitted, time: .standard))")
                                            .font(.caption2.monospaced())
                                    }
                                    Divider()
                                }
                            }
                            .frame(maxWidth: .infinity, alignment: .leading)
                        }
                    }

                    GroupBox("Lifecycle Event Log (\(filteredEntries.count))") {
                        VStack(alignment: .leading, spacing: 6) {
                            HStack {
                                TextField("Filter category or message", text: $filterText)
                                    .textFieldStyle(.roundedBorder)
                                    .font(.caption)
                                Button("Clear") {
                                    logger.clear()
                                }
                                .buttonStyle(.bordered)
                                .tint(.red)
                            }

                            ForEach(filteredEntries.prefix(80)) { entry in
                                VStack(alignment: .leading, spacing: 2) {
                                    HStack {
                                        Text(entry.category)
                                            .font(.caption2.bold().monospaced())
                                            .foregroundStyle(.blue)
                                        Spacer()
                                        Text("+\(String(format: "%.2f", entry.monotonicSeconds))s | \(entry.appState)")
                                            .font(.caption2.monospacedDigit())
                                            .foregroundStyle(.secondary)
                                    }
                                    Text(entry.message)
                                        .font(.caption.monospaced())
                                }
                                Divider()
                            }
                        }
                        .frame(maxWidth: .infinity, alignment: .leading)
                    }
                }
                .padding()
            }
            .navigationTitle("Logs & Restoration")
        }
    }
}
