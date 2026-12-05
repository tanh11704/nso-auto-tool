package defpackage;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.graphics.Path;
import android.os.Build;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
import javax.microedition.media.control.StopTimeControl;

/* JADX INFO: renamed from: xw, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Transition.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class AbstractC0921xw implements Cloneable {
    public static final int[] u = {2, 1, 3, 4};
    public static final a v = new a();
    public static final ThreadLocal<C0497m3<Animator, b>> w = new ThreadLocal<>();
    public ArrayList<Ew> l;
    public ArrayList<Ew> m;
    public final String b = getClass().getName();
    public long c = -1;
    public long d = -1;
    public TimeInterpolator e = null;
    public final ArrayList<Integer> f = new ArrayList<>();
    public final ArrayList<View> g = new ArrayList<>();
    public C0506mc h = new C0506mc(2);
    public C0506mc i = new C0506mc(2);
    public Cw j = null;
    public final int[] k = u;
    public final ArrayList<Animator> n = new ArrayList<>();
    public int o = 0;
    public boolean p = false;
    public boolean q = false;
    public ArrayList<d> r = null;
    public ArrayList<Animator> s = new ArrayList<>();
    public AbstractC0713s4 t = v;

    /* JADX INFO: renamed from: xw$a */
    /* JADX INFO: compiled from: Transition.java */
    public class a extends AbstractC0713s4 {
        @Override // defpackage.AbstractC0713s4
        public final Path d(float f, float f2, float f3, float f4) {
            Path path = new Path();
            path.moveTo(f, f2);
            path.lineTo(f3, f4);
            return path;
        }
    }

    /* JADX INFO: renamed from: xw$b */
    /* JADX INFO: compiled from: Transition.java */
    public static class b {
        public final View a;
        public final String b;
        public final Ew c;
        public final Ry d;
        public final AbstractC0921xw e;

        public b(View view, String str, AbstractC0921xw abstractC0921xw, Ry ry, Ew ew) {
            this.a = view;
            this.b = str;
            this.c = ew;
            this.d = ry;
            this.e = abstractC0921xw;
        }
    }

    /* JADX INFO: renamed from: xw$c */
    /* JADX INFO: compiled from: Transition.java */
    public static abstract class c {
    }

    /* JADX INFO: renamed from: xw$d */
    /* JADX INFO: compiled from: Transition.java */
    public interface d {
        void a(AbstractC0921xw abstractC0921xw);

        void b();

        void c();

        void d(AbstractC0921xw abstractC0921xw);

        void e();
    }

    public static void b(C0506mc c0506mc, View view, Ew ew) {
        ((C0497m3) c0506mc.a).put(view, ew);
        int id = view.getId();
        if (id >= 0) {
            SparseArray sparseArray = (SparseArray) c0506mc.b;
            if (sparseArray.indexOfKey(id) >= 0) {
                sparseArray.put(id, null);
            } else {
                sparseArray.put(id, view);
            }
        }
        String strR = Fx.r(view);
        if (strR != null) {
            C0497m3 c0497m3 = (C0497m3) c0506mc.d;
            if (c0497m3.containsKey(strR)) {
                c0497m3.put(strR, null);
            } else {
                c0497m3.put(strR, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                C0765tk c0765tk = (C0765tk) c0506mc.c;
                if (c0765tk.b) {
                    c0765tk.d();
                }
                if (C0548ni.g(c0765tk.c, c0765tk.e, itemIdAtPosition) < 0) {
                    if (Build.VERSION.SDK_INT >= 16) {
                        Fx.d.r(view, true);
                    }
                    c0765tk.f(itemIdAtPosition, view);
                } else {
                    View view2 = (View) c0765tk.e(itemIdAtPosition, null);
                    if (view2 != null) {
                        if (Build.VERSION.SDK_INT >= 16) {
                            Fx.d.r(view2, false);
                        }
                        c0765tk.f(itemIdAtPosition, null);
                    }
                }
            }
        }
    }

    public static C0497m3<Animator, b> o() {
        ThreadLocal<C0497m3<Animator, b>> threadLocal = w;
        C0497m3<Animator, b> c0497m3 = threadLocal.get();
        if (c0497m3 != null) {
            return c0497m3;
        }
        C0497m3<Animator, b> c0497m4 = new C0497m3<>();
        threadLocal.set(c0497m4);
        return c0497m4;
    }

    public void A(a aVar) {
        if (aVar == null) {
            this.t = v;
        } else {
            this.t = aVar;
        }
    }

    public void C(long j) {
        this.c = j;
    }

    public final void D() {
        if (this.o == 0) {
            ArrayList<d> arrayList = this.r;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.r.clone();
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    ((d) arrayList2.get(i)).a(this);
                }
            }
            this.q = false;
        }
        this.o++;
    }

    public String E(String str) {
        String string = str + getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + ": ";
        if (this.d != -1) {
            StringBuilder sbI = Wn.i(string, "dur(");
            sbI.append(this.d);
            sbI.append(") ");
            string = sbI.toString();
        }
        if (this.c != -1) {
            StringBuilder sbI2 = Wn.i(string, "dly(");
            sbI2.append(this.c);
            sbI2.append(") ");
            string = sbI2.toString();
        }
        if (this.e != null) {
            StringBuilder sbI3 = Wn.i(string, "interp(");
            sbI3.append(this.e);
            sbI3.append(") ");
            string = sbI3.toString();
        }
        ArrayList<Integer> arrayList = this.f;
        int size = arrayList.size();
        ArrayList<View> arrayList2 = this.g;
        if (size <= 0 && arrayList2.size() <= 0) {
            return string;
        }
        String strQ = V0.q(string, "tgts(");
        if (arrayList.size() > 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (i > 0) {
                    strQ = V0.q(strQ, ", ");
                }
                strQ = strQ + arrayList.get(i);
            }
        }
        if (arrayList2.size() > 0) {
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                if (i2 > 0) {
                    strQ = V0.q(strQ, ", ");
                }
                strQ = strQ + arrayList2.get(i2);
            }
        }
        return V0.q(strQ, ")");
    }

    public void a(d dVar) {
        if (this.r == null) {
            this.r = new ArrayList<>();
        }
        this.r.add(dVar);
    }

    public void c() {
        ArrayList<Animator> arrayList = this.n;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            arrayList.get(size).cancel();
        }
        ArrayList<d> arrayList2 = this.r;
        if (arrayList2 == null || arrayList2.size() <= 0) {
            return;
        }
        ArrayList arrayList3 = (ArrayList) this.r.clone();
        int size2 = arrayList3.size();
        for (int i = 0; i < size2; i++) {
            ((d) arrayList3.get(i)).e();
        }
    }

    public abstract void d(Ew ew);

    public final void e(View view, boolean z) {
        if (view == null) {
            return;
        }
        view.getId();
        if (view.getParent() instanceof ViewGroup) {
            Ew ew = new Ew(view);
            if (z) {
                g(ew);
            } else {
                d(ew);
            }
            ew.c.add(this);
            f(ew);
            if (z) {
                b(this.h, view, ew);
            } else {
                b(this.i, view, ew);
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                e(viewGroup.getChildAt(i), z);
            }
        }
    }

    public abstract void g(Ew ew);

    public final void h(ViewGroup viewGroup, boolean z) {
        i(z);
        ArrayList<Integer> arrayList = this.f;
        int size = arrayList.size();
        ArrayList<View> arrayList2 = this.g;
        if (size <= 0 && arrayList2.size() <= 0) {
            e(viewGroup, z);
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            View viewFindViewById = viewGroup.findViewById(arrayList.get(i).intValue());
            if (viewFindViewById != null) {
                Ew ew = new Ew(viewFindViewById);
                if (z) {
                    g(ew);
                } else {
                    d(ew);
                }
                ew.c.add(this);
                f(ew);
                if (z) {
                    b(this.h, viewFindViewById, ew);
                } else {
                    b(this.i, viewFindViewById, ew);
                }
            }
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            View view = arrayList2.get(i2);
            Ew ew2 = new Ew(view);
            if (z) {
                g(ew2);
            } else {
                d(ew2);
            }
            ew2.c.add(this);
            f(ew2);
            if (z) {
                b(this.h, view, ew2);
            } else {
                b(this.i, view, ew2);
            }
        }
    }

    public final void i(boolean z) {
        if (z) {
            ((C0497m3) this.h.a).clear();
            ((SparseArray) this.h.b).clear();
            ((C0765tk) this.h.c).b();
        } else {
            ((C0497m3) this.i.a).clear();
            ((SparseArray) this.i.b).clear();
            ((C0765tk) this.i.c).b();
        }
    }

    @Override // 
    /* JADX INFO: renamed from: j */
    public AbstractC0921xw clone() {
        try {
            AbstractC0921xw abstractC0921xw = (AbstractC0921xw) super.clone();
            abstractC0921xw.s = new ArrayList<>();
            abstractC0921xw.h = new C0506mc(2);
            abstractC0921xw.i = new C0506mc(2);
            abstractC0921xw.l = null;
            abstractC0921xw.m = null;
            return abstractC0921xw;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public Animator k(ViewGroup viewGroup, Ew ew, Ew ew2) {
        return null;
    }

    public void l(ViewGroup viewGroup, C0506mc c0506mc, C0506mc c0506mc2, ArrayList<Ew> arrayList, ArrayList<Ew> arrayList2) {
        Animator animatorK;
        View view;
        Animator animator;
        Ew ew;
        Animator animator2;
        Ew ew2;
        C0497m3<Animator, b> c0497m3O = o();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Ew ew3 = arrayList.get(i);
            Ew ew4 = arrayList2.get(i);
            if (ew3 != null && !ew3.c.contains(this)) {
                ew3 = null;
            }
            if (ew4 != null && !ew4.c.contains(this)) {
                ew4 = null;
            }
            if ((ew3 != null || ew4 != null) && ((ew3 == null || ew4 == null || r(ew3, ew4)) && (animatorK = k(viewGroup, ew3, ew4)) != null)) {
                if (ew4 != null) {
                    String[] strArrP = p();
                    view = ew4.b;
                    if (strArrP != null && strArrP.length > 0) {
                        ew2 = new Ew(view);
                        Ew ew5 = (Ew) ((C0497m3) c0506mc2.a).getOrDefault(view, null);
                        if (ew5 != null) {
                            int i2 = 0;
                            while (i2 < strArrP.length) {
                                HashMap map = ew2.a;
                                Animator animator3 = animatorK;
                                String str = strArrP[i2];
                                map.put(str, ew5.a.get(str));
                                i2++;
                                animatorK = animator3;
                                strArrP = strArrP;
                            }
                        }
                        Animator animator4 = animatorK;
                        int i3 = c0497m3O.d;
                        int i4 = 0;
                        while (true) {
                            if (i4 >= i3) {
                                animator2 = animator4;
                                break;
                            }
                            b orDefault = c0497m3O.getOrDefault(c0497m3O.j(i4), null);
                            if (orDefault.c != null && orDefault.a == view && orDefault.b.equals(this.b) && orDefault.c.equals(ew2)) {
                                animator2 = null;
                                break;
                            }
                            i4++;
                        }
                    } else {
                        animator2 = animatorK;
                        ew2 = null;
                    }
                    animator = animator2;
                    ew = ew2;
                } else {
                    view = ew3.b;
                    animator = animatorK;
                    ew = null;
                }
                if (animator != null) {
                    C0509mf c0509mf = C0384iy.a;
                    c0497m3O.put(animator, new b(view, this.b, this, Build.VERSION.SDK_INT >= 18 ? new Qy(viewGroup) : new Py(viewGroup.getWindowToken()), ew));
                    this.s.add(animator);
                }
            }
        }
        if (sparseIntArray.size() != 0) {
            for (int i5 = 0; i5 < sparseIntArray.size(); i5++) {
                Animator animator5 = this.s.get(sparseIntArray.keyAt(i5));
                animator5.setStartDelay(animator5.getStartDelay() + (((long) sparseIntArray.valueAt(i5)) - StopTimeControl.RESET));
            }
        }
    }

    public final void m() {
        int i = this.o - 1;
        this.o = i;
        if (i == 0) {
            ArrayList<d> arrayList = this.r;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.r.clone();
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((d) arrayList2.get(i2)).d(this);
                }
            }
            for (int i3 = 0; i3 < ((C0765tk) this.h.c).g(); i3++) {
                View view = (View) ((C0765tk) this.h.c).h(i3);
                if (view != null) {
                    AtomicInteger atomicInteger = Fx.a;
                    if (Build.VERSION.SDK_INT >= 16) {
                        Fx.d.r(view, false);
                    }
                }
            }
            for (int i4 = 0; i4 < ((C0765tk) this.i.c).g(); i4++) {
                View view2 = (View) ((C0765tk) this.i.c).h(i4);
                if (view2 != null) {
                    AtomicInteger atomicInteger2 = Fx.a;
                    if (Build.VERSION.SDK_INT >= 16) {
                        Fx.d.r(view2, false);
                    }
                }
            }
            this.q = true;
        }
    }

    public final Ew n(View view, boolean z) {
        Cw cw = this.j;
        if (cw != null) {
            return cw.n(view, z);
        }
        ArrayList<Ew> arrayList = z ? this.l : this.m;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            }
            Ew ew = arrayList.get(i);
            if (ew == null) {
                return null;
            }
            if (ew.b == view) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            return (z ? this.m : this.l).get(i);
        }
        return null;
    }

    public String[] p() {
        return null;
    }

    public final Ew q(View view, boolean z) {
        Cw cw = this.j;
        if (cw != null) {
            return cw.q(view, z);
        }
        return (Ew) ((C0497m3) (z ? this.h : this.i).a).getOrDefault(view, null);
    }

    public boolean r(Ew ew, Ew ew2) {
        if (ew == null || ew2 == null) {
            return false;
        }
        String[] strArrP = p();
        HashMap map = ew.a;
        HashMap map2 = ew2.a;
        if (strArrP == null) {
            for (String str : map.keySet()) {
                Object obj = map.get(str);
                Object obj2 = map2.get(str);
                if ((obj == null && obj2 == null) ? false : (obj == null || obj2 == null) ? true : !obj.equals(obj2)) {
                }
            }
            return false;
        }
        for (String str2 : strArrP) {
            Object obj3 = map.get(str2);
            Object obj4 = map2.get(str2);
            if (!((obj3 == null && obj4 == null) ? false : (obj3 == null || obj4 == null) ? true : !obj3.equals(obj4))) {
            }
        }
        return false;
        return true;
    }

    public final boolean s(View view) {
        int id = view.getId();
        ArrayList<Integer> arrayList = this.f;
        int size = arrayList.size();
        ArrayList<View> arrayList2 = this.g;
        return (size == 0 && arrayList2.size() == 0) || arrayList.contains(Integer.valueOf(id)) || arrayList2.contains(view);
    }

    public void t(View view) {
        int i;
        if (this.q) {
            return;
        }
        ArrayList<Animator> arrayList = this.n;
        int size = arrayList.size() - 1;
        while (true) {
            i = 0;
            if (size < 0) {
                break;
            }
            Animator animator = arrayList.get(size);
            if (Build.VERSION.SDK_INT >= 19) {
                animator.pause();
            } else {
                ArrayList<Animator.AnimatorListener> listeners = animator.getListeners();
                if (listeners != null) {
                    int size2 = listeners.size();
                    while (i < size2) {
                        Animator.AnimatorListener animatorListener = listeners.get(i);
                        if (animatorListener instanceof InterfaceC0962z1) {
                            ((InterfaceC0962z1) animatorListener).onAnimationPause(animator);
                        }
                        i++;
                    }
                }
            }
            size--;
        }
        ArrayList<d> arrayList2 = this.r;
        if (arrayList2 != null && arrayList2.size() > 0) {
            ArrayList arrayList3 = (ArrayList) this.r.clone();
            int size3 = arrayList3.size();
            while (i < size3) {
                ((d) arrayList3.get(i)).b();
                i++;
            }
        }
        this.p = true;
    }

    public final String toString() {
        return E("");
    }

    public void u(d dVar) {
        ArrayList<d> arrayList = this.r;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(dVar);
        if (this.r.size() == 0) {
            this.r = null;
        }
    }

    public void v(View view) {
        if (this.p) {
            if (!this.q) {
                ArrayList<Animator> arrayList = this.n;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    Animator animator = arrayList.get(size);
                    if (Build.VERSION.SDK_INT >= 19) {
                        animator.resume();
                    } else {
                        ArrayList<Animator.AnimatorListener> listeners = animator.getListeners();
                        if (listeners != null) {
                            int size2 = listeners.size();
                            for (int i = 0; i < size2; i++) {
                                Animator.AnimatorListener animatorListener = listeners.get(i);
                                if (animatorListener instanceof InterfaceC0962z1) {
                                    ((InterfaceC0962z1) animatorListener).onAnimationResume(animator);
                                }
                            }
                        }
                    }
                }
                ArrayList<d> arrayList2 = this.r;
                if (arrayList2 != null && arrayList2.size() > 0) {
                    ArrayList arrayList3 = (ArrayList) this.r.clone();
                    int size3 = arrayList3.size();
                    for (int i2 = 0; i2 < size3; i2++) {
                        ((d) arrayList3.get(i2)).c();
                    }
                }
            }
            this.p = false;
        }
    }

    public void w() {
        D();
        C0497m3<Animator, b> c0497m3O = o();
        for (Animator animator : this.s) {
            if (c0497m3O.containsKey(animator)) {
                D();
                if (animator != null) {
                    animator.addListener(new C0957yw(this, c0497m3O));
                    long j = this.d;
                    if (j >= 0) {
                        animator.setDuration(j);
                    }
                    long j2 = this.c;
                    if (j2 >= 0) {
                        animator.setStartDelay(animator.getStartDelay() + j2);
                    }
                    TimeInterpolator timeInterpolator = this.e;
                    if (timeInterpolator != null) {
                        animator.setInterpolator(timeInterpolator);
                    }
                    animator.addListener(new C0993zw(this));
                    animator.start();
                }
            }
        }
        this.s.clear();
        m();
    }

    public void x(long j) {
        this.d = j;
    }

    public void z(TimeInterpolator timeInterpolator) {
        this.e = timeInterpolator;
    }

    public void B() {
    }

    public void f(Ew ew) {
    }

    public void y(c cVar) {
    }
}
