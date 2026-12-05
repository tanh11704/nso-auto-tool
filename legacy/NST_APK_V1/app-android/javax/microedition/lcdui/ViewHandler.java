package javax.microedition.lcdui;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class ViewHandler {
    private static final Handler handler = new Handler(Looper.getMainLooper());

    public static void postDelayed(Runnable runnable, long j) {
        handler.postDelayed(runnable, j);
    }

    public static void postEvent(Runnable runnable) {
        handler.post(runnable);
    }
}
