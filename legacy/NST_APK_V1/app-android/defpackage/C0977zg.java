package defpackage;

import java.util.ArrayList;

/* JADX INFO: renamed from: zg, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Grouping.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0977zg {
    public static Jy a(C0648qa c0648qa, int i, ArrayList<Jy> arrayList, Jy jy) {
        int i2;
        int i3 = i == 0 ? c0648qa.p0 : c0648qa.q0;
        if (i3 != -1 && (jy == null || i3 != jy.b)) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                Jy jy2 = arrayList.get(i4);
                if (jy2.b == i3) {
                    if (jy != null) {
                        jy.c(i, jy2);
                        arrayList.remove(jy);
                    }
                    jy = jy2;
                    break;
                }
            }
        } else if (i3 != -1) {
            return jy;
        }
        if (jy == null) {
            if (c0648qa instanceof Sg) {
                Sg sg = (Sg) c0648qa;
                int i5 = 0;
                while (true) {
                    if (i5 >= sg.t0) {
                        i2 = -1;
                        break;
                    }
                    C0648qa c0648qa2 = sg.s0[i5];
                    if ((i == 0 && (i2 = c0648qa2.p0) != -1) || (i == 1 && (i2 = c0648qa2.q0) != -1)) {
                        break;
                    }
                    i5++;
                }
                if (i2 != -1) {
                    for (int i6 = 0; i6 < arrayList.size(); i6++) {
                        Jy jy3 = arrayList.get(i6);
                        if (jy3.b == i2) {
                            jy = jy3;
                            break;
                        }
                    }
                }
            }
            if (jy == null) {
                jy = new Jy(i);
            }
            arrayList.add(jy);
        }
        ArrayList<C0648qa> arrayList2 = jy.a;
        if (!arrayList2.contains(c0648qa)) {
            arrayList2.add(c0648qa);
            if (c0648qa instanceof Bg) {
                Bg bg = (Bg) c0648qa;
                bg.v0.c(bg.w0 == 0 ? 1 : 0, jy, arrayList);
            }
            int i7 = jy.b;
            if (i == 0) {
                c0648qa.p0 = i7;
                c0648qa.K.c(i, jy, arrayList);
                c0648qa.M.c(i, jy, arrayList);
            } else {
                c0648qa.q0 = i7;
                c0648qa.L.c(i, jy, arrayList);
                c0648qa.O.c(i, jy, arrayList);
                c0648qa.N.c(i, jy, arrayList);
            }
            c0648qa.R.c(i, jy, arrayList);
        }
        return jy;
    }

    public static boolean b(int i, int i2, int i3, int i4) {
        return (i3 == 1 || i3 == 2 || (i3 == 4 && i != 2)) || (i4 == 1 || i4 == 2 || (i4 == 4 && i2 != 2));
    }
}
