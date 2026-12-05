package javax.microedition.shell;

import android.widget.FrameLayout;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.event.EventQueue;
import javax.microedition.lcdui.keyboard.VirtualKeyboard;
import javax.microedition.rms.impl.AndroidRecordStoreManager;
import javax.microedition.shell.custom.Timer;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class SlotSession {
    String appId;
    String appName;
    String appPath;
    AppClassLoader classLoader;
    volatile FrameLayout container;
    volatile Displayable current;
    String dataDir;
    Display display;
    EventQueue eventQueue;
    volatile MicroLoader microLoader;
    volatile MidletThread midletThread;
    private final NetworkSession networkSession;
    Map<String, String> properties;
    AndroidRecordStoreManager rms;
    public final int slot;
    VirtualKeyboard vk;
    private final AtomicBoolean closing = new AtomicBoolean();
    private final Map<String, String> systemProperties = new HashMap();
    private final Set<Timer> timers = new LinkedHashSet();
    private volatile int fpsLimit = -1;

    public SlotSession(int i) {
        this.slot = i;
        this.networkSession = new NetworkSession(i);
    }

    public synchronized EventQueue eventQueue() {
        try {
            if (this.eventQueue == null) {
                EventQueue eventQueue = new EventQueue();
                this.eventQueue = eventQueue;
                eventQueue.setSession(this);
                this.eventQueue.startProcessing();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.eventQueue;
    }

    public String getAppId() {
        return this.appId;
    }

    public String getAppName() {
        return this.appName;
    }

    public String getAppPath() {
        return this.appPath;
    }

    public FrameLayout getContainer() {
        return this.container;
    }

    public Display getDisplay() {
        return this.display;
    }

    public int getFpsLimit() {
        return this.fpsLimit;
    }

    public Map<String, String> getProperties() {
        return this.properties;
    }

    public synchronized String getSystemProperty(String str) {
        return this.systemProperties.get(str);
    }

    public VirtualKeyboard getVk() {
        return this.vk;
    }

    public void initializeApp(String str, String str2) {
        this.appPath = str;
        this.appName = str2;
        try {
            this.appId = new File(str).getCanonicalPath();
        } catch (IOException unused) {
            this.appId = new File(str).getAbsolutePath();
        }
        this.networkSession.setAppId(this.appId);
    }

    public boolean isClosing() {
        return this.closing.get();
    }

    public NetworkSession network() {
        return this.networkSession;
    }

    public synchronized void registerTimer(Timer timer) {
        try {
            if (this.closing.get()) {
                timer.cancel();
            } else {
                this.timers.add(timer);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized AndroidRecordStoreManager rms() {
        try {
            if (this.rms == null) {
                this.rms = new AndroidRecordStoreManager();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.rms;
    }

    public void setDisplay(Display display) {
        this.display = display;
    }

    public void setFpsLimit(int i) {
        this.fpsLimit = i;
    }

    public void setProperties(Map<String, String> map) {
        this.properties = map;
    }

    public synchronized void setSystemProperty(String str, String str2) {
        this.systemProperties.put(str, str2);
    }

    public void setVk(VirtualKeyboard virtualKeyboard) {
        this.vk = virtualKeyboard;
    }

    public void shutdownResources() {
        Timer[] timerArr;
        if (this.closing.compareAndSet(false, true)) {
            synchronized (this) {
                timerArr = (Timer[]) this.timers.toArray(new Timer[0]);
                this.timers.clear();
            }
            for (Timer timer : timerArr) {
                timer.cancel();
            }
            VirtualKeyboard virtualKeyboard = this.vk;
            if (virtualKeyboard != null) {
                virtualKeyboard.shutdown();
                this.vk = null;
            }
            this.networkSession.shutdown();
            EventQueue eventQueue = this.eventQueue;
            if (eventQueue != null) {
                eventQueue.stopProcessing();
                eventQueue.clear();
            }
        }
    }

    public synchronized void unregisterTimer(Timer timer) {
        this.timers.remove(timer);
    }
}
