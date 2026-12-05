package defpackage;

import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: WidgetGroup.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Jy {
    public static int f;
    public final int b;
    public int c;
    public final ArrayList<C0648qa> a = new ArrayList<>();
    public ArrayList<a> d = null;
    public int e = -1;

    /* JADX INFO: compiled from: WidgetGroup.java */
    public class a {
        public a(C0648qa c0648qa, Gj gj) {
            new WeakReference(c0648qa);
            C0540na c0540na = c0648qa.K;
            gj.getClass();
            Gj.n(c0540na);
            Gj.n(c0648qa.L);
            Gj.n(c0648qa.M);
            Gj.n(c0648qa.N);
            Gj.n(c0648qa.O);
        }
    }

    public Jy(int i) {
        int i2 = f;
        f = i2 + 1;
        this.b = i2;
        this.c = i;
    }

    public final void a(ArrayList<Jy> arrayList) {
        int size = this.a.size();
        if (this.e != -1 && size > 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                Jy jy = arrayList.get(i);
                if (this.e == jy.b) {
                    c(this.c, jy);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public final int b(Gj gj, int i) {
        int iN;
        int iN2;
        ArrayList<C0648qa> arrayList = this.a;
        if (arrayList.size() == 0) {
            return 0;
        }
        C0683ra c0683ra = (C0683ra) arrayList.get(0).V;
        gj.t();
        c0683ra.b(gj, false);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            arrayList.get(i2).b(gj, false);
        }
        if (i == 0 && c0683ra.B0 > 0) {
            C0548ni.e(c0683ra, gj, arrayList, 0);
        }
        if (i == 1 && c0683ra.C0 > 0) {
            C0548ni.e(c0683ra, gj, arrayList, 1);
        }
        try {
            gj.p();
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.d = new ArrayList<>();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            this.d.add(new a(arrayList.get(i3), gj));
        }
        if (i == 0) {
            iN = Gj.n(c0683ra.K);
            iN2 = Gj.n(c0683ra.M);
            gj.t();
        } else {
            iN = Gj.n(c0683ra.L);
            iN2 = Gj.n(c0683ra.N);
            gj.t();
        }
        return iN2 - iN;
    }

    public final void c(int i, Jy jy) {
        for (C0648qa c0648qa : this.a) {
            ArrayList<C0648qa> arrayList = jy.a;
            if (!arrayList.contains(c0648qa)) {
                arrayList.add(c0648qa);
            }
            int i2 = jy.b;
            if (i == 0) {
                c0648qa.p0 = i2;
            } else {
                c0648qa.q0 = i2;
            }
        }
        this.e = jy.b;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        int i = this.c;
        if (i == 0) {
            str = "Horizontal";
        } else if (i == 1) {
            str = "Vertical";
        } else {
            str = i == 2 ? "Both" : "Unknown";
        }
        sb.append(str);
        sb.append(" [");
        String strM = P5.m(sb, this.b, "] <");
        for (C0648qa c0648qa : this.a) {
            StringBuilder sbI = Wn.i(strM, " ");
            sbI.append(c0648qa.j0);
            strM = sbI.toString();
        }
        return V0.q(strM, " >");
    }
}
