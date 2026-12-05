package defpackage;

import android.content.Context;
import android.util.Range;
import android.util.Size;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;

/* JADX INFO: renamed from: k6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Camera2UseCaseConfigFactory.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0428k6 implements InterfaceC0563nx {
    public final C0829vc b;

    public C0428k6(Context context) {
        this.b = C0829vc.b(context);
    }

    @Override // defpackage.InterfaceC0563nx
    public final W9 a(InterfaceC0563nx.b bVar, int i) {
        int i2;
        int i3;
        Hm hmL = Hm.L();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        HashSet hashSet = new HashSet();
        Hm hmL2 = Hm.L();
        Range<Integer> range = Lt.a;
        ArrayList arrayList = new ArrayList();
        Km kmB = Km.b();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        int iOrdinal = bVar.ordinal();
        if (iOrdinal != 0) {
            i2 = (iOrdinal == 3 || iOrdinal == 4) ? 3 : 1;
        } else if (i == 2) {
            i2 = 5;
        }
        hmL.O(InterfaceC0527mx.t, new C0414js(new ArrayList(linkedHashSet), new ArrayList(arrayList2), new ArrayList(arrayList3), new ArrayList(arrayList5), new ArrayList(arrayList4), new W7(new ArrayList(hashSet), Zn.K(hmL2), i2, range, new ArrayList(arrayList), false, C0381iv.a(kmB), null), null));
        hmL.O(InterfaceC0527mx.v, C0392j6.a);
        HashSet hashSet2 = new HashSet();
        Hm hmL3 = Hm.L();
        Range<Integer> range2 = Lt.a;
        ArrayList arrayList6 = new ArrayList();
        Km kmB2 = Km.b();
        int iOrdinal2 = bVar.ordinal();
        if (iOrdinal2 != 0) {
            i3 = (iOrdinal2 == 3 || iOrdinal2 == 4) ? 3 : 1;
        } else {
            i3 = i == 2 ? 5 : 2;
        }
        hmL.O(InterfaceC0527mx.u, new W7(new ArrayList(hashSet2), Zn.K(hmL3), i3, range2, new ArrayList(arrayList6), false, C0381iv.a(kmB2), null));
        hmL.O(InterfaceC0527mx.w, bVar == InterfaceC0563nx.b.IMAGE_CAPTURE ? C0906xh.c : V5.a);
        InterfaceC0563nx.b bVar2 = InterfaceC0563nx.b.PREVIEW;
        C0829vc c0829vc = this.b;
        if (bVar == bVar2) {
            Size sizeD = c0829vc.d();
            hmL.O(Lh.l, sizeD);
            hmL.O(Lh.n, new Uq(C0548ni.c, new C0437kf(sizeD, 4), 0));
        }
        hmL.O(Lh.g, Integer.valueOf(c0829vc.c().getRotation()));
        if (bVar == InterfaceC0563nx.b.VIDEO_CAPTURE || bVar == InterfaceC0563nx.b.STREAM_SHARING) {
            hmL.O(InterfaceC0527mx.A, Boolean.TRUE);
        }
        return Zn.K(hmL);
    }
}
