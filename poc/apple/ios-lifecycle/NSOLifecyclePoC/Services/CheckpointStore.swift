import Foundation

/// Atomic file-backed persistence for workload checkpoints and recovery metadata.
final class CheckpointStore {
    private let fileManager = FileManager.default
    let checkpointURL: URL
    let historyURL: URL

    init(baseDirectory: URL? = nil) {
        let dir: URL
        if let baseDirectory {
            dir = baseDirectory
        } else {
            let appSupport = FileManager.default.urls(for: .applicationSupportDirectory, in: .userDomainMask).first
                ?? FileManager.default.temporaryDirectory
            dir = appSupport.appendingPathComponent("NSOLifecyclePoC", isDirectory: true)
        }
        try? fileManager.createDirectory(at: dir, withIntermediateDirectories: true)
        self.checkpointURL = dir.appendingPathComponent("active_checkpoint.json")
        self.historyURL = dir.appendingPathComponent("checkpoint_history.json")
    }

    func save(_ record: CheckpointRecord) throws {
        let encoder = JSONEncoder()
        encoder.outputFormatting = [.prettyPrinted, .sortedKeys]
        encoder.dateEncodingStrategy = .iso8601
        let data = try encoder.encode(record)
        try data.write(to: checkpointURL, options: .atomic)
    }

    func load() -> CheckpointRecord? {
        guard fileManager.fileExists(atPath: checkpointURL.path) else { return nil }
        guard let data = try? Data(contentsOf: checkpointURL) else { return nil }
        let decoder = JSONDecoder()
        decoder.dateDecodingStrategy = .iso8601
        return try? decoder.decode(CheckpointRecord.self, from: data)
    }

    func archiveToHistory(_ record: CheckpointRecord) {
        var existing = loadHistory()
        existing.insert(record, at: 0)
        if existing.count > 25 {
            existing = Array(existing.prefix(25))
        }
        let encoder = JSONEncoder()
        encoder.outputFormatting = [.prettyPrinted, .sortedKeys]
        encoder.dateEncodingStrategy = .iso8601
        if let data = try? encoder.encode(existing) {
            try? data.write(to: historyURL, options: .atomic)
        }
    }

    func loadHistory() -> [CheckpointRecord] {
        guard let data = try? Data(contentsOf: historyURL) else { return [] }
        let decoder = JSONDecoder()
        decoder.dateDecodingStrategy = .iso8601
        return (try? decoder.decode([CheckpointRecord].self, from: data)) ?? []
    }

    func clearActive() throws {
        if fileManager.fileExists(atPath: checkpointURL.path) {
            try fileManager.removeItem(at: checkpointURL)
        }
    }
}
