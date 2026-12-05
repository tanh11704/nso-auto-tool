package com.google.android.material.sidesheet;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.sidesheet.SideSheetBehavior;
import defpackage.AbstractC0421k;
import defpackage.C0378ir;
import defpackage.C0494m0;
import defpackage.C0509mf;
import defpackage.C0515ml;
import defpackage.C0551nl;
import defpackage.C0628pq;
import defpackage.C0845vs;
import defpackage.Es;
import defpackage.Fx;
import defpackage.InterfaceC0638q0;
import defpackage.Ix;
import defpackage.Ls;
import defpackage.V4;
import defpackage.Yt;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import javax.microedition.io.HttpConnection;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class SideSheetBehavior<V extends View> extends CoordinatorLayout.c<V> {
    public final C0378ir a;
    public final C0551nl b;
    public final ColorStateList c;
    public final C0845vs d;
    public final SideSheetBehavior<V>.c e;
    public final float f;
    public final boolean g;
    public int h;
    public Ix i;
    public boolean j;
    public final float k;
    public int l;
    public int m;
    public int n;
    public WeakReference<V> o;
    public WeakReference<View> p;
    public final int q;
    public VelocityTracker r;
    public int s;
    public final LinkedHashSet t;
    public final a u;

    public class a extends Ix.c {
        public a() {
        }

        @Override // Ix.c
        public final int a(int i, View view) {
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            return C0509mf.j(i, sideSheetBehavior.a.a(), sideSheetBehavior.m);
        }

        @Override // Ix.c
        public final int b(int i, View view) {
            return view.getTop();
        }

        @Override // Ix.c
        public final int c(View view) {
            return SideSheetBehavior.this.m;
        }

        @Override // Ix.c
        public final void f(int i) {
            if (i == 1) {
                SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
                if (sideSheetBehavior.g) {
                    sideSheetBehavior.s(1);
                }
            }
        }

        @Override // Ix.c
        public final void g(View view, int i, int i2) {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            WeakReference<View> weakReference = sideSheetBehavior.p;
            View view2 = weakReference != null ? weakReference.get() : null;
            if (view2 != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams()) != null) {
                C0378ir c0378ir = sideSheetBehavior.a;
                int left = view.getLeft();
                view.getRight();
                int i3 = c0378ir.a.m;
                if (left <= i3) {
                    marginLayoutParams.rightMargin = i3 - left;
                }
                view2.setLayoutParams(marginLayoutParams);
            }
            LinkedHashSet linkedHashSet = sideSheetBehavior.t;
            if (linkedHashSet.isEmpty()) {
                return;
            }
            C0378ir c0378ir2 = sideSheetBehavior.a;
            int i4 = c0378ir2.a.m;
            c0378ir2.a();
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                ((Es) it.next()).b();
            }
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0048  */
        @Override // Ix.c
        public final void h(View view, float f, float f2) {
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            C0378ir c0378ir = sideSheetBehavior.a;
            c0378ir.getClass();
            int i = 3;
            if (f >= 0.0f) {
                float right = view.getRight();
                SideSheetBehavior<? extends View> sideSheetBehavior2 = c0378ir.a;
                if (Math.abs((sideSheetBehavior2.k * f) + right) > 0.5f) {
                    if ((Math.abs(f) > Math.abs(f2) && f2 > HttpConnection.HTTP_INTERNAL_ERROR) || view.getLeft() > (sideSheetBehavior2.m - c0378ir.a()) / 2) {
                        i = 5;
                    }
                } else if (f == 0.0f || Math.abs(f) <= Math.abs(f2)) {
                    int left = view.getLeft();
                    if (Math.abs(left - c0378ir.a()) >= Math.abs(left - sideSheetBehavior2.m)) {
                        i = 5;
                    }
                } else {
                    i = 5;
                }
            }
            sideSheetBehavior.u(view, i, true);
        }

        @Override // Ix.c
        public final boolean i(int i, View view) {
            WeakReference<V> weakReference;
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            return (sideSheetBehavior.h == 1 || (weakReference = sideSheetBehavior.o) == null || weakReference.get() != view) ? false : true;
        }
    }

    public class c {
        public int a;
        public boolean b;
        public final V4 c = new V4(18, this);

        public c() {
        }

        public final void a(int i) {
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            WeakReference<V> weakReference = sideSheetBehavior.o;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.a = i;
            if (this.b) {
                return;
            }
            Fx.z(sideSheetBehavior.o.get(), this.c);
            this.b = true;
        }
    }

    public SideSheetBehavior() {
        this.e = new c();
        this.g = true;
        this.h = 5;
        this.k = 0.1f;
        this.q = -1;
        this.t = new LinkedHashSet();
        this.u = new a();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void c(CoordinatorLayout.f fVar) {
        this.o = null;
        this.i = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void f() {
        this.o = null;
        this.i = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean g(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        Ix ix;
        VelocityTracker velocityTracker;
        if ((!v.isShown() && Fx.e(v) == null) || !this.g) {
            this.j = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0 && (velocityTracker = this.r) != null) {
            velocityTracker.recycle();
            this.r = null;
        }
        if (this.r == null) {
            this.r = VelocityTracker.obtain();
        }
        this.r.addMovement(motionEvent);
        if (actionMasked == 0) {
            this.s = (int) motionEvent.getX();
        } else if ((actionMasked == 1 || actionMasked == 3) && this.j) {
            this.j = false;
            return false;
        }
        return (this.j || (ix = this.i) == null || !ix.p(motionEvent)) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean h(CoordinatorLayout coordinatorLayout, V v, int i) {
        int i2;
        int i3;
        View viewFindViewById;
        if (Fx.i(coordinatorLayout) && !Fx.i(v)) {
            v.setFitsSystemWindows(true);
        }
        int left = 0;
        if (this.o == null) {
            this.o = new WeakReference<>(v);
            C0551nl c0551nl = this.b;
            if (c0551nl != null) {
                Fx.J(v, c0551nl);
                C0551nl c0551nl2 = this.b;
                float fG = this.f;
                if (fG == -1.0f) {
                    fG = Fx.g(v);
                }
                c0551nl2.k(fG);
            } else {
                ColorStateList colorStateList = this.c;
                if (colorStateList != null) {
                    Fx.K(v, colorStateList);
                }
            }
            int i4 = this.h == 5 ? 4 : 0;
            if (v.getVisibility() != i4) {
                v.setVisibility(i4);
            }
            v();
            if (Fx.j(v) == 0) {
                Fx.L(v, 1);
            }
            if (Fx.e(v) == null) {
                Fx.I(v, v.getResources().getString(2131821025));
            }
        }
        if (this.i == null) {
            this.i = new Ix(coordinatorLayout.getContext(), coordinatorLayout, this.u);
        }
        C0378ir c0378ir = this.a;
        c0378ir.getClass();
        int left2 = v.getLeft() - c0378ir.a.n;
        coordinatorLayout.r(i, v);
        this.m = coordinatorLayout.getWidth();
        this.l = v.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v.getLayoutParams();
        if (marginLayoutParams != null) {
            this.a.getClass();
            i2 = marginLayoutParams.rightMargin;
        } else {
            i2 = 0;
        }
        this.n = i2;
        int i5 = this.h;
        if (i5 == 1 || i5 == 2) {
            C0378ir c0378ir2 = this.a;
            c0378ir2.getClass();
            left = left2 - (v.getLeft() - c0378ir2.a.n);
        } else if (i5 != 3) {
            if (i5 != 5) {
                throw new IllegalStateException("Unexpected value: " + this.h);
            }
            left = this.a.a.m;
        }
        Fx.v(left, v);
        if (this.p == null && (i3 = this.q) != -1 && (viewFindViewById = coordinatorLayout.findViewById(i3)) != null) {
            this.p = new WeakReference<>(viewFindViewById);
        }
        for (Es es : this.t) {
            if (es instanceof Ls) {
                ((Ls) es).getClass();
            }
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean i(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void n(View view, Parcelable parcelable) {
        int i = ((b) parcelable).d;
        if (i == 1 || i == 2) {
            i = 5;
        }
        this.h = i;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final Parcelable o(View view) {
        return new b(View.BaseSavedState.EMPTY_STATE, this);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean r(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        if (!v.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.h == 1 && actionMasked == 0) {
            return true;
        }
        if (t()) {
            this.i.j(motionEvent);
        }
        if (actionMasked == 0 && (velocityTracker = this.r) != null) {
            velocityTracker.recycle();
            this.r = null;
        }
        if (this.r == null) {
            this.r = VelocityTracker.obtain();
        }
        this.r.addMovement(motionEvent);
        if (t() && actionMasked == 2 && !this.j && t()) {
            float fAbs = Math.abs(this.s - motionEvent.getX());
            Ix ix = this.i;
            if (fAbs > ix.b) {
                ix.b(motionEvent.getPointerId(motionEvent.getActionIndex()), v);
            }
        }
        return !this.j;
    }

    public final void s(int i) {
        V v;
        if (this.h == i) {
            return;
        }
        this.h = i;
        WeakReference<V> weakReference = this.o;
        if (weakReference == null || (v = weakReference.get()) == null) {
            return;
        }
        int i2 = this.h == 5 ? 4 : 0;
        if (v.getVisibility() != i2) {
            v.setVisibility(i2);
        }
        Iterator it = this.t.iterator();
        while (it.hasNext()) {
            ((Es) it.next()).a();
        }
        v();
    }

    public final boolean t() {
        return this.i != null && (this.g || this.h == 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
    
        if (r0.o(r1, r3.getTop()) != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0052, code lost:
    
        if (r3 != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
    
        s(2);
        r2.e.a(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u(View view, int i, boolean z) {
        int iA;
        SideSheetBehavior<? extends View> sideSheetBehavior = this.a.a;
        if (i == 3) {
            iA = sideSheetBehavior.a.a();
        } else {
            if (i != 5) {
                sideSheetBehavior.getClass();
                throw new IllegalArgumentException(Yt.c(i, "Invalid state to get outer edge offset: "));
            }
            iA = sideSheetBehavior.a.a.m;
        }
        Ix ix = sideSheetBehavior.i;
        if (ix != null) {
            if (!z) {
                int top = view.getTop();
                ix.r = view;
                ix.c = -1;
                boolean zH = ix.h(iA, top, 0, 0);
                if (!zH && ix.a == 0 && ix.r != null) {
                    ix.r = null;
                }
            }
        }
        s(i);
    }

    public final void v() {
        V v;
        WeakReference<V> weakReference = this.o;
        if (weakReference == null || (v = weakReference.get()) == null) {
            return;
        }
        Fx.B(262144, v);
        Fx.B(1048576, v);
        final int i = 5;
        if (this.h != 5) {
            Fx.D(v, C0494m0.a.j, new InterfaceC0638q0() { // from class: Ks
                @Override // defpackage.InterfaceC0638q0
                public final boolean a(View view) {
                    SideSheetBehavior sideSheetBehavior = this.a;
                    sideSheetBehavior.getClass();
                    int i2 = i;
                    if (i2 == 1 || i2 == 2) {
                        throw new IllegalArgumentException(Yt.d(new StringBuilder("STATE_"), i2 == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
                    }
                    Reference reference = sideSheetBehavior.o;
                    if (reference == null || reference.get() == null) {
                        sideSheetBehavior.s(i2);
                    } else {
                        View view2 = (View) sideSheetBehavior.o.get();
                        RunnableC0653qf runnableC0653qf = new RunnableC0653qf(i2, 2, sideSheetBehavior);
                        ViewParent parent = view2.getParent();
                        if (parent != null && parent.isLayoutRequested() && Fx.s(view2)) {
                            view2.post(runnableC0653qf);
                        } else {
                            runnableC0653qf.run();
                        }
                    }
                    return true;
                }
            });
        }
        final int i2 = 3;
        if (this.h != 3) {
            Fx.D(v, C0494m0.a.h, new InterfaceC0638q0() { // from class: Ks
                @Override // defpackage.InterfaceC0638q0
                public final boolean a(View view) {
                    SideSheetBehavior sideSheetBehavior = this.a;
                    sideSheetBehavior.getClass();
                    int i3 = i2;
                    if (i3 == 1 || i3 == 2) {
                        throw new IllegalArgumentException(Yt.d(new StringBuilder("STATE_"), i3 == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
                    }
                    Reference reference = sideSheetBehavior.o;
                    if (reference == null || reference.get() == null) {
                        sideSheetBehavior.s(i3);
                    } else {
                        View view2 = (View) sideSheetBehavior.o.get();
                        RunnableC0653qf runnableC0653qf = new RunnableC0653qf(i3, 2, sideSheetBehavior);
                        ViewParent parent = view2.getParent();
                        if (parent != null && parent.isLayoutRequested() && Fx.s(view2)) {
                            view2.post(runnableC0653qf);
                        } else {
                            runnableC0653qf.run();
                        }
                    }
                    return true;
                }
            });
        }
    }

    public static class b extends AbstractC0421k {
        public static final Parcelable.Creator<b> CREATOR = new a();
        public final int d;

        public class a implements Parcelable.ClassLoaderCreator<b> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final b createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new b(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new b[i];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new b(parcel, (ClassLoader) null);
            }
        }

        public b(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.d = parcel.readInt();
        }

        @Override // defpackage.AbstractC0421k, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.d);
        }

        public b(AbsSavedState absSavedState, SideSheetBehavior sideSheetBehavior) {
            super(absSavedState);
            this.d = sideSheetBehavior.h;
        }
    }

    public SideSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = new c();
        this.g = true;
        this.h = 5;
        this.k = 0.1f;
        this.q = -1;
        this.t = new LinkedHashSet();
        this.u = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0628pq.x);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            this.c = C0515ml.b(context, typedArrayObtainStyledAttributes, 3);
        }
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            this.d = new C0845vs(C0845vs.b(context, attributeSet, 0, 2131887080));
        }
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(5, -1);
            this.q = resourceId;
            WeakReference<View> weakReference = this.p;
            if (weakReference != null) {
                weakReference.clear();
            }
            this.p = null;
            WeakReference<V> weakReference2 = this.o;
            if (weakReference2 != null) {
                V v = weakReference2.get();
                if (resourceId != -1 && Fx.t(v)) {
                    v.requestLayout();
                }
            }
        }
        C0845vs c0845vs = this.d;
        if (c0845vs != null) {
            C0551nl c0551nl = new C0551nl(c0845vs);
            this.b = c0551nl;
            c0551nl.j(context);
            ColorStateList colorStateList = this.c;
            if (colorStateList != null) {
                this.b.l(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
                this.b.setTint(typedValue.data);
            }
        }
        this.f = typedArrayObtainStyledAttributes.getDimension(2, -1.0f);
        this.g = typedArrayObtainStyledAttributes.getBoolean(4, true);
        typedArrayObtainStyledAttributes.recycle();
        if (this.a == null) {
            this.a = new C0378ir(this);
        }
        ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
