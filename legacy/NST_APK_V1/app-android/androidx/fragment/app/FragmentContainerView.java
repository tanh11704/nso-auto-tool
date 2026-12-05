package androidx.fragment.app;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import defpackage.Af;
import defpackage.C0520mq;
import defpackage.C0976zf;
import defpackage.ComponentCallbacksC0760tf;
import defpackage.Fx;
import defpackage.Ty;
import defpackage.V0;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class FragmentContainerView extends FrameLayout {
    public ArrayList<View> b;
    public ArrayList<View> c;
    public View.OnApplyWindowInsetsListener d;
    public boolean e;

    public FragmentContainerView(Context context, AttributeSet attributeSet) {
        String str;
        super(context, attributeSet, 0);
        this.e = true;
        if (attributeSet != null) {
            String classAttribute = attributeSet.getClassAttribute();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0520mq.b);
            if (classAttribute == null) {
                classAttribute = typedArrayObtainStyledAttributes.getString(0);
                str = "android:name";
            } else {
                str = "class";
            }
            typedArrayObtainStyledAttributes.recycle();
            if (classAttribute == null || isInEditMode()) {
                return;
            }
            throw new UnsupportedOperationException("FragmentContainerView must be within a FragmentActivity to use " + str + "=\"" + classAttribute + "\"");
        }
    }

    public final void a(View view) {
        ArrayList<View> arrayList = this.c;
        if (arrayList == null || !arrayList.contains(view)) {
            return;
        }
        if (this.b == null) {
            this.b = new ArrayList<>();
        }
        this.b.add(view);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        Object tag = view.getTag(2131296554);
        if ((tag instanceof ComponentCallbacksC0760tf ? (ComponentCallbacksC0760tf) tag : null) != null) {
            super.addView(view, i, layoutParams);
            return;
        }
        throw new IllegalStateException("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.");
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        Object tag = view.getTag(2131296554);
        if ((tag instanceof ComponentCallbacksC0760tf ? (ComponentCallbacksC0760tf) tag : null) != null) {
            return super.addViewInLayout(view, i, layoutParams, z);
        }
        throw new IllegalStateException("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        Ty tyG;
        WindowInsets windowInsetsF;
        WindowInsets windowInsetsF2;
        Ty tyG2 = Ty.g(null, windowInsets);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.d;
        if (onApplyWindowInsetsListener != null) {
            tyG = Ty.g(null, onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsets));
        } else {
            AtomicInteger atomicInteger = Fx.a;
            if (Build.VERSION.SDK_INT >= 21 && (windowInsetsF = tyG2.f()) != null) {
                WindowInsets windowInsetsB = Fx.h.b(this, windowInsetsF);
                if (!windowInsetsB.equals(windowInsetsF)) {
                    tyG2 = Ty.g(this, windowInsetsB);
                }
            }
            tyG = tyG2;
        }
        if (!tyG.a.m()) {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                AtomicInteger atomicInteger2 = Fx.a;
                if (Build.VERSION.SDK_INT >= 21 && (windowInsetsF2 = tyG.f()) != null) {
                    WindowInsets windowInsetsA = Fx.h.a(childAt, windowInsetsF2);
                    if (!windowInsetsA.equals(windowInsetsF2)) {
                        Ty.g(childAt, windowInsetsA);
                    }
                }
            }
        }
        return windowInsets;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.e && this.b != null) {
            for (int i = 0; i < this.b.size(); i++) {
                super.drawChild(canvas, this.b.get(i), getDrawingTime());
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ArrayList<View> arrayList;
        if (!this.e || (arrayList = this.b) == null || arrayList.size() <= 0 || !this.b.contains(view)) {
            return super.drawChild(canvas, view, j);
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final void endViewTransition(View view) {
        ArrayList<View> arrayList = this.c;
        if (arrayList != null) {
            arrayList.remove(view);
            ArrayList<View> arrayList2 = this.b;
            if (arrayList2 != null && arrayList2.remove(view)) {
                this.e = true;
            }
        }
        super.endViewTransition(view);
    }

    @Override // android.view.ViewGroup
    public final void removeAllViewsInLayout() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            a(getChildAt(childCount));
        }
        super.removeAllViewsInLayout();
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z) {
        if (z) {
            a(view);
        }
        super.removeDetachedView(view, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        a(view);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViewAt(int i) {
        a(getChildAt(i));
        super.removeViewAt(i);
    }

    @Override // android.view.ViewGroup
    public final void removeViewInLayout(View view) {
        a(view);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViews(int i, int i2) {
        for (int i3 = i; i3 < i + i2; i3++) {
            a(getChildAt(i3));
        }
        super.removeViews(i, i2);
    }

    @Override // android.view.ViewGroup
    public final void removeViewsInLayout(int i, int i2) {
        for (int i3 = i; i3 < i + i2; i3++) {
            a(getChildAt(i3));
        }
        super.removeViewsInLayout(i, i2);
    }

    public void setDrawDisappearingViewsLast(boolean z) {
        this.e = z;
    }

    @Override // android.view.ViewGroup
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (Build.VERSION.SDK_INT >= 18) {
            throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
        }
        super.setLayoutTransition(layoutTransition);
    }

    @Override // android.view.View
    public void setOnApplyWindowInsetsListener(View.OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        this.d = onApplyWindowInsetsListener;
    }

    @Override // android.view.ViewGroup
    public final void startViewTransition(View view) {
        if (view.getParent() == this) {
            if (this.c == null) {
                this.c = new ArrayList<>();
            }
            this.c.add(view);
        }
        super.startViewTransition(view);
    }

    public FragmentContainerView(Context context, AttributeSet attributeSet, i iVar) {
        View view;
        String strConcat;
        super(context, attributeSet);
        this.e = true;
        String classAttribute = attributeSet.getClassAttribute();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0520mq.b);
        classAttribute = classAttribute == null ? typedArrayObtainStyledAttributes.getString(0) : classAttribute;
        String string = typedArrayObtainStyledAttributes.getString(1);
        typedArrayObtainStyledAttributes.recycle();
        int id = getId();
        ComponentCallbacksC0760tf componentCallbacksC0760tfW = iVar.w(id);
        if (classAttribute != null && componentCallbacksC0760tfW == null) {
            if (id <= 0) {
                if (string != null) {
                    strConcat = " with tag ".concat(string);
                } else {
                    strConcat = "";
                }
                throw new IllegalStateException(V0.r("FragmentContainerView must have an android:id to add Fragment ", classAttribute, strConcat));
            }
            C0976zf c0976zfZ = iVar.z();
            context.getClassLoader();
            ComponentCallbacksC0760tf componentCallbacksC0760tfA = c0976zfZ.a(classAttribute);
            componentCallbacksC0760tfA.F = true;
            Af<?> af = componentCallbacksC0760tfA.t;
            if ((af == null ? null : af.c) != null) {
                componentCallbacksC0760tfA.F = true;
            }
            a aVar = new a(iVar);
            aVar.p = true;
            componentCallbacksC0760tfA.G = this;
            aVar.c(getId(), componentCallbacksC0760tfA, string, 1);
            if (!aVar.g) {
                aVar.h = false;
                aVar.q.t(aVar, true);
            } else {
                throw new IllegalStateException("This transaction is already being added to the back stack");
            }
        }
        for (k kVar : iVar.c.d()) {
            ComponentCallbacksC0760tf componentCallbacksC0760tf = kVar.c;
            if (componentCallbacksC0760tf.x == getId() && (view = componentCallbacksC0760tf.H) != null && view.getParent() == null) {
                componentCallbacksC0760tf.G = this;
                kVar.b();
            }
        }
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        return windowInsets;
    }
}
