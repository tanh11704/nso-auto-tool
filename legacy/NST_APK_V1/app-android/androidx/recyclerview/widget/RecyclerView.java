package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.mascotcapsule.micro3d.v3.Graphics3D;
import defpackage.AbstractC0421k;
import defpackage.C0494m0;
import defpackage.C0592oq;
import defpackage.C0670qw;
import defpackage.C0765tk;
import defpackage.Fx;
import defpackage.Hx;
import defpackage.L;
import defpackage.M;
import defpackage.Ms;
import defpackage.Nm;
import defpackage.Om;
import defpackage.Vc;
import defpackage.Vi;
import defpackage.Wn;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import javax.microedition.amms.control.audioeffect.ReverbSourceControl;
import javax.microedition.media.control.StopTimeControl;
import org.microemu.cldc.socket.proxy.ProxyDialer;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class RecyclerView extends ViewGroup implements Nm {
    public static final boolean A0;
    public static final boolean B0;
    public static final Class<?>[] C0;
    public static final c D0;
    public static final int[] v0 = {R.attr.nestedScrollingEnabled};
    public static final boolean w0;
    public static final boolean x0;
    public static final boolean y0;
    public static final boolean z0;
    public final AccessibilityManager A;
    public boolean B;
    public boolean C;
    public int D;
    public int E;
    public i F;
    public EdgeEffect G;
    public EdgeEffect H;
    public EdgeEffect I;
    public EdgeEffect J;
    public j K;
    public int L;
    public int M;
    public VelocityTracker N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public o T;
    public final int U;
    public final int V;
    public final float W;
    public final float a0;
    public final u b;
    public boolean b0;
    public final s c;
    public final z c0;
    public v d;
    public androidx.recyclerview.widget.m d0;
    public final C0084a e;
    public final androidx.recyclerview.widget.m.b e0;
    public final C0085b f;
    public final x f0;
    public final E g;
    public q g0;
    public boolean h;
    public ArrayList h0;
    public final RunnableC0083a i;
    public boolean i0;
    public final Rect j;
    public boolean j0;
    public final Rect k;
    public final k k0;
    public final RectF l;
    public boolean l0;
    public e m;
    public androidx.recyclerview.widget.x m0;
    public m n;
    public final int[] n0;
    public final ArrayList<l> o;
    public Om o0;
    public final ArrayList<p> p;
    public final int[] p0;
    public p q;
    public final int[] q0;
    public boolean r;
    public final int[] r0;
    public boolean s;
    public final ArrayList s0;
    public boolean t;
    public final b t0;
    public int u;
    public final d u0;
    public boolean v;
    public boolean w;
    public boolean x;
    public int y;
    public boolean z;

    public static abstract class A {
        public static final List<Object> t = Collections.emptyList();
        public final View b;
        public WeakReference<RecyclerView> c;
        public int k;
        public RecyclerView s;
        public int d = -1;
        public int e = -1;
        public long f = -1;
        public int g = -1;
        public int h = -1;
        public A i = null;
        public A j = null;
        public ArrayList l = null;
        public List<Object> m = null;
        public int n = 0;
        public s o = null;
        public boolean p = false;
        public int q = 0;
        public int r = -1;

        public A(View view) {
            if (view == null) {
                throw new IllegalArgumentException("itemView may not be null");
            }
            this.b = view;
        }

        public final void a(int i) {
            this.k = i | this.k;
        }

        public final int b() {
            int i = this.h;
            return i == -1 ? this.d : i;
        }

        public final List<Object> c() {
            ArrayList arrayList;
            return ((this.k & 1024) != 0 || (arrayList = this.l) == null || arrayList.size() == 0) ? t : this.m;
        }

        public final boolean d(int i) {
            return (i & this.k) != 0;
        }

        public final boolean e() {
            View view = this.b;
            return (view.getParent() == null || view.getParent() == this.s) ? false : true;
        }

        public final boolean f() {
            return (this.k & 1) != 0;
        }

        public final boolean g() {
            return (this.k & 4) != 0;
        }

        public final boolean h() {
            if ((this.k & 16) != 0) {
                return false;
            }
            AtomicInteger atomicInteger = Fx.a;
            return !(Build.VERSION.SDK_INT >= 16 ? Fx.d.i(this.b) : false);
        }

        public final boolean i() {
            return (this.k & 8) != 0;
        }

        public final boolean j() {
            return this.o != null;
        }

        public final boolean k() {
            return (this.k & 256) != 0;
        }

        public final boolean l() {
            return (this.k & 2) != 0;
        }

        public final void m(int i, boolean z) {
            if (this.e == -1) {
                this.e = this.d;
            }
            if (this.h == -1) {
                this.h = this.d;
            }
            if (z) {
                this.h += i;
            }
            this.d += i;
            View view = this.b;
            if (view.getLayoutParams() != null) {
                ((n) view.getLayoutParams()).c = true;
            }
        }

        public final void n() {
            this.k = 0;
            this.d = -1;
            this.e = -1;
            this.f = -1L;
            this.h = -1;
            this.n = 0;
            this.i = null;
            this.j = null;
            ArrayList arrayList = this.l;
            if (arrayList != null) {
                arrayList.clear();
            }
            this.k &= -1025;
            this.q = 0;
            this.r = -1;
            RecyclerView.j(this);
        }

        public final void o(int i, int i2) {
            this.k = (i & i2) | (this.k & (i2 ^ (-1)));
        }

        public final void p(boolean z) {
            int i = this.n;
            int i2 = z ? i - 1 : i + 1;
            this.n = i2;
            if (i2 < 0) {
                this.n = 0;
                Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                return;
            }
            if (!z && i2 == 1) {
                this.k |= 16;
            } else if (z && i2 == 0) {
                this.k &= -17;
            }
        }

        public final boolean q() {
            return (this.k & 128) != 0;
        }

        public final boolean r() {
            return (this.k & 32) != 0;
        }

        public final String toString() {
            StringBuilder sbI = Wn.i(getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName(), "{");
            sbI.append(Integer.toHexString(hashCode()));
            sbI.append(" position=");
            sbI.append(this.d);
            sbI.append(" id=");
            sbI.append(this.f);
            sbI.append(", oldPos=");
            sbI.append(this.e);
            sbI.append(", pLpos:");
            sbI.append(this.h);
            StringBuilder sb = new StringBuilder(sbI.toString());
            if (j()) {
                sb.append(" scrap ");
                sb.append(this.p ? "[changeScrap]" : "[attachedScrap]");
            }
            if (g()) {
                sb.append(" invalid");
            }
            if (!f()) {
                sb.append(" unbound");
            }
            if ((this.k & 2) != 0) {
                sb.append(" update");
            }
            if (i()) {
                sb.append(" removed");
            }
            if (q()) {
                sb.append(" ignored");
            }
            if (k()) {
                sb.append(" tmpDetached");
            }
            if (!h()) {
                sb.append(" not recyclable(" + this.n + ")");
            }
            if ((this.k & 512) != 0 || g()) {
                sb.append(" undefined adapter position");
            }
            if (this.b.getParent() == null) {
                sb.append(" no parent");
            }
            sb.append("}");
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$a, reason: case insensitive filesystem */
    public class RunnableC0083a implements Runnable {
        public RunnableC0083a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            RecyclerView recyclerView = RecyclerView.this;
            if (!recyclerView.t || recyclerView.isLayoutRequested()) {
                return;
            }
            if (!recyclerView.r) {
                recyclerView.requestLayout();
            } else if (recyclerView.w) {
                recyclerView.v = true;
            } else {
                recyclerView.m();
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        /* JADX WARN: Code duplicated, block: B:42:0x010a  */
        @Override // java.lang.Runnable
        public final void run() {
            boolean z;
            long j;
            RecyclerView recyclerView = RecyclerView.this;
            j jVar = recyclerView.K;
            if (jVar != null) {
                androidx.recyclerview.widget.k kVar = (androidx.recyclerview.widget.k) jVar;
                ArrayList<A> arrayList = kVar.h;
                boolean z2 = !arrayList.isEmpty();
                ArrayList<androidx.recyclerview.widget.k.b> arrayList2 = kVar.j;
                boolean z3 = !arrayList2.isEmpty();
                ArrayList<androidx.recyclerview.widget.k.a> arrayList3 = kVar.k;
                boolean z4 = !arrayList3.isEmpty();
                ArrayList<A> arrayList4 = kVar.i;
                boolean z5 = !arrayList4.isEmpty();
                if (z2 || z3 || z5 || z4) {
                    Iterator<A> it = arrayList.iterator();
                    while (true) {
                        boolean zHasNext = it.hasNext();
                        j = kVar.d;
                        if (!zHasNext) {
                            break;
                        }
                        A next = it.next();
                        View view = next.b;
                        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                        kVar.q.add(next);
                        viewPropertyAnimatorAnimate.setDuration(j).alpha(0.0f).setListener(new androidx.recyclerview.widget.f(view, viewPropertyAnimatorAnimate, kVar, next)).start();
                        it = it;
                    }
                    arrayList.clear();
                    if (z3) {
                        ArrayList<androidx.recyclerview.widget.k.b> arrayList5 = new ArrayList<>();
                        arrayList5.addAll(arrayList2);
                        kVar.m.add(arrayList5);
                        arrayList2.clear();
                        RunnableC0086c runnableC0086c = new RunnableC0086c(kVar, arrayList5);
                        if (z2) {
                            Fx.A(arrayList5.get(0).a.b, runnableC0086c, j);
                        } else {
                            runnableC0086c.run();
                        }
                    }
                    if (z4) {
                        ArrayList<androidx.recyclerview.widget.k.a> arrayList6 = new ArrayList<>();
                        arrayList6.addAll(arrayList3);
                        kVar.n.add(arrayList6);
                        arrayList3.clear();
                        RunnableC0087d runnableC0087d = new RunnableC0087d(kVar, arrayList6);
                        if (z2) {
                            Fx.A(arrayList6.get(0).a.b, runnableC0087d, j);
                        } else {
                            runnableC0087d.run();
                        }
                    }
                    if (z5) {
                        ArrayList<A> arrayList7 = new ArrayList<>();
                        arrayList7.addAll(arrayList4);
                        kVar.l.add(arrayList7);
                        arrayList4.clear();
                        RunnableC0088e runnableC0088e = new RunnableC0088e(kVar, arrayList7);
                        if (z2 || z3 || z4) {
                            if (!z2) {
                                j = 0;
                            }
                            z = false;
                            Fx.A(arrayList7.get(0).b, runnableC0088e, Math.max(z3 ? kVar.e : 0L, z4 ? kVar.f : 0L) + j);
                        } else {
                            runnableC0088e.run();
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            recyclerView.l0 = z;
        }
    }

    public static class c implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    }

    public class d {
        public d() {
        }

        public final void a(A a, j.c cVar, j.c cVar2) {
            boolean zG;
            int i;
            int i2;
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.getClass();
            a.p(false);
            androidx.recyclerview.widget.z zVar = (androidx.recyclerview.widget.z) recyclerView.K;
            zVar.getClass();
            if (cVar == null || ((i = cVar.a) == (i2 = cVar2.a) && cVar.b == cVar2.b)) {
                androidx.recyclerview.widget.k kVar = (androidx.recyclerview.widget.k) zVar;
                kVar.l(a);
                a.b.setAlpha(0.0f);
                kVar.i.add(a);
                zG = true;
            } else {
                zG = zVar.g(a, i, cVar.b, i2, cVar2.b);
            }
            if (zG) {
                recyclerView.S();
            }
        }

        public final void b(A a, j.c cVar, j.c cVar2) {
            boolean zG;
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.c.k(a);
            recyclerView.f(a);
            a.p(false);
            androidx.recyclerview.widget.z zVar = (androidx.recyclerview.widget.z) recyclerView.K;
            zVar.getClass();
            int i = cVar.a;
            int i2 = cVar.b;
            View view = a.b;
            int left = cVar2 == null ? view.getLeft() : cVar2.a;
            int top = cVar2 == null ? view.getTop() : cVar2.b;
            if (a.i() || (i == left && i2 == top)) {
                androidx.recyclerview.widget.k kVar = (androidx.recyclerview.widget.k) zVar;
                kVar.l(a);
                kVar.h.add(a);
                zG = true;
            } else {
                view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                zG = zVar.g(a, i, i2, left, top);
            }
            if (zG) {
                recyclerView.S();
            }
        }
    }

    public static abstract class e<VH extends A> {
        public final f a = new f();
        public boolean b = false;

        public abstract int a();

        public long b(int i) {
            return -1L;
        }

        public int c(int i) {
            return 0;
        }

        public abstract void d(VH vh, int i);

        public abstract VH e(ViewGroup viewGroup, int i);

        public final void f(boolean z) {
            if (this.a.a()) {
                throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
            }
            this.b = z;
        }
    }

    public static class f extends Observable<g> {
        public final boolean a() {
            return !((Observable) this).mObservers.isEmpty();
        }

        public final void b() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((g) ((Observable) this).mObservers.get(size)).a();
            }
        }

        public final void c(int i, int i2, Object obj) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((g) ((Observable) this).mObservers.get(size)).b(i, i2, obj);
            }
        }

        public final void d(int i, int i2) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((g) ((Observable) this).mObservers.get(size)).c(i, i2);
            }
        }

        public final void e(int i, int i2) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((g) ((Observable) this).mObservers.get(size)).d(i, i2);
            }
        }
    }

    public interface h {
    }

    public static class i {
    }

    public static abstract class j {
        public b a = null;
        public final ArrayList<a> b = new ArrayList<>();
        public final long c = 120;
        public final long d = 120;
        public final long e = 250;
        public final long f = 250;

        public interface a {
            void a();
        }

        public interface b {
        }

        public static class c {
            public int a;
            public int b;

            public final void a(A a) {
                View view = a.b;
                this.a = view.getLeft();
                this.b = view.getTop();
                view.getRight();
                view.getBottom();
            }
        }

        public static void b(A a2) {
            RecyclerView recyclerView;
            int i = a2.k;
            if (a2.g() || (i & 4) != 0 || (recyclerView = a2.s) == null) {
                return;
            }
            recyclerView.F(a2);
        }

        public abstract boolean a(A a2, A a3, c cVar, c cVar2);

        public final void c(A a2) {
            b bVar = this.a;
            if (bVar != null) {
                k kVar = (k) bVar;
                boolean z = true;
                a2.p(true);
                if (a2.i != null && a2.j == null) {
                    a2.i = null;
                }
                a2.j = null;
                if ((a2.k & 16) != 0) {
                    return;
                }
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.c0();
                C0085b c0085b = recyclerView.f;
                androidx.recyclerview.widget.v vVar = (androidx.recyclerview.widget.v) c0085b.a;
                RecyclerView recyclerView2 = vVar.a;
                View view = a2.b;
                int iIndexOfChild = recyclerView2.indexOfChild(view);
                if (iIndexOfChild == -1) {
                    c0085b.k(view);
                } else {
                    C0085b.a aVar = c0085b.b;
                    if (aVar.d(iIndexOfChild)) {
                        aVar.f(iIndexOfChild);
                        c0085b.k(view);
                        vVar.a(iIndexOfChild);
                    } else {
                        z = false;
                    }
                }
                if (z) {
                    A aI = RecyclerView.I(view);
                    s sVar = recyclerView.c;
                    sVar.k(aI);
                    sVar.h(aI);
                }
                recyclerView.d0(!z);
                if (z || !a2.k()) {
                    return;
                }
                recyclerView.removeDetachedView(view, false);
            }
        }

        public abstract void d(A a2);

        public abstract void e();

        public abstract boolean f();
    }

    public class k implements j.b {
        public k() {
        }
    }

    public static abstract class o {
    }

    public interface p {
        void a(MotionEvent motionEvent);

        boolean b(MotionEvent motionEvent);
    }

    public static class r {
        public final SparseArray<a> a = new SparseArray<>();
        public int b = 0;

        public static class a {
            public final ArrayList<A> a = new ArrayList<>();
            public final int b = 5;
            public long c = 0;
            public long d = 0;
        }

        public final a a(int i) {
            SparseArray<a> sparseArray = this.a;
            a aVar = sparseArray.get(i);
            if (aVar != null) {
                return aVar;
            }
            a aVar2 = new a();
            sparseArray.put(i, aVar2);
            return aVar2;
        }
    }

    public final class s {
        public final ArrayList<A> a;
        public ArrayList<A> b;
        public final ArrayList<A> c;
        public final List<A> d;
        public int e;
        public int f;
        public r g;

        public s() {
            ArrayList<A> arrayList = new ArrayList<>();
            this.a = arrayList;
            this.b = null;
            this.c = new ArrayList<>();
            this.d = Collections.unmodifiableList(arrayList);
            this.e = 2;
            this.f = 2;
        }

        public static void d(ViewGroup viewGroup, boolean z) {
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt instanceof ViewGroup) {
                    d((ViewGroup) childAt, true);
                }
            }
            if (z) {
                if (viewGroup.getVisibility() == 4) {
                    viewGroup.setVisibility(0);
                    viewGroup.setVisibility(4);
                } else {
                    int visibility = viewGroup.getVisibility();
                    viewGroup.setVisibility(4);
                    viewGroup.setVisibility(visibility);
                }
            }
        }

        public final void a(A a, boolean z) {
            RecyclerView.j(a);
            RecyclerView recyclerView = RecyclerView.this;
            androidx.recyclerview.widget.x xVar = recyclerView.m0;
            if (xVar != null) {
                L lJ = xVar.j();
                boolean z2 = lJ instanceof androidx.recyclerview.widget.x.a;
                View view = a.b;
                Fx.G(view, z2 ? (L) ((androidx.recyclerview.widget.x.a) lJ).e.remove(view) : null);
            }
            if (z && recyclerView.f0 != null) {
                recyclerView.g.d(a);
            }
            a.s = null;
            r rVarC = c();
            rVarC.getClass();
            int i = a.g;
            ArrayList<A> arrayList = rVarC.a(i).a;
            if (rVarC.a.get(i).b <= arrayList.size()) {
                return;
            }
            a.n();
            arrayList.add(a);
        }

        public final int b(int i) {
            RecyclerView recyclerView = RecyclerView.this;
            if (i >= 0 && i < recyclerView.f0.b()) {
                return !recyclerView.f0.g ? i : recyclerView.e.f(i, 0);
            }
            throw new IndexOutOfBoundsException("invalid position " + i + ". State item count is " + recyclerView.f0.b() + recyclerView.y());
        }

        public final r c() {
            if (this.g == null) {
                this.g = new r();
            }
            return this.g;
        }

        public final void e() {
            ArrayList<A> arrayList = this.c;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                f(size);
            }
            arrayList.clear();
            if (RecyclerView.z0) {
                androidx.recyclerview.widget.m.b bVar = RecyclerView.this.e0;
                int[] iArr = bVar.c;
                if (iArr != null) {
                    Arrays.fill(iArr, -1);
                }
                bVar.d = 0;
            }
        }

        public final void f(int i) {
            ArrayList<A> arrayList = this.c;
            a(arrayList.get(i), true);
            arrayList.remove(i);
        }

        public final void g(View view) {
            A aI = RecyclerView.I(view);
            boolean zK = aI.k();
            RecyclerView recyclerView = RecyclerView.this;
            if (zK) {
                recyclerView.removeDetachedView(view, false);
            }
            if (aI.j()) {
                aI.o.k(aI);
            } else if (aI.r()) {
                aI.k &= -33;
            }
            h(aI);
            if (recyclerView.K == null || aI.h()) {
                return;
            }
            recyclerView.K.d(aI);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0037  */
        public final void h(A a) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean zJ = a.j();
            boolean z5 = false;
            boolean z6 = true;
            RecyclerView recyclerView = RecyclerView.this;
            View view = a.b;
            if (zJ || view.getParent() != null) {
                StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
                sb.append(a.j());
                sb.append(" isAttached:");
                sb.append(view.getParent() != null);
                sb.append(recyclerView.y());
                throw new IllegalArgumentException(sb.toString());
            }
            if (a.k()) {
                throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + a + recyclerView.y());
            }
            if (a.q()) {
                throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + recyclerView.y());
            }
            if ((a.k & 16) == 0) {
                AtomicInteger atomicInteger = Fx.a;
                if (Build.VERSION.SDK_INT >= 16 ? Fx.d.i(view) : false) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            e eVar = recyclerView.m;
            if (a.h()) {
                if (this.f <= 0 || a.d(526)) {
                    z2 = false;
                } else {
                    ArrayList<A> arrayList = this.c;
                    int size = arrayList.size();
                    if (size >= this.f && size > 0) {
                        f(0);
                        size--;
                    }
                    if (RecyclerView.z0 && size > 0) {
                        androidx.recyclerview.widget.m.b bVar = recyclerView.e0;
                        int i = a.d;
                        if (bVar.c == null) {
                            z3 = false;
                            break;
                        }
                        int i2 = bVar.d * 2;
                        int i3 = 0;
                        while (true) {
                            if (i3 >= i2) {
                                z3 = false;
                                break;
                            } else {
                                if (bVar.c[i3] == i) {
                                    z3 = true;
                                    break;
                                }
                                i3 += 2;
                            }
                        }
                        if (!z3) {
                            int i4 = size - 1;
                            while (i4 >= 0) {
                                int i5 = arrayList.get(i4).d;
                                androidx.recyclerview.widget.m.b bVar2 = recyclerView.e0;
                                if (bVar2.c == null) {
                                    z4 = false;
                                    break;
                                }
                                int i6 = bVar2.d * 2;
                                int i7 = 0;
                                while (true) {
                                    if (i7 >= i6) {
                                        z4 = false;
                                        break;
                                    } else {
                                        if (bVar2.c[i7] == i5) {
                                            z4 = true;
                                            break;
                                        }
                                        i7 += 2;
                                    }
                                }
                                if (!z4) {
                                    break;
                                } else {
                                    i4--;
                                }
                            }
                            size = i4 + 1;
                        }
                    }
                    arrayList.add(size, a);
                    z2 = true;
                }
                if (z2) {
                    z5 = z2;
                    z6 = false;
                } else {
                    a(a, true);
                    z5 = z2;
                }
            } else {
                z6 = false;
            }
            recyclerView.g.d(a);
            if (z5 || z6 || !z) {
                return;
            }
            a.s = null;
        }

        public final void i(View view) {
            j jVar;
            A aI = RecyclerView.I(view);
            boolean zD = aI.d(12);
            RecyclerView recyclerView = RecyclerView.this;
            if (!zD && aI.l() && (jVar = recyclerView.K) != null) {
                androidx.recyclerview.widget.k kVar = (androidx.recyclerview.widget.k) jVar;
                if (aI.c().isEmpty() && kVar.g && !aI.g()) {
                    if (this.b == null) {
                        this.b = new ArrayList<>();
                    }
                    aI.o = this;
                    aI.p = true;
                    this.b.add(aI);
                    return;
                }
            }
            if (aI.g() && !aI.i() && !recyclerView.m.b) {
                throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + recyclerView.y());
            }
            aI.o = this;
            aI.p = false;
            this.a.add(aI);
        }

        /* JADX WARN: Code duplicated, block: B:110:0x01d7  */
        /* JADX WARN: Code duplicated, block: B:177:0x0320 A[EDGE_INSN: B:177:0x0320->B:178:0x0321 BREAK  A[LOOP:6: B:172:0x0307->B:176:0x031d]] */
        /* JADX WARN: Code duplicated, block: B:218:0x03b4 A[PHI: r4 r10
          0x03b4: PHI (r4v5 boolean) = (r4v4 boolean), (r4v8 boolean) binds: [B:128:0x0239, B:185:0x0336] A[DONT_GENERATE, DONT_INLINE]
          0x03b4: PHI (r10v3 androidx.recyclerview.widget.RecyclerView$A) = (r10v2 androidx.recyclerview.widget.RecyclerView$A), (r10v6 androidx.recyclerview.widget.RecyclerView$A) binds: [B:128:0x0239, B:185:0x0336] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:245:0x043b  */
        /* JADX WARN: Code duplicated, block: B:247:0x044d  */
        /* JADX WARN: Code duplicated, block: B:253:0x0469  */
        /* JADX WARN: Code duplicated, block: B:256:0x0484  */
        /* JADX WARN: Code duplicated, block: B:259:0x0495  */
        /* JADX WARN: Code duplicated, block: B:263:0x04b1  */
        /* JADX WARN: Code duplicated, block: B:269:0x04c8  */
        /* JADX WARN: Code duplicated, block: B:271:0x04cb  */
        /* JADX WARN: Code duplicated, block: B:273:0x04d1  */
        /* JADX WARN: Code duplicated, block: B:274:0x04d6  */
        /* JADX WARN: Code duplicated, block: B:278:0x04dc  */
        /* JADX WARN: Code duplicated, block: B:280:0x04e4  */
        /* JADX WARN: Code duplicated, block: B:283:0x04f1  */
        /* JADX WARN: Code duplicated, block: B:285:0x04f5  */
        /* JADX WARN: Code duplicated, block: B:286:0x04fa  */
        /* JADX WARN: Code duplicated, block: B:291:0x050c  */
        /* JADX WARN: Code duplicated, block: B:294:0x0511  */
        /* JADX WARN: Code duplicated, block: B:298:0x051a  */
        /* JADX WARN: Code duplicated, block: B:299:0x0524  */
        /* JADX WARN: Code duplicated, block: B:301:0x052a  */
        /* JADX WARN: Code duplicated, block: B:302:0x0534  */
        /* JADX WARN: Code duplicated, block: B:35:0x007e A[EDGE_INSN: B:35:0x007e->B:36:0x007f BREAK  A[LOOP:0: B:14:0x0026->B:20:0x0040]] */
        /* JADX WARN: Code duplicated, block: B:74:0x0125  */
        public final A j(int i, long j) {
            boolean z;
            A aE;
            L l;
            int iF;
            int i2;
            e eVar;
            ArrayList arrayList;
            ViewGroup.LayoutParams layoutParams;
            long nanoTime;
            long j2;
            AccessibilityManager accessibilityManager;
            boolean z2;
            boolean z3;
            androidx.recyclerview.widget.x xVar;
            L lJ;
            androidx.recyclerview.widget.x.a aVar;
            View.AccessibilityDelegate accessibilityDelegateD;
            long j3;
            ViewGroup.LayoutParams layoutParams2;
            n nVar;
            RecyclerView recyclerViewD;
            A aRemove;
            int i3;
            View view;
            int iB;
            boolean z4;
            int size;
            int iF2;
            RecyclerView recyclerView = RecyclerView.this;
            if (i < 0 || i >= recyclerView.f0.b()) {
                throw new IndexOutOfBoundsException("Invalid item position " + i + "(" + i + "). Item count:" + recyclerView.f0.b() + recyclerView.y());
            }
            x xVar2 = recyclerView.f0;
            boolean z5 = false;
            if (xVar2.g) {
                ArrayList<A> arrayList2 = this.b;
                if (arrayList2 != null && (size = arrayList2.size()) != 0) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= size) {
                            if (recyclerView.m.b && (iF2 = recyclerView.e.f(i, 0)) > 0 && iF2 < recyclerView.m.a()) {
                                long jB = recyclerView.m.b(iF2);
                                int i5 = 0;
                                while (true) {
                                    if (i5 >= size) {
                                        aE = null;
                                        break;
                                    }
                                    A a = this.b.get(i5);
                                    if (!a.r() && a.f == jB) {
                                        a.a(32);
                                        aE = a;
                                        break;
                                    }
                                    i5++;
                                }
                            } else {
                                aE = null;
                                break;
                            }
                        } else {
                            aE = this.b.get(i4);
                            if (!aE.r() && aE.b() == i) {
                                aE.a(32);
                                break;
                            }
                            i4++;
                        }
                    }
                } else {
                    aE = null;
                    break;
                }
                z = aE != null;
            } else {
                z = false;
                aE = null;
            }
            ArrayList<A> arrayList3 = this.c;
            ArrayList<A> arrayList4 = this.a;
            if (aE == null) {
                int size2 = arrayList4.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size2) {
                        C0085b c0085b = recyclerView.f;
                        ArrayList arrayList5 = c0085b.c;
                        int size3 = arrayList5.size();
                        int i7 = 0;
                        while (true) {
                            if (i7 >= size3) {
                                view = null;
                                break;
                            }
                            view = (View) arrayList5.get(i7);
                            ((androidx.recyclerview.widget.v) c0085b.a).getClass();
                            A aI = RecyclerView.I(view);
                            if (aI.b() == i && !aI.g() && !aI.i()) {
                                break;
                            }
                            i7++;
                        }
                        if (view == null) {
                            int size4 = arrayList3.size();
                            int i8 = 0;
                            while (true) {
                                if (i8 >= size4) {
                                    aE = null;
                                    break;
                                }
                                aE = arrayList3.get(i8);
                                if (!aE.g() && aE.b() == i && !aE.e()) {
                                    arrayList3.remove(i8);
                                    break;
                                }
                                i8++;
                            }
                        } else {
                            A aI2 = RecyclerView.I(view);
                            C0085b c0085b2 = recyclerView.f;
                            int iIndexOfChild = ((androidx.recyclerview.widget.v) c0085b2.a).a.indexOfChild(view);
                            if (iIndexOfChild < 0) {
                                throw new IllegalArgumentException("view is not a child, cannot hide " + view);
                            }
                            C0085b.a aVar2 = c0085b2.b;
                            if (!aVar2.d(iIndexOfChild)) {
                                throw new RuntimeException("trying to unhide a view that was not hidden" + view);
                            }
                            aVar2.a(iIndexOfChild);
                            c0085b2.k(view);
                            C0085b c0085b3 = recyclerView.f;
                            int iIndexOfChild2 = ((androidx.recyclerview.widget.v) c0085b3.a).a.indexOfChild(view);
                            if (iIndexOfChild2 == -1) {
                                iB = -1;
                            } else {
                                C0085b.a aVar3 = c0085b3.b;
                                if (aVar3.d(iIndexOfChild2)) {
                                    iB = -1;
                                } else {
                                    iB = iIndexOfChild2 - aVar3.b(iIndexOfChild2);
                                }
                            }
                            if (iB == -1) {
                                throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + aI2 + recyclerView.y());
                            }
                            recyclerView.f.c(iB);
                            i(view);
                            aI2.a(8224);
                            aE = aI2;
                            break;
                        }
                    } else {
                        A a2 = arrayList4.get(i6);
                        if (!a2.r() && a2.b() == i && !a2.g() && (xVar2.g || !a2.i())) {
                            a2.a(32);
                            aE = a2;
                            break;
                        }
                        i6++;
                    }
                }
                if (aE != null) {
                    if (aE.i()) {
                        z4 = xVar2.g;
                    } else {
                        int i9 = aE.d;
                        if (i9 < 0 || i9 >= recyclerView.m.a()) {
                            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + aE + recyclerView.y());
                        }
                        if (xVar2.g || recyclerView.m.c(aE.d) == aE.g) {
                            e eVar2 = recyclerView.m;
                            if (!eVar2.b || aE.f == eVar2.b(aE.d)) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                        } else {
                            z4 = false;
                        }
                    }
                    if (z4) {
                        z = true;
                    } else {
                        aE.a(4);
                        if (aE.j()) {
                            recyclerView.removeDetachedView(aE.b, false);
                            aE.o.k(aE);
                        } else if (aE.r()) {
                            aE.k &= -33;
                        }
                        h(aE);
                        aE = null;
                    }
                }
            }
            if (aE != null) {
                l = null;
            } else {
                int iF3 = recyclerView.e.f(i, 0);
                if (iF3 < 0 || iF3 >= recyclerView.m.a()) {
                    throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i + "(offset:" + iF3 + ").state:" + xVar2.b() + recyclerView.y());
                }
                int iC = recyclerView.m.c(iF3);
                e eVar3 = recyclerView.m;
                if (eVar3.b) {
                    long jB2 = eVar3.b(iF3);
                    int size5 = arrayList4.size() - 1;
                    while (true) {
                        if (size5 < 0) {
                            i3 = iF3;
                            int size6 = arrayList3.size() - 1;
                            while (true) {
                                if (size6 >= 0) {
                                    A a3 = arrayList3.get(size6);
                                    if (a3.f != jB2 || a3.e()) {
                                        size6--;
                                    } else {
                                        if (iC == a3.g) {
                                            arrayList3.remove(size6);
                                            aE = a3;
                                            break;
                                        }
                                        f(size6);
                                    }
                                }
                                aE = null;
                                break;
                            }
                        }
                        A a4 = arrayList4.get(size5);
                        i3 = iF3;
                        if (a4.f == jB2 && !a4.r()) {
                            if (iC == a4.g) {
                                a4.a(32);
                                if (a4.i() && !xVar2.g) {
                                    a4.o(2, 14);
                                }
                                aE = a4;
                                break;
                            }
                            arrayList4.remove(size5);
                            View view2 = a4.b;
                            recyclerView.removeDetachedView(view2, false);
                            A aI3 = RecyclerView.I(view2);
                            aI3.o = null;
                            aI3.p = false;
                            aI3.k &= -33;
                            h(aI3);
                        }
                        size5--;
                        iF3 = i3;
                    }
                    if (aE != null) {
                        aE.d = i3;
                        z = true;
                    }
                }
                if (aE == null) {
                    r.a aVar4 = c().a.get(iC);
                    if (aVar4 == null) {
                        aRemove = null;
                        break;
                    }
                    ArrayList<A> arrayList6 = aVar4.a;
                    if (!arrayList6.isEmpty()) {
                        int size7 = arrayList6.size() - 1;
                        while (true) {
                            if (size7 < 0) {
                                aRemove = null;
                                break;
                            }
                            if (!arrayList6.get(size7).e()) {
                                aRemove = arrayList6.remove(size7);
                                break;
                            }
                            size7--;
                        }
                    } else {
                        aRemove = null;
                        break;
                    }
                    if (aRemove != null) {
                        aRemove.n();
                        if (RecyclerView.w0) {
                            View view3 = aRemove.b;
                            if (view3 instanceof ViewGroup) {
                                d((ViewGroup) view3, false);
                            }
                        }
                    }
                    aE = aRemove;
                }
                if (aE == null) {
                    long nanoTime2 = recyclerView.getNanoTime();
                    if (j != StopTimeControl.RESET) {
                        long j4 = this.g.a(iC).c;
                        if (!(j4 == 0 || j4 + nanoTime2 < j)) {
                            return null;
                        }
                    }
                    l = null;
                    e eVar4 = recyclerView.m;
                    eVar4.getClass();
                    try {
                        C0670qw.a("RV CreateView");
                        aE = eVar4.e(recyclerView, iC);
                        if (aE.b.getParent() != null) {
                            throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                        }
                        aE.g = iC;
                        C0670qw.b();
                        if (RecyclerView.z0 && (recyclerViewD = RecyclerView.D(aE.b)) != null) {
                            aE.c = new WeakReference<>(recyclerViewD);
                        }
                        long nanoTime3 = recyclerView.getNanoTime() - nanoTime2;
                        r.a aVarA = this.g.a(iC);
                        long j5 = aVarA.c;
                        if (j5 != 0) {
                            nanoTime3 = (nanoTime3 / 4) + ((j5 / 4) * 3);
                        }
                        aVarA.c = nanoTime3;
                    } catch (Throwable th) {
                        C0670qw.b();
                        throw th;
                    }
                } else {
                    l = null;
                }
            }
            if (z && !xVar2.g && aE.d(8192)) {
                aE.o(0, 8192);
                if (xVar2.j) {
                    j.b(aE);
                    j jVar = recyclerView.K;
                    aE.c();
                    jVar.getClass();
                    j.c cVar = new j.c();
                    cVar.a(aE);
                    recyclerView.V(aE, cVar);
                }
            }
            boolean z6 = xVar2.g;
            View view4 = aE.b;
            if (!z6 || !aE.f()) {
                if (aE.f()) {
                    if (((2 & aE.k) != 0) || aE.g()) {
                        iF = recyclerView.e.f(i, 0);
                        aE.s = recyclerView;
                        i2 = aE.g;
                        long nanoTime4 = recyclerView.getNanoTime();
                        if (j != StopTimeControl.RESET) {
                            j3 = this.g.a(i2).d;
                            if (j3 != 0) {
                            }
                        }
                        eVar = recyclerView.m;
                        eVar.getClass();
                        aE.d = iF;
                        if (eVar.b) {
                            aE.f = eVar.b(iF);
                        }
                        aE.o(1, 519);
                        C0670qw.a("RV OnBindView");
                        aE.c();
                        eVar.d(aE, iF);
                        arrayList = aE.l;
                        if (arrayList != null) {
                            arrayList.clear();
                        }
                        aE.k &= -1025;
                        layoutParams = view4.getLayoutParams();
                        if (layoutParams instanceof n) {
                            ((n) layoutParams).c = true;
                        }
                        C0670qw.b();
                        nanoTime = recyclerView.getNanoTime() - nanoTime4;
                        r.a aVarA2 = this.g.a(aE.g);
                        j2 = aVarA2.d;
                        if (j2 != 0) {
                            nanoTime = (nanoTime / 4) + ((j2 / 4) * 3);
                        }
                        aVarA2.d = nanoTime;
                        accessibilityManager = recyclerView.A;
                        if (accessibilityManager == null) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            if (Fx.j(view4) == 0) {
                                Fx.L(view4, 1);
                            }
                            xVar = recyclerView.m0;
                            if (xVar != null) {
                                lJ = xVar.j();
                                if (lJ instanceof androidx.recyclerview.widget.x.a) {
                                    aVar = (androidx.recyclerview.widget.x.a) lJ;
                                    aVar.getClass();
                                    accessibilityDelegateD = Fx.d(view4);
                                    if (accessibilityDelegateD != null) {
                                        if (accessibilityDelegateD instanceof L.a) {
                                            l = ((L.a) accessibilityDelegateD).a;
                                        } else {
                                            l = new L(accessibilityDelegateD);
                                        }
                                    }
                                    if (l != null) {
                                        aVar.e.put(view4, l);
                                    }
                                }
                                Fx.G(view4, lJ);
                            }
                        }
                        if (xVar2.g) {
                            aE.h = i;
                        }
                        z3 = true;
                    }
                } else {
                    iF = recyclerView.e.f(i, 0);
                    aE.s = recyclerView;
                    i2 = aE.g;
                    long nanoTime5 = recyclerView.getNanoTime();
                    if (j != StopTimeControl.RESET) {
                        j3 = this.g.a(i2).d;
                        if (j3 != 0 || j3 + nanoTime5 < j) {
                        }
                    }
                    eVar = recyclerView.m;
                    eVar.getClass();
                    aE.d = iF;
                    if (eVar.b) {
                        aE.f = eVar.b(iF);
                    }
                    aE.o(1, 519);
                    C0670qw.a("RV OnBindView");
                    aE.c();
                    eVar.d(aE, iF);
                    arrayList = aE.l;
                    if (arrayList != null) {
                        arrayList.clear();
                    }
                    aE.k &= -1025;
                    layoutParams = view4.getLayoutParams();
                    if (layoutParams instanceof n) {
                        ((n) layoutParams).c = true;
                    }
                    C0670qw.b();
                    nanoTime = recyclerView.getNanoTime() - nanoTime5;
                    r.a aVarA3 = this.g.a(aE.g);
                    j2 = aVarA3.d;
                    if (j2 != 0) {
                        nanoTime = (nanoTime / 4) + ((j2 / 4) * 3);
                    }
                    aVarA3.d = nanoTime;
                    accessibilityManager = recyclerView.A;
                    if (accessibilityManager == null && accessibilityManager.isEnabled()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z2) {
                        if (Fx.j(view4) == 0) {
                            Fx.L(view4, 1);
                        }
                        xVar = recyclerView.m0;
                        if (xVar != null) {
                            lJ = xVar.j();
                            if (lJ instanceof androidx.recyclerview.widget.x.a) {
                                aVar = (androidx.recyclerview.widget.x.a) lJ;
                                aVar.getClass();
                                accessibilityDelegateD = Fx.d(view4);
                                if (accessibilityDelegateD != null) {
                                    if (accessibilityDelegateD instanceof L.a) {
                                        l = ((L.a) accessibilityDelegateD).a;
                                    } else {
                                        l = new L(accessibilityDelegateD);
                                    }
                                }
                                if (l != null && l != aVar) {
                                    aVar.e.put(view4, l);
                                }
                            }
                            Fx.G(view4, lJ);
                        }
                    }
                    if (xVar2.g) {
                        aE.h = i;
                    }
                    z3 = true;
                }
                layoutParams2 = view4.getLayoutParams();
                if (layoutParams2 == null) {
                    nVar = (n) recyclerView.generateDefaultLayoutParams();
                    view4.setLayoutParams(nVar);
                } else if (recyclerView.checkLayoutParams(layoutParams2)) {
                    nVar = (n) layoutParams2;
                } else {
                    nVar = (n) recyclerView.generateLayoutParams(layoutParams2);
                    view4.setLayoutParams(nVar);
                }
                nVar.a = aE;
                if (z && z3) {
                    z5 = true;
                }
                nVar.d = z5;
                return aE;
            }
            aE.h = i;
            z3 = false;
            layoutParams2 = view4.getLayoutParams();
            if (layoutParams2 == null) {
                nVar = (n) recyclerView.generateDefaultLayoutParams();
                view4.setLayoutParams(nVar);
            } else if (recyclerView.checkLayoutParams(layoutParams2)) {
                nVar = (n) recyclerView.generateLayoutParams(layoutParams2);
                view4.setLayoutParams(nVar);
            } else {
                nVar = (n) layoutParams2;
            }
            nVar.a = aE;
            if (z) {
                z5 = true;
            }
            nVar.d = z5;
            return aE;
        }

        public final void k(A a) {
            if (a.p) {
                this.b.remove(a);
            } else {
                this.a.remove(a);
            }
            a.o = null;
            a.p = false;
            a.k &= -33;
        }

        public final void l() {
            m mVar = RecyclerView.this.n;
            this.f = this.e + (mVar != null ? mVar.j : 0);
            ArrayList<A> arrayList = this.c;
            for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.f; size--) {
                f(size);
            }
        }
    }

    public interface t {
    }

    public class u extends g {
        public u() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        public final void a() {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.i(null);
            recyclerView.f0.f = true;
            recyclerView.U(true);
            if (recyclerView.e.g()) {
                return;
            }
            recyclerView.requestLayout();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        public final void b(int i, int i2, Object obj) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.i(null);
            C0084a c0084a = recyclerView.e;
            if (i2 < 1) {
                c0084a.getClass();
                return;
            }
            ArrayList<C0084a.b> arrayList = c0084a.b;
            arrayList.add(c0084a.h(obj, 4, i, i2));
            c0084a.f |= 4;
            if (arrayList.size() == 1) {
                e();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        public final void c(int i, int i2) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.i(null);
            C0084a c0084a = recyclerView.e;
            if (i2 < 1) {
                c0084a.getClass();
                return;
            }
            ArrayList<C0084a.b> arrayList = c0084a.b;
            arrayList.add(c0084a.h(null, 1, i, i2));
            c0084a.f |= 1;
            if (arrayList.size() == 1) {
                e();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        public final void d(int i, int i2) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.i(null);
            C0084a c0084a = recyclerView.e;
            if (i2 < 1) {
                c0084a.getClass();
                return;
            }
            ArrayList<C0084a.b> arrayList = c0084a.b;
            arrayList.add(c0084a.h(null, 2, i, i2));
            c0084a.f |= 2;
            if (arrayList.size() == 1) {
                e();
            }
        }

        public final void e() {
            boolean z = RecyclerView.y0;
            RecyclerView recyclerView = RecyclerView.this;
            if (z && recyclerView.s && recyclerView.r) {
                Fx.z(recyclerView, recyclerView.i);
            } else {
                recyclerView.z = true;
                recyclerView.requestLayout();
            }
        }
    }

    public static abstract class w {
        public RecyclerView b;
        public m c;
        public boolean d;
        public boolean e;
        public View f;
        public boolean h;
        public int a = -1;
        public final a g = new a();

        public static class a {
            public int d = -1;
            public boolean f = false;
            public int g = 0;
            public int a = 0;
            public int b = 0;
            public int c = Graphics3D.COMMAND_END;
            public Interpolator e = null;

            public final void a(RecyclerView recyclerView) {
                int i = this.d;
                if (i >= 0) {
                    this.d = -1;
                    recyclerView.M(i);
                    this.f = false;
                    return;
                }
                if (!this.f) {
                    this.g = 0;
                    return;
                }
                Interpolator interpolator = this.e;
                if (interpolator != null && this.c < 1) {
                    throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                }
                int i2 = this.c;
                if (i2 < 1) {
                    throw new IllegalStateException("Scroll duration must be a positive number");
                }
                recyclerView.c0.b(this.a, this.b, i2, interpolator);
                int i3 = this.g + 1;
                this.g = i3;
                if (i3 > 10) {
                    Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                }
                this.f = false;
            }
        }

        public interface b {
            PointF a(int i);
        }

        public PointF a(int i) {
            Object obj = this.c;
            if (obj instanceof b) {
                return ((b) obj).a(i);
            }
            Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + b.class.getCanonicalName());
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:50:0x0104  */
        public final void b(int i, int i2) {
            PointF pointFA;
            RecyclerView recyclerView = this.b;
            if (this.a == -1 || recyclerView == null) {
                d();
            }
            if (this.d && this.f == null && this.c != null && (pointFA = a(this.a)) != null) {
                float f = pointFA.x;
                if (f != 0.0f || pointFA.y != 0.0f) {
                    recyclerView.Z(null, (int) Math.signum(f), (int) Math.signum(pointFA.y));
                }
            }
            this.d = false;
            View view = this.f;
            a aVar = this.g;
            if (view != null) {
                this.b.getClass();
                A aI = RecyclerView.I(view);
                if ((aI != null ? aI.b() : -1) == this.a) {
                    View view2 = this.f;
                    x xVar = recyclerView.f0;
                    c(view2, aVar);
                    aVar.a(recyclerView);
                    d();
                } else {
                    Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                    this.f = null;
                }
            }
            if (this.e) {
                x xVar2 = recyclerView.f0;
                androidx.recyclerview.widget.o oVar = (androidx.recyclerview.widget.o) this;
                if (oVar.b.n.v() == 0) {
                    oVar.d();
                } else {
                    int i3 = oVar.o;
                    int i4 = i3 - i;
                    if (i3 * i4 <= 0) {
                        i4 = 0;
                    }
                    oVar.o = i4;
                    int i5 = oVar.p;
                    int i6 = i5 - i2;
                    if (i5 * i6 <= 0) {
                        i6 = 0;
                    }
                    oVar.p = i6;
                    if (i4 == 0 && i6 == 0) {
                        PointF pointFA2 = oVar.a(oVar.a);
                        if (pointFA2 != null) {
                            float f2 = pointFA2.x;
                            if (f2 == 0.0f && pointFA2.y == 0.0f) {
                                aVar.d = oVar.a;
                                oVar.d();
                            } else {
                                float f3 = pointFA2.y;
                                float fSqrt = (float) Math.sqrt((f3 * f3) + (f2 * f2));
                                float f4 = pointFA2.x / fSqrt;
                                pointFA2.x = f4;
                                float f5 = pointFA2.y / fSqrt;
                                pointFA2.y = f5;
                                oVar.k = pointFA2;
                                oVar.o = (int) (f4 * 10000.0f);
                                oVar.p = (int) (f5 * 10000.0f);
                                int iH = oVar.h(ProxyDialer.DNS_RESOLVE_TIMEOUT_MS);
                                int i7 = (int) (oVar.o * 1.2f);
                                int i8 = (int) (oVar.p * 1.2f);
                                LinearInterpolator linearInterpolator = oVar.i;
                                aVar.a = i7;
                                aVar.b = i8;
                                aVar.c = (int) (iH * 1.2f);
                                aVar.e = linearInterpolator;
                                aVar.f = true;
                            }
                        } else {
                            aVar.d = oVar.a;
                            oVar.d();
                        }
                    }
                }
                boolean z = aVar.d >= 0;
                aVar.a(recyclerView);
                if (z && this.e) {
                    this.d = true;
                    recyclerView.c0.a();
                }
            }
        }

        public abstract void c(View view, a aVar);

        public final void d() {
            if (this.e) {
                this.e = false;
                androidx.recyclerview.widget.o oVar = (androidx.recyclerview.widget.o) this;
                oVar.p = 0;
                oVar.o = 0;
                oVar.k = null;
                this.b.f0.a = -1;
                this.f = null;
                this.a = -1;
                this.d = false;
                m mVar = this.c;
                if (mVar.e == this) {
                    mVar.e = null;
                }
                this.c = null;
                this.b = null;
            }
        }
    }

    public static class x {
        public int a = -1;
        public int b = 0;
        public int c = 0;
        public int d = 1;
        public int e = 0;
        public boolean f = false;
        public boolean g = false;
        public boolean h = false;
        public boolean i = false;
        public boolean j = false;
        public boolean k = false;
        public int l;
        public long m;
        public int n;

        public final void a(int i) {
            if ((this.d & i) != 0) {
                return;
            }
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i) + " but it is " + Integer.toBinaryString(this.d));
        }

        public final int b() {
            return this.g ? this.b - this.c : this.e;
        }

        public final String toString() {
            return "State{mTargetPosition=" + this.a + ", mData=null, mItemCount=" + this.e + ", mIsMeasuring=" + this.i + ", mPreviousLayoutItemCount=" + this.b + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.c + ", mStructureChanged=" + this.f + ", mInPreLayout=" + this.g + ", mRunSimpleAnimations=" + this.j + ", mRunPredictiveAnimations=" + this.k + '}';
        }
    }

    public static abstract class y {
    }

    public class z implements Runnable {
        public int b;
        public int c;
        public OverScroller d;
        public Interpolator e;
        public boolean f;
        public boolean g;

        public z() {
            c cVar = RecyclerView.D0;
            this.e = cVar;
            this.f = false;
            this.g = false;
            this.d = new OverScroller(RecyclerView.this.getContext(), cVar);
        }

        public final void a() {
            if (this.f) {
                this.g = true;
                return;
            }
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.removeCallbacks(this);
            Fx.z(recyclerView, this);
        }

        public final void b(int i, int i2, int i3, Interpolator interpolator) {
            int iRound;
            RecyclerView recyclerView = RecyclerView.this;
            if (i3 == Integer.MIN_VALUE) {
                int iAbs = Math.abs(i);
                int iAbs2 = Math.abs(i2);
                boolean z = iAbs > iAbs2;
                int iSqrt = (int) Math.sqrt(0);
                int iSqrt2 = (int) Math.sqrt((i2 * i2) + (i * i));
                int width = z ? recyclerView.getWidth() : recyclerView.getHeight();
                int i4 = width / 2;
                float f = width;
                float f2 = i4;
                float fSin = (((float) Math.sin((Math.min(1.0f, (iSqrt2 * 1.0f) / f) - 0.5f) * 0.47123894f)) * f2) + f2;
                if (iSqrt > 0) {
                    iRound = Math.round(Math.abs(fSin / iSqrt) * 1000.0f) * 4;
                } else {
                    if (!z) {
                        iAbs = iAbs2;
                    }
                    iRound = (int) (((iAbs / f) + 1.0f) * 300.0f);
                }
                i3 = Math.min(iRound, 2000);
            }
            int i5 = i3;
            if (interpolator == null) {
                interpolator = RecyclerView.D0;
            }
            if (this.e != interpolator) {
                this.e = interpolator;
                this.d = new OverScroller(recyclerView.getContext(), interpolator);
            }
            this.c = 0;
            this.b = 0;
            recyclerView.setScrollState(2);
            this.d.startScroll(0, 0, i, i2, i5);
            if (Build.VERSION.SDK_INT < 23) {
                this.d.computeScrollOffset();
            }
            a();
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i;
            int i2;
            int i3;
            int i4;
            int i5;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.n == null) {
                recyclerView.removeCallbacks(this);
                this.d.abortAnimation();
                return;
            }
            this.g = false;
            this.f = true;
            recyclerView.m();
            OverScroller overScroller = this.d;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i6 = currX - this.b;
                int i7 = currY - this.c;
                this.b = currX;
                this.c = currY;
                int[] iArr = recyclerView.r0;
                iArr[0] = 0;
                iArr[1] = 0;
                boolean zR = recyclerView.r(iArr, i6, null, i7, 1);
                int[] iArr2 = recyclerView.r0;
                if (zR) {
                    i6 -= iArr2[0];
                    i7 -= iArr2[1];
                }
                if (recyclerView.getOverScrollMode() != 2) {
                    recyclerView.l(i6, i7);
                }
                if (recyclerView.m != null) {
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    recyclerView.Z(iArr2, i6, i7);
                    int i8 = iArr2[0];
                    int i9 = iArr2[1];
                    int i10 = i6 - i8;
                    int i11 = i7 - i9;
                    w wVar = recyclerView.n.e;
                    if (wVar != null && !wVar.d && wVar.e) {
                        int iB = recyclerView.f0.b();
                        if (iB == 0) {
                            wVar.d();
                        } else if (wVar.a >= iB) {
                            wVar.a = iB - 1;
                            wVar.b(i8, i9);
                        } else {
                            wVar.b(i8, i9);
                        }
                    }
                    i4 = i8;
                    i = i10;
                    i2 = i11;
                    i3 = i9;
                } else {
                    i = i6;
                    i2 = i7;
                    i3 = 0;
                    i4 = 0;
                }
                if (!recyclerView.o.isEmpty()) {
                    recyclerView.invalidate();
                }
                int[] iArr3 = recyclerView.r0;
                iArr3[0] = 0;
                iArr3[1] = 0;
                int i12 = i3;
                recyclerView.s(i4, i3, i, i2, null, 1, iArr3);
                int i13 = i - iArr2[0];
                int i14 = i2 - iArr2[1];
                if (i4 != 0 || i12 != 0) {
                    recyclerView.t(i4, i12);
                }
                if (!recyclerView.awakenScrollBars()) {
                    recyclerView.invalidate();
                }
                boolean z = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i13 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i14 != 0));
                w wVar2 = recyclerView.n.e;
                if ((wVar2 == null || !wVar2.d) && z) {
                    if (recyclerView.getOverScrollMode() != 2) {
                        int currVelocity = (int) overScroller.getCurrVelocity();
                        if (i13 < 0) {
                            i5 = -currVelocity;
                        } else {
                            i5 = i13 > 0 ? currVelocity : 0;
                        }
                        if (i14 < 0) {
                            currVelocity = -currVelocity;
                        } else if (i14 <= 0) {
                            currVelocity = 0;
                        }
                        if (i5 < 0) {
                            recyclerView.v();
                            if (recyclerView.G.isFinished()) {
                                recyclerView.G.onAbsorb(-i5);
                            }
                        } else if (i5 > 0) {
                            recyclerView.w();
                            if (recyclerView.I.isFinished()) {
                                recyclerView.I.onAbsorb(i5);
                            }
                        }
                        if (currVelocity < 0) {
                            recyclerView.x();
                            if (recyclerView.H.isFinished()) {
                                recyclerView.H.onAbsorb(-currVelocity);
                            }
                        } else if (currVelocity > 0) {
                            recyclerView.u();
                            if (recyclerView.J.isFinished()) {
                                recyclerView.J.onAbsorb(currVelocity);
                            }
                        }
                        if (i5 != 0 || currVelocity != 0) {
                            Fx.y(recyclerView);
                        }
                    }
                    if (RecyclerView.z0) {
                        androidx.recyclerview.widget.m.b bVar = recyclerView.e0;
                        int[] iArr4 = bVar.c;
                        if (iArr4 != null) {
                            Arrays.fill(iArr4, -1);
                        }
                        bVar.d = 0;
                    }
                } else {
                    a();
                    androidx.recyclerview.widget.m mVar = recyclerView.d0;
                    if (mVar != null) {
                        mVar.a(recyclerView, i4, i12);
                    }
                }
            }
            w wVar3 = recyclerView.n.e;
            if (wVar3 != null && wVar3.d) {
                wVar3.b(0, 0);
            }
            this.f = false;
            if (this.g) {
                recyclerView.removeCallbacks(this);
                Fx.z(recyclerView, this);
            } else {
                recyclerView.setScrollState(0);
                recyclerView.e0(1);
            }
        }
    }

    static {
        int i2 = Build.VERSION.SDK_INT;
        w0 = i2 == 18 || i2 == 19 || i2 == 20;
        x0 = i2 >= 23;
        y0 = i2 >= 16;
        z0 = i2 >= 21;
        A0 = i2 <= 15;
        B0 = i2 <= 15;
        Class<?> cls = Integer.TYPE;
        C0 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        D0 = new c();
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 2130969535);
    }

    public static RecyclerView D(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            RecyclerView recyclerViewD = D(viewGroup.getChildAt(i2));
            if (recyclerViewD != null) {
                return recyclerViewD;
            }
        }
        return null;
    }

    public static A I(View view) {
        if (view == null) {
            return null;
        }
        return ((n) view.getLayoutParams()).a;
    }

    private Om getScrollingChildHelper() {
        if (this.o0 == null) {
            this.o0 = new Om(this);
        }
        return this.o0;
    }

    public static void j(A a) {
        WeakReference<RecyclerView> weakReference = a.c;
        if (weakReference != null) {
            RecyclerView recyclerView = weakReference.get();
            while (recyclerView != null) {
                if (recyclerView == a.b) {
                    return;
                }
                Object parent = recyclerView.getParent();
                recyclerView = parent instanceof View ? (View) parent : null;
            }
            a.c = null;
        }
    }

    public final View A(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    public final boolean B(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        ArrayList<p> arrayList = this.p;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            p pVar = arrayList.get(i2);
            if (pVar.b(motionEvent) && action != 3) {
                this.q = pVar;
                return true;
            }
        }
        return false;
    }

    public final void C(int[] iArr) {
        int iE = this.f.e();
        if (iE == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i2 = ReverbSourceControl.DISCONNECT;
        int i3 = Graphics3D.COMMAND_END;
        for (int i4 = 0; i4 < iE; i4++) {
            A aI = I(this.f.d(i4));
            if (!aI.q()) {
                int iB = aI.b();
                if (iB < i2) {
                    i2 = iB;
                }
                if (iB > i3) {
                    i3 = iB;
                }
            }
        }
        iArr[0] = i2;
        iArr[1] = i3;
    }

    public final A E(int i2) {
        A a = null;
        if (this.B) {
            return null;
        }
        int iH = this.f.h();
        for (int i3 = 0; i3 < iH; i3++) {
            A aI = I(this.f.g(i3));
            if (aI != null && !aI.i() && F(aI) == i2) {
                if (!this.f.j(aI.b)) {
                    return aI;
                }
                a = aI;
            }
        }
        return a;
    }

    public final int F(A a) {
        if (a.d(524) || !a.f()) {
            return -1;
        }
        C0084a c0084a = this.e;
        int i2 = a.d;
        ArrayList<C0084a.b> arrayList = c0084a.b;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            C0084a.b bVar = arrayList.get(i3);
            int i4 = bVar.a;
            if (i4 != 1) {
                if (i4 == 2) {
                    int i5 = bVar.b;
                    if (i5 <= i2) {
                        int i6 = bVar.d;
                        if (i5 + i6 > i2) {
                            return -1;
                        }
                        i2 -= i6;
                    } else {
                        continue;
                    }
                } else if (i4 == 8) {
                    int i7 = bVar.b;
                    if (i7 == i2) {
                        i2 = bVar.d;
                    } else {
                        if (i7 < i2) {
                            i2--;
                        }
                        if (bVar.d <= i2) {
                            i2++;
                        }
                    }
                }
            } else if (bVar.b <= i2) {
                i2 += bVar.d;
            }
        }
        return i2;
    }

    public final long G(A a) {
        return this.m.b ? a.f : a.d;
    }

    public final A H(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return I(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    public final Rect J(View view) {
        n nVar = (n) view.getLayoutParams();
        boolean z2 = nVar.c;
        Rect rect = nVar.b;
        if (!z2) {
            return rect;
        }
        x xVar = this.f0;
        if (xVar.g && (nVar.a.l() || nVar.a.g())) {
            return rect;
        }
        rect.set(0, 0, 0, 0);
        ArrayList<l> arrayList = this.o;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            Rect rect2 = this.j;
            rect2.set(0, 0, 0, 0);
            arrayList.get(i2).c(rect2, view, this, xVar);
            rect.left += rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        nVar.c = false;
        return rect;
    }

    public final boolean K() {
        return !this.t || this.B || this.e.g();
    }

    public final boolean L() {
        return this.D > 0;
    }

    public final void M(int i2) {
        if (this.n == null) {
            return;
        }
        setScrollState(2);
        this.n.k0(i2);
        awakenScrollBars();
    }

    public final void N() {
        int iH = this.f.h();
        for (int i2 = 0; i2 < iH; i2++) {
            ((n) this.f.g(i2).getLayoutParams()).c = true;
        }
        ArrayList<A> arrayList = this.c.c;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            n nVar = (n) arrayList.get(i3).b.getLayoutParams();
            if (nVar != null) {
                nVar.c = true;
            }
        }
    }

    public final void O(int i2, int i3, boolean z2) {
        int i4 = i2 + i3;
        int iH = this.f.h();
        for (int i5 = 0; i5 < iH; i5++) {
            A aI = I(this.f.g(i5));
            if (aI != null && !aI.q()) {
                int i6 = aI.d;
                x xVar = this.f0;
                if (i6 >= i4) {
                    aI.m(-i3, z2);
                    xVar.f = true;
                } else if (i6 >= i2) {
                    aI.a(8);
                    aI.m(-i3, z2);
                    aI.d = i2 - 1;
                    xVar.f = true;
                }
            }
        }
        s sVar = this.c;
        ArrayList<A> arrayList = sVar.c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            A a = arrayList.get(size);
            if (a != null) {
                int i7 = a.d;
                if (i7 >= i4) {
                    a.m(-i3, z2);
                } else if (i7 >= i2) {
                    a.a(8);
                    sVar.f(size);
                }
            }
        }
        requestLayout();
    }

    public final void P() {
        this.D++;
    }

    public final void Q(boolean z2) {
        int i2;
        AccessibilityManager accessibilityManager;
        int i3 = this.D - 1;
        this.D = i3;
        if (i3 < 1) {
            this.D = 0;
            if (z2) {
                int i4 = this.y;
                this.y = 0;
                if (i4 != 0 && (accessibilityManager = this.A) != null && accessibilityManager.isEnabled()) {
                    AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                    accessibilityEventObtain.setEventType(2048);
                    if (Build.VERSION.SDK_INT >= 19) {
                        M.b(accessibilityEventObtain, i4);
                    }
                    sendAccessibilityEventUnchecked(accessibilityEventObtain);
                }
                ArrayList arrayList = this.s0;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    A a = (A) arrayList.get(size);
                    if (a.b.getParent() == this && !a.q() && (i2 = a.r) != -1) {
                        Fx.L(a.b, i2);
                        a.r = -1;
                    }
                }
                arrayList.clear();
            }
        }
    }

    public final void R(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.M) {
            int i2 = actionIndex == 0 ? 1 : 0;
            this.M = motionEvent.getPointerId(i2);
            int x2 = (int) (motionEvent.getX(i2) + 0.5f);
            this.Q = x2;
            this.O = x2;
            int y2 = (int) (motionEvent.getY(i2) + 0.5f);
            this.R = y2;
            this.P = y2;
        }
    }

    public final void S() {
        if (this.l0 || !this.r) {
            return;
        }
        Fx.z(this, this.t0);
        this.l0 = true;
    }

    public final void T() {
        boolean z2;
        boolean z3 = false;
        if (this.B) {
            C0084a c0084a = this.e;
            c0084a.k(c0084a.b);
            c0084a.k(c0084a.c);
            c0084a.f = 0;
            if (this.C) {
                this.n.T();
            }
        }
        if (this.K == null || !this.n.w0()) {
            this.e.c();
        } else {
            this.e.j();
        }
        boolean z4 = this.i0 || this.j0;
        boolean z5 = this.t && this.K != null && ((z2 = this.B) || z4 || this.n.f) && (!z2 || this.m.b);
        x xVar = this.f0;
        xVar.j = z5;
        if (z5 && z4 && !this.B && this.K != null && this.n.w0()) {
            z3 = true;
        }
        xVar.k = z3;
    }

    public final void U(boolean z2) {
        this.C = z2 | this.C;
        this.B = true;
        int iH = this.f.h();
        for (int i2 = 0; i2 < iH; i2++) {
            A aI = I(this.f.g(i2));
            if (aI != null && !aI.q()) {
                aI.a(6);
            }
        }
        N();
        s sVar = this.c;
        ArrayList<A> arrayList = sVar.c;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            A a = arrayList.get(i3);
            if (a != null) {
                a.a(6);
                a.a(1024);
            }
        }
        e eVar = RecyclerView.this.m;
        if (eVar == null || !eVar.b) {
            sVar.e();
        }
    }

    public final void V(A a, j.c cVar) {
        a.o(0, 8192);
        boolean z2 = this.f0.h;
        E e2 = this.g;
        if (z2 && a.l() && !a.i() && !a.q()) {
            e2.b.f(G(a), a);
        }
        Ms<A, E.a> ms = e2.a;
        E.a orDefault = ms.getOrDefault(a, null);
        if (orDefault == null) {
            orDefault = E.a.a();
            ms.put(a, orDefault);
        }
        orDefault.b = cVar;
        orDefault.a |= 4;
    }

    public final void W(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        int width = view3.getWidth();
        int height = view3.getHeight();
        Rect rect = this.j;
        rect.set(0, 0, width, height);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof n) {
            n nVar = (n) layoutParams;
            if (!nVar.c) {
                int i2 = rect.left;
                Rect rect2 = nVar.b;
                rect.left = i2 - rect2.left;
                rect.right += rect2.right;
                rect.top -= rect2.top;
                rect.bottom += rect2.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, rect);
            offsetRectIntoDescendantCoords(view, rect);
        }
        this.n.h0(this, view, this.j, !this.t, view2 == null);
    }

    public final void X() {
        VelocityTracker velocityTracker = this.N;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        boolean zIsFinished = false;
        e0(0);
        EdgeEffect edgeEffect = this.G;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.G.isFinished();
        }
        EdgeEffect edgeEffect2 = this.H;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.H.isFinished();
        }
        EdgeEffect edgeEffect3 = this.I;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.I.isFinished();
        }
        EdgeEffect edgeEffect4 = this.J;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.J.isFinished();
        }
        if (zIsFinished) {
            Fx.y(this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:32:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:34:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:35:0x010f A[DONT_INVERT, PHI: r4
      0x010f: PHI (r4v9 boolean) = (r4v7 boolean), (r4v10 boolean) binds: [B:33:0x00f6, B:31:0x00f2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x0111  */
    /* JADX WARN: Code duplicated, block: B:40:0x0119  */
    public final boolean Y(int i2, int i3, MotionEvent motionEvent) {
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z2;
        m();
        e eVar = this.m;
        int[] iArr = this.r0;
        if (eVar != null) {
            iArr[0] = 0;
            iArr[1] = 0;
            Z(iArr, i2, i3);
            int i8 = iArr[0];
            int i9 = iArr[1];
            i5 = i8;
            i4 = i9;
            i6 = i2 - i8;
            i7 = i3 - i9;
        } else {
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
        }
        if (!this.o.isEmpty()) {
            invalidate();
        }
        int[] iArr2 = this.r0;
        iArr2[0] = 0;
        iArr2[1] = 0;
        int i10 = i4;
        s(i5, i4, i6, i7, this.p0, 0, iArr2);
        int i11 = iArr[0];
        int i12 = i6 - i11;
        int i13 = iArr[1];
        int i14 = i7 - i13;
        boolean z3 = (i11 == 0 && i13 == 0) ? false : true;
        int i15 = this.Q;
        int[] iArr3 = this.p0;
        int i16 = iArr3[0];
        this.Q = i15 - i16;
        int i17 = this.R;
        int i18 = iArr3[1];
        this.R = i17 - i18;
        int[] iArr4 = this.q0;
        iArr4[0] = iArr4[0] + i16;
        iArr4[1] = iArr4[1] + i18;
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && !Vi.l(motionEvent, 8194)) {
                float x2 = motionEvent.getX();
                float f2 = i12;
                float y2 = motionEvent.getY();
                float f3 = i14;
                if (f2 < 0.0f) {
                    v();
                    Vc.b(this.G, (-f2) / getWidth(), 1.0f - (y2 / getHeight()));
                } else {
                    if (f2 > 0.0f) {
                        w();
                        Vc.b(this.I, f2 / getWidth(), y2 / getHeight());
                    } else {
                        z2 = false;
                    }
                    if (f3 < 0.0f) {
                        x();
                        Vc.b(this.H, (-f3) / getHeight(), x2 / getWidth());
                    } else if (f3 > 0.0f) {
                        u();
                        Vc.b(this.J, f3 / getHeight(), 1.0f - (x2 / getWidth()));
                    } else if (z2 || f2 != 0.0f || f3 != 0.0f) {
                        Fx.y(this);
                    }
                    z2 = true;
                    if (z2) {
                        Fx.y(this);
                    } else {
                        Fx.y(this);
                    }
                }
                z2 = true;
                if (f3 < 0.0f) {
                    x();
                    Vc.b(this.H, (-f3) / getHeight(), x2 / getWidth());
                } else if (f3 > 0.0f) {
                    u();
                    Vc.b(this.J, f3 / getHeight(), 1.0f - (x2 / getWidth()));
                } else if (z2) {
                    Fx.y(this);
                } else {
                    Fx.y(this);
                }
                z2 = true;
                if (z2) {
                    Fx.y(this);
                } else {
                    Fx.y(this);
                }
            }
            l(i2, i3);
        }
        if (i5 != 0 || i10 != 0) {
            t(i5, i10);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z3 && i5 == 0 && i10 == 0) ? false : true;
    }

    public final void Z(int[] iArr, int i2, int i3) {
        A a;
        c0();
        P();
        C0670qw.a("RV Scroll");
        x xVar = this.f0;
        z(xVar);
        s sVar = this.c;
        int iJ0 = i2 != 0 ? this.n.j0(i2, sVar, xVar) : 0;
        int iL0 = i3 != 0 ? this.n.l0(i3, sVar, xVar) : 0;
        C0670qw.b();
        int iE = this.f.e();
        for (int i4 = 0; i4 < iE; i4++) {
            View viewD = this.f.d(i4);
            A aH = H(viewD);
            if (aH != null && (a = aH.j) != null) {
                int left = viewD.getLeft();
                int top = viewD.getTop();
                View view = a.b;
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
        Q(true);
        d0(false);
        if (iArr != null) {
            iArr[0] = iJ0;
            iArr[1] = iL0;
        }
    }

    public final void a0(int i2) {
        w wVar;
        if (this.w) {
            return;
        }
        setScrollState(0);
        z zVar = this.c0;
        RecyclerView.this.removeCallbacks(zVar);
        zVar.d.abortAnimation();
        m mVar = this.n;
        if (mVar != null && (wVar = mVar.e) != null) {
            wVar.d();
        }
        m mVar2 = this.n;
        if (mVar2 == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            mVar2.k0(i2);
            awakenScrollBars();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList<View> arrayList, int i2, int i3) {
        m mVar = this.n;
        if (mVar != null) {
            mVar.getClass();
        }
        super.addFocusables(arrayList, i2, i3);
    }

    public final void b0(int i2, int i3, boolean z2) {
        m mVar = this.n;
        if (mVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.w) {
            return;
        }
        if (!mVar.d()) {
            i2 = 0;
        }
        if (!this.n.e()) {
            i3 = 0;
        }
        if (i2 == 0 && i3 == 0) {
            return;
        }
        if (z2) {
            int i4 = i2 != 0 ? 1 : 0;
            if (i3 != 0) {
                i4 |= 2;
            }
            getScrollingChildHelper().i(i4, 1);
        }
        this.c0.b(i2, i3, Graphics3D.COMMAND_END, null);
    }

    public final void c0() {
        int i2 = this.u + 1;
        this.u = i2;
        if (i2 != 1 || this.w) {
            return;
        }
        this.v = false;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof n) && this.n.f((n) layoutParams);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        m mVar = this.n;
        if (mVar != null && mVar.d()) {
            return this.n.j(this.f0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        m mVar = this.n;
        if (mVar != null && mVar.d()) {
            return this.n.k(this.f0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        m mVar = this.n;
        if (mVar != null && mVar.d()) {
            return this.n.l(this.f0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        m mVar = this.n;
        if (mVar != null && mVar.e()) {
            return this.n.m(this.f0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        m mVar = this.n;
        if (mVar != null && mVar.e()) {
            return this.n.n(this.f0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        m mVar = this.n;
        if (mVar != null && mVar.e()) {
            return this.n.o(this.f0);
        }
        return 0;
    }

    public final void d0(boolean z2) {
        if (this.u < 1) {
            this.u = 1;
        }
        if (!z2 && !this.w) {
            this.v = false;
        }
        if (this.u == 1) {
            if (z2 && this.v && !this.w && this.n != null && this.m != null) {
                o();
            }
            if (!this.w) {
                this.v = false;
            }
        }
        this.u--;
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f2, float f3, boolean z2) {
        return getScrollingChildHelper().a(f2, f3, z2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f2, float f3) {
        return getScrollingChildHelper().b(f2, f3);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i2, int i3, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(iArr, i2, iArr2, i3, 0);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i2, int i3, int i4, int i5, int[] iArr) {
        return getScrollingChildHelper().e(i2, i3, i4, i5, iArr, 0, null);
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSaveInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        boolean z2;
        super.draw(canvas);
        ArrayList<l> arrayList = this.o;
        int size = arrayList.size();
        boolean z3 = false;
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.get(i2).e(canvas, this);
        }
        EdgeEffect edgeEffect = this.G;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z2 = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.h ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.G;
            z2 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.H;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.h) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.H;
            z2 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.I;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.h ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(-paddingTop, -width);
            EdgeEffect edgeEffect6 = this.I;
            z2 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.J;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.h) {
                canvas.translate(getPaddingRight() + (-getWidth()), getPaddingBottom() + (-getHeight()));
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.J;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z3 = true;
            }
            z2 |= z3;
            canvas.restoreToCount(iSave4);
        }
        if ((z2 || this.K == null || arrayList.size() <= 0 || !this.K.f()) ? z2 : true) {
            Fx.y(this);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j2) {
        return super.drawChild(canvas, view, j2);
    }

    public final void e0(int i2) {
        getScrollingChildHelper().j(i2);
    }

    public final void f(A a) {
        View view = a.b;
        boolean z2 = view.getParent() == this;
        this.c.k(H(view));
        if (a.k()) {
            this.f.b(view, -1, view.getLayoutParams(), true);
            return;
        }
        if (!z2) {
            this.f.a(view, -1, true);
            return;
        }
        C0085b c0085b = this.f;
        int iIndexOfChild = ((androidx.recyclerview.widget.v) c0085b.a).a.indexOfChild(view);
        if (iIndexOfChild >= 0) {
            c0085b.b.h(iIndexOfChild);
            c0085b.i(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i2) {
        View viewO;
        int i3;
        byte b2;
        boolean z2;
        int i4 = i2;
        this.n.getClass();
        boolean z3 = (this.m == null || this.n == null || L() || this.w) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        x xVar = this.f0;
        s sVar = this.c;
        if (z3 && (i4 == 2 || i4 == 1)) {
            boolean zE = this.n.e();
            boolean z4 = A0;
            if (zE) {
                int i5 = i4 == 2 ? 130 : 33;
                z2 = focusFinder.findNextFocus(this, view, i5) == null;
                if (z4) {
                    i4 = i5;
                }
            } else {
                z2 = false;
            }
            if (!z2 && this.n.d()) {
                int i6 = (i4 == 2) ^ (Fx.k(this.n.b) == 1) ? 66 : 17;
                z2 = focusFinder.findNextFocus(this, view, i6) == null;
                if (z4) {
                    i4 = i6;
                }
            }
            if (z2) {
                m();
                if (A(view) == null) {
                    return null;
                }
                c0();
                this.n.O(view, i4, sVar, xVar);
                d0(false);
            }
            viewO = focusFinder.findNextFocus(this, view, i4);
        } else {
            View viewFindNextFocus = focusFinder.findNextFocus(this, view, i4);
            if (viewFindNextFocus == null && z3) {
                m();
                if (A(view) == null) {
                    return null;
                }
                c0();
                viewO = this.n.O(view, i4, sVar, xVar);
                d0(false);
            } else {
                viewO = viewFindNextFocus;
            }
        }
        if (viewO != null && !viewO.hasFocusable()) {
            if (getFocusedChild() == null) {
                return super.focusSearch(view, i4);
            }
            W(viewO, null);
            return view;
        }
        if (viewO != null && viewO != this && A(viewO) != null) {
            if (view == null || A(view) == null) {
                return viewO;
            }
            int width = view.getWidth();
            int height = view.getHeight();
            Rect rect = this.j;
            rect.set(0, 0, width, height);
            int width2 = viewO.getWidth();
            int height2 = viewO.getHeight();
            Rect rect2 = this.k;
            rect2.set(0, 0, width2, height2);
            offsetDescendantRectToMyCoords(view, rect);
            offsetDescendantRectToMyCoords(viewO, rect2);
            int i7 = Fx.k(this.n.b) == 1 ? -1 : 1;
            int i8 = rect.left;
            int i9 = rect2.left;
            if ((i8 < i9 || rect.right <= i9) && rect.right < rect2.right) {
                i3 = 1;
            } else {
                int i10 = rect.right;
                int i11 = rect2.right;
                i3 = ((i10 > i11 || i8 >= i11) && i8 > i9) ? -1 : 0;
            }
            int i12 = rect.top;
            int i13 = rect2.top;
            if ((i12 < i13 || rect.bottom <= i13) && rect.bottom < rect2.bottom) {
                b2 = 1;
            } else {
                int i14 = rect.bottom;
                int i15 = rect2.bottom;
                b2 = ((i14 > i15 || i12 >= i15) && i12 > i13) ? (byte) -1 : (byte) 0;
            }
            if (i4 != 1) {
                if (i4 != 2) {
                    if (i4 != 17) {
                        if (i4 != 33) {
                            if (i4 != 66) {
                                if (i4 != 130) {
                                    throw new IllegalArgumentException("Invalid direction: " + i4 + y());
                                }
                                if (b2 > 0) {
                                    return viewO;
                                }
                            } else if (i3 > 0) {
                                return viewO;
                            }
                        } else if (b2 < 0) {
                            return viewO;
                        }
                    } else if (i3 < 0) {
                        return viewO;
                    }
                } else {
                    if (b2 > 0) {
                        return viewO;
                    }
                    if (b2 == 0 && i3 * i7 >= 0) {
                        return viewO;
                    }
                }
            } else {
                if (b2 < 0) {
                    return viewO;
                }
                if (b2 == 0 && i3 * i7 <= 0) {
                    return viewO;
                }
            }
        }
        return super.focusSearch(view, i4);
    }

    public final void g(l lVar) {
        m mVar = this.n;
        if (mVar != null) {
            mVar.c("Cannot add item decoration during a scroll  or layout");
        }
        ArrayList<l> arrayList = this.o;
        if (arrayList.isEmpty()) {
            setWillNotDraw(false);
        }
        arrayList.add(lVar);
        N();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        m mVar = this.n;
        if (mVar != null) {
            return mVar.r();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + y());
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        m mVar = this.n;
        if (mVar != null) {
            return mVar.s(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + y());
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public e getAdapter() {
        return this.m;
    }

    @Override // android.view.View
    public int getBaseline() {
        m mVar = this.n;
        if (mVar == null) {
            return super.getBaseline();
        }
        mVar.getClass();
        return -1;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i2, int i3) {
        return super.getChildDrawingOrder(i2, i3);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.h;
    }

    public androidx.recyclerview.widget.x getCompatAccessibilityDelegate() {
        return this.m0;
    }

    public i getEdgeEffectFactory() {
        return this.F;
    }

    public j getItemAnimator() {
        return this.K;
    }

    public int getItemDecorationCount() {
        return this.o.size();
    }

    public m getLayoutManager() {
        return this.n;
    }

    public int getMaxFlingVelocity() {
        return this.V;
    }

    public int getMinFlingVelocity() {
        return this.U;
    }

    public long getNanoTime() {
        if (z0) {
            return System.nanoTime();
        }
        return 0L;
    }

    public o getOnFlingListener() {
        return this.T;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.b0;
    }

    public r getRecycledViewPool() {
        return this.c.c();
    }

    public int getScrollState() {
        return this.L;
    }

    public final void h(q qVar) {
        if (this.h0 == null) {
            this.h0 = new ArrayList();
        }
        this.h0.add(qVar);
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().g(0);
    }

    public final void i(String str) {
        if (L()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + y());
        }
        if (this.E > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException("" + y()));
        }
    }

    @Override // android.view.View
    public final boolean isAttachedToWindow() {
        return this.r;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.w;
    }

    @Override // android.view.View, defpackage.Nm
    public final boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().d;
    }

    public final void k() {
        int iH = this.f.h();
        for (int i2 = 0; i2 < iH; i2++) {
            A aI = I(this.f.g(i2));
            if (!aI.q()) {
                aI.e = -1;
                aI.h = -1;
            }
        }
        s sVar = this.c;
        ArrayList<A> arrayList = sVar.c;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            A a = arrayList.get(i3);
            a.e = -1;
            a.h = -1;
        }
        ArrayList<A> arrayList2 = sVar.a;
        int size2 = arrayList2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            A a2 = arrayList2.get(i4);
            a2.e = -1;
            a2.h = -1;
        }
        ArrayList<A> arrayList3 = sVar.b;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i5 = 0; i5 < size3; i5++) {
                A a3 = sVar.b.get(i5);
                a3.e = -1;
                a3.h = -1;
            }
        }
    }

    public final void l(int i2, int i3) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.G;
        if (edgeEffect == null || edgeEffect.isFinished() || i2 <= 0) {
            zIsFinished = false;
        } else {
            this.G.onRelease();
            zIsFinished = this.G.isFinished();
        }
        EdgeEffect edgeEffect2 = this.I;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i2 < 0) {
            this.I.onRelease();
            zIsFinished |= this.I.isFinished();
        }
        EdgeEffect edgeEffect3 = this.H;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i3 > 0) {
            this.H.onRelease();
            zIsFinished |= this.H.isFinished();
        }
        EdgeEffect edgeEffect4 = this.J;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i3 < 0) {
            this.J.onRelease();
            zIsFinished |= this.J.isFinished();
        }
        if (zIsFinished) {
            Fx.y(this);
        }
    }

    public final void m() {
        if (!this.t || this.B) {
            C0670qw.a("RV FullInvalidate");
            o();
            C0670qw.b();
            return;
        }
        if (this.e.g()) {
            C0084a c0084a = this.e;
            int i2 = c0084a.f;
            if ((i2 & 4) == 0 || (i2 & 11) != 0) {
                if (c0084a.g()) {
                    C0670qw.a("RV FullInvalidate");
                    o();
                    C0670qw.b();
                    return;
                }
                return;
            }
            C0670qw.a("RV PartialInvalidate");
            c0();
            P();
            this.e.j();
            if (!this.v) {
                int iE = this.f.e();
                for (int i3 = 0; i3 < iE; i3++) {
                    A aI = I(this.f.d(i3));
                    if (aI != null && !aI.q() && aI.l()) {
                        o();
                    }
                }
                this.e.b();
            }
            d0(true);
            Q(true);
            C0670qw.b();
        }
    }

    public final void n(int i2, int i3) {
        setMeasuredDimension(m.g(i2, getPaddingRight() + getPaddingLeft(), Fx.m(this)), m.g(i3, getPaddingBottom() + getPaddingTop(), Fx.l(this)));
    }

    /* JADX WARN: Code duplicated, block: B:164:0x0333  */
    /* JADX WARN: Code duplicated, block: B:166:0x0339  */
    /* JADX WARN: Code duplicated, block: B:183:0x0377  */
    /* JADX WARN: Code duplicated, block: B:185:0x037a  */
    /* JADX WARN: Code duplicated, block: B:187:0x0386  */
    /* JADX WARN: Code duplicated, block: B:191:0x038f  */
    /* JADX WARN: Code duplicated, block: B:193:0x0397  */
    /* JADX WARN: Code duplicated, block: B:196:0x039c  */
    /* JADX WARN: Code duplicated, block: B:199:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:202:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:205:0x03b5 A[LOOP:4: B:198:0x03a2->B:205:0x03b5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:208:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:211:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:214:0x03d0 A[LOOP:5: B:207:0x03be->B:214:0x03d0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:216:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:218:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:246:0x03b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:247:0x03b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:248:0x03b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:249:0x03d3 A[EDGE_INSN: B:249:0x03d3->B:215:0x03d3 BREAK  A[LOOP:5: B:207:0x03be->B:214:0x03d0], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:250:0x038d A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [androidx.recyclerview.widget.RecyclerView$A] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void o() {
        long j2;
        ?? r10;
        int i2;
        int iB;
        int i3;
        int iMin;
        A aE;
        View view;
        A aE2;
        View view2;
        int i4;
        View viewFindViewById;
        ArrayList arrayList;
        boolean z2;
        j.c cVar;
        int i5;
        boolean zG;
        if (this.m == null) {
            Log.e("RecyclerView", "No adapter attached; skipping layout");
            return;
        }
        if (this.n == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        x xVar = this.f0;
        xVar.i = false;
        if (xVar.d == 1) {
            p();
            this.n.m0(this);
            q();
        } else {
            C0084a c0084a = this.e;
            if ((c0084a.c.isEmpty() || c0084a.b.isEmpty()) && this.n.n == getWidth() && this.n.o == getHeight()) {
                this.n.m0(this);
            } else {
                this.n.m0(this);
                q();
            }
        }
        xVar.a(4);
        c0();
        P();
        xVar.d = 1;
        boolean z3 = xVar.j;
        View view3 = null;
        Long l2 = null;
        s sVar = this.c;
        E e2 = this.g;
        if (z3) {
            int iE = this.f.e() - 1;
            while (iE >= 0) {
                A aI = I(this.f.d(iE));
                if (!aI.q()) {
                    long jG = G(aI);
                    this.K.getClass();
                    j.c cVar2 = new j.c();
                    cVar2.a(aI);
                    A a = (A) e2.b.e(jG, l2);
                    if (a == null || a.q()) {
                        e2.a(aI, cVar2);
                    } else {
                        Ms<A, E.a> ms = e2.a;
                        E.a orDefault = ms.getOrDefault(a, l2);
                        boolean z4 = (orDefault == null || (orDefault.a & 1) == 0) ? false : true;
                        E.a orDefault2 = ms.getOrDefault(aI, l2);
                        boolean z5 = (orDefault2 == null || (orDefault2.a & 1) == 0) ? false : true;
                        if (z4 && a == aI) {
                            e2.a(aI, cVar2);
                        } else {
                            j.c cVarB = e2.b(a, 4);
                            e2.a(aI, cVar2);
                            j.c cVarB2 = e2.b(aI, 8);
                            if (cVarB == null) {
                                int iE2 = this.f.e();
                                for (int i6 = 0; i6 < iE2; i6++) {
                                    A aI2 = I(this.f.d(i6));
                                    if (aI2 != aI && G(aI2) == jG) {
                                        e eVar = this.m;
                                        if (eVar == null || !eVar.b) {
                                            throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + aI2 + " \n View Holder 2:" + aI + y());
                                        }
                                        throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + aI2 + " \n View Holder 2:" + aI + y());
                                    }
                                }
                                Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + a + " cannot be found but it is necessary for " + aI + y());
                            } else {
                                a.p(false);
                                if (z4) {
                                    f(a);
                                }
                                if (a != aI) {
                                    if (z5) {
                                        f(aI);
                                    }
                                    a.i = aI;
                                    f(a);
                                    sVar.k(a);
                                    aI.p(false);
                                    aI.j = a;
                                }
                                if (this.K.a(a, aI, cVarB, cVarB2)) {
                                    S();
                                }
                            }
                        }
                    }
                }
                iE--;
                l2 = null;
            }
            Ms<A, E.a> ms2 = e2.a;
            for (int i7 = ms2.d - 1; i7 >= 0; i7--) {
                A aJ = ms2.j(i7);
                E.a aVarK = ms2.k(i7);
                int i8 = aVarK.a;
                int i9 = i8 & 3;
                d dVar = this.u0;
                if (i9 == 3) {
                    RecyclerView recyclerView = RecyclerView.this;
                    recyclerView.n.e0(aJ.b, recyclerView.c);
                } else if ((i8 & 1) != 0) {
                    j.c cVar3 = aVarK.b;
                    if (cVar3 == null) {
                        RecyclerView recyclerView2 = RecyclerView.this;
                        recyclerView2.n.e0(aJ.b, recyclerView2.c);
                    } else {
                        dVar.b(aJ, cVar3, aVarK.c);
                    }
                } else if ((i8 & 14) == 14) {
                    dVar.a(aJ, aVarK.b, aVarK.c);
                } else {
                    if ((i8 & 12) == 12) {
                        j.c cVar4 = aVarK.b;
                        j.c cVar5 = aVarK.c;
                        dVar.getClass();
                        aJ.p(false);
                        RecyclerView recyclerView3 = RecyclerView.this;
                        if (!recyclerView3.B) {
                            androidx.recyclerview.widget.z zVar = (androidx.recyclerview.widget.z) recyclerView3.K;
                            zVar.getClass();
                            int i10 = cVar4.a;
                            int i11 = cVar5.a;
                            if (i10 == i11 && cVar4.b == cVar5.b) {
                                zVar.c(aJ);
                                zG = false;
                            } else {
                                zG = zVar.g(aJ, i10, cVar4.b, i11, cVar5.b);
                            }
                            if (zG) {
                                recyclerView3.S();
                            }
                        } else if (recyclerView3.K.a(aJ, aJ, cVar4, cVar5)) {
                            recyclerView3.S();
                        }
                    } else {
                        if ((i8 & 4) != 0) {
                            cVar = null;
                            dVar.b(aJ, aVarK.b, null);
                        } else {
                            cVar = null;
                            if ((i8 & 8) != 0) {
                                dVar.a(aJ, aVarK.b, aVarK.c);
                            }
                        }
                        i5 = 0;
                    }
                    aVarK.a = i5;
                    aVarK.b = cVar;
                    aVarK.c = cVar;
                    E.a.d.l(aVarK);
                }
                i5 = 0;
                cVar = null;
                aVarK.a = i5;
                aVarK.b = cVar;
                aVarK.c = cVar;
                E.a.d.l(aVarK);
            }
            view3 = null;
        }
        this.n.d0(sVar);
        xVar.b = xVar.e;
        this.B = false;
        this.C = false;
        xVar.j = false;
        xVar.k = false;
        this.n.f = false;
        ArrayList<A> arrayList2 = sVar.b;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        m mVar = this.n;
        if (mVar.k) {
            mVar.j = 0;
            mVar.k = false;
            sVar.l();
        }
        this.n.Y(xVar);
        Q(true);
        d0(false);
        e2.a.clear();
        e2.b.b();
        int[] iArr = this.n0;
        int i12 = iArr[0];
        int i13 = iArr[1];
        C(iArr);
        if ((iArr[0] == i12 && iArr[1] == i13) ? false : true) {
            t(0, 0);
        }
        if (this.b0 && this.m != null && hasFocus() && getDescendantFocusability() != 393216 && (getDescendantFocusability() != 131072 || !isFocused())) {
            if (isFocused()) {
                j2 = xVar.m;
                if (j2 == -1) {
                    r10 = view3;
                } else {
                    r10 = view3;
                }
                if (r10 != 0) {
                    arrayList = this.f.c;
                    view = r10.b;
                    if (!arrayList.contains(view)) {
                        if (this.f.e() > 0) {
                            i2 = xVar.l;
                            if (i2 == -1) {
                                i2 = 0;
                            }
                            iB = xVar.b();
                            i3 = i2;
                            while (true) {
                                if (i3 >= iB) {
                                    aE2 = E(i3);
                                    if (aE2 == null) {
                                        view2 = aE2.b;
                                        if (view2.hasFocusable()) {
                                            view3 = view2;
                                        } else {
                                            i3++;
                                        }
                                    }
                                }
                                for (iMin = Math.min(iB, i2) - 1; iMin >= 0; iMin--) {
                                    aE = E(iMin);
                                    if (aE == null) {
                                        break;
                                        break;
                                    }
                                    view = aE.b;
                                    if (view.hasFocusable()) {
                                        view3 = view;
                                        break;
                                    }
                                }
                            }
                        }
                    } else if (this.f.e() > 0) {
                        i2 = xVar.l;
                        if (i2 == -1) {
                            i2 = 0;
                        }
                        iB = xVar.b();
                        i3 = i2;
                        while (true) {
                            if (i3 >= iB) {
                                aE2 = E(i3);
                                if (aE2 == null) {
                                    view2 = aE2.b;
                                    if (view2.hasFocusable()) {
                                        view3 = view2;
                                    } else {
                                        i3++;
                                    }
                                }
                            }
                            while (iMin >= 0) {
                                aE = E(iMin);
                                if (aE == null) {
                                    break;
                                    break;
                                }
                                view = aE.b;
                                if (view.hasFocusable()) {
                                    view3 = view;
                                    break;
                                }
                            }
                        }
                    }
                } else if (this.f.e() > 0) {
                    i2 = xVar.l;
                    if (i2 == -1) {
                        i2 = 0;
                    }
                    iB = xVar.b();
                    i3 = i2;
                    while (true) {
                        if (i3 >= iB) {
                            aE2 = E(i3);
                            if (aE2 == null) {
                                view2 = aE2.b;
                                if (view2.hasFocusable()) {
                                    view3 = view2;
                                } else {
                                    i3++;
                                }
                            }
                        }
                        while (iMin >= 0) {
                            aE = E(iMin);
                            if (aE == null) {
                                break;
                                break;
                            }
                            view = aE.b;
                            if (view.hasFocusable()) {
                                view3 = view;
                                break;
                            }
                        }
                    }
                }
                if (view3 != null) {
                    i4 = xVar.n;
                    if (i4 != -1) {
                        view3 = viewFindViewById;
                    }
                    view3.requestFocus();
                }
            } else {
                View focusedChild = getFocusedChild();
                if (!B0 || (focusedChild.getParent() != null && focusedChild.hasFocus())) {
                    if (this.f.c.contains(focusedChild)) {
                        j2 = xVar.m;
                        if (j2 == -1 && (z2 = this.m.b) && z2) {
                            int iH = this.f.h();
                            r10 = view3;
                            int i14 = 0;
                            while (i14 < iH) {
                                A aI3 = I(this.f.g(i14));
                                if (aI3 != null && !aI3.i() && aI3.f == j2) {
                                    if (!this.f.c.contains(aI3.b)) {
                                        r10 = aI3;
                                        break;
                                    }
                                    r10 = aI3;
                                }
                                i14++;
                                r10 = r10;
                            }
                        } else {
                            r10 = view3;
                        }
                        if (r10 != 0) {
                            arrayList = this.f.c;
                            view = r10.b;
                            if (!arrayList.contains(view) && view.hasFocusable()) {
                                view3 = view;
                                break;
                            }
                            if (this.f.e() > 0) {
                                i2 = xVar.l;
                                if (i2 == -1) {
                                    i2 = 0;
                                }
                                iB = xVar.b();
                                i3 = i2;
                                while (true) {
                                    if (i3 >= iB) {
                                        aE2 = E(i3);
                                        if (aE2 == null) {
                                            view2 = aE2.b;
                                            if (view2.hasFocusable()) {
                                                view3 = view2;
                                            } else {
                                                i3++;
                                            }
                                        }
                                    }
                                    while (iMin >= 0) {
                                        aE = E(iMin);
                                        if (aE == null) {
                                            break;
                                        }
                                        view = aE.b;
                                        if (view.hasFocusable()) {
                                            view3 = view;
                                            break;
                                        }
                                    }
                                }
                            }
                        } else if (this.f.e() > 0) {
                            i2 = xVar.l;
                            if (i2 == -1) {
                                i2 = 0;
                            }
                            iB = xVar.b();
                            i3 = i2;
                            while (true) {
                                if (i3 >= iB) {
                                    aE2 = E(i3);
                                    if (aE2 == null) {
                                        view2 = aE2.b;
                                        if (view2.hasFocusable()) {
                                            view3 = view2;
                                        } else {
                                            i3++;
                                        }
                                    }
                                }
                                while (iMin >= 0) {
                                    aE = E(iMin);
                                    if (aE == null) {
                                        break;
                                        break;
                                    }
                                    view = aE.b;
                                    if (view.hasFocusable()) {
                                        view3 = view;
                                        break;
                                    }
                                }
                            }
                        }
                        if (view3 != null) {
                            i4 = xVar.n;
                            if (i4 != -1 && (viewFindViewById = view3.findViewById(i4)) != null && viewFindViewById.isFocusable()) {
                                view3 = viewFindViewById;
                            }
                            view3.requestFocus();
                        }
                    }
                } else if (this.f.e() == 0) {
                    requestFocus();
                } else {
                    j2 = xVar.m;
                    if (j2 == -1) {
                        r10 = view3;
                    } else {
                        r10 = view3;
                    }
                    if (r10 != 0) {
                        arrayList = this.f.c;
                        view = r10.b;
                        if (!arrayList.contains(view)) {
                            if (this.f.e() > 0) {
                                i2 = xVar.l;
                                if (i2 == -1) {
                                    i2 = 0;
                                }
                                iB = xVar.b();
                                i3 = i2;
                                while (true) {
                                    if (i3 >= iB) {
                                        aE2 = E(i3);
                                        if (aE2 == null) {
                                            view2 = aE2.b;
                                            if (view2.hasFocusable()) {
                                                view3 = view2;
                                            } else {
                                                i3++;
                                            }
                                        }
                                    }
                                    while (iMin >= 0) {
                                        aE = E(iMin);
                                        if (aE == null) {
                                            break;
                                            break;
                                        }
                                        view = aE.b;
                                        if (view.hasFocusable()) {
                                            view3 = view;
                                            break;
                                        }
                                    }
                                }
                            }
                        } else if (this.f.e() > 0) {
                            i2 = xVar.l;
                            if (i2 == -1) {
                                i2 = 0;
                            }
                            iB = xVar.b();
                            i3 = i2;
                            while (true) {
                                if (i3 >= iB) {
                                    aE2 = E(i3);
                                    if (aE2 == null) {
                                        view2 = aE2.b;
                                        if (view2.hasFocusable()) {
                                            view3 = view2;
                                        } else {
                                            i3++;
                                        }
                                    }
                                }
                                while (iMin >= 0) {
                                    aE = E(iMin);
                                    if (aE == null) {
                                        break;
                                        break;
                                    }
                                    view = aE.b;
                                    if (view.hasFocusable()) {
                                        view3 = view;
                                        break;
                                    }
                                }
                            }
                        }
                    } else if (this.f.e() > 0) {
                        i2 = xVar.l;
                        if (i2 == -1) {
                            i2 = 0;
                        }
                        iB = xVar.b();
                        i3 = i2;
                        while (true) {
                            if (i3 >= iB) {
                                aE2 = E(i3);
                                if (aE2 == null) {
                                    view2 = aE2.b;
                                    if (view2.hasFocusable()) {
                                        view3 = view2;
                                    } else {
                                        i3++;
                                    }
                                }
                            }
                            while (iMin >= 0) {
                                aE = E(iMin);
                                if (aE == null) {
                                    break;
                                    break;
                                }
                                view = aE.b;
                                if (view.hasFocusable()) {
                                    view3 = view;
                                    break;
                                }
                            }
                        }
                    }
                    if (view3 != null) {
                        i4 = xVar.n;
                        if (i4 != -1) {
                            view3 = viewFindViewById;
                        }
                        view3.requestFocus();
                    }
                }
            }
        }
        xVar.m = -1L;
        xVar.l = -1;
        xVar.n = -1;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006f  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        Display defaultDisplay;
        float refreshRate;
        super.onAttachedToWindow();
        this.D = 0;
        this.r = true;
        this.t = this.t && !isLayoutRequested();
        m mVar = this.n;
        if (mVar != null) {
            mVar.g = true;
        }
        this.l0 = false;
        if (z0) {
            ThreadLocal<androidx.recyclerview.widget.m> threadLocal = androidx.recyclerview.widget.m.f;
            androidx.recyclerview.widget.m mVar2 = threadLocal.get();
            this.d0 = mVar2;
            if (mVar2 == null) {
                this.d0 = new androidx.recyclerview.widget.m();
                if (Build.VERSION.SDK_INT >= 17) {
                    AtomicInteger atomicInteger = Fx.a;
                    defaultDisplay = Fx.e.b(this);
                } else {
                    defaultDisplay = Fx.s(this) ? ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay() : null;
                }
                if (isInEditMode() || defaultDisplay == null) {
                    refreshRate = 60.0f;
                } else {
                    refreshRate = defaultDisplay.getRefreshRate();
                    if (refreshRate < 30.0f) {
                        refreshRate = 60.0f;
                    }
                }
                androidx.recyclerview.widget.m mVar3 = this.d0;
                mVar3.d = (long) (1.0E9f / refreshRate);
                threadLocal.set(mVar3);
            }
            this.d0.b.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        androidx.recyclerview.widget.m mVar;
        w wVar;
        super.onDetachedFromWindow();
        j jVar = this.K;
        if (jVar != null) {
            jVar.e();
        }
        setScrollState(0);
        z zVar = this.c0;
        RecyclerView.this.removeCallbacks(zVar);
        zVar.d.abortAnimation();
        m mVar2 = this.n;
        if (mVar2 != null && (wVar = mVar2.e) != null) {
            wVar.d();
        }
        this.r = false;
        m mVar3 = this.n;
        if (mVar3 != null) {
            mVar3.g = false;
            mVar3.N(this);
        }
        this.s0.clear();
        removeCallbacks(this.t0);
        this.g.getClass();
        while (E.a.d.a() != null) {
        }
        if (!z0 || (mVar = this.d0) == null) {
            return;
        }
        mVar.b.remove(this);
        this.d0 = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList<l> arrayList = this.o;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.get(i2).d(canvas, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0062  */
    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f2;
        float axisValue;
        if (this.n != null && !this.w && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f2 = this.n.e() ? -motionEvent.getAxisValue(9) : 0.0f;
                axisValue = this.n.d() ? motionEvent.getAxisValue(10) : 0.0f;
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                float axisValue2 = motionEvent.getAxisValue(26);
                if (this.n.e()) {
                    f2 = -axisValue2;
                } else if (this.n.d()) {
                    axisValue = axisValue2;
                    f2 = 0.0f;
                } else {
                    f2 = 0.0f;
                }
            } else {
                f2 = 0.0f;
            }
            if (f2 != 0.0f || axisValue != 0.0f) {
                Y((int) (axisValue * this.W), (int) (f2 * this.a0), motionEvent);
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z2;
        if (this.w) {
            return false;
        }
        this.q = null;
        if (B(motionEvent)) {
            X();
            setScrollState(0);
            return true;
        }
        m mVar = this.n;
        if (mVar == null) {
            return false;
        }
        boolean zD = mVar.d();
        boolean zE = this.n.e();
        if (this.N == null) {
            this.N = VelocityTracker.obtain();
        }
        this.N.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.x) {
                this.x = false;
            }
            this.M = motionEvent.getPointerId(0);
            int x2 = (int) (motionEvent.getX() + 0.5f);
            this.Q = x2;
            this.O = x2;
            int y2 = (int) (motionEvent.getY() + 0.5f);
            this.R = y2;
            this.P = y2;
            if (this.L == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                e0(1);
            }
            int[] iArr = this.q0;
            iArr[1] = 0;
            iArr[0] = 0;
            int i2 = zD;
            if (zE) {
                i2 = (zD ? 1 : 0) | 2;
            }
            getScrollingChildHelper().i(i2, 0);
        } else if (actionMasked == 1) {
            this.N.clear();
            e0(0);
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.M);
            if (iFindPointerIndex < 0) {
                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.M + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x3 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int y3 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            if (this.L != 1) {
                int i3 = x3 - this.O;
                int i4 = y3 - this.P;
                if (!zD || Math.abs(i3) <= this.S) {
                    z2 = false;
                } else {
                    this.Q = x3;
                    z2 = true;
                }
                if (zE && Math.abs(i4) > this.S) {
                    this.R = y3;
                    z2 = true;
                }
                if (z2) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            X();
            setScrollState(0);
        } else if (actionMasked == 5) {
            this.M = motionEvent.getPointerId(actionIndex);
            int x4 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.Q = x4;
            this.O = x4;
            int y4 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.R = y4;
            this.P = y4;
        } else if (actionMasked == 6) {
            R(motionEvent);
        }
        return this.L == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        C0670qw.a("RV OnLayout");
        o();
        C0670qw.b();
        this.t = true;
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        m mVar = this.n;
        if (mVar == null) {
            n(i2, i3);
            return;
        }
        boolean zI = mVar.I();
        x xVar = this.f0;
        if (zI) {
            int mode = View.MeasureSpec.getMode(i2);
            int mode2 = View.MeasureSpec.getMode(i3);
            this.n.b.n(i2, i3);
            if ((mode == 1073741824 && mode2 == 1073741824) || this.m == null) {
                return;
            }
            if (xVar.d == 1) {
                p();
            }
            this.n.n0(i2, i3);
            xVar.i = true;
            q();
            this.n.p0(i2, i3);
            if (this.n.s0()) {
                this.n.n0(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                xVar.i = true;
                q();
                this.n.p0(i2, i3);
                return;
            }
            return;
        }
        if (this.s) {
            this.n.b.n(i2, i3);
            return;
        }
        if (this.z) {
            c0();
            P();
            T();
            Q(true);
            if (xVar.k) {
                xVar.g = true;
            } else {
                this.e.c();
                xVar.g = false;
            }
            this.z = false;
            d0(false);
        } else if (xVar.k) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        e eVar = this.m;
        if (eVar != null) {
            xVar.e = eVar.a();
        } else {
            xVar.e = 0;
        }
        c0();
        this.n.b.n(i2, i3);
        d0(false);
        xVar.g = false;
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i2, Rect rect) {
        if (L()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i2, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof v)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        v vVar = (v) parcelable;
        this.d = vVar;
        super.onRestoreInstanceState(vVar.b);
        m mVar = this.n;
        if (mVar == null || (parcelable2 = this.d.d) == null) {
            return;
        }
        mVar.Z(parcelable2);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        v vVar = new v(super.onSaveInstanceState());
        v vVar2 = this.d;
        if (vVar2 != null) {
            vVar.d = vVar2.d;
        } else {
            m mVar = this.n;
            if (mVar != null) {
                vVar.d = mVar.a0();
            } else {
                vVar.d = null;
            }
        }
        return vVar;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (i2 == i4 && i3 == i5) {
            return;
        }
        this.J = null;
        this.H = null;
        this.I = null;
        this.G = null;
    }

    /* JADX WARN: Code duplicated, block: B:153:0x0261  */
    /* JADX WARN: Code duplicated, block: B:215:0x031e  */
    /* JADX WARN: Code duplicated, block: B:217:0x0322 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:218:0x0324  */
    /* JADX WARN: Code duplicated, block: B:221:0x0354  */
    /* JADX WARN: Code duplicated, block: B:223:0x0376  */
    /* JADX WARN: Code duplicated, block: B:56:0x00fe A[PHI: r0
      0x00fe: PHI (r0v57 int) = (r0v44 int), (r0v61 int) binds: [B:50:0x00e7, B:54:0x00fa] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v6 */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zB;
        RecyclerView recyclerView;
        int i2;
        MotionEvent motionEvent2;
        MotionEvent motionEvent3;
        RecyclerView recyclerView2;
        z zVar;
        RecyclerView recyclerView3;
        Interpolator interpolator;
        c cVar;
        int minFlingVelocity;
        boolean z2;
        androidx.recyclerview.widget.s sVarE;
        int iE;
        PointF pointFA;
        boolean z3;
        if (this.w || this.x) {
            return false;
        }
        p pVar = this.q;
        if (pVar == null) {
            zB = motionEvent.getAction() == 0 ? false : B(motionEvent);
        } else {
            pVar.a(motionEvent);
            int action = motionEvent.getAction();
            if (action == 3 || action == 1) {
                this.q = null;
            }
            zB = true;
        }
        if (zB) {
            X();
            setScrollState(0);
            return true;
        }
        m mVar = this.n;
        if (mVar == null) {
            return false;
        }
        boolean zD = mVar.d();
        boolean zE = this.n.e();
        if (this.N == null) {
            this.N = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        int[] iArr = this.q0;
        if (actionMasked == 0) {
            iArr[1] = 0;
            iArr[0] = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(iArr[0], iArr[1]);
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.M);
                    if (iFindPointerIndex < 0) {
                        Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.M + " not found. Did any MotionEvents get skipped?");
                        return false;
                    }
                    int x2 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                    int y2 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                    int iMax = this.Q - x2;
                    int iMax2 = this.R - y2;
                    if (this.L != 1) {
                        if (zD) {
                            iMax = iMax > 0 ? Math.max(0, iMax - this.S) : Math.min(0, iMax + this.S);
                            if (iMax != 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                        } else {
                            z3 = false;
                        }
                        if (zE) {
                            iMax2 = iMax2 > 0 ? Math.max(0, iMax2 - this.S) : Math.min(0, iMax2 + this.S);
                            if (iMax2 != 0) {
                                z3 = true;
                            }
                        }
                        if (z3) {
                            setScrollState(1);
                        }
                    }
                    int i3 = iMax;
                    int i4 = iMax2;
                    if (this.L == 1) {
                        int[] iArr2 = this.r0;
                        iArr2[0] = 0;
                        iArr2[1] = 0;
                        boolean zR = r(iArr2, zD ? i3 : 0, this.p0, zE ? i4 : 0, 0);
                        int[] iArr3 = this.p0;
                        if (zR) {
                            i3 -= iArr2[0];
                            i4 -= iArr2[1];
                            iArr[0] = iArr[0] + iArr3[0];
                            iArr[1] = iArr[1] + iArr3[1];
                            getParent().requestDisallowInterceptTouchEvent(true);
                        }
                        int i5 = i3;
                        int i6 = i4;
                        this.Q = x2 - iArr3[0];
                        this.R = y2 - iArr3[1];
                        if (Y(zD ? i5 : 0, zE ? i6 : 0, motionEvent)) {
                            getParent().requestDisallowInterceptTouchEvent(true);
                        }
                        androidx.recyclerview.widget.m mVar2 = this.d0;
                        if (mVar2 != null && (i5 != 0 || i6 != 0)) {
                            mVar2.a(this, i5, i6);
                        }
                    }
                } else if (actionMasked == 3) {
                    X();
                    setScrollState(0);
                } else if (actionMasked == 5) {
                    this.M = motionEvent.getPointerId(actionIndex);
                    int x3 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                    this.Q = x3;
                    this.O = x3;
                    int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                    this.R = y3;
                    this.P = y3;
                } else if (actionMasked == 6) {
                    R(motionEvent);
                }
                recyclerView = this;
            } else {
                this.N.addMovement(motionEventObtain);
                VelocityTracker velocityTracker = this.N;
                int i7 = this.V;
                velocityTracker.computeCurrentVelocity(1000, i7);
                float f2 = zD ? -this.N.getXVelocity(this.M) : 0.0f;
                float f3 = zE ? -this.N.getYVelocity(this.M) : 0.0f;
                if (f2 == 0.0f && f3 == 0.0f) {
                    recyclerView2 = this;
                    motionEvent3 = motionEventObtain;
                    recyclerView2.setScrollState(0);
                } else {
                    int i8 = (int) f2;
                    int i9 = (int) f3;
                    m mVar3 = this.n;
                    if (mVar3 == null) {
                        Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                    } else if (!this.w) {
                        int iD = mVar3.d();
                        boolean zE2 = this.n.e();
                        int i10 = this.U;
                        if (iD == 0 || Math.abs(i8) < i10) {
                            i8 = 0;
                        }
                        if (!zE2 || Math.abs(i9) < i10) {
                            i9 = 0;
                        }
                        if (i8 != 0 || i9 != 0) {
                            float f4 = i8;
                            float f5 = i9;
                            if (!dispatchNestedPreFling(f4, f5)) {
                                boolean z4 = iD != 0 || zE2;
                                dispatchNestedFling(f4, f5, z4);
                                o oVar = this.T;
                                if (oVar != null) {
                                    androidx.recyclerview.widget.A a = (androidx.recyclerview.widget.A) oVar;
                                    m layoutManager = a.a.getLayoutManager();
                                    if (layoutManager == 0 || a.a.getAdapter() == null || ((Math.abs(i9) <= (minFlingVelocity = a.a.getMinFlingVelocity()) && Math.abs(i8) <= minFlingVelocity) || !((z2 = layoutManager instanceof w.b)))) {
                                        motionEvent3 = motionEventObtain;
                                        if (z4) {
                                            if (zE2) {
                                                iD = (iD == true ? 1 : 0) | 2;
                                            }
                                            getScrollingChildHelper().i(iD, 1);
                                            int i11 = -i7;
                                            int iMax3 = Math.max(i11, Math.min(i8, i7));
                                            int iMax4 = Math.max(i11, Math.min(i9, i7));
                                            zVar = this.c0;
                                            recyclerView3 = RecyclerView.this;
                                            recyclerView3.setScrollState(2);
                                            zVar.c = 0;
                                            zVar.b = 0;
                                            interpolator = zVar.e;
                                            cVar = D0;
                                            if (interpolator != cVar) {
                                                zVar.e = cVar;
                                                zVar.d = new OverScroller(recyclerView3.getContext(), cVar);
                                            }
                                            zVar.d.fling(0, 0, iMax3, iMax4, Graphics3D.COMMAND_END, ReverbSourceControl.DISCONNECT, Graphics3D.COMMAND_END, ReverbSourceControl.DISCONNECT);
                                            zVar.a();
                                        } else {
                                            recyclerView2 = this;
                                        }
                                    } else {
                                        androidx.recyclerview.widget.u uVar = (androidx.recyclerview.widget.u) a;
                                        androidx.recyclerview.widget.t tVar = !z2 ? null : new androidx.recyclerview.widget.t(uVar, uVar.a.getContext());
                                        if (tVar == null) {
                                            motionEvent3 = motionEventObtain;
                                        } else {
                                            int iZ = layoutManager.z();
                                            if (iZ != 0) {
                                                if (layoutManager.e()) {
                                                    sVarE = uVar.f(layoutManager);
                                                } else {
                                                    sVarE = layoutManager.d() ? uVar.e(layoutManager) : null;
                                                }
                                                if (sVarE == null) {
                                                    motionEvent3 = motionEventObtain;
                                                } else {
                                                    int iV = layoutManager.v();
                                                    motionEvent3 = motionEventObtain;
                                                    int i12 = 0;
                                                    int i13 = Graphics3D.COMMAND_END;
                                                    int i14 = ReverbSourceControl.DISCONNECT;
                                                    View view = null;
                                                    View view2 = null;
                                                    while (i12 < iV) {
                                                        int i15 = iV;
                                                        View viewU = layoutManager.u(i12);
                                                        if (viewU != null) {
                                                            int iC = androidx.recyclerview.widget.u.c(viewU, sVarE);
                                                            if (iC <= 0 && iC > i13) {
                                                                view2 = viewU;
                                                                i13 = iC;
                                                            }
                                                            if (iC >= 0 && iC < i14) {
                                                                view = viewU;
                                                                i14 = iC;
                                                            }
                                                        }
                                                        i12++;
                                                        iV = i15;
                                                    }
                                                    boolean z5 = !layoutManager.d() ? i9 <= 0 : i8 <= 0;
                                                    if (z5 && view != null) {
                                                        iE = m.E(view);
                                                    } else if (z5 || view2 == null) {
                                                        if (z5) {
                                                            view = view2;
                                                        }
                                                        if (view != null) {
                                                            iE = ((z2 && (pointFA = ((w.b) layoutManager).a(layoutManager.z() - 1)) != null && ((pointFA.x > 0.0f ? 1 : (pointFA.x == 0.0f ? 0 : -1)) < 0 || (pointFA.y > 0.0f ? 1 : (pointFA.y == 0.0f ? 0 : -1)) < 0)) == z5 ? -1 : 1) + m.E(view);
                                                            if (iE < 0 || iE >= iZ) {
                                                            }
                                                        }
                                                    } else {
                                                        iE = m.E(view2);
                                                    }
                                                }
                                                iE = -1;
                                            } else {
                                                motionEvent3 = motionEventObtain;
                                                iE = -1;
                                            }
                                            if (iE != -1) {
                                                tVar.a = iE;
                                                layoutManager.v0(tVar);
                                            }
                                        }
                                        if (z4) {
                                            if (zE2) {
                                                iD = (iD == true ? 1 : 0) | 2;
                                            }
                                            getScrollingChildHelper().i(iD, 1);
                                            int i16 = -i7;
                                            int iMax5 = Math.max(i16, Math.min(i8, i7));
                                            int iMax6 = Math.max(i16, Math.min(i9, i7));
                                            zVar = this.c0;
                                            recyclerView3 = RecyclerView.this;
                                            recyclerView3.setScrollState(2);
                                            zVar.c = 0;
                                            zVar.b = 0;
                                            interpolator = zVar.e;
                                            cVar = D0;
                                            if (interpolator != cVar) {
                                                zVar.e = cVar;
                                                zVar.d = new OverScroller(recyclerView3.getContext(), cVar);
                                            }
                                            zVar.d.fling(0, 0, iMax5, iMax6, Graphics3D.COMMAND_END, ReverbSourceControl.DISCONNECT, Graphics3D.COMMAND_END, ReverbSourceControl.DISCONNECT);
                                            zVar.a();
                                        } else {
                                            recyclerView2 = this;
                                        }
                                    }
                                } else {
                                    motionEvent3 = motionEventObtain;
                                    if (z4) {
                                        if (zE2) {
                                            iD = (iD == true ? 1 : 0) | 2;
                                        }
                                        getScrollingChildHelper().i(iD, 1);
                                        int i17 = -i7;
                                        int iMax7 = Math.max(i17, Math.min(i8, i7));
                                        int iMax8 = Math.max(i17, Math.min(i9, i7));
                                        zVar = this.c0;
                                        recyclerView3 = RecyclerView.this;
                                        recyclerView3.setScrollState(2);
                                        zVar.c = 0;
                                        zVar.b = 0;
                                        interpolator = zVar.e;
                                        cVar = D0;
                                        if (interpolator != cVar) {
                                            zVar.e = cVar;
                                            zVar.d = new OverScroller(recyclerView3.getContext(), cVar);
                                        }
                                        zVar.d.fling(0, 0, iMax7, iMax8, Graphics3D.COMMAND_END, ReverbSourceControl.DISCONNECT, Graphics3D.COMMAND_END, ReverbSourceControl.DISCONNECT);
                                        zVar.a();
                                    } else {
                                        recyclerView2 = this;
                                    }
                                }
                            }
                            recyclerView2.setScrollState(0);
                        }
                    }
                    recyclerView2 = this;
                    motionEvent3 = motionEventObtain;
                    recyclerView2.setScrollState(0);
                }
                X();
                motionEvent2 = motionEvent3;
            }
            motionEvent2.recycle();
            return true;
        }
        recyclerView = this;
        recyclerView.M = motionEvent.getPointerId(0);
        int x4 = (int) (motionEvent.getX() + 0.5f);
        recyclerView.Q = x4;
        recyclerView.O = x4;
        int y4 = (int) (motionEvent.getY() + 0.5f);
        recyclerView.R = y4;
        recyclerView.P = y4;
        if (zE) {
            i2 = zD;
            i2 = (zD ? 1 : 0) | 2;
        }
        i2 = zD;
        getScrollingChildHelper().i(i2, 0);
        motionEvent2 = motionEventObtain;
        recyclerView.N.addMovement(motionEvent2);
        motionEvent2.recycle();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005f  */
    public final void p() {
        View viewA;
        int iF;
        E.a orDefault;
        x xVar = this.f0;
        xVar.a(1);
        z(xVar);
        xVar.i = false;
        c0();
        E e2 = this.g;
        e2.a.clear();
        C0765tk<A> c0765tk = e2.b;
        c0765tk.b();
        P();
        T();
        View focusedChild = (this.b0 && hasFocus() && this.m != null) ? getFocusedChild() : null;
        A aH = (focusedChild == null || (viewA = A(focusedChild)) == null) ? null : H(viewA);
        if (aH == null) {
            xVar.m = -1L;
            xVar.l = -1;
            xVar.n = -1;
        } else {
            xVar.m = this.m.b ? aH.f : -1L;
            if (this.B) {
                iF = -1;
            } else if (aH.i()) {
                iF = aH.e;
            } else {
                RecyclerView recyclerView = aH.s;
                if (recyclerView == null) {
                    iF = -1;
                } else {
                    iF = recyclerView.F(aH);
                }
            }
            xVar.l = iF;
            View focusedChild2 = aH.b;
            int id = focusedChild2.getId();
            while (!focusedChild2.isFocused() && (focusedChild2 instanceof ViewGroup) && focusedChild2.hasFocus()) {
                focusedChild2 = ((ViewGroup) focusedChild2).getFocusedChild();
                if (focusedChild2.getId() != -1) {
                    id = focusedChild2.getId();
                }
            }
            xVar.n = id;
        }
        xVar.h = xVar.j && this.j0;
        this.j0 = false;
        this.i0 = false;
        xVar.g = xVar.k;
        xVar.e = this.m.a();
        C(this.n0);
        boolean z2 = xVar.j;
        Ms<A, E.a> ms = e2.a;
        if (z2) {
            int iE = this.f.e();
            for (int i2 = 0; i2 < iE; i2++) {
                A aI = I(this.f.d(i2));
                if (!aI.q() && (!aI.g() || this.m.b)) {
                    j jVar = this.K;
                    j.b(aI);
                    aI.c();
                    jVar.getClass();
                    j.c cVar = new j.c();
                    cVar.a(aI);
                    E.a orDefault2 = ms.getOrDefault(aI, null);
                    if (orDefault2 == null) {
                        orDefault2 = E.a.a();
                        ms.put(aI, orDefault2);
                    }
                    orDefault2.b = cVar;
                    orDefault2.a |= 4;
                    if (xVar.h && aI.l() && !aI.i() && !aI.q() && !aI.g()) {
                        c0765tk.f(G(aI), aI);
                    }
                }
            }
        }
        if (xVar.k) {
            int iH = this.f.h();
            for (int i3 = 0; i3 < iH; i3++) {
                A aI2 = I(this.f.g(i3));
                if (!aI2.q() && aI2.e == -1) {
                    aI2.e = aI2.d;
                }
            }
            boolean z3 = xVar.f;
            xVar.f = false;
            this.n.X(this.c, xVar);
            xVar.f = z3;
            for (int i4 = 0; i4 < this.f.e(); i4++) {
                A aI3 = I(this.f.d(i4));
                if (!aI3.q() && ((orDefault = ms.getOrDefault(aI3, null)) == null || (orDefault.a & 4) == 0)) {
                    j.b(aI3);
                    boolean zD = aI3.d(8192);
                    j jVar2 = this.K;
                    aI3.c();
                    jVar2.getClass();
                    j.c cVar2 = new j.c();
                    cVar2.a(aI3);
                    if (zD) {
                        V(aI3, cVar2);
                    } else {
                        E.a orDefault3 = ms.getOrDefault(aI3, null);
                        if (orDefault3 == null) {
                            orDefault3 = E.a.a();
                            ms.put(aI3, orDefault3);
                        }
                        orDefault3.a |= 2;
                        orDefault3.b = cVar2;
                    }
                }
            }
            k();
        } else {
            k();
        }
        Q(true);
        d0(false);
        xVar.d = 2;
    }

    public final void q() {
        c0();
        P();
        x xVar = this.f0;
        xVar.a(6);
        this.e.c();
        xVar.e = this.m.a();
        xVar.c = 0;
        xVar.g = false;
        this.n.X(this.c, xVar);
        xVar.f = false;
        this.d = null;
        xVar.j = xVar.j && this.K != null;
        xVar.d = 4;
        Q(true);
        d0(false);
    }

    public final boolean r(int[] iArr, int i2, int[] iArr2, int i3, int i4) {
        return getScrollingChildHelper().c(iArr, i2, iArr2, i3, i4);
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z2) {
        A aI = I(view);
        if (aI != null) {
            if (aI.k()) {
                aI.k &= -257;
            } else if (!aI.q()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + aI + y());
            }
        }
        view.clearAnimation();
        I(view);
        super.removeDetachedView(view, z2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        w wVar = this.n.e;
        if ((wVar == null || !wVar.e) && !L() && view2 != null) {
            W(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z2) {
        return this.n.h0(this, view, rect, z2, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z2) {
        ArrayList<p> arrayList = this.p;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.get(i2).getClass();
        }
        super.requestDisallowInterceptTouchEvent(z2);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.u != 0 || this.w) {
            this.v = true;
        } else {
            super.requestLayout();
        }
    }

    public final void s(int i2, int i3, int i4, int i5, int[] iArr, int i6, int[] iArr2) {
        getScrollingChildHelper().e(i2, i3, i4, i5, iArr, i6, iArr2);
    }

    @Override // android.view.View
    public final void scrollBy(int i2, int i3) {
        m mVar = this.n;
        if (mVar == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.w) {
            return;
        }
        boolean zD = mVar.d();
        boolean zE = this.n.e();
        if (zD || zE) {
            if (!zD) {
                i2 = 0;
            }
            if (!zE) {
                i3 = 0;
            }
            Y(i2, i3, null);
        }
    }

    @Override // android.view.View
    public final void scrollTo(int i2, int i3) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (!L()) {
            super.sendAccessibilityEventUnchecked(accessibilityEvent);
        } else {
            int iA = (accessibilityEvent == null || Build.VERSION.SDK_INT < 19) ? 0 : M.a(accessibilityEvent);
            this.y |= iA != 0 ? iA : 0;
        }
    }

    public void setAccessibilityDelegateCompat(androidx.recyclerview.widget.x xVar) {
        this.m0 = xVar;
        Fx.G(this, xVar);
    }

    public void setAdapter(e eVar) {
        setLayoutFrozen(false);
        e eVar2 = this.m;
        u uVar = this.b;
        if (eVar2 != null) {
            eVar2.a.unregisterObserver(uVar);
            this.m.getClass();
        }
        j jVar = this.K;
        if (jVar != null) {
            jVar.e();
        }
        m mVar = this.n;
        s sVar = this.c;
        if (mVar != null) {
            mVar.c0(sVar);
            this.n.d0(sVar);
        }
        sVar.a.clear();
        sVar.e();
        C0084a c0084a = this.e;
        c0084a.k(c0084a.b);
        c0084a.k(c0084a.c);
        c0084a.f = 0;
        e eVar3 = this.m;
        this.m = eVar;
        if (eVar != null) {
            eVar.a.registerObserver(uVar);
        }
        e eVar4 = this.m;
        sVar.a.clear();
        sVar.e();
        r rVarC = sVar.c();
        if (eVar3 != null) {
            rVarC.b--;
        }
        if (rVarC.b == 0) {
            int i2 = 0;
            while (true) {
                SparseArray<r.a> sparseArray = rVarC.a;
                if (i2 >= sparseArray.size()) {
                    break;
                }
                sparseArray.valueAt(i2).a.clear();
                i2++;
            }
        }
        if (eVar4 != null) {
            rVarC.b++;
        }
        this.f0.f = true;
        U(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(h hVar) {
        if (hVar == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z2) {
        if (z2 != this.h) {
            this.J = null;
            this.H = null;
            this.I = null;
            this.G = null;
        }
        this.h = z2;
        super.setClipToPadding(z2);
        if (this.t) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(i iVar) {
        iVar.getClass();
        this.F = iVar;
        this.J = null;
        this.H = null;
        this.I = null;
        this.G = null;
    }

    public void setHasFixedSize(boolean z2) {
        this.s = z2;
    }

    public void setItemAnimator(j jVar) {
        j jVar2 = this.K;
        if (jVar2 != null) {
            jVar2.e();
            this.K.a = null;
        }
        this.K = jVar;
        if (jVar != null) {
            jVar.a = this.k0;
        }
    }

    public void setItemViewCacheSize(int i2) {
        s sVar = this.c;
        sVar.e = i2;
        sVar.l();
    }

    @Deprecated
    public void setLayoutFrozen(boolean z2) {
        suppressLayout(z2);
    }

    public void setLayoutManager(m mVar) {
        C0085b.InterfaceC0037b interfaceC0037b;
        w wVar;
        if (mVar == this.n) {
            return;
        }
        setScrollState(0);
        z zVar = this.c0;
        RecyclerView.this.removeCallbacks(zVar);
        zVar.d.abortAnimation();
        m mVar2 = this.n;
        if (mVar2 != null && (wVar = mVar2.e) != null) {
            wVar.d();
        }
        m mVar3 = this.n;
        s sVar = this.c;
        if (mVar3 != null) {
            j jVar = this.K;
            if (jVar != null) {
                jVar.e();
            }
            this.n.c0(sVar);
            this.n.d0(sVar);
            sVar.a.clear();
            sVar.e();
            if (this.r) {
                m mVar4 = this.n;
                mVar4.g = false;
                mVar4.N(this);
            }
            this.n.q0(null);
            this.n = null;
        } else {
            sVar.a.clear();
            sVar.e();
        }
        C0085b c0085b = this.f;
        c0085b.b.g();
        ArrayList arrayList = c0085b.c;
        int size = arrayList.size() - 1;
        while (true) {
            interfaceC0037b = c0085b.a;
            if (size < 0) {
                break;
            }
            View view = (View) arrayList.get(size);
            androidx.recyclerview.widget.v vVar = (androidx.recyclerview.widget.v) interfaceC0037b;
            vVar.getClass();
            A aI = I(view);
            if (aI != null) {
                int i2 = aI.q;
                RecyclerView recyclerView = vVar.a;
                if (recyclerView.L()) {
                    aI.r = i2;
                    recyclerView.s0.add(aI);
                } else {
                    Fx.L(aI.b, i2);
                }
                aI.q = 0;
            }
            arrayList.remove(size);
            size--;
        }
        RecyclerView recyclerView2 = ((androidx.recyclerview.widget.v) interfaceC0037b).a;
        int childCount = recyclerView2.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = recyclerView2.getChildAt(i3);
            I(childAt);
            childAt.clearAnimation();
        }
        recyclerView2.removeAllViews();
        this.n = mVar;
        if (mVar != null) {
            if (mVar.b != null) {
                throw new IllegalArgumentException("LayoutManager " + mVar + " is already attached to a RecyclerView:" + mVar.b.y());
            }
            mVar.q0(this);
            if (this.r) {
                this.n.g = true;
            }
        }
        sVar.l();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (Build.VERSION.SDK_INT < 18) {
            if (layoutTransition == null) {
                suppressLayout(false);
                return;
            } else if (layoutTransition.getAnimator(0) == null && layoutTransition.getAnimator(1) == null && layoutTransition.getAnimator(2) == null && layoutTransition.getAnimator(3) == null && layoutTransition.getAnimator(4) == null) {
                suppressLayout(true);
                return;
            }
        }
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z2) {
        getScrollingChildHelper().h(z2);
    }

    public void setOnFlingListener(o oVar) {
        this.T = oVar;
    }

    @Deprecated
    public void setOnScrollListener(q qVar) {
        this.g0 = qVar;
    }

    public void setPreserveFocusAfterLayout(boolean z2) {
        this.b0 = z2;
    }

    public void setRecycledViewPool(r rVar) {
        s sVar = this.c;
        r rVar2 = sVar.g;
        if (rVar2 != null) {
            rVar2.b--;
        }
        sVar.g = rVar;
        if (rVar == null || RecyclerView.this.getAdapter() == null) {
            return;
        }
        sVar.g.b++;
    }

    public void setScrollState(int i2) {
        w wVar;
        if (i2 == this.L) {
            return;
        }
        this.L = i2;
        if (i2 != 2) {
            z zVar = this.c0;
            RecyclerView.this.removeCallbacks(zVar);
            zVar.d.abortAnimation();
            m mVar = this.n;
            if (mVar != null && (wVar = mVar.e) != null) {
                wVar.d();
            }
        }
        m mVar2 = this.n;
        if (mVar2 != null) {
            mVar2.b0(i2);
        }
        q qVar = this.g0;
        if (qVar != null) {
            qVar.a(this, i2);
        }
        ArrayList arrayList = this.h0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((q) this.h0.get(size)).a(this, i2);
            }
        }
    }

    public void setScrollingTouchSlop(int i2) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i2 != 0) {
            if (i2 == 1) {
                this.S = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i2 + "; using default value");
        }
        this.S = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(y yVar) {
        this.c.getClass();
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i2) {
        return getScrollingChildHelper().i(i2, 0);
    }

    @Override // android.view.View, defpackage.Nm
    public final void stopNestedScroll() {
        getScrollingChildHelper().j(0);
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z2) {
        w wVar;
        if (z2 != this.w) {
            i("Do not suppressLayout in layout or scroll");
            if (!z2) {
                this.w = false;
                if (this.v && this.n != null && this.m != null) {
                    requestLayout();
                }
                this.v = false;
                return;
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
            this.w = true;
            this.x = true;
            setScrollState(0);
            z zVar = this.c0;
            RecyclerView.this.removeCallbacks(zVar);
            zVar.d.abortAnimation();
            m mVar = this.n;
            if (mVar == null || (wVar = mVar.e) == null) {
                return;
            }
            wVar.d();
        }
    }

    public final void t(int i2, int i3) {
        this.E++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i2, scrollY - i3);
        q qVar = this.g0;
        if (qVar != null) {
            qVar.b(this, i2, i3);
        }
        ArrayList arrayList = this.h0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((q) this.h0.get(size)).b(this, i2, i3);
            }
        }
        this.E--;
    }

    public final void u() {
        if (this.J != null) {
            return;
        }
        this.F.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.J = edgeEffect;
        if (this.h) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final void v() {
        if (this.G != null) {
            return;
        }
        this.F.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.G = edgeEffect;
        if (this.h) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public final void w() {
        if (this.I != null) {
            return;
        }
        this.F.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.I = edgeEffect;
        if (this.h) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public final void x() {
        if (this.H != null) {
            return;
        }
        this.F.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.H = edgeEffect;
        if (this.h) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final String y() {
        return " " + super.toString() + ", adapter:" + this.m + ", layout:" + this.n + ", context:" + getContext();
    }

    public final void z(x xVar) {
        if (getScrollState() != 2) {
            xVar.getClass();
            return;
        }
        OverScroller overScroller = this.c0.d;
        overScroller.getFinalX();
        overScroller.getCurrX();
        xVar.getClass();
        overScroller.getFinalY();
        overScroller.getCurrY();
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i2) throws NoSuchMethodException {
        float fA;
        int i3;
        char c2;
        Object[] objArr;
        Constructor constructor;
        super(context, attributeSet, i2);
        this.b = new u();
        this.c = new s();
        this.g = new E();
        this.i = new RunnableC0083a();
        this.j = new Rect();
        this.k = new Rect();
        this.l = new RectF();
        this.o = new ArrayList<>();
        this.p = new ArrayList<>();
        this.u = 0;
        this.B = false;
        this.C = false;
        this.D = 0;
        this.E = 0;
        this.F = new i();
        this.K = new androidx.recyclerview.widget.k();
        this.L = 0;
        this.M = -1;
        this.W = Float.MIN_VALUE;
        this.a0 = Float.MIN_VALUE;
        boolean z2 = true;
        this.b0 = true;
        this.c0 = new z();
        this.e0 = z0 ? new androidx.recyclerview.widget.m.b() : null;
        this.f0 = new x();
        this.i0 = false;
        this.j0 = false;
        k kVar = new k();
        this.k0 = kVar;
        this.l0 = false;
        this.n0 = new int[2];
        this.p0 = new int[2];
        this.q0 = new int[2];
        this.r0 = new int[2];
        this.s0 = new ArrayList();
        this.t0 = new b();
        this.u0 = new d();
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.S = viewConfiguration.getScaledTouchSlop();
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 26) {
            Method method = Hx.a;
            fA = Hx.a.a(viewConfiguration);
        } else {
            fA = Hx.a(viewConfiguration, context);
        }
        this.W = fA;
        this.a0 = i4 >= 26 ? Hx.a.b(viewConfiguration) : Hx.a(viewConfiguration, context);
        this.U = viewConfiguration.getScaledMinimumFlingVelocity();
        this.V = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.K.a = kVar;
        this.e = new C0084a(new androidx.recyclerview.widget.w(this));
        this.f = new C0085b(new androidx.recyclerview.widget.v(this));
        AtomicInteger atomicInteger = Fx.a;
        if ((i4 >= 26 ? Fx.k.b(this) : 0) == 0 && i4 >= 26) {
            Fx.k.l(this, 8);
        }
        if (Fx.j(this) == 0) {
            Fx.L(this, 1);
        }
        this.A = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new androidx.recyclerview.widget.x(this));
        int[] iArr = C0592oq.a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i2, 0);
        if (i4 >= 29) {
            saveAttributeDataForStyleable(context, iArr, attributeSet, typedArrayObtainStyledAttributes, i2, 0);
        }
        String string = typedArrayObtainStyledAttributes.getString(8);
        if (typedArrayObtainStyledAttributes.getInt(2, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.h = typedArrayObtainStyledAttributes.getBoolean(1, true);
        if (typedArrayObtainStyledAttributes.getBoolean(3, false)) {
            StateListDrawable stateListDrawable = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(6);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(7);
            StateListDrawable stateListDrawable2 = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(4);
            Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(5);
            if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
                throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + y());
            }
            Resources resources = getContext().getResources();
            i3 = 4;
            c2 = 2;
            new androidx.recyclerview.widget.l(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(2131165332), resources.getDimensionPixelSize(2131165334), resources.getDimensionPixelOffset(2131165333));
        } else {
            i3 = 4;
            c2 = 2;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (string != null) {
            String strTrim = string.trim();
            if (!strTrim.isEmpty()) {
                if (strTrim.charAt(0) == '.') {
                    strTrim = context.getPackageName() + strTrim;
                } else if (!strTrim.contains(".")) {
                    strTrim = RecyclerView.class.getPackage().getName() + '.' + strTrim;
                }
                try {
                    Class<? extends U> clsAsSubclass = Class.forName(strTrim, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(m.class);
                    try {
                        constructor = clsAsSubclass.getConstructor(C0);
                        objArr = new Object[i3];
                        objArr[0] = context;
                        objArr[1] = attributeSet;
                        objArr[c2] = Integer.valueOf(i2);
                        objArr[3] = 0;
                    } catch (NoSuchMethodException e2) {
                        try {
                            objArr = null;
                            constructor = clsAsSubclass.getConstructor(null);
                        } catch (NoSuchMethodException e3) {
                            e3.initCause(e2);
                            throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + strTrim, e3);
                        }
                    }
                    constructor.setAccessible(true);
                    setLayoutManager((m) constructor.newInstance(objArr));
                } catch (ClassCastException e4) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + strTrim, e4);
                } catch (ClassNotFoundException e5) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + strTrim, e5);
                } catch (IllegalAccessException e6) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + strTrim, e6);
                } catch (InstantiationException e7) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + strTrim, e7);
                } catch (InvocationTargetException e8) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + strTrim, e8);
                }
            }
        }
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 21) {
            int[] iArr2 = v0;
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i2, 0);
            if (i5 >= 29) {
                saveAttributeDataForStyleable(context, iArr2, attributeSet, typedArrayObtainStyledAttributes2, i2, 0);
            }
            z2 = typedArrayObtainStyledAttributes2.getBoolean(0, true);
            typedArrayObtainStyledAttributes2.recycle();
        }
        setNestedScrollingEnabled(z2);
    }

    public static class n extends ViewGroup.MarginLayoutParams {
        public A a;
        public final Rect b;
        public boolean c;
        public boolean d;

        public n(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.b = new Rect();
            this.c = true;
            this.d = false;
        }

        public n(int i, int i2) {
            super(i, i2);
            this.b = new Rect();
            this.c = true;
            this.d = false;
        }

        public n(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.b = new Rect();
            this.c = true;
            this.d = false;
        }

        public n(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.b = new Rect();
            this.c = true;
            this.d = false;
        }

        public n(n nVar) {
            super((ViewGroup.LayoutParams) nVar);
            this.b = new Rect();
            this.c = true;
            this.d = false;
        }
    }

    public static class v extends AbstractC0421k {
        public static final Parcelable.Creator<v> CREATOR = new a();
        public Parcelable d;

        public static class a implements Parcelable.ClassLoaderCreator<v> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final v createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new v(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new v[i];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new v(parcel, null);
            }
        }

        public v(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.d = parcel.readParcelable(classLoader == null ? m.class.getClassLoader() : classLoader);
        }

        @Override // defpackage.AbstractC0421k, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeParcelable(this.d, 0);
        }

        public v(Parcelable parcelable) {
            super(parcelable);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        m mVar = this.n;
        if (mVar != null) {
            return mVar.t(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + y());
    }

    public static abstract class g {
        public void a() {
        }

        public void c(int i, int i2) {
        }

        public void d(int i, int i2) {
        }

        public void b(int i, int i2, Object obj) {
        }
    }

    public static abstract class m {
        public C0085b a;
        public RecyclerView b;
        public final D c;
        public final D d;
        public w e;
        public boolean f;
        public boolean g;
        public final boolean h;
        public final boolean i;
        public int j;
        public boolean k;
        public int l;
        public int m;
        public int n;
        public int o;

        public class a implements D.b {
            public a() {
            }

            @Override // androidx.recyclerview.widget.D.b
            public final int a() {
                m mVar = m.this;
                return mVar.n - mVar.C();
            }

            @Override // androidx.recyclerview.widget.D.b
            public final int b(View view) {
                n nVar = (n) view.getLayoutParams();
                m.this.getClass();
                return (view.getLeft() - ((n) view.getLayoutParams()).b.left) - ((ViewGroup.MarginLayoutParams) nVar).leftMargin;
            }

            @Override // androidx.recyclerview.widget.D.b
            public final View c(int i) {
                return m.this.u(i);
            }

            @Override // androidx.recyclerview.widget.D.b
            public final int d() {
                return m.this.B();
            }

            @Override // androidx.recyclerview.widget.D.b
            public final int e(View view) {
                n nVar = (n) view.getLayoutParams();
                m.this.getClass();
                return view.getRight() + ((n) view.getLayoutParams()).b.right + ((ViewGroup.MarginLayoutParams) nVar).rightMargin;
            }
        }

        public class b implements D.b {
            public b() {
            }

            @Override // androidx.recyclerview.widget.D.b
            public final int a() {
                m mVar = m.this;
                return mVar.o - mVar.A();
            }

            @Override // androidx.recyclerview.widget.D.b
            public final int b(View view) {
                n nVar = (n) view.getLayoutParams();
                m.this.getClass();
                return (view.getTop() - ((n) view.getLayoutParams()).b.top) - ((ViewGroup.MarginLayoutParams) nVar).topMargin;
            }

            @Override // androidx.recyclerview.widget.D.b
            public final View c(int i) {
                return m.this.u(i);
            }

            @Override // androidx.recyclerview.widget.D.b
            public final int d() {
                return m.this.D();
            }

            @Override // androidx.recyclerview.widget.D.b
            public final int e(View view) {
                n nVar = (n) view.getLayoutParams();
                m.this.getClass();
                return view.getBottom() + ((n) view.getLayoutParams()).b.bottom + ((ViewGroup.MarginLayoutParams) nVar).bottomMargin;
            }
        }

        public interface c {
        }

        public static class d {
            public int a;
            public int b;
            public boolean c;
            public boolean d;
        }

        public m() {
            a aVar = new a();
            b bVar = new b();
            this.c = new D(aVar);
            this.d = new D(bVar);
            this.f = false;
            this.g = false;
            this.h = true;
            this.i = true;
        }

        public static int E(View view) {
            return ((n) view.getLayoutParams()).a.b();
        }

        public static d F(Context context, AttributeSet attributeSet, int i, int i2) {
            d dVar = new d();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0592oq.a, i, i2);
            dVar.a = typedArrayObtainStyledAttributes.getInt(0, 1);
            dVar.b = typedArrayObtainStyledAttributes.getInt(10, 1);
            dVar.c = typedArrayObtainStyledAttributes.getBoolean(9, false);
            dVar.d = typedArrayObtainStyledAttributes.getBoolean(11, false);
            typedArrayObtainStyledAttributes.recycle();
            return dVar;
        }

        public static boolean J(int i, int i2, int i3) {
            int mode = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i2);
            if (i3 > 0 && i != i3) {
                return false;
            }
            if (mode == Integer.MIN_VALUE) {
                return size >= i;
            }
            if (mode != 0) {
                return mode == 1073741824 && size == i;
            }
            return true;
        }

        public static void K(View view, int i, int i2, int i3, int i4) {
            n nVar = (n) view.getLayoutParams();
            Rect rect = nVar.b;
            view.layout(i + rect.left + ((ViewGroup.MarginLayoutParams) nVar).leftMargin, i2 + rect.top + ((ViewGroup.MarginLayoutParams) nVar).topMargin, (i3 - rect.right) - ((ViewGroup.MarginLayoutParams) nVar).rightMargin, (i4 - rect.bottom) - ((ViewGroup.MarginLayoutParams) nVar).bottomMargin);
        }

        public static int g(int i, int i2, int i3) {
            int mode = View.MeasureSpec.getMode(i);
            int size = View.MeasureSpec.getSize(i);
            if (mode != Integer.MIN_VALUE) {
                return mode != 1073741824 ? Math.max(i2, i3) : size;
            }
            return Math.min(size, Math.max(i2, i3));
        }

        /* JADX WARN: Code duplicated, block: B:10:0x001b  */
        /* JADX WARN: Code duplicated, block: B:14:0x0023  */
        /* JADX WARN: Code duplicated, block: B:5:0x0010  */
        public static int w(boolean z, int i, int i2, int i3, int i4) {
            int iMax = Math.max(0, i - i3);
            if (z) {
                if (i4 >= 0) {
                    i2 = 1073741824;
                } else if (i4 != -1 || (i2 != Integer.MIN_VALUE && (i2 == 0 || i2 != 1073741824))) {
                    i2 = 0;
                    i4 = 0;
                } else {
                    i4 = iMax;
                }
            } else if (i4 >= 0) {
                i2 = 1073741824;
            } else if (i4 == -1) {
                i4 = iMax;
            } else if (i4 != -2) {
                i2 = 0;
                i4 = 0;
            } else if (i2 == Integer.MIN_VALUE || i2 == 1073741824) {
                i4 = iMax;
                i2 = Graphics3D.COMMAND_END;
            } else {
                i4 = iMax;
                i2 = 0;
            }
            return View.MeasureSpec.makeMeasureSpec(i4, i2);
        }

        public final int A() {
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        public final int B() {
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        public final int C() {
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        public final int D() {
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        public int G(s sVar, x xVar) {
            RecyclerView recyclerView = this.b;
            if (recyclerView == null || recyclerView.m == null || !e()) {
                return 1;
            }
            return this.b.m.a();
        }

        public final void H(View view, Rect rect) {
            Matrix matrix;
            Rect rect2 = ((n) view.getLayoutParams()).b;
            rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            if (this.b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.b.l;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        public boolean I() {
            return false;
        }

        public void L(int i) {
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                int iE = recyclerView.f.e();
                for (int i2 = 0; i2 < iE; i2++) {
                    recyclerView.f.d(i2).offsetLeftAndRight(i);
                }
            }
        }

        public void M(int i) {
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                int iE = recyclerView.f.e();
                for (int i2 = 0; i2 < iE; i2++) {
                    recyclerView.f.d(i2).offsetTopAndBottom(i);
                }
            }
        }

        public View O(View view, int i, s sVar, x xVar) {
            return null;
        }

        public void P(AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.b;
            s sVar = recyclerView.c;
            x xVar = recyclerView.f0;
            if (recyclerView == null || accessibilityEvent == null) {
                return;
            }
            boolean z = true;
            if (!recyclerView.canScrollVertically(1) && !this.b.canScrollVertically(-1) && !this.b.canScrollHorizontally(-1) && !this.b.canScrollHorizontally(1)) {
                z = false;
            }
            accessibilityEvent.setScrollable(z);
            e eVar = this.b.m;
            if (eVar != null) {
                accessibilityEvent.setItemCount(eVar.a());
            }
        }

        public final void Q(View view, C0494m0 c0494m0) {
            A aI = RecyclerView.I(view);
            if (aI == null || aI.i() || this.a.c.contains(aI.b)) {
                return;
            }
            RecyclerView recyclerView = this.b;
            R(recyclerView.c, recyclerView.f0, view, c0494m0);
        }

        public void R(s sVar, x xVar, View view, C0494m0 c0494m0) {
            c0494m0.j(C0494m0.c.a(false, e() ? E(view) : 0, 1, d() ? E(view) : 0, 1));
        }

        public void X(s sVar, x xVar) {
            Log.e("RecyclerView", "You must override onLayoutChildren(Recycler recycler, State state) ");
        }

        public Parcelable a0() {
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:21:0x005d  */
        public final void b(View view, int i, boolean z) {
            int iB;
            A aI = RecyclerView.I(view);
            if (z || aI.i()) {
                Ms<A, E.a> ms = this.b.g.a;
                E.a orDefault = ms.getOrDefault(aI, null);
                if (orDefault == null) {
                    orDefault = E.a.a();
                    ms.put(aI, orDefault);
                }
                orDefault.a |= 1;
            } else {
                this.b.g.c(aI);
            }
            n nVar = (n) view.getLayoutParams();
            if (aI.r() || aI.j()) {
                if (aI.j()) {
                    aI.o.k(aI);
                } else {
                    aI.k &= -33;
                }
                this.a.b(view, i, view.getLayoutParams(), false);
            } else {
                if (view.getParent() == this.b) {
                    C0085b c0085b = this.a;
                    int iIndexOfChild = ((androidx.recyclerview.widget.v) c0085b.a).a.indexOfChild(view);
                    if (iIndexOfChild == -1) {
                        iB = -1;
                    } else {
                        C0085b.a aVar = c0085b.b;
                        if (aVar.d(iIndexOfChild)) {
                            iB = -1;
                        } else {
                            iB = iIndexOfChild - aVar.b(iIndexOfChild);
                        }
                    }
                    if (i == -1) {
                        i = this.a.e();
                    }
                    if (iB == -1) {
                        throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.b.indexOfChild(view) + this.b.y());
                    }
                    if (iB != i) {
                        m mVar = this.b.n;
                        View viewU = mVar.u(iB);
                        if (viewU == null) {
                            throw new IllegalArgumentException("Cannot move a child from non-existing index:" + iB + mVar.b.toString());
                        }
                        mVar.u(iB);
                        mVar.a.c(iB);
                        n nVar2 = (n) viewU.getLayoutParams();
                        A aI2 = RecyclerView.I(viewU);
                        if (aI2.i()) {
                            Ms<A, E.a> ms2 = mVar.b.g.a;
                            E.a orDefault2 = ms2.getOrDefault(aI2, null);
                            if (orDefault2 == null) {
                                orDefault2 = E.a.a();
                                ms2.put(aI2, orDefault2);
                            }
                            orDefault2.a = 1 | orDefault2.a;
                        } else {
                            mVar.b.g.c(aI2);
                        }
                        mVar.a.b(viewU, i, nVar2, aI2.i());
                    }
                } else {
                    this.a.a(view, i, false);
                    nVar.c = true;
                    w wVar = this.e;
                    if (wVar != null && wVar.e) {
                        wVar.b.getClass();
                        A aI3 = RecyclerView.I(view);
                        if ((aI3 != null ? aI3.b() : -1) == wVar.a) {
                            wVar.f = view;
                        }
                    }
                }
            }
            if (nVar.d) {
                aI.b.invalidate();
                nVar.d = false;
            }
        }

        public void c(String str) {
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                recyclerView.i(str);
            }
        }

        public final void c0(s sVar) {
            for (int iV = v() - 1; iV >= 0; iV--) {
                if (!RecyclerView.I(u(iV)).q()) {
                    f0(iV, sVar);
                }
            }
        }

        public boolean d() {
            return this instanceof CarouselLayoutManager;
        }

        public final void d0(s sVar) {
            ArrayList<A> arrayList;
            int size = sVar.a.size();
            int i = size - 1;
            while (true) {
                arrayList = sVar.a;
                if (i < 0) {
                    break;
                }
                View view = arrayList.get(i).b;
                A aI = RecyclerView.I(view);
                if (!aI.q()) {
                    aI.p(false);
                    if (aI.k()) {
                        this.b.removeDetachedView(view, false);
                    }
                    j jVar = this.b.K;
                    if (jVar != null) {
                        jVar.d(aI);
                    }
                    aI.p(true);
                    A aI2 = RecyclerView.I(view);
                    aI2.o = null;
                    aI2.p = false;
                    aI2.k &= -33;
                    sVar.h(aI2);
                }
                i--;
            }
            arrayList.clear();
            ArrayList<A> arrayList2 = sVar.b;
            if (arrayList2 != null) {
                arrayList2.clear();
            }
            if (size > 0) {
                this.b.invalidate();
            }
        }

        public boolean e() {
            return false;
        }

        public final void e0(View view, s sVar) {
            C0085b c0085b = this.a;
            androidx.recyclerview.widget.v vVar = (androidx.recyclerview.widget.v) c0085b.a;
            int iIndexOfChild = vVar.a.indexOfChild(view);
            if (iIndexOfChild >= 0) {
                if (c0085b.b.f(iIndexOfChild)) {
                    c0085b.k(view);
                }
                vVar.a(iIndexOfChild);
            }
            sVar.g(view);
        }

        public boolean f(n nVar) {
            return nVar != null;
        }

        public final void f0(int i, s sVar) {
            View viewU = u(i);
            g0(i);
            sVar.g(viewU);
        }

        public final void g0(int i) {
            if (u(i) != null) {
                C0085b c0085b = this.a;
                int iF = c0085b.f(i);
                androidx.recyclerview.widget.v vVar = (androidx.recyclerview.widget.v) c0085b.a;
                View childAt = vVar.a.getChildAt(iF);
                if (childAt == null) {
                    return;
                }
                if (c0085b.b.f(iF)) {
                    c0085b.k(childAt);
                }
                vVar.a(iF);
            }
        }

        /* JADX WARN: Code duplicated, block: B:28:0x00b0  */
        /* JADX WARN: Code duplicated, block: B:33:0x00b8  */
        /* JADX WARN: Code duplicated, block: B:34:0x00bc  */
        public boolean h0(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
            int iB = B();
            int iD = D();
            int iC = this.n - C();
            int iA = this.o - A();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top = (view.getTop() + rect.top) - view.getScrollY();
            int iWidth = rect.width() + left;
            int iHeight = rect.height() + top;
            int i = left - iB;
            int iMin = Math.min(0, i);
            int i2 = top - iD;
            int iMin2 = Math.min(0, i2);
            int i3 = iWidth - iC;
            int iMax = Math.max(0, i3);
            int iMax2 = Math.max(0, iHeight - iA);
            if (Fx.k(this.b) != 1) {
                if (iMin == 0) {
                    iMin = Math.min(i, iMax);
                }
                iMax = iMin;
            } else if (iMax == 0) {
                iMax = Math.max(iMin, i3);
            }
            if (iMin2 == 0) {
                iMin2 = Math.min(i2, iMax2);
            }
            int[] iArr = {iMax, iMin2};
            int i4 = iArr[0];
            int i5 = iArr[1];
            if (z2) {
                View focusedChild = recyclerView.getFocusedChild();
                if (focusedChild != null) {
                    int iB2 = B();
                    int iD2 = D();
                    int iC2 = this.n - C();
                    int iA2 = this.o - A();
                    Rect rect2 = this.b.j;
                    y(focusedChild, rect2);
                    if (rect2.left - i4 < iC2 && rect2.right - i4 > iB2 && rect2.top - i5 < iA2 && rect2.bottom - i5 > iD2) {
                        if (i4 == 0) {
                        }
                        if (z) {
                            recyclerView.scrollBy(i4, i5);
                        } else {
                            recyclerView.b0(i4, i5, false);
                        }
                        return true;
                    }
                }
            } else if (i4 == 0 || i5 != 0) {
                if (z) {
                    recyclerView.scrollBy(i4, i5);
                } else {
                    recyclerView.b0(i4, i5, false);
                }
                return true;
            }
            return false;
        }

        public final void i0() {
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        public int j(x xVar) {
            return 0;
        }

        public int j0(int i, s sVar, x xVar) {
            return 0;
        }

        public int k(x xVar) {
            return 0;
        }

        public int l(x xVar) {
            return 0;
        }

        public int l0(int i, s sVar, x xVar) {
            return 0;
        }

        public int m(x xVar) {
            return 0;
        }

        public final void m0(RecyclerView recyclerView) {
            n0(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
        }

        public int n(x xVar) {
            return 0;
        }

        public final void n0(int i, int i2) {
            this.n = View.MeasureSpec.getSize(i);
            int mode = View.MeasureSpec.getMode(i);
            this.l = mode;
            if (mode == 0 && !RecyclerView.x0) {
                this.n = 0;
            }
            this.o = View.MeasureSpec.getSize(i2);
            int mode2 = View.MeasureSpec.getMode(i2);
            this.m = mode2;
            if (mode2 != 0 || RecyclerView.x0) {
                return;
            }
            this.o = 0;
        }

        public int o(x xVar) {
            return 0;
        }

        public void o0(Rect rect, int i, int i2) {
            int iC = C() + B() + rect.width();
            int iA = A() + D() + rect.height();
            this.b.setMeasuredDimension(g(i, iC, Fx.m(this.b)), g(i2, iA, Fx.l(this.b)));
        }

        public final void p(s sVar) {
            for (int iV = v() - 1; iV >= 0; iV--) {
                View viewU = u(iV);
                A aI = RecyclerView.I(viewU);
                if (!aI.q()) {
                    if (!aI.g() || aI.i() || this.b.m.b) {
                        u(iV);
                        this.a.c(iV);
                        sVar.i(viewU);
                        this.b.g.c(aI);
                    } else {
                        g0(iV);
                        sVar.h(aI);
                    }
                }
            }
        }

        public final void p0(int i, int i2) {
            int iV = v();
            if (iV == 0) {
                this.b.n(i, i2);
                return;
            }
            int i3 = Graphics3D.COMMAND_END;
            int i4 = Graphics3D.COMMAND_END;
            int i5 = ReverbSourceControl.DISCONNECT;
            int i6 = ReverbSourceControl.DISCONNECT;
            for (int i7 = 0; i7 < iV; i7++) {
                View viewU = u(i7);
                Rect rect = this.b.j;
                y(viewU, rect);
                int i8 = rect.left;
                if (i8 < i5) {
                    i5 = i8;
                }
                int i9 = rect.right;
                if (i9 > i3) {
                    i3 = i9;
                }
                int i10 = rect.top;
                if (i10 < i6) {
                    i6 = i10;
                }
                int i11 = rect.bottom;
                if (i11 > i4) {
                    i4 = i11;
                }
            }
            this.b.j.set(i5, i6, i3, i4);
            o0(this.b.j, i, i2);
        }

        public View q(int i) {
            int iV = v();
            for (int i2 = 0; i2 < iV; i2++) {
                View viewU = u(i2);
                A aI = RecyclerView.I(viewU);
                if (aI != null && aI.b() == i && !aI.q() && (this.b.f0.g || !aI.i())) {
                    return viewU;
                }
            }
            return null;
        }

        public final void q0(RecyclerView recyclerView) {
            if (recyclerView == null) {
                this.b = null;
                this.a = null;
                this.n = 0;
                this.o = 0;
            } else {
                this.b = recyclerView;
                this.a = recyclerView.f;
                this.n = recyclerView.getWidth();
                this.o = recyclerView.getHeight();
            }
            this.l = 1073741824;
            this.m = 1073741824;
        }

        public abstract n r();

        public final boolean r0(View view, int i, int i2, n nVar) {
            return (!view.isLayoutRequested() && this.h && J(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) nVar).width) && J(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) nVar).height)) ? false : true;
        }

        public n s(Context context, AttributeSet attributeSet) {
            return new n(context, attributeSet);
        }

        public boolean s0() {
            return false;
        }

        public n t(ViewGroup.LayoutParams layoutParams) {
            if (layoutParams instanceof n) {
                return new n((n) layoutParams);
            }
            return layoutParams instanceof ViewGroup.MarginLayoutParams ? new n((ViewGroup.MarginLayoutParams) layoutParams) : new n(layoutParams);
        }

        public final boolean t0(View view, int i, int i2, n nVar) {
            return (this.h && J(view.getMeasuredWidth(), i, ((ViewGroup.MarginLayoutParams) nVar).width) && J(view.getMeasuredHeight(), i2, ((ViewGroup.MarginLayoutParams) nVar).height)) ? false : true;
        }

        public final View u(int i) {
            C0085b c0085b = this.a;
            if (c0085b != null) {
                return c0085b.d(i);
            }
            return null;
        }

        public void u0(RecyclerView recyclerView, int i) {
            Log.e("RecyclerView", "You must override smoothScrollToPosition to support smooth scrolling");
        }

        public final int v() {
            C0085b c0085b = this.a;
            if (c0085b != null) {
                return c0085b.e();
            }
            return 0;
        }

        public final void v0(androidx.recyclerview.widget.o oVar) {
            w wVar = this.e;
            if (wVar != null && oVar != wVar && wVar.e) {
                wVar.d();
            }
            this.e = oVar;
            RecyclerView recyclerView = this.b;
            z zVar = recyclerView.c0;
            RecyclerView.this.removeCallbacks(zVar);
            zVar.d.abortAnimation();
            if (oVar.h) {
                Log.w("RecyclerView", "An instance of " + oVar.getClass().getSimpleName() + " was started more than once. Each instance of" + oVar.getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
            }
            oVar.b = recyclerView;
            oVar.c = this;
            int i = oVar.a;
            if (i == -1) {
                throw new IllegalArgumentException("Invalid target position");
            }
            recyclerView.f0.a = i;
            oVar.e = true;
            oVar.d = true;
            oVar.f = recyclerView.n.q(i);
            oVar.b.c0.a();
            oVar.h = true;
        }

        public boolean w0() {
            return false;
        }

        public int x(s sVar, x xVar) {
            RecyclerView recyclerView = this.b;
            if (recyclerView == null || recyclerView.m == null || !d()) {
                return 1;
            }
            return this.b.m.a();
        }

        public void y(View view, Rect rect) {
            int[] iArr = RecyclerView.v0;
            n nVar = (n) view.getLayoutParams();
            Rect rect2 = nVar.b;
            rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) nVar).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) nVar).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) nVar).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) nVar).bottomMargin);
        }

        public final int z() {
            RecyclerView recyclerView = this.b;
            e adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            if (adapter != null) {
                return adapter.a();
            }
            return 0;
        }

        public void T() {
        }

        public void N(RecyclerView recyclerView) {
        }

        public void Y(x xVar) {
        }

        public void Z(Parcelable parcelable) {
        }

        public void b0(int i) {
        }

        public void k0(int i) {
        }

        public void S(int i, int i2) {
        }

        public void U(int i, int i2) {
        }

        public void V(int i, int i2) {
        }

        public void W(int i, int i2) {
        }

        public void i(int i, c cVar) {
        }

        public void h(int i, int i2, x xVar, c cVar) {
        }
    }

    public void setRecyclerListener(t tVar) {
    }

    public static abstract class l {
        public void c(Rect rect, View view, RecyclerView recyclerView, x xVar) {
            ((n) view.getLayoutParams()).a.b();
            rect.set(0, 0, 0, 0);
        }

        public void d(Canvas canvas, RecyclerView recyclerView) {
        }

        public void e(Canvas canvas, RecyclerView recyclerView) {
        }
    }

    public static abstract class q {
        public void a(RecyclerView recyclerView, int i) {
        }

        public void b(RecyclerView recyclerView, int i, int i2) {
        }
    }
}
