# CLAUDE.md

Guidance for Claude Code in this repository.

## What this repo is

Research + PoC to run the legacy J2ME client NSO (Ninja School) **headless**, with automation
("auto farm" grinding, "Quạt" buffing) driven from a local web dashboard, plus a desktop JAR.

- Targets: macOS CLI (later iOS); since 2026-12-09 also a Linux VPS running the farm daemon 24/7
  (P1 platform/sandbox, P2 remote UI, P3 systemd/deploy).
- macOS behaviour must stay unchanged. Linux claims are NOT TESTED until run on Linux.
- Docs, READMEs and UI strings are **Vietnamese**; keep new docs/UI text Vietnamese.

## Hard rules

- **Never modify** `legacy/` or `NSO-CLI/` (incl. pinned jars in `NSO-CLI/lib/`, `game.jar` =
  `aaf40eba…57d3de`). Verify with `python3 tooling/audit_snapshot.py --check`. Legacy behaviour
  is patched **in memory** (`LegacyGuardAgent`) or via reflection, never by rewriting jars.
- No external deps, no Maven/Gradle/JUnit, no downloads. JDK 21 `javac`/`jar`, hand-written test
  runners; Node only for `node --check` and DOM-less UI tests.
- Network **denied by default**. Never start/login/restart live slots, approve P5 windows or extend
  policies to "test" a change — those are user decisions. Offline tests: fake worlds/sockets +
  `sandbox-exec` deny-all.
- No passwords in args, logs, profile JSON or RMS. Credentials live in Keychain (`Secrets`) and
  reach the worker only over UDS/stdin.
- Runtime state dirs go under `Platform.runtimeRoot()`: `/private/tmp/nso-poc/` (macOS),
  `/tmp/nso-poc` or `NSO_POC_ROOT` (Linux). Real workers always run behind the network-deny layer
  (`sandbox-exec` / `unshare -r -n`); no layer → refuse to start.
- Legacy hooks: pin by descriptor through `LegacyAccess`, fail closed on hash/mapping mismatch.
  Unsupported options are **rejected** at activation, never silently ignored.
- Desktop (`poc/desktop`): every feature/plan ships with **touch UI** — screens go through
  `AutoMenu.show()` → `TouchPanel`, reachable without F-keys, covered by `tests/TouchTests.java`.
  F6/F7/F8 are shortcuts only.
- Evidence labels VERIFIED / INFERRED / UNKNOWN: don't upgrade a claim without evidence.

## Build & run

```sh
poc/build.sh                      # -> poc/build/nso-poc.jar (+ fake-midlet.jar)
poc/nso-farmd --mode fake --state /private/tmp/nso-farm-demo --port 8787   # offline dashboard
poc/nso-farmd --mode live         # real servers via the daemon's egress relay
poc/nso-poc runtime start --state /private/tmp/nso-poc/dev                 # one headless runtime
poc/desktop/build.sh              # desktop NSO-Auto.jar; java -jar poc/desktop/NSO-Auto.jar [--verify]
```

- Stop a running daemon before `poc/build.sh`: it wipes `poc/build/`, which live workers load from.
- Modes: `fake` (no game), `offline` (real start → `NETWORK_GATE_P5`), `live`, `p5` (`--policy`).
- Time zone: `--time-zone <IANA>` > `NSO_FARM_TZ` > host default; invalid → `INVALID_TIME_ZONE`.
- Dashboard `http://127.0.0.1:8787`: token in `<state>/token`, or `POST /api/login` with users from
  `--add-user NAME --role admin|player|viewer` (`<state>/users.json`, PBKDF2).
- Roles: `admin`; `player` owns slots from `POST /api/play`, no mods/accounts/proxies/users;
  `viewer` read-only.
- `/play.html#slot=XX`: PNG stream (`/api/slots/XX/stream?fps=5..20`) + real key/pointer input.
- Mods (`POST /api/mods`, `<state>/mods/`) checked fail-closed by `ModCompat`. Game accounts in
  `<state>/accounts.json`, passwords in `Secrets` as `account-acc-<id>`.
- Remote (P2): daemon binds loopback only; `--public-origin https://HOST` extends Host/Origin
  allowlists, `--keep-token`, `--viewer` (read-only token), `--print-links`.

## Tests

No per-test filter: each suite is a `main()` printing `PASS/FAIL name`, non-zero exit on failure.

```sh
poc/scripts/run-tests.sh unit|integration|all   # runtime PoC
poc/farm/test-mapping.sh | test.sh | test-packets.sh | test-bridge.sh | test-p5-network.sh
poc/farm/test-follow.sh | test-visit.sh | test-app-mapping.sh | test-mods.sh   # isolated build
poc/desktop/test.sh                 # desktop: StoneRoute/Session/Level/Touch + packet suites
node poc/farm/tests/UIAppTests.js   # and the other poc/farm/tests/UI*Tests.js
poc/farm/soak-offline.sh 5 2        # real guarded workers offline (minutes, workers)
poc/scripts/test-linux-docker.sh | test-remote-caddy.sh | test-deploy-docker.sh   # local images
python3 tooling/check_legacy_descriptors.py --check-manifest poc/farm/resources/farm/legacy-members.json
python3 tooling/check_docs.py --matrix
python3 tooling/update_servers.py --check
```

- `test.sh`, `test-mapping.sh` etc. rebuild into `poc/build/` and overwrite committed evidence in
  `poc/farm/results/*-last-run.txt`. With a daemon running, prefer the isolated scripts
  (`NSO_POC_BUILD_OUT=/private/tmp/nso-poc/build-*`).
- Suites loading `game.jar` run under `sandbox-exec -f poc/scripts/deny-network.sb` with
  `-javaagent:nso-poc.jar=<game.jar>`.

## Architecture

`poc/build.sh` compiles all trees into one `nso-poc.jar` (Java 17 target), classpath
`NSO-CLI/lib/MICRO_NST.jar` (MicroEmulator 2.0.4 + game).

- `poc/runtime-adapter` — `WorkerMain`: per-runtime JVM, headless MicroEmulator, JSON-line UDS
  control, frame capture, RMS, network audit (GCF + DNS SPI + ProxySelector).
- `poc/runtime-launcher` — `nso-poc runtime …` CLI; worker identity = PID + start instant.
- `poc/persistence-adapter` — `.rs` RMS inspector/quarantine.
- `poc/farm` (`nso.farm`) — farm daemon:
  - `FarmDaemon`: loopback HTTP + SSE, token/Host/Origin/session/RBAC; serves `resources/farm/`.
  - `SlotManager`: ≤16 slot profiles, supervisor with retry/backoff, one worker process per slot
    (`ProcessWorker` / `FakeWorkerMain`), multi-Fan coordination (`SharedTargets`).
  - Reflection boundary: `LegacyAccess` (name **and** descriptor), `LegacyBridge`,
    `LegacyGamePort` (obfuscated `bK`, `aM`, `bj`, `bP`), `NativeApp` (HTML of native menus).
  - Pure logic: `LoginController`, `SkillScheduler`, `BuffPolicy`, `BuffTargetQueue`,
    `BuffVisitController`, `FollowController`, `DailyQuestController` (+ Tà Thú task `v`).
  - Network: game GCF socket → UDS (`DirectGameConnector`) → `GameEgressRelay` → fixed IP:port or
    `Socks5` proxy. Proxy failure is latched and stops the slot; never a direct fallback.
  - Data: `GameCatalog`, `BuffEffects`, `SlotEvents`, `DeathTracker`, `BuffRecovery`, opt-in
    `Notifier`, `FarmRates`, `SoakRecorder`. `resources/farm/servers.json` + `.sha256`: edit both.
- `poc/desktop` — desktop `NSO-Auto.jar`: `AutoMenu` (Farm đá, Vận hành 24/7), `LevelMenu`/
  `Leveling` (Lên cấp), `StoneRoute`, `DesktopSession`, `TouchPanel` (touch UI). README Vietnamese.
- `poc/apple/*` — iOS/macOS investigations (energy harness, lifecycle, j2objc spike).
- `poc/deploy` — Linux VPS (P3): `bundle.sh`, `deploy.sh`, `install.sh` (user `nso`, `/opt/nso`,
  unit enabled never started), `check-host.sh`. Guide: `poc/deploy/README.md`.
- `tooling/` — offline Python checks. `docs/` — start at `docs/README.md`; farm plan
  `docs/roadmap/auto-grind-buff-plan.md`; live status `poc/farm/README.md`.
