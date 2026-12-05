package defpackage;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;

/* JADX INFO: renamed from: co, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OutputConfigurationCompatApi26Impl.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class C0161co extends C0126bo {

    /* JADX INFO: renamed from: co$a */
    /* JADX INFO: compiled from: OutputConfigurationCompatApi26Impl.java */
    public static final class a {
        public final OutputConfiguration a;
        public String b;
        public long c = 1;

        public a(OutputConfiguration outputConfiguration) {
            this.a = outputConfiguration;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            OutputConfiguration outputConfiguration = this.a;
            OutputConfiguration outputConfiguration2 = aVar.a;
            if ((outputConfiguration != outputConfiguration2 && (outputConfiguration == null || !outputConfiguration.equals(outputConfiguration2))) || this.c != aVar.c) {
                return false;
            }
            String str = this.b;
            String str2 = aVar.b;
            return str == str2 || (str != null && str.equals(str2));
        }

        public final int hashCode() {
            int iHashCode = this.a.hashCode() ^ 31;
            int i = (iHashCode << 5) - iHashCode;
            String str = this.b;
            int iHashCode2 = (str == null ? 0 : str.hashCode()) ^ i;
            int i2 = (iHashCode2 << 5) - iHashCode2;
            long j = this.c;
            return ((int) (j ^ (j >>> 32))) ^ i2;
        }
    }

    public C0161co(int i, Surface surface) {
        super(new a(new OutputConfiguration(i, surface)));
    }

    @Override // defpackage.C0304go, defpackage.C0089ao.a
    public final void c(Surface surface) {
        ((OutputConfiguration) g()).addSurface(surface);
    }

    @Override // defpackage.C0126bo, defpackage.C0304go, defpackage.C0089ao.a
    public void d(long j) {
        ((a) this.a).c = j;
    }

    @Override // defpackage.C0126bo, defpackage.C0304go, defpackage.C0089ao.a
    public String e() {
        return ((a) this.a).b;
    }

    @Override // defpackage.C0126bo, defpackage.C0304go, defpackage.C0089ao.a
    public final void f() {
        ((OutputConfiguration) g()).enableSurfaceSharing();
    }

    @Override // defpackage.C0126bo, defpackage.C0304go, defpackage.C0089ao.a
    public Object g() {
        Object obj = this.a;
        C0509mf.d(obj instanceof a);
        return ((a) obj).a;
    }

    @Override // defpackage.C0126bo, defpackage.C0304go, defpackage.C0089ao.a
    public void h(String str) {
        ((a) this.a).b = str;
    }

    @Override // defpackage.C0126bo, defpackage.C0304go
    public final boolean i() {
        throw new AssertionError("isSurfaceSharingEnabled() should not be called on API >= 26");
    }

    public C0161co(Object obj) {
        super(obj);
    }
}
