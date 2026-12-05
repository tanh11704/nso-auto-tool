package defpackage;

import android.content.Context;
import android.util.Log;
import java.util.List;
import org.acra.config.ReportingAdministrator;

/* JADX INFO: compiled from: ReportExecutor.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Gq {
    public final Context a;
    public final Ja b;
    public final Va c;
    public final Thread.UncaughtExceptionHandler d;
    public final C0391j5 e;
    public final Vr f;
    public final C0764tj g;
    public final List<ReportingAdministrator> h;
    public boolean i;

    public Gq(Context context, Ja ja, Va va, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, C0391j5 c0391j5, Vr vr, C0764tj c0764tj) {
        Bi.e("context", context);
        this.a = context;
        this.b = ja;
        this.c = va;
        this.d = uncaughtExceptionHandler;
        this.e = c0391j5;
        this.f = vr;
        this.g = c0764tj;
        this.h = ja.z.j(ja, ReportingAdministrator.class);
    }

    public final void a(Thread thread, Throwable th) {
        Bi.e("t", thread);
        Bi.e("e", th);
        Context context = this.a;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.d;
        if (uncaughtExceptionHandler != null) {
            C0101b.c.u(C0101b.b, "ACRA is disabled for " + context.getPackageName() + " - forwarding uncaught Exception on to default ExceptionHandler");
            uncaughtExceptionHandler.uncaughtException(thread, th);
            return;
        }
        C0548ni c0548ni = C0101b.c;
        String str = C0101b.b;
        String str2 = "ACRA is disabled for " + context.getPackageName() + " - no default ExceptionHandler";
        c0548ni.getClass();
        Bi.e("tag", str);
        Bi.e("msg", str2);
        Log.e(str, str2);
        c0548ni.n(str, "ACRA caught a " + th.getClass().getSimpleName() + " for " + context.getPackageName(), th);
    }
}
