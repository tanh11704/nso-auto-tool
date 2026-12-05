package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import defpackage.AbstractC0421k;
import defpackage.C0162cp;
import defpackage.C0448kq;
import defpackage.C0506mc;
import defpackage.C0864wb;
import defpackage.C0876wn;
import defpackage.C0941yg;
import defpackage.Da;
import defpackage.Dc;
import defpackage.Fx;
import defpackage.Hn;
import defpackage.Ms;
import defpackage.Mx;
import defpackage.P5;
import defpackage.Pm;
import defpackage.Qm;
import defpackage.Ty;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class CoordinatorLayout extends ViewGroup implements Pm, Qm {
    public static final String u;
    public static final Class<?>[] v;
    public static final ThreadLocal<Map<String, Constructor<c>>> w;
    public static final i x;
    public static final C0162cp y;
    public final ArrayList b;
    public final C0506mc c;
    public final ArrayList d;
    public final ArrayList e;
    public final int[] f;
    public final int[] g;
    public boolean h;
    public boolean i;
    public final int[] j;
    public View k;
    public View l;
    public g m;
    public boolean n;
    public Ty o;
    public boolean p;
    public Drawable q;
    public ViewGroup.OnHierarchyChangeListener r;
    public a s;
    public final C0864wb t;

    public class a implements Hn {
        public a() {
        }

        @Override // defpackage.Hn
        public final Ty b(View view, Ty ty) {
            CoordinatorLayout coordinatorLayout = CoordinatorLayout.this;
            if (!C0876wn.a(coordinatorLayout.o, ty)) {
                coordinatorLayout.o = ty;
                boolean z = ty.d() > 0;
                coordinatorLayout.p = z;
                coordinatorLayout.setWillNotDraw(!z && coordinatorLayout.getBackground() == null);
                Ty.k kVar = ty.a;
                if (!kVar.m()) {
                    int childCount = coordinatorLayout.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = coordinatorLayout.getChildAt(i);
                        if (Fx.i(childAt) && ((f) childAt.getLayoutParams()).a != null && kVar.m()) {
                            break;
                        }
                    }
                }
                coordinatorLayout.requestLayout();
            }
            return ty;
        }
    }

    public interface b {
        c getBehavior();
    }

    public static abstract class c<V extends View> {
        public c() {
        }

        public boolean a(View view, Rect rect) {
            return false;
        }

        public boolean b(View view, View view2) {
            return false;
        }

        public boolean d(CoordinatorLayout coordinatorLayout, V v, View view) {
            return false;
        }

        public boolean g(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
            return false;
        }

        public boolean h(CoordinatorLayout coordinatorLayout, V v, int i) {
            return false;
        }

        public boolean i(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
            return false;
        }

        public boolean j(View view) {
            return false;
        }

        public void l(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int[] iArr) {
            iArr[0] = iArr[0] + i2;
            iArr[1] = iArr[1] + i3;
        }

        public boolean m(CoordinatorLayout coordinatorLayout, V v, Rect rect, boolean z) {
            return false;
        }

        public Parcelable o(View view) {
            return View.BaseSavedState.EMPTY_STATE;
        }

        public boolean p(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i, int i2) {
            return false;
        }

        public boolean r(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
            return false;
        }

        public c(Context context, AttributeSet attributeSet) {
        }

        public void f() {
        }

        public void c(f fVar) {
        }

        public void e(CoordinatorLayout coordinatorLayout, View view) {
        }

        public void n(View view, Parcelable parcelable) {
        }

        public void q(CoordinatorLayout coordinatorLayout, V v, View view, int i) {
        }

        public void k(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr, int i3) {
        }
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Deprecated
    public @interface d {
        Class<? extends c> value();
    }

    public class e implements ViewGroup.OnHierarchyChangeListener {
        public e() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewAdded(View view, View view2) {
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.r;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewRemoved(View view, View view2) {
            CoordinatorLayout coordinatorLayout = CoordinatorLayout.this;
            coordinatorLayout.q(2);
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = coordinatorLayout.r;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    public class g implements ViewTreeObserver.OnPreDrawListener {
        public g() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            CoordinatorLayout.this.q(0);
            return true;
        }
    }

    public static class i implements Comparator<View> {
        @Override // java.util.Comparator
        public final int compare(View view, View view2) {
            View view3 = view;
            View view4 = view2;
            AtomicInteger atomicInteger = Fx.a;
            int i = Build.VERSION.SDK_INT;
            float fM = i >= 21 ? Fx.i.m(view3) : 0.0f;
            float fM2 = i >= 21 ? Fx.i.m(view4) : 0.0f;
            if (fM > fM2) {
                return -1;
            }
            return fM < fM2 ? 1 : 0;
        }
    }

    static {
        Package r0 = CoordinatorLayout.class.getPackage();
        u = r0 != null ? r0.getName() : null;
        if (Build.VERSION.SDK_INT >= 21) {
            x = new i();
        } else {
            x = null;
        }
        v = new Class[]{Context.class, AttributeSet.class};
        w = new ThreadLocal<>();
        y = new C0162cp();
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968911);
        this.b = new ArrayList();
        this.c = new C0506mc(0);
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = new int[2];
        this.g = new int[2];
        this.t = new C0864wb(1);
        int[] iArr = C0448kq.a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 2130968911, 0);
        if (Build.VERSION.SDK_INT >= 29) {
            saveAttributeDataForStyleable(context, iArr, attributeSet, typedArrayObtainStyledAttributes, 2130968911, 0);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            Resources resources = context.getResources();
            int[] intArray = resources.getIntArray(resourceId);
            this.j = intArray;
            float f2 = resources.getDisplayMetrics().density;
            int length = intArray.length;
            for (int i2 = 0; i2 < length; i2++) {
                int[] iArr2 = this.j;
                iArr2[i2] = (int) (iArr2[i2] * f2);
            }
        }
        this.q = typedArrayObtainStyledAttributes.getDrawable(1);
        typedArrayObtainStyledAttributes.recycle();
        y();
        super.setOnHierarchyChangeListener(new e());
        if (Fx.j(this) == 0) {
            Fx.L(this, 1);
        }
    }

    public static Rect a() {
        Rect rect = (Rect) y.a();
        return rect == null ? new Rect() : rect;
    }

    public static void h(int i2, Rect rect, Rect rect2, f fVar, int i3, int i4) {
        int iWidth;
        int iHeight;
        int i5 = fVar.c;
        if (i5 == 0) {
            i5 = 17;
        }
        int iA = C0941yg.a(i5, i2);
        int i6 = fVar.d;
        if ((i6 & 7) == 0) {
            i6 |= 8388611;
        }
        if ((i6 & 112) == 0) {
            i6 |= 48;
        }
        int iA2 = C0941yg.a(i6, i2);
        int i7 = iA & 7;
        int i8 = iA & 112;
        int i9 = iA2 & 7;
        int i10 = iA2 & 112;
        if (i9 != 1) {
            iWidth = i9 != 5 ? rect.left : rect.right;
        } else {
            iWidth = rect.left + (rect.width() / 2);
        }
        if (i10 != 16) {
            iHeight = i10 != 80 ? rect.top : rect.bottom;
        } else {
            iHeight = rect.top + (rect.height() / 2);
        }
        if (i7 == 1) {
            iWidth -= i3 / 2;
        } else if (i7 != 5) {
            iWidth -= i3;
        }
        if (i8 == 16) {
            iHeight -= i4 / 2;
        } else if (i8 != 80) {
            iHeight -= i4;
        }
        rect2.set(iWidth, iHeight, i3 + iWidth, i4 + iHeight);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static f k(View view) {
        f fVar = (f) view.getLayoutParams();
        if (!fVar.b) {
            if (view instanceof b) {
                c behavior = ((b) view).getBehavior();
                if (behavior == null) {
                    Log.e("CoordinatorLayout", "Attached behavior class is null");
                }
                c cVar = fVar.a;
                if (cVar != behavior) {
                    if (cVar != null) {
                        cVar.f();
                    }
                    fVar.a = behavior;
                    fVar.b = true;
                    if (behavior != null) {
                        behavior.c(fVar);
                    }
                }
                fVar.b = true;
            } else {
                d dVar = null;
                for (Class<?> superclass = view.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                    dVar = (d) superclass.getAnnotation(d.class);
                    if (dVar != null) {
                        break;
                    }
                }
                if (dVar != null) {
                    try {
                        c cVarNewInstance = dVar.value().getDeclaredConstructor(null).newInstance(null);
                        c cVar2 = fVar.a;
                        if (cVar2 != cVarNewInstance) {
                            if (cVar2 != null) {
                                cVar2.f();
                            }
                            fVar.a = cVarNewInstance;
                            fVar.b = true;
                            if (cVarNewInstance != null) {
                                cVarNewInstance.c(fVar);
                            }
                        }
                    } catch (Exception e2) {
                        Log.e("CoordinatorLayout", "Default behavior class " + dVar.value().getName() + " could not be instantiated. Did you forget a default constructor?", e2);
                    }
                }
                fVar.b = true;
            }
        }
        return fVar;
    }

    public static void w(int i2, View view) {
        f fVar = (f) view.getLayoutParams();
        int i3 = fVar.i;
        if (i3 != i2) {
            Fx.v(i2 - i3, view);
            fVar.i = i2;
        }
    }

    public static void x(int i2, View view) {
        f fVar = (f) view.getLayoutParams();
        int i3 = fVar.j;
        if (i3 != i2) {
            Fx.w(i2 - i3, view);
            fVar.j = i2;
        }
    }

    public final void b(f fVar, Rect rect, int i2, int i3) {
        int width = getWidth();
        int height = getHeight();
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i2) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i3) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin));
        rect.set(iMax, iMax2, i2 + iMax, i3 + iMax2);
    }

    @Override // defpackage.Pm
    public final void c(View view, View view2, int i2, int i3) {
        C0864wb c0864wb = this.t;
        if (i3 == 1) {
            c0864wb.b = i2;
        } else {
            c0864wb.a = i2;
        }
        this.l = view2;
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            ((f) getChildAt(i4).getLayoutParams()).getClass();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof f) && super.checkLayoutParams(layoutParams);
    }

    public final void d(View view) {
        List list = (List) ((Ms) this.c.b).getOrDefault(view, null);
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            View view2 = (View) list.get(i2);
            c cVar = ((f) view2.getLayoutParams()).a;
            if (cVar != null) {
                cVar.d(this, view2, view);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        c cVar = ((f) view.getLayoutParams()).a;
        if (cVar != null) {
            cVar.getClass();
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.q;
        if ((drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState)) {
            invalidate();
        }
    }

    public final void e(View view, Rect rect, boolean z) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z) {
            g(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    public final ArrayList f(View view) {
        Ms ms = (Ms) this.c.b;
        int i2 = ms.d;
        ArrayList arrayList = null;
        for (int i3 = 0; i3 < i2; i3++) {
            ArrayList arrayList2 = (ArrayList) ms.l(i3);
            if (arrayList2 != null && arrayList2.contains(view)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(ms.j(i3));
            }
        }
        ArrayList arrayList3 = this.e;
        arrayList3.clear();
        if (arrayList != null) {
            arrayList3.addAll(arrayList);
        }
        return arrayList3;
    }

    public final void g(View view, Rect rect) {
        ThreadLocal<Matrix> threadLocal = Mx.a;
        rect.set(0, 0, view.getWidth(), view.getHeight());
        ThreadLocal<Matrix> threadLocal2 = Mx.a;
        Matrix matrix = threadLocal2.get();
        if (matrix == null) {
            matrix = new Matrix();
            threadLocal2.set(matrix);
        } else {
            matrix.reset();
        }
        Mx.a(this, view, matrix);
        ThreadLocal<RectF> threadLocal3 = Mx.b;
        RectF rectF = threadLocal3.get();
        if (rectF == null) {
            rectF = new RectF();
            threadLocal3.set(rectF);
        }
        rectF.set(rect);
        matrix.mapRect(rectF);
        rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new f();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new f(getContext(), attributeSet);
    }

    public final List<View> getDependencySortedChildren() {
        u();
        return Collections.unmodifiableList(this.b);
    }

    public final Ty getLastWindowInsets() {
        return this.o;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C0864wb c0864wb = this.t;
        return c0864wb.b | c0864wb.a;
    }

    public Drawable getStatusBarBackground() {
        return this.q;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingBottom() + getPaddingTop());
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingRight() + getPaddingLeft());
    }

    @Override // defpackage.Pm
    public final void i(View view, int i2, int i3, int[] iArr, int i4) {
        c cVar;
        int childCount = getChildCount();
        boolean z = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.a(i4) && (cVar = fVar.a) != null) {
                    int[] iArr2 = this.f;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    cVar.k(this, childAt, view, i2, i3, iArr2, i4);
                    iMax = i2 > 0 ? Math.max(iMax, iArr2[0]) : Math.min(iMax, iArr2[0]);
                    iMax2 = i3 > 0 ? Math.max(iMax2, iArr2[1]) : Math.min(iMax2, iArr2[1]);
                    z = true;
                }
            }
        }
        iArr[0] = iMax;
        iArr[1] = iMax2;
        if (z) {
            q(1);
        }
    }

    public final int j(int i2) {
        int[] iArr = this.j;
        if (iArr == null) {
            Log.e("CoordinatorLayout", "No keylines defined for " + this + " - attempted index lookup " + i2);
            return 0;
        }
        if (i2 >= 0 && i2 < iArr.length) {
            return iArr[i2];
        }
        Log.e("CoordinatorLayout", "Keyline index " + i2 + " out of range for " + this);
        return 0;
    }

    @Override // defpackage.Pm
    public final void l(int i2, View view) {
        C0864wb c0864wb = this.t;
        if (i2 == 1) {
            c0864wb.b = 0;
        } else {
            c0864wb.a = 0;
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            f fVar = (f) childAt.getLayoutParams();
            if (fVar.a(i2)) {
                c cVar = fVar.a;
                if (cVar != null) {
                    cVar.q(this, childAt, view, i2);
                }
                if (i2 == 0) {
                    fVar.n = false;
                } else if (i2 == 1) {
                    fVar.o = false;
                }
                fVar.p = false;
            }
        }
        this.l = null;
    }

    @Override // defpackage.Qm
    public final void m(View view, int i2, int i3, int i4, int i5, int i6, int[] iArr) {
        c cVar;
        int childCount = getChildCount();
        boolean z = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.a(i6) && (cVar = fVar.a) != null) {
                    int[] iArr2 = this.f;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    cVar.l(this, childAt, i3, i4, i5, iArr2);
                    iMax = i4 > 0 ? Math.max(iMax, iArr2[0]) : Math.min(iMax, iArr2[0]);
                    iMax2 = i5 > 0 ? Math.max(iMax2, iArr2[1]) : Math.min(iMax2, iArr2[1]);
                    z = true;
                }
            }
        }
        iArr[0] = iArr[0] + iMax;
        iArr[1] = iArr[1] + iMax2;
        if (z) {
            q(1);
        }
    }

    @Override // defpackage.Pm
    public final void n(View view, int i2, int i3, int i4, int i5, int i6) {
        m(view, i2, i3, i4, i5, 0, this.g);
    }

    @Override // defpackage.Pm
    public final boolean o(View view, View view2, int i2, int i3) {
        int childCount = getChildCount();
        boolean z = false;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                c cVar = fVar.a;
                if (cVar != null) {
                    boolean zP = cVar.p(this, childAt, view, view2, i2, i3);
                    z |= zP;
                    if (i3 == 0) {
                        fVar.n = zP;
                    } else if (i3 == 1) {
                        fVar.o = zP;
                    }
                } else if (i3 == 0) {
                    fVar.n = false;
                } else if (i3 == 1) {
                    fVar.o = false;
                }
            }
        }
        return z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v(false);
        if (this.n) {
            if (this.m == null) {
                this.m = new g();
            }
            getViewTreeObserver().addOnPreDrawListener(this.m);
        }
        if (this.o == null && Fx.i(this)) {
            Fx.E(this);
        }
        this.i = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v(false);
        if (this.n && this.m != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.m);
        }
        View view = this.l;
        if (view != null) {
            l(0, view);
        }
        this.i = false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.p || this.q == null) {
            return;
        }
        Ty ty = this.o;
        int iD = ty != null ? ty.d() : 0;
        if (iD > 0) {
            this.q.setBounds(0, 0, getWidth(), iD);
            this.q.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            v(true);
        }
        boolean zT = t(motionEvent, 0);
        if (actionMasked == 1 || actionMasked == 3) {
            v(true);
        }
        return zT;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        c cVar;
        int iK = Fx.k(this);
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            View view = (View) arrayList.get(i6);
            if (view.getVisibility() != 8 && ((cVar = ((f) view.getLayoutParams()).a) == null || !cVar.h(this, view, iK))) {
                r(iK, view);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:72:0x0160  */
    /* JADX WARN: Code duplicated, block: B:75:0x0168  */
    /* JADX WARN: Code duplicated, block: B:78:0x018d  */
    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        boolean z;
        int i4;
        int i5;
        int iMax;
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        c cVar;
        int i6;
        ArrayList arrayList;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        u();
        int childCount = getChildCount();
        int i14 = 0;
        loop0: while (true) {
            if (i14 >= childCount) {
                z = false;
                break;
            }
            View childAt = getChildAt(i14);
            Ms ms = (Ms) this.c.b;
            int i15 = ms.d;
            for (int i16 = 0; i16 < i15; i16++) {
                ArrayList arrayList2 = (ArrayList) ms.l(i16);
                if (arrayList2 != null && arrayList2.contains(childAt)) {
                    z = true;
                    break loop0;
                }
            }
            i14++;
        }
        if (z != this.n) {
            if (z) {
                if (this.i) {
                    if (this.m == null) {
                        this.m = new g();
                    }
                    getViewTreeObserver().addOnPreDrawListener(this.m);
                }
                this.n = true;
            } else {
                if (this.i && this.m != null) {
                    getViewTreeObserver().removeOnPreDrawListener(this.m);
                }
                this.n = false;
            }
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int iK = Fx.k(this);
        boolean z2 = iK == 1;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        int i17 = paddingLeft + paddingRight;
        int i18 = paddingTop + paddingBottom;
        int suggestedMinimumWidth = getSuggestedMinimumWidth();
        int suggestedMinimumHeight = getSuggestedMinimumHeight();
        boolean z3 = this.o != null && Fx.i(this);
        ArrayList arrayList3 = this.b;
        int size3 = arrayList3.size();
        int i19 = suggestedMinimumWidth;
        int i20 = suggestedMinimumHeight;
        int iCombineMeasuredStates = 0;
        int i21 = 0;
        while (i21 < size3) {
            View view = (View) arrayList3.get(i21);
            int i22 = iCombineMeasuredStates;
            if (view.getVisibility() == 8) {
                i6 = size3;
                arrayList = arrayList3;
                i11 = paddingLeft;
                i7 = paddingRight;
                i8 = iK;
                iCombineMeasuredStates = i22;
                i13 = i21;
            } else {
                f fVar = (f) view.getLayoutParams();
                int i23 = fVar.e;
                if (i23 < 0 || mode == 0) {
                    i4 = i21;
                    i5 = i20;
                } else {
                    int iJ = j(i23);
                    i4 = i21;
                    int i24 = fVar.c;
                    if (i24 == 0) {
                        i24 = 8388661;
                    }
                    int iA = C0941yg.a(i24, iK) & 7;
                    i5 = i20;
                    if ((iA == 3 && !z2) || (iA == 5 && z2)) {
                        iMax = Math.max(0, (size - paddingRight) - iJ);
                    } else if ((iA == 5 && !z2) || (iA == 3 && z2)) {
                        iMax = Math.max(0, iJ - paddingLeft);
                    }
                    if (z3 || Fx.i(view)) {
                        iMakeMeasureSpec = i2;
                        iMakeMeasureSpec2 = i3;
                    } else {
                        int iC = this.o.c() + this.o.b();
                        int iA2 = this.o.a() + this.o.d();
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - iC, mode);
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size2 - iA2, mode2);
                    }
                    cVar = fVar.a;
                    if (cVar != null) {
                        i13 = i4;
                        i7 = paddingRight;
                        i9 = i5;
                        i11 = paddingLeft;
                        i12 = i22;
                        i8 = iK;
                        i10 = i19;
                        i6 = size3;
                        arrayList = arrayList3;
                        if (!cVar.i(this, view, iMakeMeasureSpec, iMax, iMakeMeasureSpec2)) {
                        }
                        int iMax2 = Math.max(i10, view.getMeasuredWidth() + i17 + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                        int iMax3 = Math.max(i9, view.getMeasuredHeight() + i18 + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                        i19 = iMax2;
                        iCombineMeasuredStates = View.combineMeasuredStates(i12, view.getMeasuredState());
                        i20 = iMax3;
                    } else {
                        i6 = size3;
                        arrayList = arrayList3;
                        i7 = paddingRight;
                        i8 = iK;
                        i9 = i5;
                        i10 = i19;
                        i11 = paddingLeft;
                        i12 = i22;
                        i13 = i4;
                    }
                    measureChildWithMargins(view, iMakeMeasureSpec, iMax, iMakeMeasureSpec2, 0);
                    int iMax4 = Math.max(i10, view.getMeasuredWidth() + i17 + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                    int iMax5 = Math.max(i9, view.getMeasuredHeight() + i18 + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                    i19 = iMax4;
                    iCombineMeasuredStates = View.combineMeasuredStates(i12, view.getMeasuredState());
                    i20 = iMax5;
                }
                iMax = 0;
                if (z3) {
                    iMakeMeasureSpec = i2;
                    iMakeMeasureSpec2 = i3;
                } else {
                    iMakeMeasureSpec = i2;
                    iMakeMeasureSpec2 = i3;
                }
                cVar = fVar.a;
                if (cVar != null) {
                    i13 = i4;
                    i7 = paddingRight;
                    i9 = i5;
                    i11 = paddingLeft;
                    i12 = i22;
                    i8 = iK;
                    i10 = i19;
                    i6 = size3;
                    arrayList = arrayList3;
                    if (!cVar.i(this, view, iMakeMeasureSpec, iMax, iMakeMeasureSpec2)) {
                    }
                    int iMax6 = Math.max(i10, view.getMeasuredWidth() + i17 + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                    int iMax7 = Math.max(i9, view.getMeasuredHeight() + i18 + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                    i19 = iMax6;
                    iCombineMeasuredStates = View.combineMeasuredStates(i12, view.getMeasuredState());
                    i20 = iMax7;
                } else {
                    i6 = size3;
                    arrayList = arrayList3;
                    i7 = paddingRight;
                    i8 = iK;
                    i9 = i5;
                    i10 = i19;
                    i11 = paddingLeft;
                    i12 = i22;
                    i13 = i4;
                }
                measureChildWithMargins(view, iMakeMeasureSpec, iMax, iMakeMeasureSpec2, 0);
                int iMax8 = Math.max(i10, view.getMeasuredWidth() + i17 + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                int iMax9 = Math.max(i9, view.getMeasuredHeight() + i18 + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                i19 = iMax8;
                iCombineMeasuredStates = View.combineMeasuredStates(i12, view.getMeasuredState());
                i20 = iMax9;
            }
            i21 = i13 + 1;
            paddingLeft = i11;
            paddingRight = i7;
            iK = i8;
            size3 = i6;
            arrayList3 = arrayList;
        }
        int i25 = iCombineMeasuredStates;
        setMeasuredDimension(View.resolveSizeAndState(i19, i2, (-16777216) & i25), View.resolveSizeAndState(i20, i3, i25 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, defpackage.Rm
    public final boolean onNestedFling(View view, float f2, float f3, boolean z) {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.a(0)) {
                    c cVar = fVar.a;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, defpackage.Rm
    public final boolean onNestedPreFling(View view, float f2, float f3) {
        c cVar;
        int childCount = getChildCount();
        boolean zJ = false;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.a(0) && (cVar = fVar.a) != null) {
                    zJ |= cVar.j(view);
                }
            }
        }
        return zJ;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, defpackage.Rm
    public final void onNestedPreScroll(View view, int i2, int i3, int[] iArr) {
        i(view, i2, i3, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, defpackage.Rm
    public final void onNestedScroll(View view, int i2, int i3, int i4, int i5) {
        n(view, i2, i3, i4, i5, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, defpackage.Rm
    public final void onNestedScrollAccepted(View view, View view2, int i2) {
        c(view, view2, i2, 0);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        h hVar = (h) parcelable;
        super.onRestoreInstanceState(hVar.b);
        SparseArray<Parcelable> sparseArray = hVar.d;
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            int id = childAt.getId();
            c cVar = k(childAt).a;
            if (id != -1 && cVar != null && (parcelable2 = sparseArray.get(id)) != null) {
                cVar.n(childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableO;
        h hVar = new h(super.onSaveInstanceState());
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            int id = childAt.getId();
            c cVar = ((f) childAt.getLayoutParams()).a;
            if (id != -1 && cVar != null && (parcelableO = cVar.o(childAt)) != null) {
                sparseArray.append(id, parcelableO);
            }
        }
        hVar.d = sparseArray;
        return hVar;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, defpackage.Rm
    public final boolean onStartNestedScroll(View view, View view2, int i2) {
        return o(view, view2, i2, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, defpackage.Rm
    public final void onStopNestedScroll(View view) {
        l(0, view);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002f  */
    /* JADX WARN: Code duplicated, block: B:15:0x0035 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0037  */
    /* JADX WARN: Code duplicated, block: B:18:0x004a  */
    /* JADX WARN: Code duplicated, block: B:22:0x0052  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015 A[PHI: r3
      0x0015: PHI (r3v4 boolean) = (r3v2 boolean), (r3v5 boolean) binds: [B:10:0x0022, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zT;
        boolean zR;
        MotionEvent motionEventObtain;
        int actionMasked = motionEvent.getActionMasked();
        if (this.k == null) {
            zT = t(motionEvent, 1);
            if (!zT) {
                zR = false;
            }
            motionEventObtain = null;
            if (this.k == null) {
                zR |= super.onTouchEvent(motionEvent);
            } else if (zT) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(motionEventObtain);
            }
            if (motionEventObtain != null) {
                motionEventObtain.recycle();
            }
            if (actionMasked != 1 || actionMasked == 3) {
                v(false);
            }
            return zR;
        }
        zT = false;
        c cVar = ((f) this.k.getLayoutParams()).a;
        if (cVar != null) {
            zR = cVar.r(this, this.k, motionEvent);
        } else {
            zR = false;
        }
        motionEventObtain = null;
        if (this.k == null) {
            zR |= super.onTouchEvent(motionEvent);
        } else if (zT) {
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            motionEventObtain = MotionEvent.obtain(jUptimeMillis2, jUptimeMillis2, 3, 0.0f, 0.0f, 0);
            super.onTouchEvent(motionEventObtain);
        }
        if (motionEventObtain != null) {
            motionEventObtain.recycle();
        }
        if (actionMasked != 1) {
            v(false);
        } else {
            v(false);
        }
        return zR;
    }

    public final boolean p(View view, int i2, int i3) {
        C0162cp c0162cp = y;
        Rect rectA = a();
        g(view, rectA);
        try {
            return rectA.contains(i2, i3);
        } finally {
            rectA.setEmpty();
            c0162cp.l(rectA);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00e4  */
    public final void q(int i2) {
        int i3;
        Rect rect;
        int i4;
        ArrayList arrayList;
        boolean zD;
        boolean z;
        boolean z2;
        boolean z3;
        int width;
        int i5;
        int i6;
        int i7;
        int height;
        int i8;
        int i9;
        int i10;
        View view;
        C0162cp c0162cp;
        c cVar;
        int iK = Fx.k(this);
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        Rect rectA = a();
        Rect rectA2 = a();
        Rect rectA3 = a();
        int i11 = 0;
        while (true) {
            C0162cp c0162cp2 = y;
            if (i11 >= size) {
                Rect rect2 = rectA3;
                rectA.setEmpty();
                c0162cp2.l(rectA);
                rectA2.setEmpty();
                c0162cp2.l(rectA2);
                rect2.setEmpty();
                c0162cp2.l(rect2);
                return;
            }
            View view2 = (View) arrayList2.get(i11);
            f fVar = (f) view2.getLayoutParams();
            if (i2 != 0 || view2.getVisibility() != 8) {
                int i12 = 0;
                while (i12 < i11) {
                    if (fVar.l == ((View) arrayList2.get(i12))) {
                        f fVar2 = (f) view2.getLayoutParams();
                        if (fVar2.k != null) {
                            Rect rectA4 = a();
                            Rect rectA5 = a();
                            Rect rectA6 = a();
                            g(fVar2.k, rectA4);
                            e(view2, rectA5, false);
                            int measuredWidth = view2.getMeasuredWidth();
                            int measuredHeight = view2.getMeasuredHeight();
                            view = view2;
                            c0162cp = c0162cp2;
                            h(iK, rectA4, rectA6, fVar2, measuredWidth, measuredHeight);
                            boolean z4 = (rectA6.left == rectA5.left && rectA6.top == rectA5.top) ? false : true;
                            b(
                            /*  JADX ERROR: Method code generation error
                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x00ad: INVOKE 
                                  (r25v0 'this' androidx.coordinatorlayout.widget.CoordinatorLayout A[IMMUTABLE_TYPE, THIS])
                                  (r16v0 androidx.coordinatorlayout.widget.CoordinatorLayout$f)
                                  (r9v15 'rectA6' android.graphics.Rect)
                                  (r4v26 'measuredWidth' int)
                                  (r10v13 'measuredHeight' int)
                                 VIRTUAL call: androidx.coordinatorlayout.widget.CoordinatorLayout.b(androidx.coordinatorlayout.widget.CoordinatorLayout$f, android.graphics.Rect, int, int):void A[MD:(androidx.coordinatorlayout.widget.CoordinatorLayout$f, android.graphics.Rect, int, int):void (m)] (LINE:174) in method: androidx.coordinatorlayout.widget.CoordinatorLayout.q(int):void, file: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:226)
                                	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:175)
                                	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r16v0 androidx.coordinatorlayout.widget.CoordinatorLayout$f
                                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                                */
                            /*
                                Method dump skipped, instruction units count: 770
                                To view this dump change 'Code comments level' option to 'DEBUG'
                            */
                            throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.q(int):void");
                        }

                        public final void r(int i2, View view) {
                            int i3;
                            f fVar = (f) view.getLayoutParams();
                            View view2 = fVar.k;
                            if (view2 == null && fVar.f != -1) {
                                throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
                            }
                            C0162cp c0162cp = y;
                            if (view2 != null) {
                                Rect rectA = a();
                                Rect rectA2 = a();
                                try {
                                    g(view2, rectA);
                                    f fVar2 = (f) view.getLayoutParams();
                                    int measuredWidth = view.getMeasuredWidth();
                                    int measuredHeight = view.getMeasuredHeight();
                                    h(i2, rectA, rectA2, fVar2, measuredWidth, measuredHeight);
                                    b(fVar2, rectA2, measuredWidth, measuredHeight);
                                    view.layout(rectA2.left, rectA2.top, rectA2.right, rectA2.bottom);
                                    return;
                                } finally {
                                    rectA.setEmpty();
                                    c0162cp.l(rectA);
                                    rectA2.setEmpty();
                                    c0162cp.l(rectA2);
                                }
                            }
                            int i4 = fVar.e;
                            if (i4 >= 0) {
                                f fVar3 = (f) view.getLayoutParams();
                                int i5 = fVar3.c;
                                if (i5 == 0) {
                                    i5 = 8388661;
                                }
                                int iA = C0941yg.a(i5, i2);
                                int i6 = iA & 7;
                                int i7 = iA & 112;
                                int width = getWidth();
                                int height = getHeight();
                                int measuredWidth2 = view.getMeasuredWidth();
                                int measuredHeight2 = view.getMeasuredHeight();
                                if (i2 == 1) {
                                    i4 = width - i4;
                                }
                                int iJ = j(i4) - measuredWidth2;
                                if (i6 == 1) {
                                    iJ += measuredWidth2 / 2;
                                } else if (i6 == 5) {
                                    iJ += measuredWidth2;
                                }
                                if (i7 != 16) {
                                    i3 = i7 != 80 ? 0 : measuredHeight2;
                                } else {
                                    i3 = measuredHeight2 / 2;
                                }
                                int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar3).leftMargin, Math.min(iJ, ((width - getPaddingRight()) - measuredWidth2) - ((ViewGroup.MarginLayoutParams) fVar3).rightMargin));
                                int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar3).topMargin, Math.min(i3, ((height - getPaddingBottom()) - measuredHeight2) - ((ViewGroup.MarginLayoutParams) fVar3).bottomMargin));
                                view.layout(iMax, iMax2, measuredWidth2 + iMax, measuredHeight2 + iMax2);
                                return;
                            }
                            f fVar4 = (f) view.getLayoutParams();
                            Rect rectA3 = a();
                            rectA3.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar4).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar4).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) fVar4).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) fVar4).bottomMargin);
                            if (this.o != null && Fx.i(this) && !Fx.i(view)) {
                                rectA3.left = this.o.b() + rectA3.left;
                                rectA3.top = this.o.d() + rectA3.top;
                                rectA3.right -= this.o.c();
                                rectA3.bottom -= this.o.a();
                            }
                            Rect rectA4 = a();
                            int i8 = fVar4.c;
                            if ((i8 & 7) == 0) {
                                i8 |= 8388611;
                            }
                            if ((i8 & 112) == 0) {
                                i8 |= 48;
                            }
                            int i9 = i8;
                            int measuredWidth3 = view.getMeasuredWidth();
                            int measuredHeight3 = view.getMeasuredHeight();
                            if (Build.VERSION.SDK_INT >= 17) {
                                C0941yg.a.b(i9, measuredWidth3, measuredHeight3, rectA3, rectA4, i2);
                            } else {
                                Gravity.apply(i9, measuredWidth3, measuredHeight3, rectA3, rectA4);
                            }
                            view.layout(rectA4.left, rectA4.top, rectA4.right, rectA4.bottom);
                            rectA3.setEmpty();
                            c0162cp.l(rectA3);
                            rectA4.setEmpty();
                            c0162cp.l(rectA4);
                        }

                        @Override // android.view.ViewGroup, android.view.ViewParent
                        public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
                            c cVar = ((f) view.getLayoutParams()).a;
                            if (cVar == null || !cVar.m(this, view, rect, z)) {
                                return super.requestChildRectangleOnScreen(view, rect, z);
                            }
                            return true;
                        }

                        @Override // android.view.ViewGroup, android.view.ViewParent
                        public final void requestDisallowInterceptTouchEvent(boolean z) {
                            super.requestDisallowInterceptTouchEvent(z);
                            if (!z || this.h) {
                                return;
                            }
                            v(false);
                            this.h = true;
                        }

                        public final void s(View view, int i2, int i3, int i4) {
                            measureChildWithMargins(view, i2, i3, i4, 0);
                        }

                        @Override // android.view.View
                        public void setFitsSystemWindows(boolean z) {
                            super.setFitsSystemWindows(z);
                            y();
                        }

                        @Override // android.view.ViewGroup
                        public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
                            this.r = onHierarchyChangeListener;
                        }

                        public void setStatusBarBackground(Drawable drawable) {
                            Drawable drawable2 = this.q;
                            if (drawable2 != drawable) {
                                if (drawable2 != null) {
                                    drawable2.setCallback(null);
                                }
                                Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
                                this.q = drawableMutate;
                                if (drawableMutate != null) {
                                    if (drawableMutate.isStateful()) {
                                        this.q.setState(getDrawableState());
                                    }
                                    Dc.f(this.q, Fx.k(this));
                                    this.q.setVisible(getVisibility() == 0, false);
                                    this.q.setCallback(this);
                                }
                                Fx.y(this);
                            }
                        }

                        public void setStatusBarBackgroundColor(int i2) {
                            setStatusBarBackground(new ColorDrawable(i2));
                        }

                        public void setStatusBarBackgroundResource(int i2) {
                            setStatusBarBackground(i2 != 0 ? Da.d(getContext(), i2) : null);
                        }

                        @Override // android.view.View
                        public void setVisibility(int i2) {
                            super.setVisibility(i2);
                            boolean z = i2 == 0;
                            Drawable drawable = this.q;
                            if (drawable == null || drawable.isVisible() == z) {
                                return;
                            }
                            this.q.setVisible(z, false);
                        }

                        public final boolean t(MotionEvent motionEvent, int i2) {
                            boolean z;
                            int actionMasked = motionEvent.getActionMasked();
                            ArrayList arrayList = this.d;
                            arrayList.clear();
                            boolean zIsChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
                            int childCount = getChildCount();
                            for (int i3 = childCount - 1; i3 >= 0; i3--) {
                                arrayList.add(getChildAt(zIsChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i3) : i3));
                            }
                            i iVar = x;
                            if (iVar != null) {
                                Collections.sort(arrayList, iVar);
                            }
                            int size = arrayList.size();
                            MotionEvent motionEventObtain = null;
                            boolean zG = false;
                            boolean z2 = false;
                            for (int i4 = 0; i4 < size; i4++) {
                                View view = (View) arrayList.get(i4);
                                f fVar = (f) view.getLayoutParams();
                                c cVar = fVar.a;
                                if (!(zG || z2) || actionMasked == 0) {
                                    if (!zG && cVar != null) {
                                        if (i2 == 0) {
                                            zG = cVar.g(this, view, motionEvent);
                                        } else if (i2 == 1) {
                                            zG = cVar.r(this, view, motionEvent);
                                        }
                                        if (zG) {
                                            this.k = view;
                                        }
                                    }
                                    if (fVar.a == null) {
                                        fVar.m = false;
                                    }
                                    boolean z3 = fVar.m;
                                    if (z3) {
                                        z = true;
                                    } else {
                                        fVar.m = z3;
                                        z = z3;
                                    }
                                    z2 = z && !z3;
                                    if (z && !z2) {
                                        break;
                                    }
                                } else if (cVar != null) {
                                    if (motionEventObtain == null) {
                                        long jUptimeMillis = SystemClock.uptimeMillis();
                                        motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                                    }
                                    if (i2 == 0) {
                                        cVar.g(this, view, motionEventObtain);
                                    } else if (i2 == 1) {
                                        cVar.r(this, view, motionEventObtain);
                                    }
                                }
                            }
                            arrayList.clear();
                            return zG;
                        }

                        /* JADX WARN: Code duplicated, block: B:105:0x0089 A[SYNTHETIC] */
                        /* JADX WARN: Code duplicated, block: B:33:0x007c A[DONT_INVERT] */
                        /* JADX WARN: Code duplicated, block: B:34:0x007e  */
                        /* JADX WARN: Code duplicated, block: B:36:0x0084  */
                        /* JADX WARN: Code duplicated, block: B:39:0x0091  */
                        /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
                            jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:40:0x0095
                            	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
                            	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
                            	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
                            	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
                            	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
                            	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
                            */
                        public final void u() {
                            /*
                                Method dump skipped, instruction units count: 400
                                To view this dump change 'Code comments level' option to 'DEBUG'
                            */
                            throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.u():void");
                        }

                        public final void v(boolean z) {
                            int childCount = getChildCount();
                            for (int i2 = 0; i2 < childCount; i2++) {
                                View childAt = getChildAt(i2);
                                c cVar = ((f) childAt.getLayoutParams()).a;
                                if (cVar != null) {
                                    long jUptimeMillis = SystemClock.uptimeMillis();
                                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                                    if (z) {
                                        cVar.g(this, childAt, motionEventObtain);
                                    } else {
                                        cVar.r(this, childAt, motionEventObtain);
                                    }
                                    motionEventObtain.recycle();
                                }
                            }
                            for (int i3 = 0; i3 < childCount; i3++) {
                                ((f) getChildAt(i3).getLayoutParams()).m = false;
                            }
                            this.k = null;
                            this.h = false;
                        }

                        @Override // android.view.View
                        public final boolean verifyDrawable(Drawable drawable) {
                            return super.verifyDrawable(drawable) || drawable == this.q;
                        }

                        public final void y() {
                            if (Build.VERSION.SDK_INT < 21) {
                                return;
                            }
                            if (!Fx.i(this)) {
                                Fx.M(this, null);
                                return;
                            }
                            if (this.s == null) {
                                this.s = new a();
                            }
                            Fx.M(this, this.s);
                            setSystemUiVisibility(1280);
                        }

                        @Override // android.view.ViewGroup
                        public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
                            if (layoutParams instanceof f) {
                                return new f((f) layoutParams);
                            }
                            return layoutParams instanceof ViewGroup.MarginLayoutParams ? new f((ViewGroup.MarginLayoutParams) layoutParams) : new f(layoutParams);
                        }

                        public static class h extends AbstractC0421k {
                            public static final Parcelable.Creator<h> CREATOR = new a();
                            public SparseArray<Parcelable> d;

                            public static class a implements Parcelable.ClassLoaderCreator<h> {
                                @Override // android.os.Parcelable.ClassLoaderCreator
                                public final h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                                    return new h(parcel, classLoader);
                                }

                                @Override // android.os.Parcelable.Creator
                                public final Object[] newArray(int i) {
                                    return new h[i];
                                }

                                @Override // android.os.Parcelable.Creator
                                public final Object createFromParcel(Parcel parcel) {
                                    return new h(parcel, null);
                                }
                            }

                            public h(Parcel parcel, ClassLoader classLoader) {
                                super(parcel, classLoader);
                                int i = parcel.readInt();
                                int[] iArr = new int[i];
                                parcel.readIntArray(iArr);
                                Parcelable[] parcelableArray = parcel.readParcelableArray(classLoader);
                                this.d = new SparseArray<>(i);
                                for (int i2 = 0; i2 < i; i2++) {
                                    this.d.append(iArr[i2], parcelableArray[i2]);
                                }
                            }

                            @Override // defpackage.AbstractC0421k, android.os.Parcelable
                            public final void writeToParcel(Parcel parcel, int i) {
                                super.writeToParcel(parcel, i);
                                SparseArray<Parcelable> sparseArray = this.d;
                                int size = sparseArray != null ? sparseArray.size() : 0;
                                parcel.writeInt(size);
                                int[] iArr = new int[size];
                                Parcelable[] parcelableArr = new Parcelable[size];
                                for (int i2 = 0; i2 < size; i2++) {
                                    iArr[i2] = this.d.keyAt(i2);
                                    parcelableArr[i2] = this.d.valueAt(i2);
                                }
                                parcel.writeIntArray(iArr);
                                parcel.writeParcelableArray(parcelableArr, i);
                            }

                            public h(Parcelable parcelable) {
                                super(parcelable);
                            }
                        }

                        public static class f extends ViewGroup.MarginLayoutParams {
                            public c a;
                            public boolean b;
                            public final int c;
                            public int d;
                            public final int e;
                            public final int f;
                            public final int g;
                            public int h;
                            public int i;
                            public int j;
                            public View k;
                            public View l;
                            public boolean m;
                            public boolean n;
                            public boolean o;
                            public boolean p;
                            public final Rect q;

                            public f() {
                                super(-2, -2);
                                this.b = false;
                                this.c = 0;
                                this.d = 0;
                                this.e = -1;
                                this.f = -1;
                                this.g = 0;
                                this.h = 0;
                                this.q = new Rect();
                            }

                            public final boolean a(int i) {
                                if (i == 0) {
                                    return this.n;
                                }
                                if (i != 1) {
                                    return false;
                                }
                                return this.o;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            public f(Context context, AttributeSet attributeSet) {
                                c cVarNewInstance;
                                super(context, attributeSet);
                                this.b = false;
                                this.c = 0;
                                this.d = 0;
                                this.e = -1;
                                this.f = -1;
                                this.g = 0;
                                this.h = 0;
                                this.q = new Rect();
                                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0448kq.b);
                                this.c = typedArrayObtainStyledAttributes.getInteger(0, 0);
                                this.f = typedArrayObtainStyledAttributes.getResourceId(1, -1);
                                this.d = typedArrayObtainStyledAttributes.getInteger(2, 0);
                                this.e = typedArrayObtainStyledAttributes.getInteger(6, -1);
                                this.g = typedArrayObtainStyledAttributes.getInt(5, 0);
                                this.h = typedArrayObtainStyledAttributes.getInt(4, 0);
                                boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(3);
                                this.b = zHasValue;
                                if (zHasValue) {
                                    String string = typedArrayObtainStyledAttributes.getString(3);
                                    String str = CoordinatorLayout.u;
                                    if (TextUtils.isEmpty(string)) {
                                        cVarNewInstance = null;
                                    } else {
                                        if (string.startsWith(".")) {
                                            string = context.getPackageName() + string;
                                        } else if (string.indexOf(46) < 0) {
                                            String str2 = CoordinatorLayout.u;
                                            if (!TextUtils.isEmpty(str2)) {
                                                string = str2 + '.' + string;
                                            }
                                        }
                                        try {
                                            ThreadLocal<Map<String, Constructor<c>>> threadLocal = CoordinatorLayout.w;
                                            Map<String, Constructor<c>> map = threadLocal.get();
                                            if (map == null) {
                                                map = new HashMap<>();
                                                threadLocal.set(map);
                                            }
                                            Constructor<c> constructor = map.get(string);
                                            if (constructor == null) {
                                                constructor = Class.forName(string, false, context.getClassLoader()).getConstructor(CoordinatorLayout.v);
                                                constructor.setAccessible(true);
                                                map.put(string, constructor);
                                            }
                                            cVarNewInstance = constructor.newInstance(context, attributeSet);
                                        } catch (Exception e) {
                                            throw new RuntimeException(P5.l("Could not inflate Behavior subclass ", string), e);
                                        }
                                    }
                                    this.a = cVarNewInstance;
                                }
                                typedArrayObtainStyledAttributes.recycle();
                                c cVar = this.a;
                                if (cVar != null) {
                                    cVar.c(this);
                                }
                            }

                            public f(f fVar) {
                                super((ViewGroup.MarginLayoutParams) fVar);
                                this.b = false;
                                this.c = 0;
                                this.d = 0;
                                this.e = -1;
                                this.f = -1;
                                this.g = 0;
                                this.h = 0;
                                this.q = new Rect();
                            }

                            public f(ViewGroup.MarginLayoutParams marginLayoutParams) {
                                super(marginLayoutParams);
                                this.b = false;
                                this.c = 0;
                                this.d = 0;
                                this.e = -1;
                                this.f = -1;
                                this.g = 0;
                                this.h = 0;
                                this.q = new Rect();
                            }

                            public f(ViewGroup.LayoutParams layoutParams) {
                                super(layoutParams);
                                this.b = false;
                                this.c = 0;
                                this.d = 0;
                                this.e = -1;
                                this.f = -1;
                                this.g = 0;
                                this.h = 0;
                                this.q = new Rect();
                            }
                        }
                    }
