import Combine
import Foundation

@MainActor
final class BackgroundTransferManager: NSObject, ObservableObject {
    @Published var fixtureURLString: String = "http://127.0.0.1:8765/fixture.bin"
    @Published var isDiscretionary: Bool = false
    @Published private(set) var transferStatus: String = "Idle"
    @Published private(set) var bytesWritten: Int64 = 0
    @Published private(set) var totalBytesExpected: Int64 = 0
    @Published private(set) var hasResumeData: Bool = false
    @Published private(set) var lastCompletedFileSize: Int64?

    private let logger: EventLogger
    private let envMonitor: SystemEnvironmentMonitor
    private var backgroundSession: URLSession!
    private var activeTask: URLSessionDownloadTask?
    private var resumeData: Data?
    var backgroundCompletionHandler: (() -> Void)?

    init(logger: EventLogger, envMonitor: SystemEnvironmentMonitor) {
        self.logger = logger
        self.envMonitor = envMonitor
        super.init()
        recreateSession(discretionary: false)
    }

    func recreateSession(discretionary: Bool) {
        let identifier = discretionary
            ? "com.nso.poc.lifecycle.bgtransfer.discretionary"
            : "com.nso.poc.lifecycle.bgtransfer.standard"
        let config = URLSessionConfiguration.background(withIdentifier: identifier)
        config.isDiscretionary = discretionary
        config.sessionSendsLaunchEvents = true
        config.waitsForConnectivity = true
        self.backgroundSession = URLSession(configuration: config, delegate: self, delegateQueue: nil)
    }

    func startDownload() {
        guard let url = URL(string: fixtureURLString) else {
            transferStatus = "Invalid fixture URL"
            return
        }
        recreateSession(discretionary: isDiscretionary)
        bytesWritten = 0
        totalBytesExpected = 0
        lastCompletedFileSize = nil
        resumeData = nil
        hasResumeData = false

        let task = backgroundSession.downloadTask(with: url)
        activeTask = task
        transferStatus = "Downloading from \(url.absoluteString)..."
        log("BGURLSession", "Started background download (discretionary=\(isDiscretionary))")
        task.resume()
    }

    func cancelWithResumeData() {
        guard let task = activeTask else { return }
        task.cancel { [weak self] data in
            Task { @MainActor [weak self] in
                guard let self else { return }
                self.resumeData = data
                self.hasResumeData = (data != nil)
                self.activeTask = nil
                self.transferStatus = data != nil
                    ? "Cancelled with \(data!.count) bytes resumeData"
                    : "Cancelled without resumeData"
                self.log("BGURLSession", self.transferStatus)
            }
        }
    }

    func resumeInterruptedDownload() {
        guard let data = resumeData else {
            transferStatus = "No resumeData available"
            return
        }
        let task = backgroundSession.downloadTask(withResumeData: data)
        activeTask = task
        resumeData = nil
        hasResumeData = false
        transferStatus = "Resuming download from resumeData..."
        log("BGURLSession", "Resumed background download from resumeData")
        task.resume()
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

extension BackgroundTransferManager: URLSessionDownloadDelegate {
    nonisolated func urlSession(
        _ session: URLSession,
        downloadTask: URLSessionDownloadTask,
        didWriteData bytesWritten: Int64,
        totalBytesWritten: Int64,
        totalBytesExpectedToWrite: Int64
    ) {
        Task { @MainActor in
            self.bytesWritten = totalBytesWritten
            self.totalBytesExpected = totalBytesExpectedToWrite
        }
    }

    nonisolated func urlSession(
        _ session: URLSession,
        downloadTask: URLSessionDownloadTask,
        didFinishDownloadingTo location: URL
    ) {
        let tempCopy = FileManager.default.temporaryDirectory.appendingPathComponent("nso_fixture_\(UUID().uuidString).bin")
        let size: Int64
        do {
            try FileManager.default.copyItem(at: location, to: tempCopy)
            let attrs = try FileManager.default.attributesOfItem(atPath: tempCopy.path)
            size = (attrs[.size] as? NSNumber)?.int64Value ?? 0
            try? FileManager.default.removeItem(at: tempCopy)
        } catch {
            size = -1
        }
        Task { @MainActor in
            self.lastCompletedFileSize = size
            self.activeTask = nil
            self.transferStatus = "Completed transfer (\(size) bytes)"
            self.log("BGURLSession", "Completed background transfer (\(size) bytes)")
        }
    }

    nonisolated func urlSession(
        _ session: URLSession,
        task: URLSessionTask,
        didCompleteWithError error: Error?
    ) {
        guard let error else { return }
        let nsError = error as NSError
        let recoveredResume = nsError.userInfo[NSURLSessionDownloadTaskResumeData] as? Data
        Task { @MainActor in
            self.activeTask = nil
            if let recoveredResume {
                self.resumeData = recoveredResume
                self.hasResumeData = true
                self.transferStatus = "Interrupted (\(error.localizedDescription)); captured \(recoveredResume.count)B resumeData"
            } else {
                self.transferStatus = "Failed: \(error.localizedDescription)"
            }
            self.log("BGURLSession", self.transferStatus)
        }
    }

    nonisolated func urlSessionDidFinishEvents(forBackgroundURLSession session: URLSession) {
        Task { @MainActor in
            self.log("BGURLSession", "urlSessionDidFinishEvents(forBackgroundURLSession:)")
            self.backgroundCompletionHandler?()
            self.backgroundCompletionHandler = nil
        }
    }
}
