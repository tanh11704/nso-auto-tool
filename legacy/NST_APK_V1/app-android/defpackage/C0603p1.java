package defpackage;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: p1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AndroidSchedulers.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0603p1 {
    public static final Kg a;

    /* JADX INFO: renamed from: p1$a */
    /* JADX INFO: compiled from: AndroidSchedulers.java */
    public static final class a {
        public static final Kg a = new Kg(new Handler(Looper.getMainLooper()));
    }

    static {
        try {
            Kg kg = a.a;
            if (kg == null) {
                throw new NullPointerException("Scheduler Callable returned null");
            }
            a = kg;
        } catch (Throwable th) {
            throw Gd.a(th);
        }
    }

    public static Kg a() {
        Kg kg = a;
        if (kg != null) {
            return kg;
        }
        throw new NullPointerException("scheduler == null");
    }
}
