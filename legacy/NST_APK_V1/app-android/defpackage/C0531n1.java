package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Range;

/* JADX INFO: renamed from: n1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AndroidRZoomImpl.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0531n1 implements uz.b {
    public final Range<Float> a;
    public float b = 1.0f;

    public C0531n1(K6 k6) {
        this.a = U.j(k6.a(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE));
    }

    @Override // uz.b
    public final float b() {
        return ((Float) this.a.getUpper()).floatValue();
    }

    @Override // uz.b
    public final void c(C0322h6.a aVar) {
        aVar.c(CaptureRequest.CONTROL_ZOOM_RATIO, Float.valueOf(this.b));
    }

    @Override // uz.b
    public final float d() {
        return ((Float) this.a.getLower()).floatValue();
    }

    @Override // uz.b
    public final void e() {
        this.b = 1.0f;
    }

    @Override // uz.b
    public final void a(TotalCaptureResult totalCaptureResult) {
    }
}
