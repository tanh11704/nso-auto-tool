# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## What this repo is

A research + PoC effort to run a legacy J2ME game client (NSO / Ninja School) **headless on macOS** with an automation layer ("auto farm" grinding and "Quạt" buffing) driven from a local web dashboard. Targets: **macOS CLI (later iOS)** and, since 2026-12-09, a **Linux VPS** running the farm daemon 24/7 with a remote dashboard (plan: P1 platform/sandbox, P2 remote UI access, P3 systemd/deploy). macOS behaviour must stay unchanged; Linux claims are NOT TESTED until run on Linux.

Project docs, READMEs and UI strings are written in **Vietnamese**; keep new docs and UI text in Vietnamese to match.

## Hard rules

- **Never modify** anything under `legacy/` or `NSO-CLI/` (including the pinned jars in `NSO-CLI/lib/`). Code relies on their SHA-256 (`game.jar` = `aaf40eba…57d3de`); `python3 tooling/audit_snapshot.py --check` verifies the originals are untouched. Patches to legacy behaviour are done **in memory** (`LegacyGuardAgent` java agent) or via reflection, never by rewriting jars.
- No external dependencies, no Maven/Gradle/JUnit, no downloads. Plain JDK 21 `javac`/`jar`, hand-written test runners, Node only for `node --check` and the DOM-less UI tests.
- Network is **denied by default**. Do not start/login/restart live slots, approve P5 windows, or extend policies to "test" a change; those are explicit user decisions. Offline tests use fake worlds/sockets plus `sandbox-exec` deny-all.
- Every desktop (`poc/desktop`) feature/plan must ship with touch UI: screens go through `AutoMenu.show()` → `TouchPanel` (tap, toggle, picker, on-screen keyboard, swipe, footer buttons), reachable without F-keys, covered in `tests/TouchTests.java`. Function keys are shortcuts only.
- Never put passwords in args, logs, profile JSON or RMS. Credentials live in macOS Keychain (`Secrets`) and cross to the worker only over the UDS/stdin.
- State dirs for the runtime PoC must be under the runtime root `nso.poc.common.Platform.runtimeRoot()`: `/private/tmp/nso-poc/` on macOS (sandbox profile, UDS path-length limit), `/tmp/nso-poc` or `NSO_POC_ROOT` on Linux. Real workers always run behind the OS network-deny layer (`Platform.networkDenyPrefix`: sandbox-exec on macOS, `unshare -r -n` netns on Linux); no layer → refuse to start.

## Build & run

```sh
poc/build.sh                      # builds poc/build/nso-poc.jar (+ fake-midlet.jar); JDK 21 required
poc/nso-farmd --mode fake --state /private/tmp/nso-farm-demo --port 8787   # dashboard, offline simulation
poc/nso-farmd --mode live         # real servers via the daemon's egress relay
poc/nso-poc runtime start --state /private/tmp/nso-poc/dev                 # single headless runtime PoC
```

Schedules: `--time-zone <IANA>` overrides `NSO_FARM_TZ`; absent both, the host default is retained. Deploy env selects `Asia/Ho_Chi_Minh`. Invalid IDs fail with `INVALID_TIME_ZONE`.

Dashboard: `http://127.0.0.1:8787`, bearer token is in `<state>/token` (regenerated each daemon start), or sign in via `POST /api/login` with web users (`Users`, `<state>/users.json`, PBKDF2-HMAC-SHA256; provision via `nso-farmd --state DIR --add-user NAME --role admin|player|viewer`). Roles: `admin`, `player` (owns slots created via `POST /api/play`, cannot upload/delete mods or read accounts/proxies/users), and `viewer` (read-only). Direct play page `/play.html#slot=XX` streams PNG frames (`GET /api/slots/XX/stream?fps=5|10|15|20`) and sends real key/pointer input (`play-key`, `play-pointer`, `play-release`). Mods uploaded by admins (`POST /api/mods`, `ModStore` under `<state>/mods/`) are checked fail-closed by `ModCompat` against `resources/farm/legacy-members.json` and guard targets; reusable game accounts live in `Accounts` (`<state>/accounts.json`, passwords in `Secrets` as `account-acc-<id>`). Remote access (P2): the daemon still binds loopback only; `--public-origin https://HOST` (repeatable) adds a proxy/tunnel entry point to the Host/Origin allowlists, `--keep-token` keeps tokens across restarts, `--viewer` adds a read-only `viewer-token` (GET allowlist in `RemoteAccess.viewerAllowed`, redacted profile/proxies), `--print-links` prints sign-in links; without a terminal no token is printed to the log. Daemon modes: `fake` (FakeWorkerMain, no game), `offline` (config only; real start returns `NETWORK_GATE_P5`), `live`, `p5` (needs an approved `--policy`). Stop a running daemon (Ctrl+C) before running `poc/build.sh`: it wipes `poc/build/`, which live workers load from.

## Tests

There is no per-test filter; each suite is a `main()` that prints `PASS/FAIL name` and exits non-zero on failure. To run one suite, run its script (or compile that one `poc/farm/tests/*.java` and invoke `nso.farm.<Suite>` the way the script does).

```sh
poc/scripts/run-tests.sh unit|integration|all   # runtime PoC (PocTests); writes poc/tests/results/last-run.txt
poc/farm/test-mapping.sh      # scheduler / login state machine (MappingTests)
poc/farm/test.sh              # profiles / daemon / HTTP / P5 gate (FarmTests)
poc/farm/test-packets.sh      # real game.jar, fake world/socket, sandbox deny-all
poc/farm/test-bridge.sh       # real worker over UDS, guard agent, readback/PNG
poc/farm/test-p5-network.sh   # relay + sandbox + GCF, loopback TCP only
poc/farm/test-follow.sh | test-visit.sh | test-app-mapping.sh | test-mods.sh   # aggregate suites in an ISOLATED build
node poc/farm/tests/UIAppTests.js   # (also UIViewerTests, UIAuthTests, UISettingsTests, UIVisitTests, UICatalogTests, UIDailyTests, UITaThuTests, UILoginTests, UIGameViewTests, UIPlayTests, UIModsTests)
poc/farm/soak-offline.sh 5 2  # real guarded workers offline (minutes, workers), isolated build, RSS/thread/FD verdict
poc/scripts/test-linux-docker.sh   # all offline suites on Linux in a LOCAL docker image (--pull never, --network none), netns + fail-closed runs
poc/scripts/test-remote-caddy.sh   # P2 e2e: Linux daemon behind Caddy TLS (local images, --network none): Host/Origin, viewer, SSE, no token in log
poc/scripts/test-deploy-docker.sh  # P3: bundle -> install.sh --no-systemd -> check-host.sh (+soak as nso) -> daemon with the unit env, update, refusals
python3 tooling/check_legacy_descriptors.py   # every legacy member reference vs javap of pinned game.jar (--self-test, --emit-manifest, --check-manifest)
python3 tooling/check_legacy_descriptors.py --check-manifest poc/farm/resources/farm/legacy-members.json
python3 tooling/check_docs.py --matrix   # docs links / required paths
```

`test.sh`, `test-mapping.sh` etc. rebuild into `poc/build/` and overwrite `poc/farm/results/*-last-run.txt` (these result files are committed evidence). When a daemon may be running, prefer the `test-follow/visit/app-mapping.sh` scripts: they build into `/private/tmp/nso-poc/build-*` via `NSO_POC_BUILD_OUT` and assert the active `poc/build/nso-poc.jar` hash is unchanged. Suites that load `game.jar` run under `sandbox-exec -f poc/scripts/deny-network.sb` with `-javaagent:nso-poc.jar=<game.jar>`.

## Architecture

`poc/build.sh` compiles every source tree below into **one** `nso-poc.jar` (Java 17 target; `AuditResolverProvider` separately at 21), classpath `NSO-CLI/lib/MICRO_NST.jar` (MicroEmulator 2.0.4 + the game).

- **`poc/runtime-adapter`** — `nso.poc.worker.WorkerMain`: the per-runtime JVM. Boots MicroEmulator headless around the game MIDlet, serves a JSON-line control protocol on a Unix domain socket, does frame capture (`FramePixels`), RMS, and a network audit layer (GCF + DNS SPI + ProxySelector) that complements OS-level `sandbox-exec`.
- **`poc/runtime-launcher`** — `nso-poc runtime …` CLI that starts/stops/queries one WorkerMain; the worker outlives the CLI, identity = PID + start instant.
- **`poc/persistence-adapter`** — MicroEmulator `.rs` RMS inspector/quarantine.
- **`poc/farm`** (`nso.farm`) — the farm daemon:
  - `FarmDaemon`: loopback HTTP + SSE server (token/Host/Origin/session/RBAC checks), serves `resources/farm/` (vanilla `index.html`/`app.js`/`play.html`/`play.js`/`style.css`). Uses `ModStore` (`<state>/mods/`), `Accounts` (`<state>/accounts.json`), `Users` (`<state>/users.json`), and `ModCompat` (against `resources/farm/legacy-members.json`).
  - `SlotManager`: owns up to 16 slot profiles (`Profiles`, strict JSON via `Data`), desired state, a serialized tick/supervisor with retry/backoff, and one isolated worker process per running slot (`ProcessWorker` real / `FakeWorkerMain` fake, both over JSON-line UDS). Also coordinates multiple Fans (buffers) across target slots (`SharedTargets`).
  - Inside the worker, the game is driven through a **reflection boundary**: `LegacyAccess` (resolve every obfuscated member by name **and** descriptor), `LegacyBridge` (config/readback), `LegacyGamePort` (login/char-select/skills/activation against obfuscated classes like `bK`, `aM`, `bj`, `bP`), `NativeApp` (HTML projection of the client's own menus/forms for "app control" mode).
  - Automation logic is kept pure/testable: `LoginController` (nonblocking state machine; supervisor owns retries), `SkillScheduler`, `BuffPolicy`, `BuffTargetQueue`, `BuffVisitController`, `FollowController`, `DailyQuestController` (daily quests: drives the client's own quest task `o` on a schedule, then travels back and re-activates grinding; with `Spec.TA_THU` the same run drives the Tà Thú task `v`, one round per remaining turn).
  - Networking: workers are always INET-denied by sandbox. The game's GCF socket is redirected (`DirectGameConnector`) to a UDS, and `GameEgressRelay` in the daemon forwards it either to one fixed numeric IP:port resolved by the daemon (DIRECT, "shared" slots) or, in live mode for proxy slots, through `Socks5` to the pinned proxy IP with the game host sent as a name (SOCKS5). A proxy failure is latched (`PROXY_DOWN`/`PROXY_AUTH_FAILED`), closes the relay and stops the slot terminally; there is never a direct fallback. `P5Policy`/`P5Evidence` model approved windows.
  - Game data: `GameCatalog` parses the client's own RMS caches (`vjmap`, `vjitem`) into per-server map/item/mob/NPC names (`catalog/<server>.json`, `/api/catalog/<server>`); `BuffEffects` learns skill → effect-template bindings from targets' own `aM.A` effect lists; `SlotEvents` keeps 200 safe events per slot plus rotated private event files; `DeathTracker` counts deaths in a sliding hour, `BuffRecovery` owns Fan self-resurrection. `Notifier` is opt-in, uses Secrets ref `notify`, fixed HTTPS hosts, a bounded separate queue and no proxy/redirects. `FarmRates` and `SoakRecorder` (`metrics/slot-XX.jsonl`) give rates and soak evidence.
  - `resources/farm/servers.json` + `.sha256` is the pinned server catalog; edit both together.
- **`poc/apple/*`** — separate iOS/macOS investigations (energy harness in Python/Swift, iOS lifecycle Xcode project, j2objc/Swift portability spike), each with its own README and scripts.
- **`poc/deploy`** — Linux VPS deploy (P3): `bundle.sh` (dev machine, isolated build + pinned jars + SHA256SUMS), `deploy.sh USER@HOST`, `install.sh` (root: user `nso`, `/opt/nso`, unit `nso-farmd` enabled but never started, AppArmor profile for the dedicated `/opt/nso/bin/unshare`, systemd-creds key), `check-host.sh [--soak M W]`. Runtime root `/var/lib/nso-farm/runtime`, state `/var/lib/nso-farm/state`. Guide: `poc/deploy/README.md` (Vietnamese).
- **`tooling/`** — offline Python checks (hash audit, docs links, class completeness).
- **`docs/`** — research, architecture (most items still "Proposed"), ADRs, PoC reports. Start from `docs/README.md`; the farm plan is `docs/roadmap/auto-grind-buff-plan.md`, current farm behaviour and live-run status are in `poc/farm/README.md`. Evidence labels: VERIFIED / INFERRED / UNKNOWN — don't upgrade a claim without evidence.

When adding a legacy hook, pin it by descriptor through `LegacyAccess` and fail closed (refuse/terminate the worker) on hash or mapping mismatch, as the existing code does. Unsupported options must be **rejected** at activation, never silently ignored.
