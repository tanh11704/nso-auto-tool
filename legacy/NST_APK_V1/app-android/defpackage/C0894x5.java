package defpackage;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;

/* JADX INFO: renamed from: x5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class C0894x5 implements F5.c {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C0894x5(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006d  */
    @Override // F5.c
    public final boolean a(TotalCaptureResult totalCaptureResult) {
        C0607p5.a<Void> aVar;
        Integer num;
        switch (this.a) {
            case 0:
                C0930y5 c0930y5 = (C0930y5) this.b;
                if (c0930y5.g != null) {
                    Object tag = totalCaptureResult.getRequest().getTag();
                    if ((tag instanceof C0381iv) && (num = (Integer) ((C0381iv) tag).a.get("Camera2CameraControl")) != null && num.equals(Integer.valueOf(c0930y5.g.hashCode()))) {
                        aVar = c0930y5.g;
                        c0930y5.g = null;
                    } else {
                        aVar = null;
                    }
                } else {
                    aVar = null;
                }
                if (aVar != null) {
                    aVar.a(null);
                }
                break;
            default:
                C0490lw c0490lw = (C0490lw) this.b;
                if (c0490lw.e != null) {
                    Integer num2 = (Integer) totalCaptureResult.getRequest().get(CaptureRequest.FLASH_MODE);
                    if ((num2 != null && num2.intValue() == 2) == c0490lw.f) {
                        c0490lw.e.a(null);
                        c0490lw.e = null;
                    }
                }
                break;
        }
        return false;
    }
}
