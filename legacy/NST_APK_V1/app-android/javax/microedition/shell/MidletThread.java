package javax.microedition.shell;

import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.Process;
import android.util.Log;
import defpackage.G3;
import defpackage.W6;
import defpackage.Wn;
import defpackage.X9;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.keyboard.VirtualKeyboard;
import javax.microedition.midlet.MIDlet;
import javax.microedition.midlet.MIDletStateChangeException;
import javax.microedition.shell.MidletThread;
import javax.microedition.util.ContextHolder;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class MidletThread extends HandlerThread implements Handler.Callback {
    private static final int DESTROY = 3;
    private static final int DESTROYED = 3;
    private static final int INIT = 0;
    private static final int PAUSE = 2;
    private static final int PAUSED = 2;
    private static final int START = 1;
    private static final int STARTED = 1;
    private static final String TAG = "javax.microedition.shell.MidletThread";
    private static final int UNINITIALIZED = 0;
    private static volatile boolean destroyingAll;
    public static String[] startAfterDestroy;
    private static final Thread.UncaughtExceptionHandler uncaughtExceptionHandler = new Thread.UncaughtExceptionHandler() { // from class: jm
        @Override // java.lang.Thread.UncaughtExceptionHandler
        public final void uncaughtException(Thread thread, Throwable th) {
            MidletThread.lambda$static$0(thread, th);
        }
    };
    private boolean callingDestroyApp;
    private boolean cleanupDone;
    private final Handler handler;
    private final String mainClass;
    private final MicroLoader microLoader;
    private MIDlet midlet;
    private final SlotSession session;
    private int state;

    private MidletThread(SlotSession slotSession, MicroLoader microLoader, String str) {
        super("MidletMain-" + slotSession.slot);
        this.session = slotSession;
        this.microLoader = microLoader;
        this.mainClass = str;
        start();
        Handler handler = new Handler(getLooper(), this);
        this.handler = handler;
        handler.obtainMessage(0).sendToTarget();
    }

    public static void create(MicroLoader microLoader, String str) {
        SlotSession slotSessionCurrent = SlotRegistry.current();
        slotSessionCurrent.midletThread = new MidletThread(slotSessionCurrent, microLoader, str);
    }

    public static void destroyApp() {
        Thread.setDefaultUncaughtExceptionHandler(uncaughtExceptionHandler);
        destroyingAll = true;
        new Thread(new G3(3), "ForceDestroyTimer").start();
        MicroActivity activity = ContextHolder.getActivity();
        if (activity != null) {
            Displayable current = activity.getCurrent();
            if (current instanceof Canvas) {
                Canvas canvas = (Canvas) current;
                canvas.postKeyPressed(-11);
                canvas.postKeyReleased(-11);
            }
        }
        for (SlotSession slotSession : SlotRegistry.all()) {
            if (slotSession.midletThread != null) {
                slotSession.midletThread.handler.obtainMessage(3).sendToTarget();
            }
        }
    }

    public static void destroySlot(SlotSession slotSession) {
        if (slotSession.midletThread != null) {
            slotSession.midletThread.handler.obtainMessage(3).sendToTarget();
        }
    }

    private void finishDestroyed() {
        synchronized (this) {
            try {
                if (this.cleanupDone) {
                    return;
                }
                this.cleanupDone = true;
                this.state = 3;
                SlotSession slotSession = this.session;
                int i = slotSession.slot;
                VirtualKeyboard vk = slotSession.getVk();
                this.session.shutdownResources();
                if (Build.VERSION.SDK_INT >= 18) {
                    quitSafely();
                } else {
                    quit();
                }
                if (SlotRegistry.remove(this.session)) {
                    MicroActivity activity = ContextHolder.getActivity();
                    if (!destroyingAll && (SlotRegistry.isMultiSlot() || SlotRegistry.count() > 0)) {
                        if (activity != null) {
                            activity.runOnUiThread(new W6(activity, i, vk, 4));
                        }
                    } else if (!destroyingAll || SlotRegistry.count() <= 0) {
                        if (activity != null) {
                            activity.finish();
                        }
                        String[] strArr = startAfterDestroy;
                        if (strArr != null) {
                            X9.d(activity, strArr[0], strArr[1], false, strArr[2]);
                        }
                        Process.killProcess(Process.myPid());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$destroyApp$2() {
        try {
            Thread.sleep(1000L);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        Process.killProcess(Process.myPid());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$0(Thread thread, Throwable th) {
        Log.e(TAG, "Error in thread: \"" + thread + "\" after destroy app called", th);
    }

    public static void notifyDestroyed() {
        Thread.setDefaultUncaughtExceptionHandler(uncaughtExceptionHandler);
        MidletThread midletThreadSelf = self();
        if (midletThreadSelf == null || midletThreadSelf.callingDestroyApp) {
            return;
        }
        midletThreadSelf.finishDestroyed();
    }

    public static void notifyPaused() {
        MidletThread midletThreadSelf = self();
        if (midletThreadSelf != null) {
            midletThreadSelf.state = 2;
        }
    }

    public static void pauseApp() {
        for (SlotSession slotSession : SlotRegistry.all()) {
            if (slotSession.midletThread != null) {
                slotSession.midletThread.handler.obtainMessage(2).sendToTarget();
            }
        }
    }

    public static void resumeApp() {
        MicroActivity activity = ContextHolder.getActivity();
        if (activity == null || !activity.isVisible()) {
            return;
        }
        for (SlotSession slotSession : SlotRegistry.all()) {
            if (slotSession.midletThread != null) {
                slotSession.midletThread.handler.obtainMessage(1).sendToTarget();
            }
        }
    }

    private static MidletThread self() {
        SlotSession slotSessionCurrent = SlotRegistry.current();
        if (slotSessionCurrent != null) {
            return slotSessionCurrent.midletThread;
        }
        return null;
    }

    private boolean swallowIfClosing(String str, Throwable th) {
        if (!this.session.isClosing()) {
            return false;
        }
        this.state = 3;
        String str2 = TAG;
        StringBuilder sbI = Wn.i(str, " lỗi sau khi màn ");
        sbI.append(this.session.slot);
        sbI.append(" đã đóng");
        Log.w(str2, sbI.toString(), th);
        return true;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        SlotRegistry.bind(this.session);
        int i = message.what;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        if (this.state == 3) {
                            finishDestroyed();
                        } else {
                            this.state = 3;
                            this.callingDestroyApp = true;
                            try {
                                try {
                                    this.midlet.destroyApp(true);
                                } catch (Throwable th) {
                                    this.callingDestroyApp = false;
                                    throw th;
                                }
                            } catch (MIDletStateChangeException e) {
                                Log.w(TAG, "Midlet didn't want to die!", e);
                            } catch (Throwable th2) {
                                Log.e(TAG, "Filed destroyApp:", th2);
                            }
                            this.callingDestroyApp = false;
                            finishDestroyed();
                        }
                    }
                } else if (this.state == 1) {
                    try {
                        this.midlet.pauseApp();
                        this.state = 2;
                    } catch (Throwable th3) {
                        this.state = 3;
                        if (!swallowIfClosing("pauseApp", th3)) {
                            try {
                                this.midlet.destroyApp(true);
                            } catch (MIDletStateChangeException unused) {
                            }
                            throw new RuntimeException("Filed pauseApp", th3);
                        }
                    }
                }
            } else if (this.state == 2) {
                try {
                    this.state = 1;
                    this.midlet.startApp();
                } catch (MIDletStateChangeException e2) {
                    this.state = 2;
                    Log.w(TAG, "Midlet doesn't want to start!", e2);
                } catch (Throwable th4) {
                    this.state = 3;
                    if (!swallowIfClosing("startApp", th4)) {
                        throw new RuntimeException("Failed startApp", th4);
                    }
                }
            }
        } else if (this.state == 0) {
            try {
                this.midlet = this.microLoader.loadMIDlet(this.mainClass);
                this.state = 2;
            } catch (Throwable th5) {
                if (!swallowIfClosing("Init midlet", th5)) {
                    throw new RuntimeException("Init midlet failed", th5);
                }
            }
        }
        return true;
    }
}
