package defpackage;

import android.util.Rational;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: qu, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SupportedOutputSizesSorterLegacy.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0668qu {
    public final int a;
    public final int b;
    public final Rational c;
    public final boolean d;

    public C0668qu(InterfaceC0537n7 interfaceC0537n7, Rational rational) {
        this.a = interfaceC0537n7.a();
        this.b = interfaceC0537n7.b();
        this.c = rational;
        boolean z = true;
        if (rational != null && rational.getNumerator() < rational.getDenominator()) {
            z = false;
        }
        this.d = z;
    }

    public final Size a(Lh lh) {
        int iB = lh.b();
        Size sizeC = lh.c();
        if (sizeC == null) {
            return sizeC;
        }
        int iT = C0548ni.t(C0548ni.x(iB), this.a, 1 == this.b);
        return (iT == 90 || iT == 270) ? new Size(sizeC.getHeight(), sizeC.getWidth()) : sizeC;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0039  */
    public final List b(ArrayList arrayList, InterfaceC0527mx interfaceC0527mx) {
        Rational rational;
        if (arrayList.isEmpty()) {
            return arrayList;
        }
        ArrayList<Size> arrayList2 = new ArrayList(arrayList);
        Collections.sort(arrayList2, new C0898x9(true));
        ArrayList arrayList3 = new ArrayList();
        Lh lh = (Lh) interfaceC0527mx;
        Size sizeD = lh.D();
        Size size = (Size) arrayList2.get(0);
        if (sizeD != null) {
            if (C0131bt.a(size) < sizeD.getHeight() * sizeD.getWidth()) {
                sizeD = size;
            }
        } else {
            sizeD = size;
        }
        Size sizeA = a(lh);
        Size size2 = C0131bt.b;
        int iA = C0131bt.a(size2);
        if (C0131bt.a(sizeD) < iA) {
            size2 = C0131bt.a;
        } else if (sizeA != null) {
            if (sizeA.getHeight() * sizeA.getWidth() < iA) {
                size2 = sizeA;
            }
        }
        for (Size size3 : arrayList2) {
            if (C0131bt.a(size3) <= sizeD.getHeight() * sizeD.getWidth()) {
                if (size3.getHeight() * size3.getWidth() >= C0131bt.a(size2) && !arrayList3.contains(size3)) {
                    arrayList3.add(size3);
                }
            }
        }
        if (arrayList3.isEmpty()) {
            throw new IllegalArgumentException("All supported output sizes are filtered out according to current resolution selection settings. \nminSize = " + size2 + "\nmaxSize = " + sizeD + "\ninitial size list: " + arrayList2);
        }
        if (lh.m()) {
            rational = C0632pu.c(lh.o(), this.d);
        } else {
            Size sizeA2 = a(lh);
            if (sizeA2 != null) {
                Iterator it = C0632pu.b(arrayList3).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        rational = new Rational(sizeA2.getWidth(), sizeA2.getHeight());
                        break;
                    }
                    Rational rational2 = (Rational) it.next();
                    if (C0748t3.a(sizeA2, rational2)) {
                        rational = rational2;
                        break;
                    }
                }
            } else {
                rational = null;
            }
        }
        if (sizeA == null) {
            sizeA = lh.H();
        }
        ArrayList arrayList4 = new ArrayList();
        new HashMap();
        if (rational == null) {
            arrayList4.addAll(arrayList3);
            if (sizeA != null) {
                C0632pu.e(arrayList4, sizeA, true);
            }
        } else {
            HashMap mapD = C0632pu.d(arrayList3);
            if (sizeA != null) {
                Iterator it2 = mapD.keySet().iterator();
                while (it2.hasNext()) {
                    C0632pu.e((List) mapD.get((Rational) it2.next()), sizeA, true);
                }
            }
            ArrayList arrayList5 = new ArrayList(mapD.keySet());
            Collections.sort(arrayList5, new C0748t3.a(rational, this.c));
            Iterator it3 = arrayList5.iterator();
            while (it3.hasNext()) {
                for (Size size4 : (List) mapD.get((Rational) it3.next())) {
                    if (!arrayList4.contains(size4)) {
                        arrayList4.add(size4);
                    }
                }
            }
        }
        return arrayList4;
    }
}
