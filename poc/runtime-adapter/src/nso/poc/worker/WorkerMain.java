package nso.poc.worker;

import java.io.File;
import java.lang.management.GarbageCollectorMXBean;
import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.lang.management.ThreadMXBean;
import java.lang.reflect.Field;
import java.net.StandardProtocolFamily;
import java.net.UnixDomainSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.CRC32;
import javax.microedition.lcdui.Canvas;
import javax.microedition.midlet.MIDlet;
import javax.microedition.rms.InvalidRecordIDException;
import javax.microedition.rms.RecordStore;
import nso.poc.common.Json;
import org.microemu.DisplayAccess;
import org.microemu.DisplayComponent;
import org.microemu.EmulatorContext;
import org.microemu.MIDletAccess;
import org.microemu.MIDletBridge;
import org.microemu.app.Headless;
import org.microemu.app.ui.DisplayRepaintListener;
import org.microemu.device.DeviceFactory;
import org.microemu.device.MutableImage;
import org.microemu.device.impl.ButtonDetaultDeviceKeyCodes;
import org.microemu.device.impl.ButtonName;
import org.microemu.device.j2se.J2SEMutableImage;

/**
 * PoC worker: owns exactly one MicroEmulator Headless runtime in this JVM (one-process-per-runtime).
 * Does not modify legacy code: uses public MicroEmulator APIs + reflection read of one private field (display context).
 */
public final class WorkerMain {
    enum State { BOOTING, READY, FAILED, STOPPING }

    private static final AtomicReference<State> STATE = new AtomicReference<>(State.BOOTING);
    private static final AtomicLong FRAMES = new AtomicLong();
    private static volatile String failure;
    private static volatile MIDletAccess midlet;
    private static volatile long readyMs = -1;
    private static final long T0 = System.nanoTime();
    private static String[] headlessArgs;
    private static Path stateDir;
    private static String rmsMode;
    private static Path gamePath;
    private static nso.farm.LegacyBridge bridge;
    private static volatile Path socketPath;
    private static final java.io.PrintStream WORKER_LOG=System.out;
    private static final boolean FARM_GUARD=Boolean.getBoolean("nso.farm.guard");
    private static final java.util.concurrent.ConcurrentHashMap<Integer, Long> HELD_KEYS = new java.util.concurrent.ConcurrentHashMap<>();
    private static final AtomicReference<int[]> HELD_POINTER = new AtomicReference<>();
    private static final java.util.concurrent.atomic.AtomicBoolean INPUT_WATCHDOG_STARTED = new java.util.concurrent.atomic.AtomicBoolean();

    public static void main(String[] args) throws Exception {
        if(FARM_GUARD) {
            System.setOut(new java.io.PrintStream(java.io.OutputStream.nullOutputStream()));
            System.setErr(new java.io.PrintStream(java.io.OutputStream.nullOutputStream()));
            NetAudit.setSink(WORKER_LOG::println);
        }
        Map<String, String> opt = parse(args);
        String game = req(opt, "game");
        gamePath = Path.of(game);
        stateDir = Paths.get(req(opt, "state")).toAbsolutePath();
        rmsMode = opt.getOrDefault("rms", "file");
        long startupTimeout = Long.parseLong(opt.getOrDefault("startup-timeout-ms", "30000"));
        boolean canary = opt.containsKey("canary");
        boolean control = !"none".equals(opt.get("control"));
        long runMs = Long.parseLong(opt.getOrDefault("run-ms", "0"));

        emit(Json.obj().put("event", "worker.boot").put("pid", ProcessHandle.current().pid())
            .put("java", System.getProperty("java.version")).put("vm", System.getProperty("java.vm.name"))
            .put("os", System.getProperty("os.name") + " " + System.getProperty("os.version") + " " + System.getProperty("os.arch"))
            .put("awt_headless", String.valueOf(java.awt.GraphicsEnvironment.isHeadless()))
            .put("user_home", System.getProperty("user.home")).put("rms", rmsMode)
            .put("jvm_start_to_main_ms", System.currentTimeMillis() - ManagementFactory.getRuntimeMXBean().getStartTime()));

        try {
            nso.poc.common.Platform.requireIsolatedNetwork();
        } catch (Exception notIsolated) {
            fail("network isolation required: " + notIsolated.getMessage());
            System.exit(4);
        }
        if (!new File(game).isFile()) {
            fail("game jar not found: " + game);
            System.exit(3);
        }
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            emit(Json.obj().put("event", "worker.exit").put("state", STATE.get().name()).put("frames", FRAMES.get())
                .put("uptime_ms", ms()));
            Path s = socketPath;
            if (s != null) try { Files.deleteIfExists(s); } catch (Exception ignored) {}
        }, "poc-shutdown-hook"));

        String networkFile=System.getProperty("nso.farm.networkPolicy");
        if(networkFile!=null) {
            if(!FARM_GUARD)throw new IllegalStateException("LEGACY_FETCH_GUARD_REQUIRED");
            nso.farm.P5Policy policy=nso.farm.P5Policy.read(Path.of(networkFile));policy.requireApproved();NetAudit.enableDirect(policy,Path.of(System.getProperty("nso.farm.relaySocket")));
            Thread deadline=new Thread(()->{
                try{Thread.sleep(Math.max(1,java.time.Duration.between(java.time.Instant.now(),policy.deadline()).toMillis()));}
                catch(InterruptedException interrupted){Thread.currentThread().interrupt();}
                System.exit(0);
            },"p5-budget");deadline.setDaemon(true);deadline.start();
        }
        NetAudit.installProxySelector();
        NetAudit.installGcf(false);
        if (canary) emit(NetAudit.canary());

        if (control) startControlServer(stateDir.resolve("control.sock"));
        if(FARM_GUARD) {
            long owner=Long.getLong("nso.farm.ownerPid",0L);
            if(owner>0) {
                ProcessHandle parent=ProcessHandle.of(owner).orElseThrow();
                String instant=System.getProperty("nso.farm.ownerStart","");
                Thread watchdog=new Thread(()->{
                    try { while(parent.isAlive()&&parent.info().startInstant().map(Object::toString).orElse("").equals(instant)) Thread.sleep(1000); }
                    catch(InterruptedException interrupted) { Thread.currentThread().interrupt(); }
                    Runtime.getRuntime().halt(0);
                },"farm-owner-watchdog");watchdog.setDaemon(true);watchdog.start();
            }
        }

        // Surface MicroEmulator's swallowed UI messages (Message.error has no UI in headless mode).
        org.microemu.app.ui.Message.addListener((level, title, text, err) -> {
            if(FARM_GUARD) {
                emit(Json.obj().put("event","microemu.message").put("level",level).put("redacted",true));
                if(STATE.get()==State.BOOTING&&err!=null)fail("MIDLET_START_FAILED");
                return;
            }
            emit(Json.obj().put("event", "microemu.message").put("level", level).put("title", title).put("text", text)
                .put("error", err == null ? null : err.toString())
                .put("cause", err == null || err.getCause() == null ? null : err.getCause().toString()));
            if (err != null) err.printStackTrace(System.out);
            if (STATE.get() == State.BOOTING && title != null && title.startsWith("Error starting MIDlet")) {
                fail("MicroEmulator: " + text); // fail fast instead of waiting for the startup deadline
            }
        });
        // Optional screen size (MicroEmulator's resizable device); the client lays out from the canvas size, so a
        // larger screen shows more of the map. Absent = the default 176x220 device.
        String screen = opt.getOrDefault("screen", System.getProperty("nso.worker.screen"));
        if (screen == null || "176x220".equals(screen)) headlessArgs = new String[] {"--rms", rmsMode, game};
        else {
            int[] wh = screenSize(screen);
            headlessArgs = new String[] {"--rms", rmsMode, "--resizableDevice", String.valueOf(wh[0]), String.valueOf(wh[1]), game};
        }
        Thread boot = new Thread(() -> {
            try {
                Headless.main(headlessArgs.clone());
                emit(Json.obj().put("event", "headless.main.returned").put("t_ms", ms()));
            } catch (Throwable t) {
                fail("Headless.main threw " + t);
                t.printStackTrace();
            }
        }, "poc-bootstrap");
        boot.setDaemon(true);
        boot.start();

        String midletClass = readMidletClass(game);
        long deadline = System.nanoTime() + startupTimeout * 1_000_000L;
        while (STATE.get() == State.BOOTING && System.nanoTime() < deadline) {
            MIDlet cur = MIDletBridge.getCurrentMIDlet();
            if (cur != null && cur.getClass().getName().equals(midletClass)) {
                MIDletAccess a = MIDletBridge.getMIDletAccess(cur);
                if (a != null && a.getDisplayAccess() != null && a.getDisplayAccess().getCurrent() != null) {
                    midlet = a;
                    break;
                }
            }
            Thread.sleep(10);
        }
        if (midlet == null) {
            if (STATE.get() == State.BOOTING) fail("startup deadline " + startupTimeout + " ms exceeded (display not current)");
            emit(Json.obj().put("event", "worker.failed").put("reason", failure).put("threads", threadSummary()));
            if (!control) System.exit(4);
            // keep JVM alive so the parent can inspect, then parent stops/kills it.
            Thread.sleep(Long.MAX_VALUE);
        }
        // Re-apply after Common registered its default ConnectorImpl.
        NetAudit.installGcf(true);
        NetAudit.installProxySelector();
        installFrameCounter();
        readyMs = ms();
        STATE.set(State.READY);
        emit(Json.obj().put("event", "worker.ready").put("startup_ms", readyMs)
            .put("midlet", midlet.midlet.getClass().getName())
            .put("displayable", midlet.getDisplayAccess().getCurrent().getClass().getName())
            .put("gcf_unhooked_schemes", NetAudit.verifyGcf()).put("proxy_selector_hooked", NetAudit.proxySelectorInstalled())
            .put("record_store_manager", MIDletBridge.getRecordStoreManager().getClass().getName()));

        if (runMs > 0) {
            Thread.sleep(runMs);
            emit(Json.obj().put("event", "worker.run-ms.elapsed").put("metrics", metrics()));
            Map<String, Object> r = destroyProbe(1000);
            emit(Json.obj().put("event", "worker.destroy-probe").put("result", r));
            System.exit(0);
        }
        Thread.sleep(Long.MAX_VALUE);
    }

    // ---------------------------------------------------------------- control server

    private static void startControlServer(Path sock) throws Exception {
        Files.createDirectories(sock.getParent());
        Files.deleteIfExists(sock);
        ServerSocketChannel server = ServerSocketChannel.open(StandardProtocolFamily.UNIX);
        server.bind(UnixDomainSocketAddress.of(sock));
        Files.setPosixFilePermissions(sock,java.nio.file.attribute.PosixFilePermissions.fromString("rw-------"));
        socketPath = sock;
        Thread t = new Thread(() -> {
            while (true) {
                try (SocketChannel ch = server.accept()) {
                    String cmd = readLine(ch);
                    String resp;
                    try {
                        resp = handle(cmd).toString();
                    } catch (Throwable e) {
                        resp = Json.obj().put("ok", false).put("error", FARM_GUARD?"WORKER_COMMAND_FAILED":e.toString()).toString();
                    }
                    ByteBuffer response = ByteBuffer.wrap((resp + "\n").getBytes(StandardCharsets.UTF_8));
                    while (response.hasRemaining()) ch.write(response);
                } catch (Exception e) {
                    emit(Json.obj().put("event", "control.error").put("error", e.toString()));
                }
            }
        }, "poc-control");
        t.setDaemon(true);
        t.start();
        emit(Json.obj().put("event", "control.listening").put("socket", sock.toString()));
    }

    private static String readLine(SocketChannel ch) throws Exception {
        ByteBuffer b = ByteBuffer.allocate(64 * 1024);
        while (b.hasRemaining()) {
            int n = ch.read(b);
            if (n < 0) break;
            if (b.position() > 0 && b.get(b.position() - 1) == '\n') break;
        }
        b.flip();
        return StandardCharsets.UTF_8.decode(b).toString().trim();
    }

    static Json.Obj handle(String line) throws Exception {
        if (line.startsWith("{")) return farmCommand(nso.farm.Data.object(line));
        String[] w = line.split("\\s+");
        Json.Obj r = Json.obj().put("ok", true).put("cmd", w[0]).put("state", STATE.get().name());
        switch (w[0]) {
            case "status":
                return r.put("pid", ProcessHandle.current().pid()).put("uptime_ms", ms()).put("startup_ms", readyMs)
                    .put("frames", FRAMES.get()).put("failure", failure).put("net_attempts", NetAudit.attempts())
                    .put("rms", rmsMode).put("user_home", System.getProperty("user.home"));
            case "metrics":
                return r.put("metrics", metrics());
            case "health":
                return r.put("health", health());
            case "threads":
                return r.put("threads", threadSummary()).put("detail", threadDetail());
            case "net":
                return r.put("attempts", NetAudit.attempts()).put("recent", NetAudit.recent())
                    .put("gcf_unhooked_schemes", NetAudit.verifyGcf()).put("proxy_selector_hooked", NetAudit.proxySelectorInstalled());
            case "canary":
                return r.put("canary", NetAudit.canary());
            case "frame":
                return r.put("frame", frameInfo());
            case "press":
                requireReady();
                press(w[1], w.length > 2 ? Long.parseLong(w[2]) : 100);
                return r.put("pressed", w[1]);
            case "pause":
                requireReady();
                return r.put("result", pauseProbe());
            case "resume":
                return r.put("ok", false).put("result", Json.obj().put("supported", false)
                    .put("reason", "legacy GameMidlet.pauseApp() is a no-op (bytecode: return); resume has no paused state to leave; calling startApp() again would re-run init (Display.setCurrent etc.) — not performed"));
            case "destroy-probe":
                requireReady();
                return r.put("result", destroyProbe(w.length > 1 ? Long.parseLong(w[1]) : 2000));
            case "stop": {
                long grace = w.length > 1 ? Long.parseLong(w[1]) : 2000;
                STATE.set(State.STOPPING);
                Map<String, Object> probe = midlet != null ? destroyProbe(grace) : Map.of("skipped", "no midlet");
                emit(Json.obj().put("event", "worker.stop").put("probe", probe));
                Thread exit = new Thread(() -> {
                    try { Thread.sleep(150); } catch (InterruptedException ignored) {}
                    System.exit(0);
                }, "poc-exit");
                exit.start();
                return r.put("probe", probe).put("exit", "System.exit(0) scheduled in-process (controlled termination)");
            }
            case "crash":
                emit(Json.obj().put("event", "worker.fault.crash"));
                Runtime.getRuntime().halt(137);
                return r;
            case "throw-in-event-thread": {
                requireReady();
                midlet.getDisplayAccess().getDisplay().callSerially(() -> { throw new RuntimeException("PoC injected fault"); });
                Thread.sleep(500);
                return r.put("after", health());
            }
            case "reinit":
                requireReady();
                return r.put("result", reinitExperiment(w.length > 1 ? Long.parseLong(w[1]) : 15000));
            case "rms-selftest":
                return r.put("result", RmsCommands.selftest(w.length > 1 ? w[1] : "poc-selftest"));
            case "rms-put":
                return r.put("id", RmsCommands.put(w[1], hex(w[2])));
            case "rms-get":
                return r.put("hex", hex(RmsCommands.get(w[1], Integer.parseInt(w[2]))));
            case "rms-list":
                return r.put("stores", RmsCommands.list()).put("manager", MIDletBridge.getRecordStoreManager().getClass().getName());
            case "rms-open":
                return r.put("result", RmsCommands.tryOpen(w[1]));
            default:
                return r.put("ok", false).put("error", "unknown command: " + w[0]);
        }
    }

    private static Json.Obj farmCommand(Map<String,Object> command) throws Exception {
        requireReady();
        if("key".equals(command.get("cmd"))) {
            press(nso.farm.Data.str(command,"key"),nso.farm.Data.integer(command,"holdMs",0,1000));
            return Json.obj().put("ok",true).put("result",java.util.Map.of("pressed",command.get("key")));
        }
        if("keyDown".equals(command.get("cmd"))) {
            ensureInputWatchdog();
            int code=keyCode(nso.farm.Data.str(command,"key").toUpperCase(Locale.ROOT));
            HELD_KEYS.put(code,System.currentTimeMillis());
            midlet.getDisplayAccess().keyPressed(code);
            return Json.obj().put("ok",true).put("result",java.util.Map.of("pressed",command.get("key")));
        }
        if("keyUp".equals(command.get("cmd"))) {
            int code=keyCode(nso.farm.Data.str(command,"key").toUpperCase(Locale.ROOT));
            HELD_KEYS.remove(code);
            midlet.getDisplayAccess().keyReleased(code);
            return Json.obj().put("ok",true).put("result",java.util.Map.of("released",command.get("key")));
        }
        if("pointer".equals(command.get("cmd"))) {
            DisplayAccess d=midlet.getDisplayAccess();
            int x=nso.farm.Data.integer(command,"x",0,d.getCurrent().getWidth()-1);
            int y=nso.farm.Data.integer(command,"y",0,d.getCurrent().getHeight()-1);
            d.pointerPressed(x,y);
            try { Thread.sleep(100); }finally{d.pointerReleased(x,y);}
            CountDownLatch settled=new CountDownLatch(1);d.getDisplay().callSerially(settled::countDown);
            if(!settled.await(5,TimeUnit.SECONDS))throw new IllegalStateException("APP_INPUT_TIMEOUT");
            return Json.obj().put("ok",true).put("result",java.util.Map.of("clicked",true));
        }
        if("pointerDown".equals(command.get("cmd"))||"pointerDrag".equals(command.get("cmd"))||"pointerUp".equals(command.get("cmd"))) {
            DisplayAccess d=midlet.getDisplayAccess();
            var cur=d.getCurrent();
            int maxX=cur==null?0:Math.max(0,cur.getWidth()-1);
            int maxY=cur==null?0:Math.max(0,cur.getHeight()-1);
            int x=Math.max(0,Math.min(maxX,nso.farm.Data.integer(command,"x",0,4095)));
            int y=Math.max(0,Math.min(maxY,nso.farm.Data.integer(command,"y",0,4095)));
            String cmdName=nso.farm.Data.str(command,"cmd");
            if("pointerDown".equals(cmdName)){HELD_POINTER.set(new int[]{x,y});d.pointerPressed(x,y);}
            else if("pointerDrag".equals(cmdName)){HELD_POINTER.set(new int[]{x,y});d.pointerDragged(x,y);}
            else {HELD_POINTER.set(null);d.pointerReleased(x,y);}
            return Json.obj().put("ok",true).put("result",java.util.Map.of("x",x,"y",y));
        }
        if("releaseAll".equals(command.get("cmd"))) {
            releaseAllInputs();
            return Json.obj().put("ok",true).put("result",java.util.Map.of("released",true));
        }
        // bW.aF closes any existing socket while the server list loads. Do not block the MIDP
        // event queue while waiting for the selection screen, or startup itself cannot advance.
        if("configure".equals(command.get("cmd"))&&FARM_GUARD&&System.getProperty("nso.farm.networkPolicy")!=null){
            long deadline=System.nanoTime()+4_500_000_000L;
            while(true){
                var ready=new java.util.concurrent.FutureTask<Boolean>(() -> {
                    if(bridge==null)bridge=new nso.farm.LegacyBridge(gamePath,midlet.midlet.getClass().getClassLoader(),Boolean.getBoolean("nso.farm.activation"));
                    return bridge.serverSelectionReady();
                });
                midlet.getDisplayAccess().getDisplay().callSerially(ready);
                if(ready.get(1,TimeUnit.SECONDS))break;
                if(System.nanoTime()>=deadline)return Json.obj().put("ok",false).put("error","SERVER_SELECTION_TIMEOUT");
                Thread.sleep(40);
            }
        }
        // Execute reflection on the MIDP event queue; never mutate legacy state from HTTP/control threads.
        var task = new java.util.concurrent.FutureTask<Object>(() -> {
            if (bridge == null) bridge = new nso.farm.LegacyBridge(gamePath, midlet.midlet.getClass().getClassLoader(),FARM_GUARD&&Boolean.getBoolean("nso.farm.activation"));
            switch (nso.farm.Data.str(command,"cmd")) {
                case "configure": if(command.get("observed") instanceof java.util.Map<?,?>)bridge.observed(nso.farm.Data.section(command,"observed"));return bridge.configure(nso.farm.Data.section(command,"profile"));
                case "login": return bridge.login(nso.farm.Data.str(command,"username"),nso.farm.Data.str(command,"password").toCharArray());
                case "resupply": if(command.get("observed") instanceof java.util.Map<?,?>)bridge.observed(nso.farm.Data.section(command,"observed"));return bridge.resupply(nso.farm.Data.section(command,"profile"));
                case "activate": if(command.get("observed") instanceof java.util.Map<?,?>)bridge.observed(nso.farm.Data.section(command,"observed"));return bridge.activate(nso.farm.Data.section(command,"profile"),Boolean.TRUE.equals(command.get("buffActive")),command.containsKey("targetMap")?nso.farm.Data.integer(command,"targetMap",-1,255):-1);
                case "returnToVillage": return bridge.returnToVillage();
                case "deactivate": return bridge.deactivate();
                case "applyConfig": return bridge.apply(nso.farm.Data.section(command,"profile"));
                case "snapshot": return bridge.snapshot();
                case "inventory": return bridge.inventoryView();
                case "markSale": return bridge.markSale(command);
                case "coordination": return bridge.coordination(nso.farm.Data.section(command,"target"),nso.farm.Data.section(command,"home"),(java.util.List<?>)command.getOrDefault("targets",java.util.List.of()),command.get("buffEffects") instanceof java.util.Map<?,?> known?known:java.util.Map.of());
                case "travel": return bridge.travel(nso.farm.Data.integer(command,"map",0,255));
                case "zone": return bridge.changeZone(nso.farm.Data.integer(command,"zone",0,127));
                case "mainQuest": return bridge.mainQuest(command);
                case "daily": return bridge.daily(command);
                case "taThu": return bridge.taThu(command);
                case "rest": case "cave": case "reputation": return bridge.activity(command);
                case "forge": return bridge.forge(command);
                case "setServers": return bridge.setServers((java.util.List<?>)command.get("servers"));
                case "frame": return framePng();
                case "appControl": return bridge.appControl(nso.farm.Data.bool(command,"enabled"));
                case "app": return bridge.app(nso.farm.Data.section(command,"request"));
                default: throw new IllegalArgumentException("UNKNOWN_BRIDGE_COMMAND");
            }
        });
        midlet.getDisplayAccess().getDisplay().callSerially(task);
        try {
            Object result=task.get(5,TimeUnit.SECONDS);
            if("app".equals(command.get("cmd"))&&!nso.farm.Data.section(command,"request").isEmpty()) {
                // MIDP setCurrent enqueues ShowNotify; capture only after that event has been processed.
                var readback=new java.util.concurrent.FutureTask<Object>(() -> bridge.app(java.util.Map.of()));
                midlet.getDisplayAccess().getDisplay().callSerially(readback);
                result=readback.get(5,TimeUnit.SECONDS);
            }
            return Json.obj().put("ok",true).put("result",result);
        }
        catch (Exception e) {
            task.cancel(false); Throwable cause=e instanceof java.util.concurrent.ExecutionException?e.getCause():e;
            String code=cause.getMessage();
            if(code==null||!code.matches("[A-Z][A-Z0-9_]{0,60}"))code="BRIDGE_FAILED";
            Json.Obj failure=Json.obj().put("ok",false).put("error",code).put("type",cause.getClass().getSimpleName());
            if(cause instanceof NoSuchFieldException || cause instanceof NoSuchMethodException) failure.put("mapping",cause.getMessage());
            return failure;
        }
    }

    private static String framePng() throws Exception {
        Object disp = DeviceFactory.getDevice().getDeviceDisplay();
        Field f = disp.getClass().getDeclaredField("c"); f.setAccessible(true);
        MutableImage img = ((EmulatorContext)f.get(disp)).getDisplayComponent().getDisplayImage();
        if (!(img instanceof J2SEMutableImage)) throw new IllegalStateException("FRAME_UNAVAILABLE");
        java.awt.image.BufferedImage png = new java.awt.image.BufferedImage(img.getWidth(),img.getHeight(),java.awt.image.BufferedImage.TYPE_INT_ARGB);
        png.setRGB(0,0,img.getWidth(),img.getHeight(),FramePixels.copy(img),0,img.getWidth());
        var out = new java.io.ByteArrayOutputStream(); javax.imageio.ImageIO.write(png,"png",out);
        return java.util.Base64.getEncoder().encodeToString(out.toByteArray());
    }

    private static void requireReady() {
        if (STATE.get() != State.READY || midlet == null) throw new IllegalStateException("runtime not READY (" + STATE.get() + ")");
    }

    // ---------------------------------------------------------------- lifecycle probes

    /** Calls the real legacy pauseApp() and measures whether frame production actually stops. */
    private static Map<String, Object> pauseProbe() throws Exception {
        long f0 = FRAMES.get();
        Thread.sleep(1500);
        long before = FRAMES.get() - f0;
        midlet.pauseApp();
        long f1 = FRAMES.get();
        Thread.sleep(1500);
        long after = FRAMES.get() - f1;
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("frames_1500ms_before", before);
        m.put("frames_1500ms_after_pauseApp", after);
        boolean effective = before > 0 && after <= before * 0.1;
        m.put("pause_effective", effective);
        m.put("verdict", effective ? "PAUSE_OBSERVED" : "PAUSE_NOT_SUPPORTED (game loop kept producing frames)");
        return m;
    }

    /** Calls legacy destroyApp(true) and inspects whether game threads/frames actually stop within the window. */
    static Map<String, Object> destroyProbe(long windowMs) {
        Map<String, Object> m = new LinkedHashMap<>();
        List<String> gameBefore = gameThreads();
        long nonDaemonBefore = nonDaemonCount();
        long f0 = FRAMES.get();
        long t = System.nanoTime();
        String err = null;
        try {
            midlet.destroyApp(true);
        } catch (Throwable e) {
            err = e.toString();
        }
        long callMs = (System.nanoTime() - t) / 1_000_000;
        long f1 = FRAMES.get();
        try { Thread.sleep(windowMs); } catch (InterruptedException ignored) {}
        List<String> gameAfter = gameThreads();
        m.put("destroyApp_call_ms", callMs);
        m.put("destroyApp_error", err);
        m.put("window_ms", windowMs);
        m.put("frames_during_window", FRAMES.get() - f1);
        m.put("frames_before_call", f0);
        m.put("game_threads_before", gameBefore);
        m.put("game_threads_after", gameAfter);
        m.put("non_daemon_before", nonDaemonBefore);
        m.put("non_daemon_after", nonDaemonCount());
        boolean graceful = gameAfter.isEmpty();
        m.put("graceful_in_jvm", graceful);
        m.put("verdict", graceful ? "GRACEFUL: no game threads left" : "NOT_GRACEFUL: game threads survive destroyApp -> process termination required");
        return m;
    }

    /** Same-JVM second initialization experiment (static-state isolation). */
    private static Map<String, Object> reinitExperiment(long timeoutMs) throws Exception {
        Map<String, Object> m = new LinkedHashMap<>();
        MIDlet first = midlet.midlet;
        m.put("first_midlet_identity", System.identityHashCode(first));
        m.put("first_class_loader", String.valueOf(first.getClass().getClassLoader()));
        m.put("game_threads_before", gameThreads().size());
        Map<String, Object> d = destroyProbe(500);
        m.put("destroy_probe", d);
        long t = System.nanoTime();
        String err = null;
        try {
            Headless.main(headlessArgs.clone());
        } catch (Throwable e) {
            err = e.toString();
        }
        m.put("second_headless_main_error", err);
        MIDlet second = null;
        long deadline = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < deadline) {
            MIDlet cur = MIDletBridge.getCurrentMIDlet();
            if (cur != null && cur != first) {
                MIDletAccess a = MIDletBridge.getMIDletAccess(cur);
                if (a != null && a.getDisplayAccess() != null && a.getDisplayAccess().getCurrent() != null) {
                    second = cur;
                    midlet = a;
                    break;
                }
            }
            Thread.sleep(20);
        }
        m.put("second_ready", second != null);
        m.put("second_ready_ms", second != null ? (System.nanoTime() - t) / 1_000_000 : -1);
        if (second != null) {
            m.put("same_class_object", second.getClass() == first.getClass());
            m.put("second_class_loader", String.valueOf(second.getClass().getClassLoader()));
        }
        Thread.sleep(1000);
        m.put("game_threads_after", gameThreads().size());
        m.put("game_thread_names_after", gameThreads());
        installFrameCounter();
        return m;
    }

    private static Map<String, Object> health() throws Exception {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("state", STATE.get().name());
        if (midlet == null) return m;
        long f0 = FRAMES.get();
        long t = System.nanoTime();
        CountDownLatch l = new CountDownLatch(1);
        midlet.getDisplayAccess().getDisplay().callSerially(l::countDown);
        boolean responsive = l.await(2000, TimeUnit.MILLISECONDS);
        m.put("event_thread_responsive", responsive);
        m.put("event_thread_latency_ms", (System.nanoTime() - t) / 1_000_000);
        Thread.sleep(500);
        long df = FRAMES.get() - f0;
        m.put("frames_progress", df);
        m.put("game_threads", gameThreads().size());
        m.put("liveness", true);
        m.put("readiness_offline_display", responsive && STATE.get() == State.READY);
        m.put("progress", df > 0);
        return m;
    }

    // ---------------------------------------------------------------- display / input

    private static void installFrameCounter() {
        try {
            Object disp = DeviceFactory.getDevice().getDeviceDisplay();
            Field f = disp.getClass().getDeclaredField("c");
            f.setAccessible(true);
            EmulatorContext ctx = (EmulatorContext) f.get(disp);
            DisplayComponent dc = ctx.getDisplayComponent();
            DisplayRepaintListener prev = null;
            try {
                Field lf = dc.getClass().getDeclaredField("b");
                lf.setAccessible(true);
                Object o = lf.get(dc);
                if (o instanceof DisplayRepaintListener && !(o instanceof FrameListener)) prev = (DisplayRepaintListener) o;
            } catch (NoSuchFieldException ignored) {}
            dc.addDisplayRepaintListener(new FrameListener(prev));
            emit(Json.obj().put("event", "frame.counter.installed").put("display_component", dc.getClass().getName())
                .put("chained_previous_listener", prev != null));
        } catch (Throwable e) {
            emit(Json.obj().put("event", "frame.counter.failed").put("error", e.toString()));
        }
    }

    static final class FrameListener implements DisplayRepaintListener {
        private final DisplayRepaintListener prev;
        FrameListener(DisplayRepaintListener prev) { this.prev = prev; }
        @Override public void repaintInvoked(MutableImage img) {
            FRAMES.incrementAndGet();
            if (prev != null) prev.repaintInvoked(img);
        }
    }

    private static Map<String, Object> frameInfo() throws Exception {
        Map<String, Object> m = new LinkedHashMap<>();
        Object disp = DeviceFactory.getDevice().getDeviceDisplay();
        Field f = disp.getClass().getDeclaredField("c");
        f.setAccessible(true);
        EmulatorContext ctx = (EmulatorContext) f.get(disp);
        MutableImage img = ctx.getDisplayComponent().getDisplayImage();
        m.put("frames", FRAMES.get());
        if (img instanceof J2SEMutableImage) {
            int[] data = FramePixels.copy(img);
            CRC32 crc = new CRC32();
            java.util.HashSet<Integer> colors = new java.util.HashSet<>();
            for (int i = 0; i < data.length; i++) {
                int p = data[i];
                crc.update(p);
                if (colors.size() < 4096) colors.add(p);
            }
            m.put("width", img.getWidth());
            m.put("height", img.getHeight());
            m.put("crc32", Long.toHexString(crc.getValue()));
            m.put("distinct_colors_capped", colors.size());
        } else {
            m.put("image", String.valueOf(img));
        }
        return m;
    }

    private static void ensureInputWatchdog() {
        if (!INPUT_WATCHDOG_STARTED.compareAndSet(false, true)) return;
        Thread t = new Thread(() -> {
            while (!Thread.currentThread().isInterrupted()) {
                try {
                    Thread.sleep(1000);
                    long cutoff = System.currentTimeMillis() - 15_000L;
                    MIDletAccess m = midlet;
                    DisplayAccess d = m == null ? null : m.getDisplayAccess();
                    if (d == null) continue;
                    for (var e : new ArrayList<>(HELD_KEYS.entrySet())) {
                        if (e.getValue() <= cutoff && HELD_KEYS.remove(e.getKey(), e.getValue())) {
                            try { d.keyReleased(e.getKey()); } catch (Throwable ignored) {}
                        }
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }, "nso-input-watchdog");
        t.setDaemon(true);
        t.start();
    }

    private static void releaseAllInputs() {
        MIDletAccess m = midlet;
        DisplayAccess d = m == null ? null : m.getDisplayAccess();
        if (d == null) { HELD_KEYS.clear(); HELD_POINTER.set(null); return; }
        for (Integer code : new ArrayList<>(HELD_KEYS.keySet())) {
            if (HELD_KEYS.remove(code) != null) {
                try { d.keyReleased(code); } catch (Throwable ignored) {}
            }
        }
        int[] ptr = HELD_POINTER.getAndSet(null);
        if (ptr != null) {
            try { d.pointerReleased(ptr[0], ptr[1]); } catch (Throwable ignored) {}
        }
    }

    private static void press(String key, long hold) throws Exception {
        int code = keyCode(key.toUpperCase(Locale.ROOT));
        DisplayAccess d = midlet.getDisplayAccess();
        d.keyPressed(code);
        Thread.sleep(hold);
        d.keyReleased(code);
        CountDownLatch l = new CountDownLatch(1);
        d.getDisplay().callSerially(l::countDown);
        if (!l.await(5, TimeUnit.SECONDS)) throw new IllegalStateException("event thread unresponsive");
    }

    static int keyCode(String key) {
        if (key.length() == 1 && key.charAt(0) >= '0' && key.charAt(0) <= '9') return Canvas.KEY_NUM0 + key.charAt(0) - '0';
        switch (key) {
            case "UP": return ButtonDetaultDeviceKeyCodes.getKeyCode(ButtonName.UP);
            case "DOWN": return ButtonDetaultDeviceKeyCodes.getKeyCode(ButtonName.DOWN);
            case "LEFT": return ButtonDetaultDeviceKeyCodes.getKeyCode(ButtonName.LEFT);
            case "RIGHT": return ButtonDetaultDeviceKeyCodes.getKeyCode(ButtonName.RIGHT);
            case "FIRE": case "SELECT": return ButtonDetaultDeviceKeyCodes.getKeyCode(ButtonName.SELECT);
            case "SOFT1": return ButtonDetaultDeviceKeyCodes.getKeyCode(ButtonName.SOFT1);
            case "SOFT2": return ButtonDetaultDeviceKeyCodes.getKeyCode(ButtonName.SOFT2);
            case "STAR": return Canvas.KEY_STAR;
            case "POUND": return Canvas.KEY_POUND;
            default: throw new IllegalArgumentException("unknown key " + key);
        }
    }

    // ---------------------------------------------------------------- metrics

    static Map<String, Object> metrics() {
        Map<String, Object> m = new LinkedHashMap<>();
        MemoryMXBean mem = ManagementFactory.getMemoryMXBean();
        ThreadMXBean th = ManagementFactory.getThreadMXBean();
        m.put("uptime_ms", ms());
        m.put("frames", FRAMES.get());
        m.put("heap_used", mem.getHeapMemoryUsage().getUsed());
        m.put("heap_committed", mem.getHeapMemoryUsage().getCommitted());
        m.put("heap_max", mem.getHeapMemoryUsage().getMax());
        m.put("nonheap_used", mem.getNonHeapMemoryUsage().getUsed());
        m.put("threads_live", th.getThreadCount());
        m.put("threads_daemon", th.getDaemonThreadCount());
        m.put("threads_peak", th.getPeakThreadCount());
        m.put("threads_game", gameThreads().size());
        long gcCount = 0, gcTime = 0;
        for (GarbageCollectorMXBean gc : ManagementFactory.getGarbageCollectorMXBeans()) {
            gcCount += Math.max(0, gc.getCollectionCount());
            gcTime += Math.max(0, gc.getCollectionTime());
        }
        m.put("gc_count", gcCount);
        m.put("gc_time_ms", gcTime);
        java.lang.management.OperatingSystemMXBean os = ManagementFactory.getOperatingSystemMXBean();
        if (os instanceof com.sun.management.OperatingSystemMXBean) {
            com.sun.management.OperatingSystemMXBean s = (com.sun.management.OperatingSystemMXBean) os;
            m.put("process_cpu_ms", s.getProcessCpuTime() / 1_000_000);
            m.put("process_cpu_load", s.getProcessCpuLoad());
        }
        if (os instanceof com.sun.management.UnixOperatingSystemMXBean) {
            m.put("fd_open", ((com.sun.management.UnixOperatingSystemMXBean) os).getOpenFileDescriptorCount());
        }
        m.put("rss_kb", rssKb());
        m.put("net_attempts", NetAudit.attempts());
        try { m.put("awt_windows", java.awt.Window.getWindows().length); } catch (Throwable e) { m.put("awt_windows", "error:" + e); }
        return m;
    }

    static long rssKb() {
        try {
            Path status = Paths.get("/proc/self/status");
            if (Files.exists(status)) {
                for (String l : Files.readAllLines(status)) {
                    if (l.startsWith("VmRSS:")) return Long.parseLong(l.replaceAll("[^0-9]", ""));
                }
            }
            Process p = new ProcessBuilder("ps", "-o", "rss=", "-p", String.valueOf(ProcessHandle.current().pid()))
                .redirectErrorStream(true).start();
            String out = new String(p.getInputStream().readAllBytes(), StandardCharsets.UTF_8).trim();
            p.waitFor(2, TimeUnit.SECONDS);
            return Long.parseLong(out);
        } catch (Exception e) {
            return -1;
        }
    }

    private static final java.util.concurrent.ConcurrentHashMap<String, Boolean> GAME_CLASS = new java.util.concurrent.ConcurrentHashMap<>();

    /** Frame belongs to a class that exists only in the game jar (MICRO_NST.jar also has obfuscated default-package names like a, bj). */
    static boolean isGameFrame(String cls) {
        if (cls.startsWith("nso.poc.") || cls.startsWith("java.") || cls.startsWith("jdk.") || cls.startsWith("sun.")
            || cls.startsWith("org.microemu.") || cls.startsWith("javax.")) return false;
        if (cls.startsWith("nso.") || cls.startsWith("fake.")) return true;
        return GAME_CLASS.computeIfAbsent(cls, c -> {
            try {
                Class.forName(c, false, ClassLoader.getSystemClassLoader());
                return false;
            } catch (Throwable e) {
                return true;
            }
        });
    }

    /** MicroEmulator's MIDletClassLoader rewrites game `new Thread` into MIDletThread, so instances identify game-owned threads. */
    static boolean isGameThread(Thread t, StackTraceElement[] st) {
        if (t instanceof org.microemu.app.util.MIDletThread) return true;
        for (StackTraceElement s : st) if (isGameFrame(s.getClassName())) return true;
        return false;
    }

    static List<String> gameThreads() {
        List<String> out = new ArrayList<>();
        for (Map.Entry<Thread, StackTraceElement[]> e : Thread.getAllStackTraces().entrySet()) {
            StackTraceElement[] st = e.getValue();
            if (!e.getKey().isAlive() || !isGameThread(e.getKey(), st)) continue;
            String where = "";
            for (StackTraceElement s : st) {
                String c = s.getClassName();
                if (!c.startsWith("java.") && !c.startsWith("jdk.")) { where = c + "." + s.getMethodName(); break; }
            }
            out.add(e.getKey().getName() + (e.getKey().isDaemon() ? "(d)" : "") + "@" + where);
        }
        java.util.Collections.sort(out);
        return out;
    }

    private static long nonDaemonCount() {
        long n = 0;
        for (Thread t : Thread.getAllStackTraces().keySet()) if (!t.isDaemon() && t.isAlive()) n++;
        return n;
    }

    private static Map<String, Object> threadSummary() {
        Map<String, Object> m = new LinkedHashMap<>();
        int total = 0, daemon = 0;
        for (Thread t : Thread.getAllStackTraces().keySet()) {
            total++;
            if (t.isDaemon()) daemon++;
        }
        m.put("total", total);
        m.put("daemon", daemon);
        m.put("non_daemon", total - daemon);
        m.put("game", gameThreads());
        return m;
    }

    private static List<Object> threadDetail() {
        List<Object> out = new ArrayList<>();
        for (Map.Entry<Thread, StackTraceElement[]> e : Thread.getAllStackTraces().entrySet()) {
            Thread t = e.getKey();
            StackTraceElement[] st = e.getValue();
            out.add(Json.obj().put("name", t.getName()).put("daemon", t.isDaemon()).put("state", t.getState().name())
                .put("top", st.length > 0 ? st[0].toString() : "").put("bottom", st.length > 0 ? st[st.length - 1].toString() : ""));
        }
        return out;
    }

    // ---------------------------------------------------------------- utils

    static void fail(String reason) {
        failure = reason;
        STATE.set(State.FAILED);
        emit(Json.obj().put("event", "worker.failure").put("reason", reason).put("t_ms", ms()));
    }

    static long ms() { return (System.nanoTime() - T0) / 1_000_000; }

    static synchronized void emit(Object o) {
        WORKER_LOG.println(o.toString());
        System.out.flush();
    }

    private static String readMidletClass(String game) throws Exception {
        try (java.util.jar.JarFile jar = new java.util.jar.JarFile(game)) {
            String e = jar.getManifest().getMainAttributes().getValue("MIDlet-1");
            return e.substring(e.lastIndexOf(',') + 1).trim();
        }
    }

    /** "WxH", each side 176..1280 (the client's minimum layout is the 176x220 phone). */
    public static int[] screenSize(String text) {
        if (!text.matches("[0-9]{3,4}x[0-9]{3,4}")) throw new IllegalArgumentException("INVALID_SCREEN_SIZE");
        int w = Integer.parseInt(text.substring(0, text.indexOf('x'))), h = Integer.parseInt(text.substring(text.indexOf('x') + 1));
        if (w < 176 || h < 176 || w > 1280 || h > 1280) throw new IllegalArgumentException("INVALID_SCREEN_SIZE");
        return new int[] {w, h};
    }

    static Map<String, String> parse(String[] args) {
        Map<String, String> m = new LinkedHashMap<>();
        for (int i = 0; i < args.length; i++) {
            String a = args[i];
            if (!a.startsWith("--")) throw new IllegalArgumentException("unexpected argument: " + a);
            String k = a.substring(2);
            if (i + 1 < args.length && !args[i + 1].startsWith("--")) m.put(k, args[++i]);
            else m.put(k, "true");
        }
        return m;
    }

    private static String req(Map<String, String> m, String k) {
        String v = m.get(k);
        if (v == null) throw new IllegalArgumentException("missing --" + k);
        return v;
    }

    static byte[] hex(String s) {
        byte[] b = new byte[s.length() / 2];
        for (int i = 0; i < b.length; i++) b[i] = (byte) Integer.parseInt(s.substring(2 * i, 2 * i + 2), 16);
        return b;
    }

    static String hex(byte[] b) {
        if (b == null) return null;
        StringBuilder sb = new StringBuilder();
        for (byte x : b) sb.append(String.format("%02x", x));
        return sb.toString();
    }

    /** RMS operations executed through the real javax.microedition.rms API of the running emulator. */
    static final class RmsCommands {
        static int put(String store, byte[] data) throws Exception {
            RecordStore rs = RecordStore.openRecordStore(store, true);
            try {
                return rs.addRecord(data, 0, data.length);
            } finally {
                rs.closeRecordStore();
            }
        }

        static byte[] get(String store, int id) throws Exception {
            RecordStore rs = RecordStore.openRecordStore(store, false);
            try {
                return rs.getRecord(id);
            } finally {
                rs.closeRecordStore();
            }
        }

        static List<String> list() {
            String[] s = RecordStore.listRecordStores();
            List<String> out = new ArrayList<>();
            if (s != null) for (String x : s) out.add(x);
            return out;
        }

        static Map<String, Object> tryOpen(String store) {
            Map<String, Object> m = new LinkedHashMap<>();
            try {
                RecordStore rs = RecordStore.openRecordStore(store, false);
                m.put("opened", true);
                m.put("num_records", rs.getNumRecords());
                rs.closeRecordStore();
            } catch (Throwable e) {
                m.put("opened", false);
                m.put("error", e.getClass().getName() + ": " + e.getMessage());
            }
            return m;
        }

        static Map<String, Object> selftest(String store) {
            Map<String, Object> m = new LinkedHashMap<>();
            try {
                try { RecordStore.deleteRecordStore(store); } catch (Exception ignored) {}
                RecordStore rs = RecordStore.openRecordStore(store, true);
                byte[] a = "alpha-synthetic".getBytes(StandardCharsets.UTF_8);
                int id = rs.addRecord(a, 0, a.length);
                m.put("create", id > 0 ? "PASS" : "FAIL");
                m.put("read", java.util.Arrays.equals(rs.getRecord(id), a) ? "PASS" : "FAIL");
                byte[] b = "beta-synthetic-updated".getBytes(StandardCharsets.UTF_8);
                rs.setRecord(id, b, 0, b.length);
                m.put("update", java.util.Arrays.equals(rs.getRecord(id), b) ? "PASS" : "FAIL");
                int id2 = rs.addRecord(new byte[] {1, 2, 3}, 0, 3);
                rs.deleteRecord(id2);
                String del;
                try { rs.getRecord(id2); del = "FAIL (deleted record still readable)"; }
                catch (Exception e) { del = (e instanceof InvalidRecordIDException) ? "PASS" : "FAIL " + e; }
                m.put("delete", del);
                String inv;
                try { rs.getRecord(99999); inv = "FAIL (no exception)"; }
                catch (Exception e) { inv = (e instanceof InvalidRecordIDException) ? "PASS (InvalidRecordIDException)" : "FAIL " + e; }
                m.put("invalid_record", inv);
                int nextId = rs.getNextRecordID();
                rs.closeRecordStore();
                String closed;
                try { rs.getNumRecords(); closed = "FAIL (usable after close)"; }
                catch (Exception e) { closed = (e instanceof javax.microedition.rms.RecordStoreNotOpenException) ? "PASS (RecordStoreNotOpenException)" : "FAIL " + e; }
                m.put("use_after_close", closed);
                RecordStore re = RecordStore.openRecordStore(store, false);
                m.put("close_reopen", java.util.Arrays.equals(re.getRecord(id), b) && re.getNumRecords() == 1 ? "PASS" : "FAIL");
                m.put("record_id_monotonic_after_reopen", re.getNextRecordID() == nextId ? "PASS" : "FAIL next=" + re.getNextRecordID() + " expected=" + nextId);
                re.closeRecordStore();
                String nf;
                try { RecordStore.openRecordStore(store + "-missing", false); nf = "FAIL"; }
                catch (Exception e) { nf = (e instanceof javax.microedition.rms.RecordStoreNotFoundException) ? "PASS (RecordStoreNotFoundException)" : "FAIL " + e; }
                m.put("open_missing_no_create", nf);
                Path suite = suiteFolder();
                m.put("suite_folder", suite == null ? null : suite.toString());
                m.put("file_backed", suite != null && Files.isDirectory(suite));
            } catch (Throwable e) {
                m.put("error", e.toString());
            }
            return m;
        }

        static Path suiteFolder() {
            Object mgr = MIDletBridge.getRecordStoreManager();
            if (mgr instanceof org.microemu.app.util.FileRecordStoreManager) {
                return ((org.microemu.app.util.FileRecordStoreManager) mgr).getSuiteFolder().toPath();
            }
            return null;
        }
    }
}
