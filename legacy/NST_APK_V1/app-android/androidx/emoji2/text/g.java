package androidx.emoji2.text;

import android.graphics.Typeface;
import android.util.SparseArray;
import defpackage.C0435kd;
import defpackage.C0509mf;
import defpackage.Nl;
import defpackage.Ol;

/* JADX INFO: compiled from: MetadataRepo.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class g {
    public final Ol a;
    public final char[] b;
    public final a c = new a(1024);
    public final Typeface d;

    /* JADX INFO: compiled from: MetadataRepo.java */
    public static class a {
        public final SparseArray<a> a;
        public C0435kd b;

        public a() {
            this(1);
        }

        public final void a(C0435kd c0435kd, int i, int i2) {
            int iA = c0435kd.a(i);
            SparseArray<a> sparseArray = this.a;
            a aVar = sparseArray == null ? null : sparseArray.get(iA);
            if (aVar == null) {
                aVar = new a();
                sparseArray.put(c0435kd.a(i), aVar);
            }
            if (i2 > i) {
                aVar.a(c0435kd, i + 1, i2);
            } else {
                aVar.b = c0435kd;
            }
        }

        public a(int i) {
            this.a = new SparseArray<>(i);
        }
    }

    public g(Typeface typeface, Ol ol) {
        int i;
        int i2;
        this.d = typeface;
        this.a = ol;
        int iA = ol.a(6);
        if (iA != 0) {
            int i3 = iA + ol.a;
            i = ol.b.getInt(ol.b.getInt(i3) + i3);
        } else {
            i = 0;
        }
        this.b = new char[i * 2];
        int iA2 = ol.a(6);
        if (iA2 != 0) {
            int i4 = iA2 + ol.a;
            i2 = ol.b.getInt(ol.b.getInt(i4) + i4);
        } else {
            i2 = 0;
        }
        for (int i5 = 0; i5 < i2; i5++) {
            C0435kd c0435kd = new C0435kd(this, i5);
            Nl nlC = c0435kd.c();
            int iA3 = nlC.a(4);
            Character.toChars(iA3 != 0 ? nlC.b.getInt(iA3 + nlC.a) : 0, this.b, i5 * 2);
            C0509mf.c("invalid metadata codepoint length", c0435kd.b() > 0);
            this.c.a(c0435kd, 0, c0435kd.b() - 1);
        }
    }
}
