import Foundation

// iOS app-bundle runner: fixtures loaded from the app bundle (ResourcePort over Bundle.main),
// report written to stdout (captured by `simctl launch --console`) and to the app's Documents dir.
let dir = (Bundle.main.resourcePath ?? ".") + "/fixtures"
let lines = runSelfTest(dir: dir)
let report = lines.joined(separator: "\n") + "\n"
print(report, terminator: "")
let docs = FileManager.default.urls(for: .documentDirectory, in: .userDomainMask)[0]
try? report.write(to: docs.appendingPathComponent("selftest.txt"), atomically: true, encoding: .utf8)
print("WROTE \(docs.path)/selftest.txt sandboxed=\(docs.path.contains("/data/Containers/Data/Application/"))")
Thread.sleep(forTimeInterval: 1.0) // let `simctl launch` attach before the process exits
exit(0)
