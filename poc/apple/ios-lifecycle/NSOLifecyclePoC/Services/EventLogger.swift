import Combine
import Foundation
import os

@MainActor
final class EventLogger: ObservableObject {
    @Published private(set) var entries: [LifecycleEventEntry] = []

    private let osLogger = Logger(subsystem: "com.nso.poc.lifecycle", category: "Lifecycle")
    private let clockService: ClockService
    private let logFileURL: URL
    private let encoder: JSONEncoder
    private let decoder: JSONDecoder
    private let maxInMemoryEntries = 300

    init(clockService: ClockService, baseDirectory: URL? = nil) {
        self.clockService = clockService
        let dir: URL
        if let baseDirectory {
            dir = baseDirectory
        } else {
            let appSupport = FileManager.default.urls(for: .applicationSupportDirectory, in: .userDomainMask).first
                ?? FileManager.default.temporaryDirectory
            dir = appSupport.appendingPathComponent("NSOLifecyclePoC", isDirectory: true)
        }
        try? FileManager.default.createDirectory(at: dir, withIntermediateDirectories: true)
        self.logFileURL = dir.appendingPathComponent("lifecycle_events.jsonl")

        let enc = JSONEncoder()
        enc.dateEncodingStrategy = .iso8601
        self.encoder = enc

        let dec = JSONDecoder()
        dec.dateDecodingStrategy = .iso8601
        self.decoder = dec

        loadPersistedEntries()
    }

    var fileURL: URL { logFileURL }

    func log(
        category: String,
        message: String,
        appState: String,
        thermalState: String,
        lowPowerMode: Bool
    ) {
        let snap = clockService.snapshot()
        let entry = LifecycleEventEntry(
            id: UUID(),
            wallTimestamp: snap.wallDate,
            monotonicSeconds: snap.monotonicSeconds,
            uptimeSeconds: snap.systemUptimeSeconds,
            category: category,
            message: message,
            appState: appState,
            thermalState: thermalState,
            lowPowerMode: lowPowerMode
        )
        entries.insert(entry, at: 0)
        if entries.count > maxInMemoryEntries {
            entries.removeLast(entries.count - maxInMemoryEntries)
        }

        osLogger.log("[\(category, privacy: .public)] \(message, privacy: .public) (state=\(appState, privacy: .public), thermal=\(thermalState, privacy: .public), lpm=\(lowPowerMode))")
        appendToDisk(entry)
    }

    func clear() {
        entries.removeAll()
        try? FileManager.default.removeItem(at: logFileURL)
    }

    func exportJSONL() -> String {
        (try? String(contentsOf: logFileURL, encoding: .utf8)) ?? ""
    }

    private func appendToDisk(_ entry: LifecycleEventEntry) {
        guard let data = try? encoder.encode(entry),
              var line = String(data: data, encoding: .utf8) else { return }
        line.append("\n")
        if FileManager.default.fileExists(atPath: logFileURL.path),
           let handle = try? FileHandle(forWritingTo: logFileURL) {
            defer { try? handle.close() }
            _ = try? handle.seekToEnd()
            if let lineData = line.data(using: .utf8) {
                try? handle.write(contentsOf: lineData)
            }
        } else {
            try? line.write(to: logFileURL, atomically: true, encoding: .utf8)
        }
    }

    private func loadPersistedEntries() {
        guard let content = try? String(contentsOf: logFileURL, encoding: .utf8) else { return }
        let lines = content.split(separator: "\n").suffix(maxInMemoryEntries)
        var loaded: [LifecycleEventEntry] = []
        for line in lines.reversed() {
            if let data = line.data(using: .utf8),
               let entry = try? decoder.decode(LifecycleEventEntry.self, from: data) {
                loaded.append(entry)
            }
        }
        entries = loaded
    }
}
