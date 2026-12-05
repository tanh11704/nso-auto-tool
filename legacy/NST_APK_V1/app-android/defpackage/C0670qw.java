package defpackage;

import android.os.Build;
import android.os.Trace;

/* JADX INFO: renamed from: qw, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TraceCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
@Deprecated
public final class C0670qw {

    /* JADX INFO: renamed from: qw$a */
    /* JADX INFO: compiled from: TraceCompat.java */
    public static class a {
        public static void a(String str) {
            Trace.beginSection(str);
        }

        public static void b() {
            Trace.endSection();
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        if (i < 18 || i >= 29) {
            return;
        }
        try {
            A2.j().getField("TRACE_TAG_APP").getLong(null);
            Class clsJ = A2.j();
            Class<?> cls = Long.TYPE;
            clsJ.getMethod("isTagEnabled", cls);
            Class clsJ2 = A2.j();
            Class<?> cls2 = Integer.TYPE;
            clsJ2.getMethod("asyncTraceBegin", cls, String.class, cls2);
            A2.j().getMethod("asyncTraceEnd", cls, String.class, cls2);
            A2.j().getMethod("traceCounter", cls, String.class, cls2);
        } catch (Exception unused) {
        }
    }

    public static void a(String str) {
        if (Build.VERSION.SDK_INT >= 18) {
            a.a(str);
        }
    }

    public static void b() {
        if (Build.VERSION.SDK_INT >= 18) {
            a.b();
        }
    }
}
