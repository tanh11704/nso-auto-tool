package defpackage;

import android.util.Log;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: ActivityRecreator.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class G0 implements Runnable {
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public G0(Object obj, Object obj2) {
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Method method = H0.d;
            Object obj = this.c;
            Object obj2 = this.b;
            if (method != null) {
                method.invoke(obj2, obj, Boolean.FALSE, "AppCompat recreation");
            } else {
                H0.e.invoke(obj2, obj, Boolean.FALSE);
            }
        } catch (RuntimeException e) {
            if (e.getClass() == RuntimeException.class && e.getMessage() != null && e.getMessage().startsWith("Unable to stop")) {
                throw e;
            }
        } catch (Throwable th) {
            Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
        }
    }
}
