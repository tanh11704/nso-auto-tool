package androidx.camera.camera2;

import android.content.Context;
import defpackage.Hm;
import defpackage.InterfaceC0215e7;
import defpackage.InterfaceC0429k7;
import defpackage.InterfaceC0563nx;
import defpackage.J7;
import defpackage.S3;
import defpackage.Zn;
import java.util.Set;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Camera2Config$DefaultProvider implements J7.b {
    @Override // J7.b
    public J7 getCameraXConfig() {
        InterfaceC0429k7.a aVar = new InterfaceC0429k7.a() { // from class: c6
            @Override // defpackage.InterfaceC0429k7.a
            public final H5 a(Context context, P3 p3, C0932y7 c0932y7) {
                return new H5(context, p3, c0932y7);
            }
        };
        InterfaceC0215e7.a aVar2 = new InterfaceC0215e7.a() { // from class: d6
            @Override // defpackage.InterfaceC0215e7.a
            public final C0250f6 a(Context context, Object obj, Set set) throws C0226ei {
                try {
                    return new C0250f6(context, obj, set);
                } catch (D7 e) {
                    throw new C0226ei(e);
                }
            }
        };
        InterfaceC0563nx.c cVar = new InterfaceC0563nx.c() { // from class: e6
            @Override // defpackage.InterfaceC0563nx.c
            public final C0428k6 a(Context context) {
                return new C0428k6(context);
            }
        };
        J7.a aVar3 = new J7.a();
        S3 s3 = J7.F;
        Hm hm = aVar3.a;
        hm.O(s3, aVar);
        hm.O(J7.G, aVar2);
        hm.O(J7.H, cVar);
        return new J7(Zn.K(hm));
    }
}
