package defpackage;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;

/* JADX INFO: renamed from: fo, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OutputConfigurationCompatApi33Impl.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0268fo extends C0232eo {
    public C0268fo(int i, Surface surface) {
        super(new OutputConfiguration(i, surface));
    }

    @Override // defpackage.C0304go, defpackage.C0089ao.a
    public final void b(long j) {
        if (j == -1) {
            return;
        }
        ((OutputConfiguration) g()).setStreamUseCase(j);
    }

    @Override // defpackage.C0232eo, defpackage.C0161co, defpackage.C0126bo, defpackage.C0304go, defpackage.C0089ao.a
    public final void d(long j) {
        ((OutputConfiguration) g()).setDynamicRangeProfile(j);
    }

    @Override // defpackage.C0232eo, defpackage.C0161co, defpackage.C0126bo, defpackage.C0304go, defpackage.C0089ao.a
    public final Object g() {
        Object obj = this.a;
        C0509mf.d(obj instanceof OutputConfiguration);
        return obj;
    }

    public C0268fo(Object obj) {
        super(obj);
    }
}
