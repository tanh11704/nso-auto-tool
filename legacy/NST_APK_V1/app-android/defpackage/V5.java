package defpackage;

import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: Camera2CaptureOptionUnpacker.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class V5 implements W7.b {
    public static final V5 a = new V5();

    @Override // W7.b
    public void a(InterfaceC0527mx<?> interfaceC0527mx, W7.a aVar) {
        W7 w7K = interfaceC0527mx.k();
        W9 w9 = Zn.G;
        S3 s3 = W7.i;
        HashSet hashSet = new HashSet();
        Hm hmL = Hm.L();
        int i = -1;
        new W7(new ArrayList(hashSet), Zn.K(hmL), -1, Lt.a, new ArrayList(new ArrayList()), false, C0381iv.a(Km.b()), null);
        if (w7K != null) {
            aVar.a(w7K.e);
            i = w7K.c;
            w9 = w7K.b;
        }
        aVar.b = Hm.M(w9);
        aVar.c = ((Integer) interfaceC0527mx.q(C0322h6.F, Integer.valueOf(i))).intValue();
        aVar.b(new U7(C0966z5.d(interfaceC0527mx.q(C0322h6.J, new U5()))));
        aVar.c(C0145c8.a.d(interfaceC0527mx).c());
    }
}
