package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: CameraUseCaseAdapter.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class F7 implements InterfaceC0464l6 {
    public final InterfaceC0573o7 a;
    public final InterfaceC0215e7 b;
    public final InterfaceC0563nx c;
    public final b d;
    public final T6 g;
    public Yx h;
    public AbstractC0455kx n;
    public It o;
    public final C0199dr p;
    public final C0235er q;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public List<AbstractC0251f7> i = Collections.emptyList();
    public M6 j = P6.a;
    public final Object k = new Object();
    public boolean l = true;
    public W9 m = null;

    /* JADX INFO: compiled from: CameraUseCaseAdapter.java */
    public static final class a extends Exception {
        public a(String str) {
            super(str);
        }
    }

    /* JADX INFO: compiled from: CameraUseCaseAdapter.java */
    public static final class b {
        public final ArrayList a = new ArrayList();

        public b(LinkedHashSet<InterfaceC0573o7> linkedHashSet) {
            Iterator<InterfaceC0573o7> it = linkedHashSet.iterator();
            while (it.hasNext()) {
                this.a.add(it.next().i().c());
            }
        }

        public final boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.a.equals(((b) obj).a);
            }
            return false;
        }

        public final int hashCode() {
            return this.a.hashCode() * 53;
        }
    }

    /* JADX INFO: compiled from: CameraUseCaseAdapter.java */
    public static class c {
        public final InterfaceC0527mx<?> a;
        public final InterfaceC0527mx<?> b;

        public c(InterfaceC0527mx<?> interfaceC0527mx, InterfaceC0527mx<?> interfaceC0527mx2) {
            this.a = interfaceC0527mx;
            this.b = interfaceC0527mx2;
        }
    }

    public F7(LinkedHashSet<InterfaceC0573o7> linkedHashSet, T6 t6, InterfaceC0215e7 interfaceC0215e7, InterfaceC0563nx interfaceC0563nx) {
        InterfaceC0573o7 next = linkedHashSet.iterator().next();
        this.a = next;
        this.d = new b(new LinkedHashSet(linkedHashSet));
        this.g = t6;
        this.b = interfaceC0215e7;
        this.c = interfaceC0563nx;
        this.p = new C0199dr(next.l());
        this.q = new C0235er(next.i());
    }

    public static ArrayList C(ArrayList arrayList, List list) {
        ArrayList arrayList2 = new ArrayList(list);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            AbstractC0455kx abstractC0455kx = (AbstractC0455kx) it.next();
            abstractC0455kx.getClass();
            abstractC0455kx.l = null;
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                AbstractC0251f7 abstractC0251f7 = (AbstractC0251f7) it2.next();
                abstractC0251f7.getClass();
                if (abstractC0455kx.k(0)) {
                    C0509mf.i(abstractC0455kx + " already has effect" + abstractC0455kx.l, abstractC0455kx.l == null);
                    C0509mf.d(abstractC0455kx.k(0));
                    abstractC0455kx.l = abstractC0251f7;
                    arrayList2.remove(abstractC0251f7);
                }
            }
        }
        return arrayList2;
    }

    public static Matrix p(Rect rect, Size size) {
        C0509mf.c("Cannot compute viewport crop rects zero sized sensor rect.", rect.width() > 0 && rect.height() > 0);
        RectF rectF = new RectF(rect);
        Matrix matrix = new Matrix();
        matrix.setRectToRect(new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight()), rectF, Matrix.ScaleToFit.CENTER);
        matrix.invert(matrix);
        return matrix;
    }

    public static boolean w(Lt lt, C0414js c0414js) {
        Object objJ;
        Object objJ2;
        W9 w9C = lt.c();
        W9 w9 = c0414js.f.b;
        if (w9C.w().size() != c0414js.f.b.w().size()) {
            return true;
        }
        for (W9.a<?> aVar : w9C.w()) {
            if (!w9.C(aVar) || ((objJ = w9.j(aVar)) != (objJ2 = w9C.j(aVar)) && (objJ == null || !objJ.equals(objJ2)))) {
                return true;
            }
        }
        return false;
    }

    public final void A() {
        synchronized (this.k) {
            try {
                if (this.m != null) {
                    this.a.l().c(this.m);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void B(List<AbstractC0251f7> list) {
        synchronized (this.k) {
            this.i = list;
        }
    }

    public final void D() {
        synchronized (this.k) {
            this.h = null;
        }
    }

    public final void E(LinkedHashSet linkedHashSet, boolean z) {
        Lt lt;
        W9 w9C;
        synchronized (this.k) {
            try {
                AbstractC0455kx abstractC0455kxO = o(linkedHashSet);
                It itR = r(linkedHashSet, z);
                ArrayList arrayList = new ArrayList(linkedHashSet);
                if (abstractC0455kxO != null) {
                    arrayList.add(abstractC0455kxO);
                }
                if (itR != null) {
                    arrayList.add(itR);
                    arrayList.removeAll(itR.o.a);
                }
                ArrayList<AbstractC0455kx> arrayList2 = new ArrayList(arrayList);
                arrayList2.removeAll(this.f);
                ArrayList<AbstractC0455kx> arrayList3 = new ArrayList(arrayList);
                arrayList3.retainAll(this.f);
                ArrayList arrayList4 = new ArrayList(this.f);
                arrayList4.removeAll(arrayList);
                P6.a aVar = (P6.a) this.j;
                aVar.getClass();
                InterfaceC0563nx interfaceC0563nx = (InterfaceC0563nx) ((Zn) aVar.r()).q(M6.a, InterfaceC0563nx.a);
                InterfaceC0563nx interfaceC0563nx2 = this.c;
                HashMap map = new HashMap();
                for (AbstractC0455kx abstractC0455kx : arrayList2) {
                    It it = itR;
                    map.put(abstractC0455kx, new c(abstractC0455kx.e(false, interfaceC0563nx), abstractC0455kx.e(true, interfaceC0563nx2)));
                    itR = it;
                }
                It it2 = itR;
                try {
                    HashMap mapQ = q(t(), this.a.i(), arrayList2, arrayList3, map);
                    F(mapQ, arrayList);
                    ArrayList arrayListC = C(arrayList, this.i);
                    ArrayList arrayList5 = new ArrayList(linkedHashSet);
                    arrayList5.removeAll(arrayList);
                    ArrayList arrayListC2 = C(arrayList5, arrayListC);
                    if (arrayListC2.size() > 0) {
                        C0622pk.g("CameraUseCaseAdapter", "Unused effects: " + arrayListC2);
                    }
                    Iterator it3 = arrayList4.iterator();
                    while (it3.hasNext()) {
                        ((AbstractC0455kx) it3.next()).A(this.a);
                    }
                    this.a.f(arrayList4);
                    if (!arrayList4.isEmpty()) {
                        for (AbstractC0455kx abstractC0455kx2 : arrayList3) {
                            if (mapQ.containsKey(abstractC0455kx2) && (w9C = (lt = (Lt) mapQ.get(abstractC0455kx2)).c()) != null && w(lt, abstractC0455kx2.m)) {
                                abstractC0455kx2.g = abstractC0455kx2.v(w9C);
                            }
                        }
                    }
                    for (AbstractC0455kx abstractC0455kx3 : arrayList2) {
                        c cVar = (c) map.get(abstractC0455kx3);
                        cVar.getClass();
                        abstractC0455kx3.a(this.a, cVar.a, cVar.b);
                        Lt lt2 = (Lt) mapQ.get(abstractC0455kx3);
                        lt2.getClass();
                        abstractC0455kx3.g = abstractC0455kx3.w(lt2);
                    }
                    if (this.l) {
                        this.a.g(arrayList2);
                    }
                    Iterator it4 = arrayList2.iterator();
                    while (it4.hasNext()) {
                        ((AbstractC0455kx) it4.next()).p();
                    }
                    this.e.clear();
                    this.e.addAll(linkedHashSet);
                    this.f.clear();
                    this.f.addAll(arrayList);
                    this.n = abstractC0455kxO;
                    this.o = it2;
                } catch (IllegalArgumentException e) {
                    if (z || !x() || ((G5) this.g).e == 2) {
                        throw e;
                    }
                    E(linkedHashSet, true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void F(HashMap map, ArrayList arrayList) {
        synchronized (this.k) {
            try {
                if (this.h != null) {
                    boolean z = this.a.i().b() == 0;
                    Rect rectE = this.a.l().e();
                    Rational rational = this.h.b;
                    int iG = this.a.i().g(this.h.c);
                    Yx yx = this.h;
                    HashMap mapA = Zx.a(rectE, z, rational, iG, yx.a, yx.d, map);
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        AbstractC0455kx abstractC0455kx = (AbstractC0455kx) it.next();
                        Rect rect = (Rect) mapA.get(abstractC0455kx);
                        rect.getClass();
                        abstractC0455kx.z(rect);
                        Rect rectE2 = this.a.l().e();
                        Lt lt = (Lt) map.get(abstractC0455kx);
                        lt.getClass();
                        abstractC0455kx.y(p(rectE2, lt.d()));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.InterfaceC0464l6
    public final InterfaceC0501m7 a() {
        return this.q;
    }

    public final void d(List list) {
        synchronized (this.k) {
            try {
                LinkedHashSet linkedHashSet = new LinkedHashSet(this.e);
                linkedHashSet.addAll(list);
                try {
                    E(linkedHashSet, false);
                } catch (IllegalArgumentException e) {
                    throw new a(e.getMessage());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j() {
        synchronized (this.k) {
            try {
                if (!this.l) {
                    this.a.g(this.f);
                    A();
                    Iterator it = this.f.iterator();
                    while (it.hasNext()) {
                        ((AbstractC0455kx) it.next()).p();
                    }
                    this.l = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void m() {
        synchronized (this.k) {
            R6 r6L = this.a.l();
            this.m = r6L.b();
            r6L.d();
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x009d  */
    public final AbstractC0455kx o(LinkedHashSet linkedHashSet) {
        AbstractC0455kx abstractC0455kxC;
        synchronized (this.k) {
            try {
                if (y()) {
                    Iterator it = linkedHashSet.iterator();
                    boolean z = false;
                    boolean z2 = false;
                    boolean z3 = false;
                    while (it.hasNext()) {
                        AbstractC0455kx abstractC0455kx = (AbstractC0455kx) it.next();
                        if (abstractC0455kx instanceof C0519mp) {
                            z3 = true;
                        } else if (abstractC0455kx instanceof C0690rh) {
                            z2 = true;
                        }
                    }
                    if (!z2 || z3) {
                        Iterator it2 = linkedHashSet.iterator();
                        boolean z4 = false;
                        while (it2.hasNext()) {
                            AbstractC0455kx abstractC0455kx2 = (AbstractC0455kx) it2.next();
                            if (abstractC0455kx2 instanceof C0519mp) {
                                z = true;
                            } else if (abstractC0455kx2 instanceof C0690rh) {
                                z4 = true;
                            }
                        }
                        if (!z || z4) {
                            abstractC0455kxC = null;
                        } else {
                            AbstractC0455kx abstractC0455kx3 = this.n;
                            if (abstractC0455kx3 instanceof C0690rh) {
                                abstractC0455kxC = abstractC0455kx3;
                            } else {
                                C0690rh.b bVar = new C0690rh.b();
                                bVar.a.O(InterfaceC0561nv.q, "ImageCapture-Extra");
                                abstractC0455kxC = bVar.c();
                            }
                        }
                    } else {
                        AbstractC0455kx abstractC0455kx4 = this.n;
                        if (abstractC0455kx4 instanceof C0519mp) {
                            abstractC0455kxC = abstractC0455kx4;
                        } else {
                            C0519mp.a aVar = new C0519mp.a();
                            aVar.a.O(InterfaceC0561nv.q, "Preview-Extra");
                            C0555np c0555np = new C0555np(Zn.K(aVar.a));
                            Kh.e(c0555np);
                            C0519mp c0519mp = new C0519mp(c0555np);
                            c0519mp.E(new P5(14));
                            abstractC0455kxC = c0519mp;
                        }
                    }
                } else {
                    abstractC0455kxC = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return abstractC0455kxC;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v20, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v21 */
    /* JADX WARN: Type inference failed for: r15v23 */
    /* JADX WARN: Type inference failed for: r15v24 */
    /* JADX WARN: Type inference failed for: r15v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r24v0, types: [java.util.HashMap] */
    public final HashMap q(int i, InterfaceC0537n7 interfaceC0537n7, ArrayList arrayList, ArrayList arrayList2, HashMap map) {
        InterfaceC0215e7 interfaceC0215e7;
        Rect rectE;
        Iterator it;
        ?? arrayList3;
        C0437kf c0437kf;
        InterfaceC0537n7 interfaceC0537n8 = interfaceC0537n7;
        ArrayList arrayList4 = new ArrayList();
        String strC = interfaceC0537n7.c();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        Iterator it2 = arrayList2.iterator();
        while (true) {
            boolean zHasNext = it2.hasNext();
            interfaceC0215e7 = this.b;
            if (!zHasNext) {
                break;
            }
            AbstractC0455kx abstractC0455kx = (AbstractC0455kx) it2.next();
            int iT = abstractC0455kx.f.t();
            Lt lt = abstractC0455kx.g;
            Size sizeD = lt != null ? lt.d() : null;
            C0739su c0739su = (C0739su) ((C0250f6) interfaceC0215e7).a.get(strC);
            C0320h4 c0320h4E = c0739su != null ? AbstractC0811uu.e(i, iT, sizeD, c0739su.j(iT)) : null;
            int iT2 = abstractC0455kx.f.t();
            Lt lt2 = abstractC0455kx.g;
            Size sizeD2 = lt2 != null ? lt2.d() : null;
            Lt lt3 = abstractC0455kx.g;
            lt3.getClass();
            Nc ncA = lt3.a();
            ArrayList arrayList5 = new ArrayList();
            if (abstractC0455kx instanceof It) {
                Iterator<AbstractC0455kx> it3 = ((It) abstractC0455kx).o.a.iterator();
                while (it3.hasNext()) {
                    arrayList5.add(it3.next().f.d());
                }
            } else {
                arrayList5.add(abstractC0455kx.f.d());
            }
            K3 k3 = new K3(c0320h4E, iT2, sizeD2, ncA, arrayList5, abstractC0455kx.g.c(), abstractC0455kx.f.s());
            arrayList4.add(k3);
            map3.put(k3, abstractC0455kx);
            map2.put(abstractC0455kx, abstractC0455kx.g);
        }
        if (!arrayList.isEmpty()) {
            HashMap map4 = new HashMap();
            HashMap map5 = new HashMap();
            try {
                rectE = this.a.l().e();
            } catch (NullPointerException unused) {
                rectE = null;
            }
            C0632pu c0632pu = new C0632pu(interfaceC0537n8, rectE != null ? C0777tw.e(rectE) : null);
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                AbstractC0455kx abstractC0455kx2 = (AbstractC0455kx) it4.next();
                c cVar = (c) map.get(abstractC0455kx2);
                InterfaceC0527mx<?> interfaceC0527mxM = abstractC0455kx2.m(interfaceC0537n8, cVar.a, cVar.b);
                map4.put(interfaceC0527mxM, abstractC0455kx2);
                Lh lh = (Lh) interfaceC0527mxM;
                ArrayList arrayListA = lh.A();
                if (arrayListA != null) {
                    arrayList3 = arrayListA;
                    it = it4;
                } else if (lh.B() == null) {
                    arrayList3 = arrayListA;
                    arrayList3 = c0632pu.d.b(c0632pu.a(interfaceC0527mxM), interfaceC0527mxM);
                    arrayList3 = arrayListA;
                    it = it4;
                } else {
                    Uq uqP = lh.p();
                    ArrayList arrayListA2 = c0632pu.a(interfaceC0527mxM);
                    if (interfaceC0527mxM.g()) {
                        arrayList3 = arrayListA;
                        it = it4;
                    } else {
                        int iT3 = interfaceC0527mxM.t();
                        it = it4;
                        if (uqP.c == 1) {
                            arrayList3 = arrayListA;
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.addAll(arrayListA2);
                            arrayList6.addAll(c0632pu.a.e(iT3));
                            Collections.sort(arrayList6, new C0898x9(true));
                            arrayListA2 = arrayList6;
                        }
                    }
                    arrayList3 = arrayListA;
                    C0548ni c0548ni = uqP.a;
                    HashMap mapD = C0632pu.d(arrayListA2);
                    c0548ni.getClass();
                    Rational rationalC = C0632pu.c(0, c0632pu.c);
                    ArrayList arrayList7 = new ArrayList(mapD.keySet());
                    Collections.sort(arrayList7, new C0748t3.a(rationalC, c0632pu.b));
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Iterator it5 = arrayList7.iterator();
                    while (it5.hasNext()) {
                        Rational rationalI = V.i(it5.next());
                        linkedHashMap.put(rationalI, (List) mapD.get(rationalI));
                    }
                    C0437kf c0437kf2 = uqP.b;
                    if (c0437kf2 != null) {
                        Iterator it6 = linkedHashMap.keySet().iterator();
                        while (it6.hasNext()) {
                            List list = (List) linkedHashMap.get(V.i(it6.next()));
                            if (list.isEmpty() || c0437kf2.equals(C0437kf.c)) {
                                c0437kf = c0437kf2;
                            } else {
                                Size size = (Size) c0437kf2.b;
                                int i2 = c0437kf2.a;
                                if (i2 != 0) {
                                    c0437kf = c0437kf2;
                                    if (i2 == 1) {
                                        C0632pu.e(list, size, true);
                                    } else if (i2 == 2) {
                                        C0632pu.e(list, size, false);
                                    } else if (i2 == 3) {
                                        C0632pu.f(list, size, true);
                                    } else if (i2 == 4) {
                                        C0632pu.f(list, size, false);
                                    }
                                } else {
                                    c0437kf = c0437kf2;
                                    boolean zContains = list.contains(size);
                                    list.clear();
                                    if (zContains) {
                                        list.add(size);
                                    }
                                }
                                c0437kf2 = c0437kf;
                            }
                            c0437kf2 = c0437kf;
                        }
                    }
                    arrayList3 = new ArrayList();
                    Iterator it7 = linkedHashMap.values().iterator();
                    while (it7.hasNext()) {
                        Iterator it8 = ((List) it7.next()).iterator();
                        while (it8.hasNext()) {
                            Size sizeJ = C0946yl.j(it8.next());
                            if (!arrayList3.contains(sizeJ)) {
                                arrayList3.add(sizeJ);
                            }
                        }
                    }
                    ((Lh) interfaceC0527mxM).b();
                }
                map5.put(interfaceC0527mxM, arrayList3);
                interfaceC0537n8 = interfaceC0537n7;
                it4 = it;
            }
            C0250f6 c0250f6 = (C0250f6) interfaceC0215e7;
            c0250f6.getClass();
            C0509mf.c("No new use cases to be bound.", !map5.isEmpty());
            C0739su c0739su2 = (C0739su) c0250f6.a.get(strC);
            if (c0739su2 == null) {
                throw new IllegalArgumentException(P5.l("No such camera id in supported combination list: ", strC));
            }
            Pair pairG = c0739su2.g(i, arrayList4, map5);
            for (Map.Entry entry : map4.entrySet()) {
                map2.put((AbstractC0455kx) entry.getValue(), (Lt) ((Map) pairG.first).get(entry.getKey()));
            }
            for (Map.Entry entry2 : ((Map) pairG.second).entrySet()) {
                if (map3.containsKey(entry2.getKey())) {
                    map2.put((AbstractC0455kx) map3.get(entry2.getKey()), (Lt) entry2.getValue());
                }
            }
        }
        return map2;
    }

    public final It r(LinkedHashSet linkedHashSet, boolean z) {
        synchronized (this.k) {
            try {
                HashSet<AbstractC0455kx> hashSetU = u(linkedHashSet, z);
                if (hashSetU.size() < 2) {
                    return null;
                }
                It it = this.o;
                if (it != null && it.o.a.equals(hashSetU)) {
                    It it2 = this.o;
                    it2.getClass();
                    return it2;
                }
                int[] iArr = {1, 2, 4};
                HashSet hashSet = new HashSet();
                for (AbstractC0455kx abstractC0455kx : hashSetU) {
                    for (int i = 0; i < 3; i++) {
                        int i2 = iArr[i];
                        if (abstractC0455kx.k(i2)) {
                            if (hashSet.contains(Integer.valueOf(i2))) {
                                return null;
                            }
                            hashSet.add(Integer.valueOf(i2));
                        }
                    }
                }
                return new It(this.a, hashSetU, this.c);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void s() {
        synchronized (this.k) {
            try {
                if (this.l) {
                    this.a.f(new ArrayList(this.f));
                    m();
                    this.l = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int t() {
        synchronized (this.k) {
            try {
                return ((G5) this.g).e == 2 ? 1 : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final HashSet u(LinkedHashSet linkedHashSet, boolean z) {
        int i;
        HashSet hashSet = new HashSet();
        synchronized (this.k) {
            try {
                Iterator<AbstractC0251f7> it = this.i.iterator();
                while (it.hasNext()) {
                    it.next().getClass();
                }
                i = z ? 3 : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            AbstractC0455kx abstractC0455kx = (AbstractC0455kx) it2.next();
            C0509mf.c("Only support one level of sharing for now.", !(abstractC0455kx instanceof It));
            if (abstractC0455kx.k(i)) {
                hashSet.add(abstractC0455kx);
            }
        }
        return hashSet;
    }

    public final List<AbstractC0455kx> v() {
        ArrayList arrayList;
        synchronized (this.k) {
            arrayList = new ArrayList(this.e);
        }
        return arrayList;
    }

    public final boolean x() {
        boolean z;
        synchronized (this.k) {
            z = this.j == P6.a;
        }
        return z;
    }

    public final boolean y() {
        boolean z;
        synchronized (this.k) {
            P6.a aVar = (P6.a) this.j;
            aVar.getClass();
            z = ((Integer) ((Zn) aVar.r()).q(M6.b, 0)).intValue() == 1;
        }
        return z;
    }

    public final void z(ArrayList arrayList) {
        synchronized (this.k) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(this.e);
            linkedHashSet.removeAll(arrayList);
            E(linkedHashSet, false);
        }
    }
}
