package defpackage;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;

/* JADX INFO: renamed from: bo, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OutputConfigurationCompatApi24Impl.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class C0126bo extends C0304go {

    /* JADX INFO: renamed from: bo$a */
    /* JADX INFO: compiled from: OutputConfigurationCompatApi24Impl.java */
    public static final class a {
        public final OutputConfiguration a;
        public String b;
        public boolean c;
        public long d = 1;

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
            if ((outputConfiguration != outputConfiguration2 && (outputConfiguration == null || !outputConfiguration.equals(outputConfiguration2))) || this.c != aVar.c || this.d != aVar.d) {
                return false;
            }
            String str = this.b;
            String str2 = aVar.b;
            return str == str2 || (str != null && str.equals(str2));
        }

        public final int hashCode() {
            int iHashCode = this.a.hashCode() ^ 31;
            int i = (this.c ? 1 : 0) ^ ((iHashCode << 5) - iHashCode);
            int i2 = (i << 5) - i;
            String str = this.b;
            int iHashCode2 = (str == null ? 0 : str.hashCode()) ^ i2;
            int i3 = (iHashCode2 << 5) - iHashCode2;
            long j = this.d;
            return ((int) (j ^ (j >>> 32))) ^ i3;
        }
    }

    public C0126bo(int i, Surface surface) {
        super(new a(new OutputConfiguration(i, surface)));
    }

    @Override // defpackage.C0304go, defpackage.C0089ao.a
    public final Surface a() {
        return ((OutputConfiguration) g()).getSurface();
    }

    @Override // defpackage.C0304go, defpackage.C0089ao.a
    public void d(long j) {
        ((a) this.a).d = j;
    }

    @Override // defpackage.C0304go, defpackage.C0089ao.a
    public String e() {
        return ((a) this.a).b;
    }

    @Override // defpackage.C0304go, defpackage.C0089ao.a
    public void f() {
        ((a) this.a).c = true;
    }

    @Override // defpackage.C0304go, defpackage.C0089ao.a
    public Object g() {
        Object obj = this.a;
        C0509mf.d(obj instanceof a);
        return ((a) obj).a;
    }

    @Override // defpackage.C0304go, defpackage.C0089ao.a
    public void h(String str) {
        ((a) this.a).b = str;
    }

    @Override // defpackage.C0304go
    public boolean i() {
        return ((a) this.a).c;
    }

    public C0126bo(Object obj) {
        super(obj);
    }
}
