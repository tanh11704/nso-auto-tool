package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.TotalCaptureResult;

/* JADX INFO: compiled from: CropRegionZoomImpl.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Za implements uz.b {
    public final K6 a;

    public Za(K6 k6) {
        this.a = k6;
    }

    @Override // uz.b
    public final float b() {
        Float f = (Float) this.a.a(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
        if (f != null && f.floatValue() >= 1.0f) {
            return f.floatValue();
        }
        return 1.0f;
    }

    @Override // uz.b
    public final float d() {
        return 1.0f;
    }

    @Override // uz.b
    public final void e() {
    }

    @Override // uz.b
    public final void a(TotalCaptureResult totalCaptureResult) {
    }

    @Override // uz.b
    public final void c(C0322h6.a aVar) {
    }
}
