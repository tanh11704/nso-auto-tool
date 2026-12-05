package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;

/* JADX INFO: renamed from: x6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class RunnableC0895x6 implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ RunnableC0895x6(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        switch (this.b) {
            case 0:
                ((C0823v6.b) this.c).a.onCaptureProgressed((CameraCaptureSession) this.d, (CaptureRequest) this.e, (CaptureResult) this.f);
                break;
            case 1:
                ((C0823v6.b) this.c).a.onCaptureFailed((CameraCaptureSession) this.d, (CaptureRequest) this.e, (CaptureFailure) this.f);
                break;
            default:
                Nc nc = (Nc) this.d;
                InterfaceC0701rs interfaceC0701rs = (InterfaceC0701rs) this.e;
                C0607p5.a aVar = (C0607p5.a) this.f;
                Cb cb = (Cb) this.c;
                cb.getClass();
                try {
                    cb.a.l(nc, interfaceC0701rs);
                    aVar.a(null);
                } catch (RuntimeException e) {
                    aVar.b(e);
                }
                break;
        }
    }
}
