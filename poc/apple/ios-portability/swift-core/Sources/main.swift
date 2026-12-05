import Foundation

// CLI runner: same contract as `java nso.core.CoreSelfTest <fixtureDir>`.
let args = CommandLine.arguments
let dir = args.count > 1 ? args[1] : "fixtures"
for line in runSelfTest(dir: dir) { print(line) }
