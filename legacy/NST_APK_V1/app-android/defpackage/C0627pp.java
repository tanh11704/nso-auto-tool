package defpackage;

import android.hardware.camera2.CaptureRequest;
import android.util.Rational;
import android.util.Size;

/* JADX INFO: renamed from: pp, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PreviewPixelHDRnet.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0627pp {
    public static final Rational a = new Rational(16, 9);

    public static void a(Size size, C0414js.b bVar) {
        if (((C0663qp) Zb.a.b(C0663qp.class)) == null || a.equals(new Rational(size.getWidth(), size.getHeight()))) {
            return;
        }
        Hm hmL = Hm.L();
        hmL.O(C0322h6.K(CaptureRequest.TONEMAP_MODE), 2);
        bVar.b.c(new C0322h6(Zn.K(hmL)));
    }
}
