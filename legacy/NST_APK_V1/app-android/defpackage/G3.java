package defpackage;

import android.os.Debug;
import android.os.SystemClock;
import javax.microedition.shell.MidletThread;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class G3 implements Runnable {
    public final /* synthetic */ int b;

    public /* synthetic */ G3(int i) {
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                I3.a.postDelayed(new H3(0), 600L);
                return;
            case 1:
                try {
                    Bl.d = SystemClock.elapsedRealtime();
                    Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
                    Debug.getMemoryInfo(memoryInfo);
                    memoryInfo.getTotalPss();
                    Runtime.getRuntime().gc();
                    Debug.MemoryInfo memoryInfo2 = new Debug.MemoryInfo();
                    Debug.getMemoryInfo(memoryInfo2);
                    memoryInfo2.getTotalPss();
                    return;
                } finally {
                    Bl.c.set(false);
                }
            case 2:
                MidletThread.destroyApp();
                return;
            default:
                MidletThread.lambda$destroyApp$2();
                return;
        }
    }
}
