package defpackage;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;

/* JADX INFO: renamed from: eo, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OutputConfigurationCompatApi28Impl.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class C0232eo extends C0161co {

    /* JADX INFO: renamed from: eo$a */
    /* JADX INFO: compiled from: OutputConfigurationCompatApi28Impl.java */
    public static final class a {
        public final OutputConfiguration a;
        public long b = 1;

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
            return (outputConfiguration == outputConfiguration2 || (outputConfiguration != null && outputConfiguration.equals(outputConfiguration2))) && this.b == aVar.b;
        }

        public final int hashCode() {
            int iHashCode = this.a.hashCode() ^ 31;
            int i = (iHashCode << 5) - iHashCode;
            long j = this.b;
            return ((int) (j ^ (j >>> 32))) ^ i;
        }
    }

    public C0232eo(int i, Surface surface) {
        super(new a(new OutputConfiguration(i, surface)));
    }

    @Override // defpackage.C0161co, defpackage.C0126bo, defpackage.C0304go, defpackage.C0089ao.a
    public void d(long j) {
        ((a) this.a).b = j;
    }

    @Override // defpackage.C0161co, defpackage.C0126bo, defpackage.C0304go, defpackage.C0089ao.a
    public final String e() {
        return null;
    }

    @Override // defpackage.C0161co, defpackage.C0126bo, defpackage.C0304go, defpackage.C0089ao.a
    public Object g() {
        Object obj = this.a;
        C0509mf.d(obj instanceof a);
        return ((a) obj).a;
    }

    @Override // defpackage.C0161co, defpackage.C0126bo, defpackage.C0304go, defpackage.C0089ao.a
    public final void h(String str) {
        ((OutputConfiguration) g()).setPhysicalCameraId(str);
    }

    public C0232eo(Object obj) {
        super(obj);
    }
}
