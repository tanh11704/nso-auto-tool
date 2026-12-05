package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: renamed from: xr, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RxJavaPlugins.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0916xr {
    public static Sr a(Callable<Sr> callable) {
        try {
            Sr srCall = callable.call();
            C0840vn.b("Scheduler Callable result can't be null", srCall);
            return srCall;
        } catch (Throwable th) {
            throw Gd.a(th);
        }
    }

    public static void b(Throwable th) {
        if (th == null) {
            th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        } else if (!(th instanceof Mn) && !(th instanceof C0480lm) && !(th instanceof IllegalStateException) && !(th instanceof NullPointerException) && !(th instanceof IllegalArgumentException) && !(th instanceof P9)) {
            th = new Op(th);
        }
        th.printStackTrace();
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
    }
}
