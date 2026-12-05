package defpackage;

import android.hardware.camera2.CameraCaptureSession;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class B6 implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ C0823v6.c c;
    public final /* synthetic */ CameraCaptureSession d;

    public /* synthetic */ B6(C0823v6.c cVar, CameraCaptureSession cameraCaptureSession, int i) {
        this.b = i;
        this.c = cVar;
        this.d = cameraCaptureSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                this.c.a.onActive(this.d);
                break;
            case 1:
                this.c.a.onConfigured(this.d);
                break;
            default:
                this.c.a.onConfigureFailed(this.d);
                break;
        }
    }
}
