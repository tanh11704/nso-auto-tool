package com.google.android.material.bottomsheet;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.mascotcapsule.micro3d.v3.Graphics3D;
import defpackage.AbstractC0421k;
import defpackage.C0314gy;
import defpackage.C0420jy;
import defpackage.C0494m0;
import defpackage.C0509mf;
import defpackage.C0512mi;
import defpackage.C0515ml;
import defpackage.C0551nl;
import defpackage.C0628pq;
import defpackage.C0845vs;
import defpackage.Fx;
import defpackage.Ix;
import defpackage.L;
import defpackage.M4;
import defpackage.N4;
import defpackage.Nm;
import defpackage.O4;
import defpackage.Sy;
import defpackage.ViewOnAttachStateChangeListenerC0350hy;
import defpackage.Yt;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
import javax.microedition.io.HttpConnection;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.c<V> {
    public final BottomSheetBehavior<V>.e A;
    public final ValueAnimator B;
    public final int C;
    public int D;
    public int E;
    public final float F;
    public int G;
    public final float H;
    public boolean I;
    public boolean J;
    public final boolean K;
    public int L;
    public Ix M;
    public boolean N;
    public int O;
    public boolean P;
    public final float Q;
    public int R;
    public int S;
    public int T;
    public WeakReference<V> U;
    public WeakReference<View> V;
    public final ArrayList<c> W;
    public VelocityTracker X;
    public int Y;
    public int Z;
    public final int a;
    public boolean a0;
    public boolean b;
    public HashMap b0;
    public final float c;
    public final SparseIntArray c0;
    public final int d;
    public final b d0;
    public int e;
    public boolean f;
    public int g;
    public final int h;
    public final C0551nl i;
    public final ColorStateList j;
    public final int k;
    public final int l;
    public int m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final boolean q;
    public final boolean r;
    public final boolean s;
    public final boolean t;
    public final boolean u;
    public int v;
    public int w;
    public final boolean x;
    public final C0845vs y;
    public boolean z;

    public class a implements Runnable {
        public final /* synthetic */ View b;
        public final /* synthetic */ int c;

        public a(View view, int i) {
            this.b = view;
            this.c = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            BottomSheetBehavior.this.D(this.b, this.c, false);
        }
    }

    public class b extends Ix.c {
        public b() {
        }

        @Override // Ix.c
        public final int a(int i, View view) {
            return view.getLeft();
        }

        @Override // Ix.c
        public final int b(int i, View view) {
            return C0509mf.j(i, BottomSheetBehavior.this.x(), d());
        }

        @Override // Ix.c
        public final int d() {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return bottomSheetBehavior.I ? bottomSheetBehavior.T : bottomSheetBehavior.G;
        }

        @Override // Ix.c
        public final void f(int i) {
            if (i == 1) {
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.K) {
                    bottomSheetBehavior.B(1);
                }
            }
        }

        @Override // Ix.c
        public final void g(View view, int i, int i2) {
            BottomSheetBehavior.this.u(i2);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0049  */
        /* JADX WARN: Code duplicated, block: B:34:0x0082  */
        /* JADX WARN: Code duplicated, block: B:6:0x000d  */
        @Override // Ix.c
        public final void h(View view, float f, float f2) {
            int i = 6;
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            if (f2 < 0.0f) {
                if (bottomSheetBehavior.b) {
                    i = 3;
                } else {
                    int top = view.getTop();
                    System.currentTimeMillis();
                    if (top <= bottomSheetBehavior.E) {
                        i = 3;
                    }
                }
            } else if (bottomSheetBehavior.I && bottomSheetBehavior.C(view, f2)) {
                if (Math.abs(f) >= Math.abs(f2) || f2 <= bottomSheetBehavior.d) {
                    if (view.getTop() > (bottomSheetBehavior.x() + bottomSheetBehavior.T) / 2) {
                        i = 5;
                    } else if (bottomSheetBehavior.b || Math.abs(view.getTop() - bottomSheetBehavior.x()) < Math.abs(view.getTop() - bottomSheetBehavior.E)) {
                        i = 3;
                    }
                } else {
                    i = 5;
                }
            } else if (f2 == 0.0f || Math.abs(f) > Math.abs(f2)) {
                int top2 = view.getTop();
                if (!bottomSheetBehavior.b) {
                    int i2 = bottomSheetBehavior.E;
                    if (top2 < i2) {
                        if (top2 < Math.abs(top2 - bottomSheetBehavior.G)) {
                            i = 3;
                        }
                    } else if (Math.abs(top2 - i2) >= Math.abs(top2 - bottomSheetBehavior.G)) {
                        i = 4;
                    }
                } else if (Math.abs(top2 - bottomSheetBehavior.D) < Math.abs(top2 - bottomSheetBehavior.G)) {
                    i = 3;
                } else {
                    i = 4;
                }
            } else if (bottomSheetBehavior.b) {
                i = 4;
            } else {
                int top3 = view.getTop();
                if (Math.abs(top3 - bottomSheetBehavior.E) >= Math.abs(top3 - bottomSheetBehavior.G)) {
                    i = 4;
                }
            }
            bottomSheetBehavior.getClass();
            bottomSheetBehavior.D(view, i, true);
        }

        @Override // Ix.c
        public final boolean i(int i, View view) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i2 = bottomSheetBehavior.L;
            if (i2 == 1 || bottomSheetBehavior.a0) {
                return false;
            }
            if (i2 == 3 && bottomSheetBehavior.Y == i) {
                WeakReference<View> weakReference = bottomSheetBehavior.V;
                View view2 = weakReference != null ? weakReference.get() : null;
                if (view2 != null && view2.canScrollVertically(-1)) {
                    return false;
                }
            }
            System.currentTimeMillis();
            WeakReference<V> weakReference2 = bottomSheetBehavior.U;
            return weakReference2 != null && weakReference2.get() == view;
        }
    }

    public static abstract class c {
        public abstract void a();

        public abstract void b();
    }

    public class e {
        public int a;
        public boolean b;
        public final a c = new a();

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                e eVar = e.this;
                eVar.b = false;
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                Ix ix = bottomSheetBehavior.M;
                if (ix != null && ix.f()) {
                    eVar.a(eVar.a);
                } else if (bottomSheetBehavior.L == 2) {
                    bottomSheetBehavior.B(eVar.a);
                }
            }
        }

        public e() {
        }

        public final void a(int i) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            WeakReference<V> weakReference = bottomSheetBehavior.U;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.a = i;
            if (this.b) {
                return;
            }
            Fx.z(bottomSheetBehavior.U.get(), this.c);
            this.b = true;
        }
    }

    public BottomSheetBehavior() {
        this.a = 0;
        this.b = true;
        this.k = -1;
        this.l = -1;
        this.A = new e();
        this.F = 0.5f;
        this.H = -1.0f;
        this.K = true;
        this.L = 4;
        this.Q = 0.1f;
        this.W = new ArrayList<>();
        this.c0 = new SparseIntArray();
        this.d0 = new b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static View v(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        AtomicInteger atomicInteger = Fx.a;
        if (Build.VERSION.SDK_INT >= 21 ? Fx.i.p(view) : view instanceof Nm ? ((Nm) view).isNestedScrollingEnabled() : false) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewV = v(viewGroup.getChildAt(i));
                if (viewV != null) {
                    return viewV;
                }
            }
        }
        return null;
    }

    public static int w(int i, int i2, int i3, int i4) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, i2, i4);
        if (i3 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i3), 1073741824);
        }
        if (size != 0) {
            i3 = Math.min(size, i3);
        }
        return View.MeasureSpec.makeMeasureSpec(i3, Graphics3D.COMMAND_END);
    }

    public final void A(int i) {
        if (i == 1 || i == 2) {
            throw new IllegalArgumentException(Yt.d(new StringBuilder("STATE_"), i == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
        }
        if (!this.I && i == 5) {
            Log.w("BottomSheetBehavior", "Cannot set state: " + i);
            return;
        }
        int i2 = (i == 6 && this.b && y(i) <= this.D) ? 3 : i;
        WeakReference<V> weakReference = this.U;
        if (weakReference == null || weakReference.get() == null) {
            B(i);
            return;
        }
        V v = this.U.get();
        a aVar = new a(v, i2);
        ViewParent parent = v.getParent();
        if (parent != null && parent.isLayoutRequested() && Fx.s(v)) {
            v.post(aVar);
        } else {
            aVar.run();
        }
    }

    public final void B(int i) {
        if (this.L == i) {
            return;
        }
        this.L = i;
        if (i != 4 && i != 3 && i != 6) {
            boolean z = this.I;
        }
        WeakReference<V> weakReference = this.U;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        int i2 = 0;
        if (i == 3) {
            G(true);
        } else if (i == 6 || i == 5 || i == 4) {
            G(false);
        }
        F(i, true);
        while (true) {
            ArrayList<c> arrayList = this.W;
            if (i2 >= arrayList.size()) {
                E();
                return;
            } else {
                arrayList.get(i2).b();
                i2++;
            }
        }
    }

    public final boolean C(View view, float f) {
        if (this.J) {
            return true;
        }
        if (view.getTop() < this.G) {
            return false;
        }
        return Math.abs(((f * this.Q) + ((float) view.getTop())) - ((float) this.G)) / ((float) t()) > 0.5f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0030, code lost:
    
        if (r3 != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
    
        B(2);
        F(r4, true);
        r2.A.a(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0012, code lost:
    
        if (r1.o(r3.getLeft(), r0) != false) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D(View view, int i, boolean z) {
        int iY = y(i);
        Ix ix = this.M;
        if (ix != null) {
            if (!z) {
                int left = view.getLeft();
                ix.r = view;
                ix.c = -1;
                boolean zH = ix.h(left, iY, 0, 0);
                if (!zH && ix.a == 0 && ix.r != null) {
                    ix.r = null;
                }
            }
        }
        B(i);
    }

    public final void E() {
        V v;
        int iA;
        WeakReference<V> weakReference = this.U;
        if (weakReference == null || (v = weakReference.get()) == null) {
            return;
        }
        Fx.B(524288, v);
        Fx.B(262144, v);
        Fx.B(1048576, v);
        SparseIntArray sparseIntArray = this.c0;
        int i = sparseIntArray.get(0, -1);
        if (i != -1) {
            Fx.B(i, v);
            sparseIntArray.delete(0);
        }
        if (!this.b && this.L != 6) {
            String string = v.getResources().getString(2131820668);
            O4 o4 = new O4(this, 6);
            ArrayList arrayListF = Fx.f(v);
            int i2 = 0;
            while (true) {
                if (i2 >= arrayListF.size()) {
                    int i3 = -1;
                    int i4 = 0;
                    while (true) {
                        int[] iArr = Fx.j;
                        if (i4 >= iArr.length || i3 != -1) {
                            break;
                        }
                        int i5 = iArr[i4];
                        boolean z = true;
                        for (int i6 = 0; i6 < arrayListF.size(); i6++) {
                            z &= ((C0494m0.a) arrayListF.get(i6)).a() != i5;
                        }
                        if (z) {
                            i3 = i5;
                        }
                        i4++;
                    }
                    iA = i3;
                    break;
                }
                if (TextUtils.equals(string, ((C0494m0.a) arrayListF.get(i2)).b())) {
                    iA = ((C0494m0.a) arrayListF.get(i2)).a();
                    break;
                }
                i2++;
            }
            if (iA != -1) {
                C0494m0.a aVar = new C0494m0.a(null, iA, string, o4, null);
                if (Build.VERSION.SDK_INT >= 21) {
                    View.AccessibilityDelegate accessibilityDelegateD = Fx.d(v);
                    L l = accessibilityDelegateD == null ? null : accessibilityDelegateD instanceof L.a ? ((L.a) accessibilityDelegateD).a : new L(accessibilityDelegateD);
                    if (l == null) {
                        l = new L();
                    }
                    Fx.G(v, l);
                    Fx.C(aVar.a(), v);
                    Fx.f(v).add(aVar);
                    Fx.u(0, v);
                }
            }
            sparseIntArray.put(0, iA);
        }
        if (this.I && this.L != 5) {
            Fx.D(v, C0494m0.a.j, new O4(this, 5));
        }
        int i7 = this.L;
        if (i7 == 3) {
            Fx.D(v, C0494m0.a.i, new O4(this, this.b ? 4 : 6));
            return;
        }
        if (i7 == 4) {
            Fx.D(v, C0494m0.a.h, new O4(this, this.b ? 3 : 6));
        } else {
            if (i7 != 6) {
                return;
            }
            Fx.D(v, C0494m0.a.i, new O4(this, 4));
            Fx.D(v, C0494m0.a.h, new O4(this, 3));
        }
    }

    public final void F(int i, boolean z) {
        float f;
        C0551nl c0551nl = this.i;
        ValueAnimator valueAnimator = this.B;
        if (i == 2) {
            return;
        }
        boolean z2 = this.L == 3 && (this.x || x() == 0);
        if (this.z == z2 || c0551nl == null) {
            return;
        }
        this.z = z2;
        if (z && valueAnimator != null) {
            if (valueAnimator.isRunning()) {
                valueAnimator.reverse();
                return;
            }
            f = z2 ? 0.0f : 1.0f;
            valueAnimator.setFloatValues(1.0f - f, f);
            valueAnimator.start();
            return;
        }
        if (valueAnimator != null && valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
        f = this.z ? 0.0f : 1.0f;
        C0551nl.b bVar = c0551nl.b;
        if (bVar.j != f) {
            bVar.j = f;
            c0551nl.f = true;
            c0551nl.invalidateSelf();
        }
    }

    public final void G(boolean z) {
        WeakReference<V> weakReference = this.U;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = weakReference.get().getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (Build.VERSION.SDK_INT >= 16 && z) {
                if (this.b0 != null) {
                    return;
                } else {
                    this.b0 = new HashMap(childCount);
                }
            }
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                if (childAt != this.U.get() && z && Build.VERSION.SDK_INT >= 16) {
                    this.b0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                }
            }
            if (z) {
                return;
            }
            this.b0 = null;
        }
    }

    public final void H() {
        V v;
        if (this.U != null) {
            s();
            if (this.L != 4 || (v = this.U.get()) == null) {
                return;
            }
            v.requestLayout();
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void c(CoordinatorLayout.f fVar) {
        this.U = null;
        this.M = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void f() {
        this.U = null;
        this.M = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean g(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        Ix ix;
        if (!v.isShown() || !this.K) {
            this.N = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.Y = -1;
            VelocityTracker velocityTracker = this.X;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.X = null;
            }
        }
        if (this.X == null) {
            this.X = VelocityTracker.obtain();
        }
        this.X.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x = (int) motionEvent.getX();
            this.Z = (int) motionEvent.getY();
            if (this.L != 2) {
                WeakReference<View> weakReference = this.V;
                View view = weakReference != null ? weakReference.get() : null;
                if (view != null && coordinatorLayout.p(view, x, this.Z)) {
                    this.Y = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.a0 = true;
                }
            }
            this.N = this.Y == -1 && !coordinatorLayout.p(v, x, this.Z);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.a0 = false;
            this.Y = -1;
            if (this.N) {
                this.N = false;
                return false;
            }
        }
        if (!this.N && (ix = this.M) != null && ix.p(motionEvent)) {
            return true;
        }
        WeakReference<View> weakReference2 = this.V;
        View view2 = weakReference2 != null ? weakReference2.get() : null;
        return (actionMasked != 2 || view2 == null || this.N || this.L == 1 || coordinatorLayout.p(view2, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.M == null || Math.abs(((float) this.Z) - motionEvent.getY()) <= ((float) this.M.b)) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean h(CoordinatorLayout coordinatorLayout, V v, int i) {
        if (Fx.i(coordinatorLayout) && !Fx.i(v)) {
            v.setFitsSystemWindows(true);
        }
        int i2 = 0;
        if (this.U == null) {
            this.g = coordinatorLayout.getResources().getDimensionPixelSize(2131165297);
            int i3 = Build.VERSION.SDK_INT;
            boolean z = (i3 < 29 || this.n || this.f) ? false : true;
            if (this.o || this.p || this.q || this.s || this.t || this.u || z) {
                Fx.M(v, new C0314gy(new N4(this, z), new C0420jy.b(Fx.p(v), v.getPaddingTop(), Fx.o(v), v.getPaddingBottom())));
                if (Fx.s(v)) {
                    Fx.E(v);
                } else {
                    v.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0350hy());
                }
            }
            C0512mi c0512mi = new C0512mi(v);
            if (i3 >= 30) {
                v.setWindowInsetsAnimationCallback(new Sy.d.a(c0512mi));
            } else if (i3 >= 21) {
                Object tag = v.getTag(2131296875);
                Sy.c.a aVar = new Sy.c.a(v, c0512mi);
                v.setTag(2131296883, aVar);
                if (tag == null) {
                    v.setOnApplyWindowInsetsListener(aVar);
                }
            }
            this.U = new WeakReference<>(v);
            C0551nl c0551nl = this.i;
            if (c0551nl != null) {
                Fx.J(v, c0551nl);
                C0551nl c0551nl2 = this.i;
                float fG = this.H;
                if (fG == -1.0f) {
                    fG = Fx.g(v);
                }
                c0551nl2.k(fG);
            } else {
                ColorStateList colorStateList = this.j;
                if (colorStateList != null) {
                    Fx.K(v, colorStateList);
                }
            }
            E();
            if (Fx.j(v) == 0) {
                Fx.L(v, 1);
            }
        }
        if (this.M == null) {
            this.M = new Ix(coordinatorLayout.getContext(), coordinatorLayout, this.d0);
        }
        int top = v.getTop();
        coordinatorLayout.r(i, v);
        this.S = coordinatorLayout.getWidth();
        this.T = coordinatorLayout.getHeight();
        int height = v.getHeight();
        this.R = height;
        int i4 = this.T;
        int i5 = i4 - height;
        int i6 = this.w;
        if (i5 < i6) {
            if (this.r) {
                this.R = i4;
            } else {
                this.R = i4 - i6;
            }
        }
        this.D = Math.max(0, i4 - this.R);
        this.E = (int) ((1.0f - this.F) * this.T);
        s();
        int i7 = this.L;
        if (i7 == 3) {
            Fx.w(x(), v);
        } else if (i7 == 6) {
            Fx.w(this.E, v);
        } else if (this.I && i7 == 5) {
            Fx.w(this.T, v);
        } else if (i7 == 4) {
            Fx.w(this.G, v);
        } else if (i7 == 1 || i7 == 2) {
            Fx.w(top - v.getTop(), v);
        }
        F(this.L, false);
        this.V = new WeakReference<>(v(v));
        while (true) {
            ArrayList<c> arrayList = this.W;
            if (i2 >= arrayList.size()) {
                return true;
            }
            arrayList.get(i2).getClass();
            i2++;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean i(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(w(i, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, this.k, marginLayoutParams.width), w(i3, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, this.l, marginLayoutParams.height));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean j(View view) {
        WeakReference<View> weakReference = this.V;
        return (weakReference == null || view != weakReference.get() || this.L == 3) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void k(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr, int i3) {
        if (i3 == 1) {
            return;
        }
        WeakReference<View> weakReference = this.V;
        if (view != (weakReference != null ? weakReference.get() : null)) {
            return;
        }
        int top = v.getTop();
        int i4 = top - i2;
        if (i2 > 0) {
            if (i4 < x()) {
                int iX = top - x();
                iArr[1] = iX;
                Fx.w(-iX, v);
                B(3);
            } else {
                if (!this.K) {
                    return;
                }
                iArr[1] = i2;
                Fx.w(-i2, v);
                B(1);
            }
        } else if (i2 < 0 && !view.canScrollVertically(-1)) {
            int i5 = this.G;
            if (i4 > i5 && !this.I) {
                int i6 = top - i5;
                iArr[1] = i6;
                Fx.w(-i6, v);
                B(4);
            } else {
                if (!this.K) {
                    return;
                }
                iArr[1] = i2;
                Fx.w(-i2, v);
                B(1);
            }
        }
        u(v.getTop());
        this.O = i2;
        this.P = true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void n(View view, Parcelable parcelable) {
        d dVar = (d) parcelable;
        int i = this.a;
        if (i != 0) {
            if (i == -1 || (i & 1) == 1) {
                this.e = dVar.e;
            }
            if (i == -1 || (i & 2) == 2) {
                this.b = dVar.f;
            }
            if (i == -1 || (i & 4) == 4) {
                this.I = dVar.g;
            }
            if (i == -1 || (i & 8) == 8) {
                this.J = dVar.h;
            }
        }
        int i2 = dVar.d;
        if (i2 == 1 || i2 == 2) {
            this.L = 4;
        } else {
            this.L = i2;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final Parcelable o(View view) {
        return new d(View.BaseSavedState.EMPTY_STATE, this);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean p(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i, int i2) {
        this.O = 0;
        this.P = false;
        return (i & 2) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    /* JADX WARN: Code duplicated, block: B:37:0x0074  */
    /* JADX WARN: Code duplicated, block: B:39:0x0078  */
    /* JADX WARN: Code duplicated, block: B:42:0x0083  */
    /* JADX WARN: Code duplicated, block: B:45:0x0093  */
    /* JADX WARN: Code duplicated, block: B:47:0x0097  */
    /* JADX WARN: Code duplicated, block: B:48:0x0099  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ae  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void q(CoordinatorLayout coordinatorLayout, V v, View view, int i) {
        int top;
        int top2;
        int i2;
        float yVelocity;
        int i3 = 3;
        if (v.getTop() == x()) {
            B(3);
            return;
        }
        WeakReference<View> weakReference = this.V;
        if (weakReference != null && view == weakReference.get() && this.P) {
            if (this.O > 0) {
                if (!this.b && v.getTop() > this.E) {
                    i3 = 6;
                }
            } else if (this.I) {
                VelocityTracker velocityTracker = this.X;
                if (velocityTracker == null) {
                    yVelocity = 0.0f;
                } else {
                    velocityTracker.computeCurrentVelocity(1000, this.c);
                    yVelocity = this.X.getYVelocity(this.Y);
                }
                if (C(v, yVelocity)) {
                    i3 = 5;
                } else if (this.O == 0) {
                    top2 = v.getTop();
                    if (this.b) {
                        i2 = this.E;
                        if (top2 < i2) {
                            if (top2 >= Math.abs(top2 - this.G)) {
                            }
                        } else if (Math.abs(top2 - i2) < Math.abs(top2 - this.G)) {
                            i3 = 4;
                        }
                        i3 = 6;
                    } else if (Math.abs(top2 - this.D) >= Math.abs(top2 - this.G)) {
                        i3 = 4;
                    }
                } else {
                    if (!this.b) {
                        top = v.getTop();
                        if (Math.abs(top - this.E) < Math.abs(top - this.G)) {
                            i3 = 6;
                        }
                    }
                    i3 = 4;
                }
            } else if (this.O == 0) {
                top2 = v.getTop();
                if (this.b) {
                    i2 = this.E;
                    if (top2 < i2) {
                        if (top2 >= Math.abs(top2 - this.G)) {
                        }
                    } else if (Math.abs(top2 - i2) < Math.abs(top2 - this.G)) {
                        i3 = 4;
                    }
                    i3 = 6;
                } else if (Math.abs(top2 - this.D) >= Math.abs(top2 - this.G)) {
                    i3 = 4;
                }
            } else {
                if (!this.b) {
                    top = v.getTop();
                    if (Math.abs(top - this.E) < Math.abs(top - this.G)) {
                        i3 = 6;
                    }
                }
                i3 = 4;
            }
            D(v, i3, false);
            this.P = false;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean r(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        if (!v.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        int i = this.L;
        if (i == 1 && actionMasked == 0) {
            return true;
        }
        Ix ix = this.M;
        if (ix != null && (this.K || i == 1)) {
            ix.j(motionEvent);
        }
        if (actionMasked == 0) {
            this.Y = -1;
            VelocityTracker velocityTracker = this.X;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.X = null;
            }
        }
        if (this.X == null) {
            this.X = VelocityTracker.obtain();
        }
        this.X.addMovement(motionEvent);
        if (this.M != null && ((this.K || this.L == 1) && actionMasked == 2 && !this.N)) {
            float fAbs = Math.abs(this.Z - motionEvent.getY());
            Ix ix2 = this.M;
            if (fAbs > ix2.b) {
                ix2.b(motionEvent.getPointerId(motionEvent.getActionIndex()), v);
            }
        }
        return !this.N;
    }

    public final void s() {
        int iT = t();
        if (this.b) {
            this.G = Math.max(this.T - iT, this.D);
        } else {
            this.G = this.T - iT;
        }
    }

    public final int t() {
        int i;
        if (this.f) {
            return Math.min(Math.max(this.g, this.T - ((this.S * 9) / 16)), this.R) + this.v;
        }
        return (this.n || this.o || (i = this.m) <= 0) ? this.e + this.v : Math.max(this.e, i + this.h);
    }

    public final void u(int i) {
        if (this.U.get() != null) {
            ArrayList<c> arrayList = this.W;
            if (arrayList.isEmpty()) {
                return;
            }
            int i2 = this.G;
            if (i <= i2 && i2 != x()) {
                x();
            }
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList.get(i3).a();
            }
        }
    }

    public final int x() {
        if (this.b) {
            return this.D;
        }
        return Math.max(this.C, this.r ? 0 : this.w);
    }

    public final int y(int i) {
        if (i == 3) {
            return x();
        }
        if (i == 4) {
            return this.G;
        }
        if (i == 5) {
            return this.T;
        }
        if (i == 6) {
            return this.E;
        }
        throw new IllegalArgumentException(Yt.c(i, "Invalid state to get top offset: "));
    }

    public final void z(int i) {
        if (i == -1) {
            if (this.f) {
                return;
            } else {
                this.f = true;
            }
        } else {
            if (!this.f && this.e == i) {
                return;
            }
            this.f = false;
            this.e = Math.max(0, i);
        }
        H();
    }

    public static class d extends AbstractC0421k {
        public static final Parcelable.Creator<d> CREATOR = new a();
        public final int d;
        public final int e;
        public final boolean f;
        public final boolean g;
        public final boolean h;

        public class a implements Parcelable.ClassLoaderCreator<d> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final d createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new d(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new d[i];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new d(parcel, (ClassLoader) null);
            }
        }

        public d(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.d = parcel.readInt();
            this.e = parcel.readInt();
            this.f = parcel.readInt() == 1;
            this.g = parcel.readInt() == 1;
            this.h = parcel.readInt() == 1;
        }

        @Override // defpackage.AbstractC0421k, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.d);
            parcel.writeInt(this.e);
            parcel.writeInt(this.f ? 1 : 0);
            parcel.writeInt(this.g ? 1 : 0);
            parcel.writeInt(this.h ? 1 : 0);
        }

        public d(AbsSavedState absSavedState, BottomSheetBehavior bottomSheetBehavior) {
            super(absSavedState);
            this.d = bottomSheetBehavior.L;
            this.e = bottomSheetBehavior.e;
            this.f = bottomSheetBehavior.b;
            this.g = bottomSheetBehavior.I;
            this.h = bottomSheetBehavior.J;
        }
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i;
        boolean z;
        int i2;
        super(context, attributeSet);
        this.a = 0;
        this.b = true;
        this.k = -1;
        this.l = -1;
        this.A = new e();
        this.F = 0.5f;
        this.H = -1.0f;
        this.K = true;
        this.L = 4;
        this.Q = 0.1f;
        this.W = new ArrayList<>();
        this.c0 = new SparseIntArray();
        this.d0 = new b();
        this.h = context.getResources().getDimensionPixelSize(2131165869);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0628pq.b);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            this.j = C0515ml.b(context, typedArrayObtainStyledAttributes, 3);
        }
        if (typedArrayObtainStyledAttributes.hasValue(21)) {
            this.y = new C0845vs(C0845vs.b(context, attributeSet, 2130968705, 2131886938));
        }
        C0845vs c0845vs = this.y;
        if (c0845vs != null) {
            C0551nl c0551nl = new C0551nl(c0845vs);
            this.i = c0551nl;
            c0551nl.j(context);
            ColorStateList colorStateList = this.j;
            if (colorStateList != null) {
                this.i.l(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
                this.i.setTint(typedValue.data);
            }
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.B = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.B.addUpdateListener(new M4(this));
        if (Build.VERSION.SDK_INT >= 21) {
            this.H = typedArrayObtainStyledAttributes.getDimension(2, -1.0f);
        }
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            i = -1;
            this.k = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        } else {
            i = -1;
        }
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            this.l = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, i);
        }
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(9);
        if (typedValuePeekValue != null && (i2 = typedValuePeekValue.data) == i) {
            z(i2);
        } else {
            z(typedArrayObtainStyledAttributes.getDimensionPixelSize(9, i));
        }
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(8, false);
        if (this.I != z2) {
            this.I = z2;
            if (!z2 && this.L == 5) {
                A(4);
            }
            E();
        }
        this.n = typedArrayObtainStyledAttributes.getBoolean(13, false);
        boolean z3 = typedArrayObtainStyledAttributes.getBoolean(6, true);
        if (this.b == z3) {
            z = true;
        } else {
            this.b = z3;
            if (this.U != null) {
                s();
            }
            B((this.b && this.L == 6) ? 3 : this.L);
            z = true;
            F(this.L, true);
            E();
        }
        this.J = typedArrayObtainStyledAttributes.getBoolean(12, false);
        this.K = typedArrayObtainStyledAttributes.getBoolean(4, z);
        this.a = typedArrayObtainStyledAttributes.getInt(10, 0);
        float f = typedArrayObtainStyledAttributes.getFloat(7, 0.5f);
        if (f > 0.0f && f < 1.0f) {
            this.F = f;
            if (this.U != null) {
                this.E = (int) ((1.0f - f) * this.T);
            }
            TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(5);
            if (typedValuePeekValue2 != null && typedValuePeekValue2.type == 16) {
                int i3 = typedValuePeekValue2.data;
                if (i3 >= 0) {
                    this.C = i3;
                    F(this.L, true);
                } else {
                    throw new IllegalArgumentException("offset must be greater than or equal to 0");
                }
            } else {
                int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(5, 0);
                if (dimensionPixelOffset >= 0) {
                    this.C = dimensionPixelOffset;
                    F(this.L, true);
                } else {
                    throw new IllegalArgumentException("offset must be greater than or equal to 0");
                }
            }
            this.d = typedArrayObtainStyledAttributes.getInt(11, HttpConnection.HTTP_INTERNAL_ERROR);
            this.o = typedArrayObtainStyledAttributes.getBoolean(17, false);
            this.p = typedArrayObtainStyledAttributes.getBoolean(18, false);
            this.q = typedArrayObtainStyledAttributes.getBoolean(19, false);
            this.r = typedArrayObtainStyledAttributes.getBoolean(20, true);
            this.s = typedArrayObtainStyledAttributes.getBoolean(14, false);
            this.t = typedArrayObtainStyledAttributes.getBoolean(15, false);
            this.u = typedArrayObtainStyledAttributes.getBoolean(16, false);
            this.x = typedArrayObtainStyledAttributes.getBoolean(23, true);
            typedArrayObtainStyledAttributes.recycle();
            this.c = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
            return;
        }
        throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void l(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int[] iArr) {
    }
}
