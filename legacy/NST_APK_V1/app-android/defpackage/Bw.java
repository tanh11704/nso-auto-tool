package defpackage;

import android.animation.Animator;
import android.os.Build;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: TransitionManager.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Bw {
    public static final J3 a = new J3();
    public static final ThreadLocal<WeakReference<C0497m3<ViewGroup, ArrayList<AbstractC0921xw>>>> b = new ThreadLocal<>();
    public static final ArrayList<ViewGroup> c = new ArrayList<>();

    public static void a(AbstractC0921xw abstractC0921xw, ViewGroup viewGroup) {
        ArrayList<ViewGroup> arrayList = c;
        if (arrayList.contains(viewGroup) || !Fx.t(viewGroup)) {
            return;
        }
        arrayList.add(viewGroup);
        if (abstractC0921xw == null) {
            abstractC0921xw = a;
        }
        AbstractC0921xw abstractC0921xwClone = abstractC0921xw.clone();
        ArrayList<AbstractC0921xw> orDefault = b().getOrDefault(viewGroup, null);
        if (orDefault != null && orDefault.size() > 0) {
            Iterator<AbstractC0921xw> it = orDefault.iterator();
            while (it.hasNext()) {
                it.next().t(viewGroup);
            }
        }
        if (abstractC0921xwClone != null) {
            abstractC0921xwClone.h(viewGroup, true);
        }
        if (((Pr) viewGroup.getTag(2131296911)) != null) {
            throw null;
        }
        viewGroup.setTag(2131296911, null);
        if (abstractC0921xwClone != null) {
            a aVar = new a(abstractC0921xwClone, viewGroup);
            viewGroup.addOnAttachStateChangeListener(aVar);
            viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
        }
    }

    public static C0497m3<ViewGroup, ArrayList<AbstractC0921xw>> b() {
        C0497m3<ViewGroup, ArrayList<AbstractC0921xw>> c0497m3;
        ThreadLocal<WeakReference<C0497m3<ViewGroup, ArrayList<AbstractC0921xw>>>> threadLocal = b;
        WeakReference<C0497m3<ViewGroup, ArrayList<AbstractC0921xw>>> weakReference = threadLocal.get();
        if (weakReference != null && (c0497m3 = weakReference.get()) != null) {
            return c0497m3;
        }
        C0497m3<ViewGroup, ArrayList<AbstractC0921xw>> c0497m4 = new C0497m3<>();
        threadLocal.set(new WeakReference<>(c0497m4));
        return c0497m4;
    }

    /* JADX INFO: compiled from: TransitionManager.java */
    public static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
        public final AbstractC0921xw b;
        public final ViewGroup c;

        /* JADX INFO: renamed from: Bw$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TransitionManager.java */
        public class C0000a extends Aw {
            public final /* synthetic */ C0497m3 a;

            public C0000a(C0497m3 c0497m3) {
                this.a = c0497m3;
            }

            @Override // defpackage.AbstractC0921xw.d
            public final void d(AbstractC0921xw abstractC0921xw) {
                ((ArrayList) this.a.getOrDefault(a.this.c, null)).remove(abstractC0921xw);
                abstractC0921xw.u(this);
            }
        }

        public a(AbstractC0921xw abstractC0921xw, ViewGroup viewGroup) {
            this.b = abstractC0921xw;
            this.c = viewGroup;
        }

        /* JADX WARN: Code duplicated, block: B:102:0x0205  */
        /* JADX WARN: Code duplicated, block: B:104:0x0213  */
        /* JADX WARN: Code duplicated, block: B:108:0x022f  */
        /* JADX WARN: Code duplicated, block: B:110:0x0236  */
        /* JADX WARN: Code duplicated, block: B:113:0x0243  */
        /* JADX WARN: Code duplicated, block: B:137:0x02a0  */
        /* JADX WARN: Code duplicated, block: B:142:0x01df A[EDGE_INSN: B:142:0x01df->B:92:0x01df BREAK  A[LOOP:1: B:19:0x0088->B:91:0x01d7], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:14:0x004f  */
        /* JADX WARN: Code duplicated, block: B:171:0x01fd A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:174:0x021e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:17:0x0059 A[LOOP:0: B:15:0x0053->B:17:0x0059, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:21:0x008d  */
        /* JADX WARN: Code duplicated, block: B:23:0x0091  */
        /* JADX WARN: Code duplicated, block: B:25:0x0094  */
        /* JADX WARN: Code duplicated, block: B:27:0x0097  */
        /* JADX WARN: Code duplicated, block: B:30:0x009d  */
        /* JADX WARN: Code duplicated, block: B:32:0x00a8  */
        /* JADX WARN: Code duplicated, block: B:49:0x00f8  */
        /* JADX WARN: Code duplicated, block: B:51:0x0107  */
        /* JADX WARN: Code duplicated, block: B:64:0x014f  */
        /* JADX WARN: Code duplicated, block: B:66:0x0158  */
        /* JADX WARN: Code duplicated, block: B:79:0x01a0  */
        /* JADX WARN: Code duplicated, block: B:81:0x01a6  */
        /* JADX WARN: Code duplicated, block: B:95:0x01e4  */
        /* JADX WARN: Code duplicated, block: B:97:0x01f2  */
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            ArrayList arrayList;
            AbstractC0921xw abstractC0921xw;
            C0506mc c0506mc;
            C0506mc c0506mc2;
            C0497m3 c0497m3;
            C0497m3 c0497m4;
            int i;
            int[] iArr;
            int i2;
            int i3;
            C0497m3<Animator, AbstractC0921xw.b> c0497m3O;
            Object py;
            int i4;
            Animator animatorJ;
            AbstractC0921xw.b orDefault;
            View view;
            Ew ew;
            Ew ew2;
            int i5;
            int i6;
            View view2;
            Ew ew3;
            C0497m3 c0497m5;
            int i7;
            int i8;
            View view3;
            SparseArray sparseArray;
            int size;
            int i9;
            View view4;
            View view5;
            C0765tk c0765tk;
            int iG;
            int i10;
            View view6;
            Iterator it;
            int i11 = 1;
            ViewGroup viewGroup = this.c;
            viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
            viewGroup.removeOnAttachStateChangeListener(this);
            ArrayList<ViewGroup> arrayList2 = Bw.c;
            ViewGroup viewGroup2 = this.c;
            if (!arrayList2.remove(viewGroup2)) {
                return true;
            }
            C0497m3<ViewGroup, ArrayList<AbstractC0921xw>> c0497m3B = Bw.b();
            Long l = null;
            ArrayList<AbstractC0921xw> orDefault2 = c0497m3B.getOrDefault(viewGroup2, null);
            if (orDefault2 != null) {
                arrayList = orDefault2.size() > 0 ? new ArrayList(orDefault2) : null;
                abstractC0921xw = this.b;
                orDefault2.add(abstractC0921xw);
                abstractC0921xw.a(new C0000a(c0497m3B));
                abstractC0921xw.h(viewGroup2, false);
                if (arrayList != null) {
                    it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((AbstractC0921xw) it.next()).v(viewGroup2);
                    }
                }
                abstractC0921xw.l = new ArrayList<>();
                abstractC0921xw.m = new ArrayList<>();
                c0506mc = abstractC0921xw.h;
                c0506mc2 = abstractC0921xw.i;
                c0497m3 = new C0497m3((C0497m3) c0506mc.a);
                c0497m4 = new C0497m3((C0497m3) c0506mc2.a);
                i = 0;
                while (true) {
                    iArr = abstractC0921xw.k;
                    if (i < iArr.length) {
                        break;
                    }
                    i5 = iArr[i];
                    if (i5 != i11) {
                        for (i6 = c0497m3.d - 1; i6 >= 0; i6--) {
                            view2 = (View) c0497m3.j(i6);
                            if (view2 == null && abstractC0921xw.s(view2) && (ew3 = (Ew) c0497m4.remove(view2)) != null && abstractC0921xw.s(ew3.b)) {
                                abstractC0921xw.l.add((Ew) c0497m3.k(i6));
                                abstractC0921xw.m.add(ew3);
                            }
                        }
                    } else if (i5 != 2) {
                        c0497m5 = (C0497m3) c0506mc.d;
                        i7 = c0497m5.d;
                        for (i8 = 0; i8 < i7; i8++) {
                            view3 = (View) c0497m5.l(i8);
                            if (view3 == null && abstractC0921xw.s(view3)) {
                                View view7 = (View) ((C0497m3) c0506mc2.d).getOrDefault(c0497m5.j(i8), null);
                                if (view7 != null && abstractC0921xw.s(view7)) {
                                    Ew ew4 = (Ew) c0497m3.getOrDefault(view3, null);
                                    Ew ew5 = (Ew) c0497m4.getOrDefault(view7, null);
                                    if (ew4 != null && ew5 != null) {
                                        abstractC0921xw.l.add(ew4);
                                        abstractC0921xw.m.add(ew5);
                                        c0497m3.remove(view3);
                                        c0497m4.remove(view7);
                                    }
                                }
                            }
                        }
                    } else if (i5 != 3) {
                        sparseArray = (SparseArray) c0506mc.b;
                        SparseArray sparseArray2 = (SparseArray) c0506mc2.b;
                        size = sparseArray.size();
                        for (i9 = 0; i9 < size; i9++) {
                            view4 = (View) sparseArray.valueAt(i9);
                            if (view4 == null && abstractC0921xw.s(view4) && (view5 = (View) sparseArray2.get(sparseArray.keyAt(i9))) != null && abstractC0921xw.s(view5)) {
                                Ew ew6 = (Ew) c0497m3.getOrDefault(view4, null);
                                Ew ew7 = (Ew) c0497m4.getOrDefault(view5, null);
                                if (ew6 != null && ew7 != null) {
                                    abstractC0921xw.l.add(ew6);
                                    abstractC0921xw.m.add(ew7);
                                    c0497m3.remove(view4);
                                    c0497m4.remove(view5);
                                }
                            }
                        }
                    } else if (i5 == 4) {
                        c0765tk = (C0765tk) c0506mc.c;
                        iG = c0765tk.g();
                        i10 = 0;
                        while (i10 < iG) {
                            view6 = (View) c0765tk.h(i10);
                            if (view6 == null && abstractC0921xw.s(view6)) {
                                if (c0765tk.b) {
                                    c0765tk.d();
                                }
                                View view8 = (View) ((C0765tk) c0506mc2.c).e(c0765tk.c[i10], l);
                                if (view8 != null && abstractC0921xw.s(view8)) {
                                    Ew ew8 = (Ew) c0497m3.getOrDefault(view6, l);
                                    Ew ew9 = (Ew) c0497m4.getOrDefault(view8, l);
                                    if (ew8 != null && ew9 != null) {
                                        abstractC0921xw.l.add(ew8);
                                        abstractC0921xw.m.add(ew9);
                                        c0497m3.remove(view6);
                                        c0497m4.remove(view8);
                                    }
                                }
                                i11 = 1;
                            }
                            i10 += i11;
                            l = null;
                        }
                    }
                    i++;
                    i11 = 1;
                    l = null;
                }
                for (i2 = 0; i2 < c0497m3.d; i2++) {
                    ew2 = (Ew) c0497m3.l(i2);
                    if (abstractC0921xw.s(ew2.b)) {
                        abstractC0921xw.l.add(ew2);
                        abstractC0921xw.m.add(null);
                    }
                }
                for (i3 = 0; i3 < c0497m4.d; i3++) {
                    ew = (Ew) c0497m4.l(i3);
                    if (abstractC0921xw.s(ew.b)) {
                        abstractC0921xw.m.add(ew);
                        abstractC0921xw.l.add(null);
                    }
                }
                c0497m3O = AbstractC0921xw.o();
                int i12 = c0497m3O.d;
                C0509mf c0509mf = C0384iy.a;
                if (Build.VERSION.SDK_INT >= 18) {
                    py = new Qy(viewGroup2);
                } else {
                    py = new Py(viewGroup2.getWindowToken());
                }
                for (i4 = i12 - 1; i4 >= 0; i4--) {
                    animatorJ = c0497m3O.j(i4);
                    if (animatorJ == null && (orDefault = c0497m3O.getOrDefault(animatorJ, null)) != null && (view = orDefault.a) != null && py.equals(orDefault.d)) {
                        Ew ewQ = abstractC0921xw.q(view, true);
                        Ew ewN = abstractC0921xw.n(view, true);
                        if (ewQ == null && ewN == null) {
                            ewN = (Ew) ((C0497m3) abstractC0921xw.i.a).getOrDefault(view, null);
                        }
                        if ((ewQ != null || ewN != null) && orDefault.e.r(orDefault.c, ewN)) {
                            if (animatorJ.isRunning() || animatorJ.isStarted()) {
                                animatorJ.cancel();
                            } else {
                                c0497m3O.remove(animatorJ);
                            }
                        }
                    }
                }
                abstractC0921xw.l(viewGroup2, abstractC0921xw.h, abstractC0921xw.i, abstractC0921xw.l, abstractC0921xw.m);
                abstractC0921xw.w();
                return true;
            }
            orDefault2 = new ArrayList<>();
            c0497m3B.put(viewGroup2, orDefault2);
            abstractC0921xw = this.b;
            orDefault2.add(abstractC0921xw);
            abstractC0921xw.a(new C0000a(c0497m3B));
            abstractC0921xw.h(viewGroup2, false);
            if (arrayList != null) {
                it = arrayList.iterator();
                while (it.hasNext()) {
                    ((AbstractC0921xw) it.next()).v(viewGroup2);
                }
            }
            abstractC0921xw.l = new ArrayList<>();
            abstractC0921xw.m = new ArrayList<>();
            c0506mc = abstractC0921xw.h;
            c0506mc2 = abstractC0921xw.i;
            c0497m3 = new C0497m3((C0497m3) c0506mc.a);
            c0497m4 = new C0497m3((C0497m3) c0506mc2.a);
            i = 0;
            while (true) {
                iArr = abstractC0921xw.k;
                if (i < iArr.length) {
                    break;
                    break;
                }
                i5 = iArr[i];
                if (i5 != i11) {
                    while (i6 >= 0) {
                        view2 = (View) c0497m3.j(i6);
                        if (view2 == null) {
                        }
                    }
                } else if (i5 != 2) {
                    c0497m5 = (C0497m3) c0506mc.d;
                    i7 = c0497m5.d;
                    while (i8 < i7) {
                        view3 = (View) c0497m5.l(i8);
                        if (view3 == null) {
                        }
                    }
                } else if (i5 != 3) {
                    sparseArray = (SparseArray) c0506mc.b;
                    SparseArray sparseArray3 = (SparseArray) c0506mc2.b;
                    size = sparseArray.size();
                    while (i9 < size) {
                        view4 = (View) sparseArray.valueAt(i9);
                        if (view4 == null) {
                        }
                    }
                } else if (i5 == 4) {
                    c0765tk = (C0765tk) c0506mc.c;
                    iG = c0765tk.g();
                    i10 = 0;
                    while (i10 < iG) {
                        view6 = (View) c0765tk.h(i10);
                        if (view6 == null) {
                        }
                        i10 += i11;
                        l = null;
                    }
                }
                i++;
                i11 = 1;
                l = null;
            }
            while (i2 < c0497m3.d) {
                ew2 = (Ew) c0497m3.l(i2);
                if (abstractC0921xw.s(ew2.b)) {
                    abstractC0921xw.l.add(ew2);
                    abstractC0921xw.m.add(null);
                }
            }
            while (i3 < c0497m4.d) {
                ew = (Ew) c0497m4.l(i3);
                if (abstractC0921xw.s(ew.b)) {
                    abstractC0921xw.m.add(ew);
                    abstractC0921xw.l.add(null);
                }
            }
            c0497m3O = AbstractC0921xw.o();
            int i13 = c0497m3O.d;
            C0509mf c0509mf2 = C0384iy.a;
            if (Build.VERSION.SDK_INT >= 18) {
                py = new Qy(viewGroup2);
            } else {
                py = new Py(viewGroup2.getWindowToken());
            }
            while (i4 >= 0) {
                animatorJ = c0497m3O.j(i4);
                if (animatorJ == null) {
                }
            }
            abstractC0921xw.l(viewGroup2, abstractC0921xw.h, abstractC0921xw.i, abstractC0921xw.l, abstractC0921xw.m);
            abstractC0921xw.w();
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            ViewGroup viewGroup = this.c;
            viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
            viewGroup.removeOnAttachStateChangeListener(this);
            ArrayList<ViewGroup> arrayList = Bw.c;
            ViewGroup viewGroup2 = this.c;
            arrayList.remove(viewGroup2);
            ArrayList<AbstractC0921xw> orDefault = Bw.b().getOrDefault(viewGroup2, null);
            if (orDefault != null && orDefault.size() > 0) {
                Iterator<AbstractC0921xw> it = orDefault.iterator();
                while (it.hasNext()) {
                    it.next().v(viewGroup2);
                }
            }
            this.b.i(true);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
        }
    }
}
