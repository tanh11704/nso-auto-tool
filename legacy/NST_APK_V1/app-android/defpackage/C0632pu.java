package defpackage;

import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: pu, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SupportedOutputSizesSorter.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0632pu {
    public final InterfaceC0537n7 a;
    public final Rational b;
    public final boolean c;
    public final C0668qu d;

    public C0632pu(InterfaceC0537n7 interfaceC0537n7, Size size) {
        Rational rational;
        this.a = interfaceC0537n7;
        interfaceC0537n7.a();
        interfaceC0537n7.b();
        if (size != null) {
            rational = new Rational(size.getWidth(), size.getHeight());
        } else {
            List<Size> listJ = interfaceC0537n7.j(256);
            if (listJ.isEmpty()) {
                rational = null;
            } else {
                Size size2 = (Size) Collections.max(listJ, new C0898x9(false));
                rational = new Rational(size2.getWidth(), size2.getHeight());
            }
        }
        this.b = rational;
        this.c = rational == null || rational.getNumerator() >= rational.getDenominator();
        this.d = new C0668qu(interfaceC0537n7, rational);
    }

    public static ArrayList b(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(C0748t3.a);
        arrayList2.add(C0748t3.c);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Size size = (Size) it.next();
            Rational rational = new Rational(size.getWidth(), size.getHeight());
            if (!arrayList2.contains(rational)) {
                Iterator it2 = arrayList2.iterator();
                do {
                    if (!it2.hasNext()) {
                        arrayList2.add(rational);
                        break;
                    }
                } while (!C0748t3.a(size, (Rational) it2.next()));
            }
        }
        return arrayList2;
    }

    public static Rational c(int i, boolean z) {
        if (i != -1) {
            if (i == 0) {
                return z ? C0748t3.a : C0748t3.b;
            }
            if (i == 1) {
                return z ? C0748t3.c : C0748t3.d;
            }
            C0622pk.b("SupportedOutputSizesCollector", "Undefined target aspect ratio: " + i);
        }
        return null;
    }

    public static HashMap d(ArrayList arrayList) {
        HashMap map = new HashMap();
        Iterator it = b(arrayList).iterator();
        while (it.hasNext()) {
            map.put(V.i(it.next()), new ArrayList());
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Size sizeJ = C0946yl.j(it2.next());
            Iterator it3 = map.keySet().iterator();
            while (it3.hasNext()) {
                Rational rationalI = V.i(it3.next());
                if (C0748t3.a(sizeJ, rationalI)) {
                    ((List) map.get(rationalI)).add(sizeJ);
                }
            }
        }
        return map;
    }

    public static void e(List<Size> list, Size size, boolean z) {
        ArrayList arrayList = new ArrayList();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            Size sizeJ = C0946yl.j(list.get(size2));
            if (sizeJ.getWidth() >= size.getWidth() && sizeJ.getHeight() >= size.getHeight()) {
                break;
            }
            arrayList.add(0, sizeJ);
        }
        list.removeAll(arrayList);
        Collections.reverse(list);
        if (z) {
            list.addAll(arrayList);
        }
    }

    public static void f(List<Size> list, Size size, boolean z) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            Size sizeJ = C0946yl.j(list.get(i));
            if (sizeJ.getWidth() <= size.getWidth() && sizeJ.getHeight() <= size.getHeight()) {
                break;
            }
            arrayList.add(0, sizeJ);
        }
        list.removeAll(arrayList);
        if (z) {
            list.addAll(arrayList);
        }
    }

    public final ArrayList a(InterfaceC0527mx interfaceC0527mx) {
        Size[] sizeArr;
        int iT = interfaceC0527mx.t();
        List listN = ((Lh) interfaceC0527mx).n();
        if (listN == null) {
            sizeArr = null;
            break;
        }
        Iterator it = listN.iterator();
        while (true) {
            if (!it.hasNext()) {
                sizeArr = null;
                break;
            }
            Pair pair = (Pair) it.next();
            if (((Integer) pair.first).intValue() == iT) {
                sizeArr = (Size[]) pair.second;
                break;
            }
        }
        List<Size> listAsList = sizeArr != null ? Arrays.asList(sizeArr) : null;
        if (listAsList == null) {
            listAsList = this.a.j(iT);
        }
        ArrayList arrayList = new ArrayList(listAsList);
        Collections.sort(arrayList, new C0898x9(true));
        if (arrayList.isEmpty()) {
            C0622pk.g("SupportedOutputSizesCollector", "The retrieved supported resolutions from camera info internal is empty. Format is " + iT + ".");
        }
        return arrayList;
    }
}
