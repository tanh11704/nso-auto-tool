package javax.microedition.m3g;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
class Platform {
    private static boolean libraryLoaded = false;

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void _finalizeObject(long j);

    public static void executeInUIThread(M3gRunnable m3gRunnable) {
        if (!uiThreadAvailable()) {
            throw new Error("Ui thread not available");
        }
        if (m3gRunnable != null) {
            m3gRunnable.run();
            m3gRunnable.checkAndThrow();
        }
    }

    public static final native void finalizeInterface(long j);

    public static final void finalizeObject(final long j) {
        try {
            executeInUIThread(new M3gRunnable() { // from class: javax.microedition.m3g.Platform.1
                @Override // javax.microedition.m3g.M3gRunnable
                public void doRun() {
                    Platform._finalizeObject(j);
                }
            });
        } catch (Exception unused) {
        }
    }

    public static final void registerFinalizer(Graphics3D graphics3D) {
    }

    public static final void sync(Graphics graphics) {
    }

    public static boolean uiThreadAvailable() {
        if (!libraryLoaded) {
            System.loadLibrary("javam3g");
            libraryLoaded = true;
        }
        return true;
    }

    public static final void finalizeObject(final long j, Interface r2) {
        try {
            executeInUIThread(new M3gRunnable() { // from class: javax.microedition.m3g.Platform.2
                @Override // javax.microedition.m3g.M3gRunnable
                public void doRun() {
                    Platform._finalizeObject(j);
                }
            });
        } catch (Exception unused) {
        }
    }

    public static final void registerFinalizer(Interface r0) {
    }

    public static final void sync(Image image) {
    }

    public static final void registerFinalizer(Loader loader) {
    }

    public static final void registerFinalizer(Object3D object3D) {
    }

    public static final void heuristicGC() {
    }
}
