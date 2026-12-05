package defpackage;

import android.hardware.camera2.CaptureRequest;

/* JADX INFO: renamed from: xh, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ImageCaptureOptionUnpacker.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0906xh extends V5 {
    public static final C0906xh c = new C0906xh(new C0942yh());
    public final C0942yh b;

    public C0906xh(C0942yh c0942yh) {
        this.b = c0942yh;
    }

    @Override // defpackage.V5, W7.b
    public final void a(InterfaceC0527mx<?> interfaceC0527mx, W7.a aVar) {
        super.a(interfaceC0527mx, aVar);
        if (!(interfaceC0527mx instanceof C0726sh)) {
            throw new IllegalArgumentException("config is not ImageCaptureConfig");
        }
        C0726sh c0726sh = (C0726sh) interfaceC0527mx;
        Hm hmL = Hm.L();
        S3 s3 = C0726sh.F;
        if (((Zn) c0726sh.r()).C(s3)) {
            int iIntValue = ((Integer) ((Zn) c0726sh.r()).j(s3)).intValue();
            this.b.getClass();
            if (((C0978zh) Zb.a.b(C0978zh.class)) != null) {
                if (iIntValue == 0) {
                    CaptureRequest.Key key = CaptureRequest.CONTROL_ENABLE_ZSL;
                    hmL.O(C0322h6.K(key), Boolean.TRUE);
                } else if (iIntValue == 1) {
                    CaptureRequest.Key key2 = CaptureRequest.CONTROL_ENABLE_ZSL;
                    hmL.O(C0322h6.K(key2), Boolean.FALSE);
                }
            }
        }
        aVar.c(new C0322h6(Zn.K(hmL)));
    }
}
