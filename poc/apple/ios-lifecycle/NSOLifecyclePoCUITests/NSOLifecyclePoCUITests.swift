import XCTest

final class NSOLifecyclePoCUITests: XCTestCase {
    override func setUpWithError() throws {
        continueAfterFailure = false
    }

    @MainActor
    func testForegroundWorkloadBackgroundTransitionAndCheckpointRestoration() throws {
        let app = XCUIApplication()
        app.launchArguments = ["-resetTab"]
        app.launch()

        let scenePhase = app.staticTexts["scenePhaseValue"]
        XCTAssertTrue(scenePhase.waitForExistence(timeout: 5))
        XCTAssertTrue(scenePhase.label.contains("active"), "Unexpected label: \(scenePhase.label)")

        let startButton = app.buttons["startWorkloadButton"]
        XCTAssertTrue(startButton.waitForExistence(timeout: 5))
        startButton.tap()

        // Let the bounded workload advance for a couple of units in foreground
        Thread.sleep(forTimeInterval: 2.5)

        // Move to Home Screen (triggers willResignActive -> didEnterBackground)
        XCUIDevice.shared.press(.home)
        Thread.sleep(forTimeInterval: 4.0)

        // Re-activate app from background
        app.activate()
        XCTAssertTrue(scenePhase.waitForExistence(timeout: 5))
        XCTAssertTrue(scenePhase.label.contains("active"), "Unexpected label after return: \(scenePhase.label)")

        // Stop workload cleanly
        let stopButton = app.buttons["stopWorkloadButton"]
        if stopButton.exists {
            stopButton.tap()
        }

        // Switch to Logs & State tab and verify checkpoint exists
        app.tabBars.buttons["Logs & State"].tap()
        let cpTitle = app.staticTexts["activeCheckpointTitle"]
        XCTAssertTrue(cpTitle.waitForExistence(timeout: 5))

        // Terminate (simulates explicit termination / force quit) and relaunch
        app.terminate()
        app.launchArguments = []
        app.launch()

        // Note: on iOS, explicit termination clears @SceneStorage, whereas atomic disk checkpoint persists.
        let cpTitleAfterRelaunch = app.staticTexts["activeCheckpointTitle"]
        if !cpTitleAfterRelaunch.waitForExistence(timeout: 2) {
            app.tabBars.buttons["Logs & State"].tap()
        }
        XCTAssertTrue(cpTitleAfterRelaunch.waitForExistence(timeout: 5))

        // Return to Lifecycle tab and resume from persisted checkpoint
        app.tabBars.buttons["Lifecycle"].tap()
        let resumeBtn = app.buttons["resumeCheckpointButton"]
        XCTAssertTrue(resumeBtn.waitForExistence(timeout: 5))
        resumeBtn.tap()
        Thread.sleep(forTimeInterval: 1.5)
        if stopButton.exists {
            stopButton.tap()
        }
    }

    @MainActor
    func testBackgroundAPIsLabSchedulingFeedback() throws {
        let app = XCUIApplication()
        app.launchArguments = ["-resetTab"]
        app.launch()

        app.tabBars.buttons["BG APIs"].tap()
        let scheduleRefreshBtn = app.buttons["scheduleRefreshButton"]
        XCTAssertTrue(scheduleRefreshBtn.waitForExistence(timeout: 5))
        scheduleRefreshBtn.tap()

        let resultText = app.staticTexts["bgScheduleResultText"]
        XCTAssertTrue(resultText.waitForExistence(timeout: 5))
        XCTAssertFalse(resultText.label.isEmpty)

        let continuedQueueBtn = app.buttons["scheduleContinuedQueueButton"]
        if continuedQueueBtn.exists {
            continuedQueueBtn.tap()
            Thread.sleep(forTimeInterval: 1.0)
            XCTAssertFalse(resultText.label.isEmpty)
        }
    }

    @MainActor
    func testLocalFixtureNetworkInterruptionAndResume() throws {
        let app = XCUIApplication()
        app.launchArguments = ["-resetTab"]
        app.launch()

        app.tabBars.buttons["BG APIs"].tap()
        let slowBtn = app.buttons["presetSlowButton"]
        XCTAssertTrue(slowBtn.waitForExistence(timeout: 5))
        slowBtn.tap()

        let startTransferBtn = app.buttons["startTransferButton"]
        startTransferBtn.tap()

        // Allow partial bytes from local fixture server, then interrupt with resumeData
        Thread.sleep(forTimeInterval: 1.8)
        let interruptBtn = app.buttons["interruptTransferButton"]
        XCTAssertTrue(interruptBtn.waitForExistence(timeout: 5))
        interruptBtn.tap()

        let statusText = app.staticTexts["transferStatusText"]
        let interruptedPredicate = NSPredicate(format: "label CONTAINS 'resumeData' OR label CONTAINS 'Completed transfer'")
        let exp = expectation(for: interruptedPredicate, evaluatedWith: statusText)
        wait(for: [exp], timeout: 10.0)

        let resumeBtn = app.buttons["resumeTransferButton"]
        if resumeBtn.isEnabled {
            resumeBtn.tap()
        }
        let completedPredicate = NSPredicate(format: "label CONTAINS 'Completed transfer (1048576 bytes)'")
        let exp2 = expectation(for: completedPredicate, evaluatedWith: statusText)
        wait(for: [exp2], timeout: 20.0)
    }

    @MainActor
    func testUIApplicationBackgroundTaskProbeAndReturn() throws {
        let app = XCUIApplication()
        app.launchArguments = ["-resetTab"]
        app.launch()

        let startButton = app.buttons["startWorkloadButton"]
        XCTAssertTrue(startButton.waitForExistence(timeout: 5))
        startButton.tap()

        let probeButton = app.buttons["bgExpirationProbeButton"]
        XCTAssertTrue(probeButton.waitForExistence(timeout: 5))
        probeButton.tap()

        XCUIDevice.shared.press(.home)
        Thread.sleep(forTimeInterval: 34.0)

        app.activate()
        let scenePhase = app.staticTexts["scenePhaseValue"]
        XCTAssertTrue(scenePhase.waitForExistence(timeout: 5))
        XCTAssertTrue(scenePhase.label.contains("active"))

        let stopButton = app.buttons["stopWorkloadButton"]
        if stopButton.exists {
            stopButton.tap()
        }
    }
}
