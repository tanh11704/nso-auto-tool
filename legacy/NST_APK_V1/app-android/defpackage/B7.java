package defpackage;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CameraStateRegistry.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class B7 implements T6.a {
    public final StringBuilder a = new StringBuilder();
    public final Object b;
    public int c;
    public final T6 d;
    public final HashMap e;
    public int f;

    /* JADX INFO: compiled from: CameraStateRegistry.java */
    public static class a {
        public InterfaceC0573o7.a a = null;
        public final Executor b;
        public final b c;
        public final c d;

        public a(ExecutorC0272fs executorC0272fs, O5.c cVar, O5.b bVar) {
            this.b = executorC0272fs;
            this.c = cVar;
            this.d = bVar;
        }
    }

    /* JADX INFO: compiled from: CameraStateRegistry.java */
    public interface b {
    }

    /* JADX INFO: compiled from: CameraStateRegistry.java */
    public interface c {
    }

    public B7(G5 g5) {
        Object obj = new Object();
        this.b = obj;
        this.e = new HashMap();
        this.c = 1;
        synchronized (obj) {
            this.d = g5;
            this.f = this.c;
        }
    }

    @Override // T6.a
    public final void a(int i, int i2) {
        synchronized (this.b) {
            boolean z = true;
            this.c = i2 == 2 ? 2 : 1;
            boolean z2 = i != 2 && i2 == 2;
            if (i != 2 || i2 == 2) {
                z = false;
            }
            if (z2 || z) {
                c();
            }
        }
    }

    public final a b(String str) {
        HashMap map = this.e;
        for (InterfaceC0464l6 interfaceC0464l6 : map.keySet()) {
            if (str.equals(((InterfaceC0537n7) interfaceC0464l6.a()).c())) {
                return (a) map.get(interfaceC0464l6);
            }
        }
        return null;
    }

    public final void c() {
        boolean zD = C0622pk.d("CameraStateRegistry");
        StringBuilder sb = this.a;
        if (zD) {
            sb.setLength(0);
            sb.append("Recalculating open cameras:\n");
            sb.append(String.format(Locale.US, "%-45s%-22s\n", "Camera", "State"));
            sb.append("-------------------------------------------------------------------\n");
        }
        int i = 0;
        for (Map.Entry entry : this.e.entrySet()) {
            if (C0622pk.d("CameraStateRegistry")) {
                sb.append(String.format(Locale.US, "%-45s%-22s\n", ((InterfaceC0464l6) entry.getKey()).toString(), ((a) entry.getValue()).a != null ? ((a) entry.getValue()).a.toString() : "UNKNOWN"));
            }
            InterfaceC0573o7.a aVar = ((a) entry.getValue()).a;
            if (aVar != null && aVar.b) {
                i++;
            }
        }
        if (C0622pk.d("CameraStateRegistry")) {
            sb.append("-------------------------------------------------------------------\n");
            Locale locale = Locale.US;
            sb.append("Open count: " + i + " (Max allowed: " + this.c + ")");
            C0622pk.a("CameraStateRegistry");
        }
        this.f = Math.max(this.c - i, 0);
    }

    public final boolean d(InterfaceC0464l6 interfaceC0464l6) {
        InterfaceC0573o7.a aVar;
        boolean z = false;
        synchronized (this.b) {
            try {
                a aVar2 = (a) this.e.get(interfaceC0464l6);
                C0509mf.g("Camera must first be registered with registerCamera()", aVar2);
                if (C0622pk.d("CameraStateRegistry")) {
                    this.a.setLength(0);
                    StringBuilder sb = this.a;
                    Locale locale = Locale.US;
                    Integer numValueOf = Integer.valueOf(this.f);
                    InterfaceC0573o7.a aVar3 = aVar2.a;
                    sb.append(String.format(locale, "tryOpenCamera(%s) [Available Cameras: %d, Already Open: %b (Previous state: %s)]", interfaceC0464l6, numValueOf, Boolean.valueOf(aVar3 != null && aVar3.b), aVar2.a));
                }
                if (this.f > 0 || ((aVar = aVar2.a) != null && aVar.b)) {
                    aVar2.a = InterfaceC0573o7.a.d;
                    z = true;
                }
                if (C0622pk.d("CameraStateRegistry")) {
                    StringBuilder sb2 = this.a;
                    Locale locale2 = Locale.US;
                    sb2.append(" --> ".concat(z ? "SUCCESS" : "FAIL"));
                    this.a.getClass();
                    C0622pk.a("CameraStateRegistry");
                }
                if (z) {
                    c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final boolean e(String str, String str2) {
        synchronized (this.b) {
            try {
                boolean z = true;
                if (((G5) this.d).e != 2) {
                    return true;
                }
                InterfaceC0573o7.a aVar = null;
                InterfaceC0573o7.a aVar2 = b(str) != null ? b(str).a : null;
                if (str2 != null && b(str2) != null) {
                    aVar = b(str2).a;
                }
                InterfaceC0573o7.a aVar3 = InterfaceC0573o7.a.e;
                boolean z2 = aVar3.equals(aVar2) || InterfaceC0573o7.a.f.equals(aVar2);
                boolean z3 = aVar3.equals(aVar) || InterfaceC0573o7.a.f.equals(aVar);
                if (!z2 || !z3) {
                    z = false;
                }
                return z;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
