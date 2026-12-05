package javax.microedition.lcdui.event;

import android.util.Log;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class Event implements Runnable {
    public abstract void enterQueue();

    public abstract void leaveQueue();

    public abstract boolean placeableAfter(Event event);

    public abstract void process();

    public abstract void recycle();

    @Override // java.lang.Runnable
    public void run() {
        try {
            try {
                process();
            } catch (Exception e) {
                Log.e(getClass().getName(), "process: ", e);
            }
        } finally {
            leaveQueue();
            recycle();
        }
    }
}
