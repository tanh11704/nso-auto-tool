package defpackage;

import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Size;

/* JADX INFO: compiled from: StreamConfigurationMapCompatApi23Impl.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Ft extends Gt {
    public Ft(StreamConfigurationMap streamConfigurationMap) {
        super(streamConfigurationMap);
    }

    @Override // defpackage.Gt, Et.a
    public final Size[] a(int i) {
        return this.a.getOutputSizes(i);
    }
}
