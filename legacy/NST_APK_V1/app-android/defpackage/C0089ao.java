package defpackage;

import android.os.Build;
import android.view.Surface;

/* JADX INFO: renamed from: ao, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OutputConfigurationCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0089ao {
    public final a a;

    /* JADX INFO: renamed from: ao$a */
    /* JADX INFO: compiled from: OutputConfigurationCompat.java */
    public interface a {
        Surface a();

        void b(long j);

        void c(Surface surface);

        void d(long j);

        String e();

        void f();

        Object g();

        void h(String str);
    }

    public C0089ao(int i, Surface surface) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            this.a = new C0268fo(i, surface);
            return;
        }
        if (i2 >= 28) {
            this.a = new C0232eo(i, surface);
            return;
        }
        if (i2 >= 26) {
            this.a = new C0161co(i, surface);
        } else if (i2 >= 24) {
            this.a = new C0126bo(i, surface);
        } else {
            this.a = new C0304go(surface);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0089ao)) {
            return false;
        }
        return this.a.equals(((C0089ao) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public C0089ao(C0126bo c0126bo) {
        this.a = c0126bo;
    }
}
