package defpackage;

import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: compiled from: VolleyLog.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Ey {
    public static final boolean a = Log.isLoggable("Volley", 2);
    public static final String b = Ey.class.getName();

    /* JADX INFO: compiled from: VolleyLog.java */
    public static class a {
        public static final boolean c = Ey.a;
        public final ArrayList a = new ArrayList();
        public boolean b = false;

        /* JADX INFO: renamed from: Ey$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: VolleyLog.java */
        public static class C0001a {
            public final String a;
            public final long b;
            public final long c;

            public C0001a(String str, long j, long j2) {
                this.a = str;
                this.b = j;
                this.c = j2;
            }
        }

        public final synchronized void a(String str, long j) {
            if (this.b) {
                throw new IllegalStateException("Marker added to finished log");
            }
            this.a.add(new C0001a(str, j, SystemClock.elapsedRealtime()));
        }

        public final synchronized void b(String str) {
            this.b = true;
            ArrayList arrayList = this.a;
            long j = arrayList.size() == 0 ? 0L : ((C0001a) arrayList.get(arrayList.size() - 1)).c - ((C0001a) arrayList.get(0)).c;
            if (j <= 0) {
                return;
            }
            long j2 = ((C0001a) this.a.get(0)).c;
            Ey.a("(%-4d ms) %s", Long.valueOf(j), str);
            for (C0001a c0001a : this.a) {
                long j3 = c0001a.c;
                Ey.a("(+%-4d) [%2d] %s", Long.valueOf(j3 - j2), Long.valueOf(c0001a.b), c0001a.a);
                j2 = j3;
            }
        }

        public final void finalize() {
            if (this.b) {
                return;
            }
            b("Request on the loose");
            Ey.b("Marker log finalized without finish() - uncaught exit point for request", new Object[0]);
        }
    }

    public static String a(String str, Object... objArr) {
        String string;
        String str2 = String.format(Locale.US, str, objArr);
        StackTraceElement[] stackTrace = new Throwable().fillInStackTrace().getStackTrace();
        for (int i = 2; i < stackTrace.length; i++) {
            if (!stackTrace[i].getClassName().equals(b)) {
                String className = stackTrace[i].getClassName();
                String strSubstring = className.substring(className.lastIndexOf(46) + 1);
                StringBuilder sbI = Wn.i(strSubstring.substring(strSubstring.lastIndexOf(36) + 1), ".");
                sbI.append(stackTrace[i].getMethodName());
                string = sbI.toString();
                Locale locale = Locale.US;
                long id = Thread.currentThread().getId();
                StringBuilder sb = new StringBuilder("[");
                sb.append(id);
                sb.append("] ");
                sb.append(string);
                return Yt.d(sb, ": ", str2);
            }
        }
        string = "<unknown>";
        Locale locale2 = Locale.US;
        long id2 = Thread.currentThread().getId();
        StringBuilder sb2 = new StringBuilder("[");
        sb2.append(id2);
        sb2.append("] ");
        sb2.append(string);
        return Yt.d(sb2, ": ", str2);
    }

    public static void b(String str, Object... objArr) {
        Log.e("Volley", a(str, objArr));
    }

    public static void c(String str, Object... objArr) {
        if (a) {
            a(str, objArr);
        }
    }
}
