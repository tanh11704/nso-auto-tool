package defpackage;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;

/* JADX INFO: renamed from: z4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BasicMeasure.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0965z4 {
    public final ArrayList<C0648qa> a = new ArrayList<>();
    public final a b = new a();
    public final C0683ra c;

    /* JADX INFO: renamed from: z4$a */
    /* JADX INFO: compiled from: BasicMeasure.java */
    public static class a {
        public int a;
        public int b;
        public int c;
        public int d;
        public int e;
        public int f;
        public int g;
        public boolean h;
        public boolean i;
        public int j;
    }

    /* JADX INFO: renamed from: z4$b */
    /* JADX INFO: compiled from: BasicMeasure.java */
    public interface b {
    }

    public C0965z4(C0683ra c0683ra) {
        this.c = c0683ra;
    }

    public final boolean a(int i, b bVar, C0648qa c0648qa) {
        int[] iArr = c0648qa.r0;
        int i2 = iArr[0];
        a aVar = this.b;
        aVar.a = i2;
        aVar.b = iArr[1];
        aVar.c = c0648qa.q();
        aVar.d = c0648qa.k();
        aVar.i = false;
        aVar.j = i;
        boolean z = aVar.a == 3;
        boolean z2 = aVar.b == 3;
        boolean z3 = z && c0648qa.Y > 0.0f;
        boolean z4 = z2 && c0648qa.Y > 0.0f;
        int[] iArr2 = c0648qa.u;
        if (z3 && iArr2[0] == 4) {
            aVar.a = 1;
        }
        if (z4 && iArr2[1] == 4) {
            aVar.b = 1;
        }
        ((ConstraintLayout.b) bVar).b(c0648qa, aVar);
        c0648qa.O(aVar.e);
        c0648qa.L(aVar.f);
        c0648qa.F = aVar.h;
        c0648qa.I(aVar.g);
        aVar.j = 0;
        return aVar.i;
    }

    public final void b(C0683ra c0683ra, int i, int i2, int i3) {
        int i4 = c0683ra.d0;
        int i5 = c0683ra.e0;
        c0683ra.d0 = 0;
        c0683ra.e0 = 0;
        c0683ra.O(i2);
        c0683ra.L(i3);
        if (i4 < 0) {
            c0683ra.d0 = 0;
        } else {
            c0683ra.d0 = i4;
        }
        if (i5 < 0) {
            c0683ra.e0 = 0;
        } else {
            c0683ra.e0 = i5;
        }
        C0683ra c0683ra2 = this.c;
        c0683ra2.v0 = i;
        c0683ra2.R();
    }

    public final void c(C0683ra c0683ra) {
        ArrayList<C0648qa> arrayList = this.a;
        arrayList.clear();
        int size = c0683ra.s0.size();
        for (int i = 0; i < size; i++) {
            C0648qa c0648qa = c0683ra.s0.get(i);
            int[] iArr = c0648qa.r0;
            if (iArr[0] == 3 || iArr[1] == 3) {
                arrayList.add(c0648qa);
            }
        }
        c0683ra.u0.b = true;
    }
}
