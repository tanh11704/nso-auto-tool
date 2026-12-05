package defpackage;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContentInfo;
import android.view.Display;
import android.view.KeyEvent;
import android.view.OnReceiveContentListener;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeProvider;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: ViewCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
@SuppressLint({"PrivateConstructorForUtilityClass"})
public final class Fx {
    public static Field b;
    public static boolean c;
    public static Field d;
    public static boolean e;
    public static Field g;
    public static ThreadLocal<Rect> i;
    public static final AtomicInteger a = new AtomicInteger(1);
    public static WeakHashMap<View, C0099ay> f = null;
    public static boolean h = false;
    public static final int[] j = {2131296272, 2131296273, 2131296284, 2131296295, 2131296298, 2131296299, 2131296300, 2131296301, 2131296302, 2131296303, 2131296274, 2131296275, 2131296276, 2131296277, 2131296278, 2131296279, 2131296280, 2131296281, 2131296282, 2131296283, 2131296285, 2131296286, 2131296287, 2131296288, 2131296289, 2131296290, 2131296291, 2131296292, 2131296293, 2131296294, 2131296296, 2131296297};
    public static final Ax k = new On() { // from class: Ax
        @Override // defpackage.On
        public final Aa a(Aa aa) {
            return aa;
        }
    };
    public static final a l = new a();

    /* JADX INFO: compiled from: ViewCompat.java */
    public static abstract class b<T> {
        public final int a;
        public final Class<T> b;
        public final int c;
        public final int d;

        public b(int i, Class<T> cls, int i2, int i3) {
            this.a = i;
            this.b = cls;
            this.d = i2;
            this.c = i3;
        }

        public abstract T a(View view);

        public abstract void b(View view, T t);

        public final T c(View view) {
            int i = Build.VERSION.SDK_INT;
            if (i >= this.c) {
                return a(view);
            }
            if (i < 19) {
                return null;
            }
            T t = (T) view.getTag(this.a);
            if (this.b.isInstance(t)) {
                return t;
            }
            return null;
        }

        public final void d(View view, T t) {
            L l;
            int i = Build.VERSION.SDK_INT;
            if (i >= this.c) {
                b(view, t);
                return;
            }
            if (i < 19 || !e(c(view), t)) {
                return;
            }
            View.AccessibilityDelegate accessibilityDelegateD = Fx.d(view);
            if (accessibilityDelegateD == null) {
                l = null;
            } else {
                l = accessibilityDelegateD instanceof L.a ? ((L.a) accessibilityDelegateD).a : new L(accessibilityDelegateD);
            }
            if (l == null) {
                l = new L();
            }
            Fx.G(view, l);
            view.setTag(this.a, t);
            Fx.u(this.d, view);
        }

        public abstract boolean e(T t, T t2);
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    public static class c {
        public static boolean a(View view) {
            return view.hasOnClickListeners();
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    public static class d {
        public static AccessibilityNodeProvider a(View view) {
            return view.getAccessibilityNodeProvider();
        }

        public static boolean b(View view) {
            return view.getFitsSystemWindows();
        }

        public static int c(View view) {
            return view.getImportantForAccessibility();
        }

        public static int d(View view) {
            return view.getMinimumHeight();
        }

        public static int e(View view) {
            return view.getMinimumWidth();
        }

        public static ViewParent f(View view) {
            return view.getParentForAccessibility();
        }

        public static int g(View view) {
            return view.getWindowSystemUiVisibility();
        }

        public static boolean h(View view) {
            return view.hasOverlappingRendering();
        }

        public static boolean i(View view) {
            return view.hasTransientState();
        }

        public static boolean j(View view, int i, Bundle bundle) {
            return view.performAccessibilityAction(i, bundle);
        }

        public static void k(View view) {
            view.postInvalidateOnAnimation();
        }

        public static void l(View view, int i, int i2, int i3, int i4) {
            view.postInvalidateOnAnimation(i, i2, i3, i4);
        }

        public static void m(View view, Runnable runnable) {
            view.postOnAnimation(runnable);
        }

        public static void n(View view, Runnable runnable, long j) {
            view.postOnAnimationDelayed(runnable, j);
        }

        public static void o(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
            viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
        }

        public static void p(View view) {
            view.requestFitSystemWindows();
        }

        public static void q(View view, Drawable drawable) {
            view.setBackground(drawable);
        }

        public static void r(View view, boolean z) {
            view.setHasTransientState(z);
        }

        public static void s(View view, int i) {
            view.setImportantForAccessibility(i);
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    public static class e {
        public static int a() {
            return View.generateViewId();
        }

        public static Display b(View view) {
            return view.getDisplay();
        }

        public static int c(View view) {
            return view.getLabelFor();
        }

        public static int d(View view) {
            return view.getLayoutDirection();
        }

        public static int e(View view) {
            return view.getPaddingEnd();
        }

        public static int f(View view) {
            return view.getPaddingStart();
        }

        public static boolean g(View view) {
            return view.isPaddingRelative();
        }

        public static void h(View view, int i) {
            view.setLabelFor(i);
        }

        public static void i(View view, Paint paint) {
            view.setLayerPaint(paint);
        }

        public static void j(View view, int i) {
            view.setLayoutDirection(i);
        }

        public static void k(View view, int i, int i2, int i3, int i4) {
            view.setPaddingRelative(i, i2, i3, i4);
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    public static class f {
        public static Rect a(View view) {
            return view.getClipBounds();
        }

        public static boolean b(View view) {
            return view.isInLayout();
        }

        public static void c(View view, Rect rect) {
            view.setClipBounds(rect);
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    public static class g {
        public static int a(View view) {
            return view.getAccessibilityLiveRegion();
        }

        public static boolean b(View view) {
            return view.isAttachedToWindow();
        }

        public static boolean c(View view) {
            return view.isLaidOut();
        }

        public static boolean d(View view) {
            return view.isLayoutDirectionResolved();
        }

        public static void e(ViewParent viewParent, View view, View view2, int i) {
            viewParent.notifySubtreeAccessibilityStateChanged(view, view2, i);
        }

        public static void f(View view, int i) {
            view.setAccessibilityLiveRegion(i);
        }

        public static void g(AccessibilityEvent accessibilityEvent, int i) {
            accessibilityEvent.setContentChangeTypes(i);
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    public static class h {
        public static WindowInsets a(View view, WindowInsets windowInsets) {
            return view.dispatchApplyWindowInsets(windowInsets);
        }

        public static WindowInsets b(View view, WindowInsets windowInsets) {
            return view.onApplyWindowInsets(windowInsets);
        }

        public static void c(View view) {
            view.requestApplyInsets();
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    public static class i {

        /* JADX INFO: compiled from: ViewCompat.java */
        public class a implements View.OnApplyWindowInsetsListener {
            public Ty a = null;
            public final /* synthetic */ View b;
            public final /* synthetic */ Hn c;

            public a(View view, Hn hn) {
                this.b = view;
                this.c = hn;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                Ty tyG = Ty.g(view, windowInsets);
                int i = Build.VERSION.SDK_INT;
                if (i < 30) {
                    i.a(windowInsets, this.b);
                    if (tyG.equals(this.a)) {
                        return this.c.b(view, tyG).f();
                    }
                }
                this.a = tyG;
                Ty tyB = this.c.b(view, tyG);
                if (i >= 30) {
                    return tyB.f();
                }
                Fx.E(view);
                return tyB.f();
            }
        }

        public static void a(WindowInsets windowInsets, View view) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(2131296883);
            if (onApplyWindowInsetsListener != null) {
                onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
            }
        }

        public static Ty b(View view, Ty ty, Rect rect) {
            WindowInsets windowInsetsF = ty.f();
            if (windowInsetsF != null) {
                return Ty.g(view, view.computeSystemWindowInsets(windowInsetsF, rect));
            }
            rect.setEmpty();
            return ty;
        }

        public static boolean c(View view, float f, float f2, boolean z) {
            return view.dispatchNestedFling(f, f2, z);
        }

        public static boolean d(View view, float f, float f2) {
            return view.dispatchNestedPreFling(f, f2);
        }

        public static boolean e(View view, int i, int i2, int[] iArr, int[] iArr2) {
            return view.dispatchNestedPreScroll(i, i2, iArr, iArr2);
        }

        public static boolean f(View view, int i, int i2, int i3, int i4, int[] iArr) {
            return view.dispatchNestedScroll(i, i2, i3, i4, iArr);
        }

        public static ColorStateList g(View view) {
            return view.getBackgroundTintList();
        }

        public static PorterDuff.Mode h(View view) {
            return view.getBackgroundTintMode();
        }

        public static float i(View view) {
            return view.getElevation();
        }

        public static Ty j(View view) {
            Ty.e bVar;
            if (!Ty.a.d || !view.isAttachedToWindow()) {
                return null;
            }
            try {
                Object obj = Ty.a.a.get(view.getRootView());
                if (obj == null) {
                    return null;
                }
                Rect rect = (Rect) Ty.a.b.get(obj);
                Rect rect2 = (Rect) Ty.a.c.get(obj);
                if (rect == null || rect2 == null) {
                    return null;
                }
                int i = Build.VERSION.SDK_INT;
                if (i >= 30) {
                    bVar = new Ty.d();
                } else if (i >= 29) {
                    bVar = new Ty.c();
                } else {
                    bVar = i >= 20 ? new Ty.b() : new Ty.e();
                }
                bVar.e(C0476li.b(rect.left, rect.top, rect.right, rect.bottom));
                bVar.g(C0476li.b(rect2.left, rect2.top, rect2.right, rect2.bottom));
                Ty tyB = bVar.b();
                tyB.a.p(tyB);
                tyB.a.d(view.getRootView());
                return tyB;
            } catch (IllegalAccessException e) {
                Log.w("WindowInsetsCompat", "Failed to get insets from AttachInfo. " + e.getMessage(), e);
                return null;
            }
        }

        public static String k(View view) {
            return view.getTransitionName();
        }

        public static float l(View view) {
            return view.getTranslationZ();
        }

        public static float m(View view) {
            return view.getZ();
        }

        public static boolean n(View view) {
            return view.hasNestedScrollingParent();
        }

        public static boolean o(View view) {
            return view.isImportantForAccessibility();
        }

        public static boolean p(View view) {
            return view.isNestedScrollingEnabled();
        }

        public static void q(View view, ColorStateList colorStateList) {
            view.setBackgroundTintList(colorStateList);
        }

        public static void r(View view, PorterDuff.Mode mode) {
            view.setBackgroundTintMode(mode);
        }

        public static void s(View view, float f) {
            view.setElevation(f);
        }

        public static void t(View view, boolean z) {
            view.setNestedScrollingEnabled(z);
        }

        public static void u(View view, Hn hn) {
            if (Build.VERSION.SDK_INT < 30) {
                view.setTag(2131296875, hn);
            }
            if (hn == null) {
                view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(2131296883));
            } else {
                view.setOnApplyWindowInsetsListener(new a(view, hn));
            }
        }

        public static void v(View view, String str) {
            view.setTransitionName(str);
        }

        public static void w(View view, float f) {
            view.setTranslationZ(f);
        }

        public static void x(View view, float f) {
            view.setZ(f);
        }

        public static boolean y(View view, int i) {
            return view.startNestedScroll(i);
        }

        public static void z(View view) {
            view.stopNestedScroll();
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    public static class j {
        public static Ty a(View view) {
            WindowInsets rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets == null) {
                return null;
            }
            Ty tyG = Ty.g(null, rootWindowInsets);
            Ty.k kVar = tyG.a;
            kVar.p(tyG);
            kVar.d(view.getRootView());
            return tyG;
        }

        public static int b(View view) {
            return view.getScrollIndicators();
        }

        public static void c(View view, int i) {
            view.setScrollIndicators(i);
        }

        public static void d(View view, int i, int i2) {
            view.setScrollIndicators(i, i2);
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    public static class k {
        public static void a(View view, Collection<View> collection, int i) {
            view.addKeyboardNavigationClusters(collection, i);
        }

        public static int b(View view) {
            return view.getImportantForAutofill();
        }

        public static int c(View view) {
            return view.getNextClusterForwardId();
        }

        public static boolean d(View view) {
            return view.hasExplicitFocusable();
        }

        public static boolean e(View view) {
            return view.isFocusedByDefault();
        }

        public static boolean f(View view) {
            return view.isImportantForAutofill();
        }

        public static boolean g(View view) {
            return view.isKeyboardNavigationCluster();
        }

        public static View h(View view, View view2, int i) {
            return view.keyboardNavigationClusterSearch(view2, i);
        }

        public static boolean i(View view) {
            return view.restoreDefaultFocus();
        }

        public static void j(View view, String... strArr) {
            view.setAutofillHints(strArr);
        }

        public static void k(View view, boolean z) {
            view.setFocusedByDefault(z);
        }

        public static void l(View view, int i) {
            view.setImportantForAutofill(i);
        }

        public static void m(View view, boolean z) {
            view.setKeyboardNavigationCluster(z);
        }

        public static void n(View view, int i) {
            view.setNextClusterForwardId(i);
        }

        public static void o(View view, CharSequence charSequence) {
            view.setTooltipText(charSequence);
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    public static class l {
        public static void a(View view, final q qVar) {
            Ms ms = (Ms) view.getTag(2131296882);
            if (ms == null) {
                ms = new Ms();
                view.setTag(2131296882, ms);
            }
            qVar.getClass();
            View.OnUnhandledKeyEventListener onUnhandledKeyEventListener = new View.OnUnhandledKeyEventListener() { // from class: Gx
                @Override // android.view.View.OnUnhandledKeyEventListener
                public final boolean onUnhandledKeyEvent(View view2, KeyEvent keyEvent) {
                    return qVar.a();
                }
            };
            ms.put(qVar, onUnhandledKeyEventListener);
            view.addOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
        }

        public static CharSequence b(View view) {
            return view.getAccessibilityPaneTitle();
        }

        public static boolean c(View view) {
            return view.isAccessibilityHeading();
        }

        public static boolean d(View view) {
            return view.isScreenReaderFocusable();
        }

        public static void e(View view, q qVar) {
            View.OnUnhandledKeyEventListener onUnhandledKeyEventListener;
            Ms ms = (Ms) view.getTag(2131296882);
            if (ms == null || (onUnhandledKeyEventListener = (View.OnUnhandledKeyEventListener) ms.getOrDefault(qVar, null)) == null) {
                return;
            }
            view.removeOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
        }

        public static <T> T f(View view, int i) {
            return (T) view.requireViewById(i);
        }

        public static void g(View view, boolean z) {
            view.setAccessibilityHeading(z);
        }

        public static void h(View view, CharSequence charSequence) {
            view.setAccessibilityPaneTitle(charSequence);
        }

        public static void i(View view, boolean z) {
            view.setScreenReaderFocusable(z);
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    public static class m {
        public static View.AccessibilityDelegate a(View view) {
            return view.getAccessibilityDelegate();
        }

        public static List<Rect> b(View view) {
            return view.getSystemGestureExclusionRects();
        }

        public static void c(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i, int i2) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i, i2);
        }

        public static void d(View view, List<Rect> list) {
            view.setSystemGestureExclusionRects(list);
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    public static class n {
        public static CharSequence a(View view) {
            return view.getStateDescription();
        }

        public static void b(View view, CharSequence charSequence) {
            view.setStateDescription(charSequence);
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    public static final class o {
        public static String[] a(View view) {
            return view.getReceiveContentMimeTypes();
        }

        public static Aa b(View view, Aa aa) {
            ContentInfo contentInfoC = aa.a.c();
            contentInfoC.getClass();
            ContentInfo contentInfoB = C0935ya.b(contentInfoC);
            ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfoB);
            if (contentInfoPerformReceiveContent == null) {
                return null;
            }
            return contentInfoPerformReceiveContent == contentInfoB ? aa : new Aa(new Aa.d(contentInfoPerformReceiveContent));
        }

        public static void c(View view, String[] strArr, Nn nn) {
            if (nn == null) {
                view.setOnReceiveContentListener(strArr, null);
            } else {
                view.setOnReceiveContentListener(strArr, new p(nn));
            }
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    public static final class p implements OnReceiveContentListener {
        public final Nn a;

        public p(Nn nn) {
            this.a = nn;
        }

        @Override // android.view.OnReceiveContentListener
        public final ContentInfo onReceiveContent(View view, ContentInfo contentInfo) {
            Aa aa = new Aa(new Aa.d(contentInfo));
            Aa aaA = this.a.a(view, aa);
            if (aaA == null) {
                return null;
            }
            if (aaA == aa) {
                return contentInfo;
            }
            ContentInfo contentInfoC = aaA.a.c();
            contentInfoC.getClass();
            return C0935ya.b(contentInfoC);
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    public interface q {
        boolean a();
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    public static class r {
        public static final ArrayList<WeakReference<View>> d = new ArrayList<>();
        public WeakHashMap<View, Boolean> a = null;
        public SparseArray<WeakReference<View>> b = null;
        public WeakReference<KeyEvent> c = null;

        public static boolean b(View view, KeyEvent keyEvent) {
            ArrayList arrayList = (ArrayList) view.getTag(2131296882);
            if (arrayList == null) {
                return false;
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (((q) arrayList.get(size)).a()) {
                    return true;
                }
            }
            return false;
        }

        public final View a(View view, KeyEvent keyEvent) {
            WeakHashMap<View, Boolean> weakHashMap = this.a;
            if (weakHashMap != null && weakHashMap.containsKey(view)) {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                        View viewA = a(viewGroup.getChildAt(childCount), keyEvent);
                        if (viewA != null) {
                            return viewA;
                        }
                    }
                }
                if (b(view, keyEvent)) {
                    return view;
                }
            }
            return null;
        }
    }

    @SuppressLint({"LambdaLast"})
    public static void A(View view, Runnable runnable, long j2) {
        if (Build.VERSION.SDK_INT >= 16) {
            d.n(view, runnable, j2);
        } else {
            view.postDelayed(runnable, ValueAnimator.getFrameDelay() + j2);
        }
    }

    public static void B(int i2, View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            C(i2, view);
            u(0, view);
        }
    }

    public static void C(int i2, View view) {
        ArrayList arrayListF = f(view);
        for (int i3 = 0; i3 < arrayListF.size(); i3++) {
            if (((C0494m0.a) arrayListF.get(i3)).a() == i2) {
                arrayListF.remove(i3);
                return;
            }
        }
    }

    public static void D(View view, C0494m0.a aVar, InterfaceC0638q0 interfaceC0638q0) {
        L l2;
        C0494m0.a aVar2 = new C0494m0.a(null, aVar.b, null, interfaceC0638q0, aVar.c);
        if (Build.VERSION.SDK_INT >= 21) {
            View.AccessibilityDelegate accessibilityDelegateD = d(view);
            if (accessibilityDelegateD == null) {
                l2 = null;
            } else {
                l2 = accessibilityDelegateD instanceof L.a ? ((L.a) accessibilityDelegateD).a : new L(accessibilityDelegateD);
            }
            if (l2 == null) {
                l2 = new L();
            }
            G(view, l2);
            C(aVar2.a(), view);
            f(view).add(aVar2);
            u(0, view);
        }
    }

    public static void E(View view) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 20) {
            h.c(view);
        } else if (i2 >= 16) {
            d.p(view);
        }
    }

    public static void F(View view, @SuppressLint({"ContextFirst"}) Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i2) {
        if (Build.VERSION.SDK_INT >= 29) {
            m.c(view, context, iArr, attributeSet, typedArray, i2, 0);
        }
    }

    public static void G(View view, L l2) {
        if (l2 == null && (d(view) instanceof L.a)) {
            l2 = new L();
        }
        view.setAccessibilityDelegate(l2 == null ? null : l2.b);
    }

    public static void H(View view, int i2) {
        if (Build.VERSION.SDK_INT >= 19) {
            g.f(view, i2);
        }
    }

    public static void I(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 19) {
            new Cx().d(view, charSequence);
            a aVar = l;
            if (charSequence == null) {
                aVar.b.remove(view);
                view.removeOnAttachStateChangeListener(aVar);
                d.o(view.getViewTreeObserver(), aVar);
            } else {
                aVar.b.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
                view.addOnAttachStateChangeListener(aVar);
                if (g.b(view)) {
                    view.getViewTreeObserver().addOnGlobalLayoutListener(aVar);
                }
            }
        }
    }

    public static void J(View view, Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 16) {
            d.q(view, drawable);
        } else {
            view.setBackgroundDrawable(drawable);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void K(View view, ColorStateList colorStateList) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 21) {
            if (view instanceof Xv) {
                ((Xv) view).setSupportBackgroundTintList(colorStateList);
                return;
            }
            return;
        }
        i.q(view, colorStateList);
        if (i2 == 21) {
            Drawable background = view.getBackground();
            boolean z = (i.g(view) == null && i.h(view) == null) ? false : true;
            if (background == null || !z) {
                return;
            }
            if (background.isStateful()) {
                background.setState(view.getDrawableState());
            }
            d.q(view, background);
        }
    }

    public static void L(View view, int i2) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 19) {
            d.s(view, i2);
        } else if (i3 >= 16) {
            if (i2 == 4) {
                i2 = 2;
            }
            d.s(view, i2);
        }
    }

    public static void M(View view, Hn hn) {
        if (Build.VERSION.SDK_INT >= 21) {
            i.u(view, hn);
        }
    }

    public static void N(View view, int i2, int i3, int i4, int i5) {
        if (Build.VERSION.SDK_INT >= 17) {
            e.k(view, i2, i3, i4, i5);
        } else {
            view.setPadding(i2, i3, i4, i5);
        }
    }

    public static void O(View view) {
        float translationY = view.getTranslationY();
        view.setTranslationY(1.0f + translationY);
        view.setTranslationY(translationY);
    }

    public static C0099ay a(View view) {
        if (f == null) {
            f = new WeakHashMap<>();
        }
        C0099ay c0099ay = f.get(view);
        if (c0099ay != null) {
            return c0099ay;
        }
        C0099ay c0099ay2 = new C0099ay(view);
        f.put(view, c0099ay2);
        return c0099ay2;
    }

    public static boolean b(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList<WeakReference<View>> arrayList = r.d;
        r rVar = (r) view.getTag(2131296881);
        if (rVar == null) {
            rVar = new r();
            view.setTag(2131296881, rVar);
        }
        if (keyEvent.getAction() == 0) {
            WeakHashMap<View, Boolean> weakHashMap = rVar.a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList<WeakReference<View>> arrayList2 = r.d;
            if (!arrayList2.isEmpty()) {
                synchronized (arrayList2) {
                    try {
                        if (rVar.a == null) {
                            rVar.a = new WeakHashMap<>();
                        }
                        for (int size = arrayList2.size() - 1; size >= 0; size--) {
                            ArrayList<WeakReference<View>> arrayList3 = r.d;
                            View view2 = arrayList3.get(size).get();
                            if (view2 == null) {
                                arrayList3.remove(size);
                            } else {
                                rVar.a.put(view2, Boolean.TRUE);
                                for (ViewParent parent = view2.getParent(); parent instanceof View; parent = parent.getParent()) {
                                    rVar.a.put((View) parent, Boolean.TRUE);
                                }
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        View viewA = rVar.a(view, keyEvent);
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (viewA != null && !KeyEvent.isModifierKey(keyCode)) {
                if (rVar.b == null) {
                    rVar.b = new SparseArray<>();
                }
                rVar.b.put(keyCode, new WeakReference<>(viewA));
            }
        }
        return viewA != null;
    }

    public static int c() {
        AtomicInteger atomicInteger;
        int i2;
        int i3;
        if (Build.VERSION.SDK_INT >= 17) {
            return e.a();
        }
        do {
            atomicInteger = a;
            i2 = atomicInteger.get();
            i3 = i2 + 1;
            if (i3 > 16777215) {
                i3 = 1;
            }
        } while (!atomicInteger.compareAndSet(i2, i3));
        return i2;
    }

    public static View.AccessibilityDelegate d(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return m.a(view);
        }
        if (h) {
            return null;
        }
        if (g == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                g = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                h = true;
                return null;
            }
        }
        try {
            Object obj = g.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            h = true;
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001f  */
    public static CharSequence e(View view) {
        Object tag;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            tag = l.b(view);
        } else if (i2 >= 19) {
            tag = view.getTag(2131296874);
            if (!CharSequence.class.isInstance(tag)) {
                tag = null;
            }
        } else {
            tag = null;
        }
        return (CharSequence) tag;
    }

    public static ArrayList f(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(2131296871);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(2131296871, arrayList2);
        return arrayList2;
    }

    public static float g(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return i.i(view);
        }
        return 0.0f;
    }

    public static Rect h() {
        if (i == null) {
            i = new ThreadLocal<>();
        }
        Rect rect = i.get();
        if (rect == null) {
            rect = new Rect();
            i.set(rect);
        }
        rect.setEmpty();
        return rect;
    }

    public static boolean i(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return d.b(view);
        }
        return false;
    }

    public static int j(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return d.c(view);
        }
        return 0;
    }

    public static int k(View view) {
        if (Build.VERSION.SDK_INT >= 17) {
            return e.d(view);
        }
        return 0;
    }

    public static int l(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return d.d(view);
        }
        if (!e) {
            try {
                Field declaredField = View.class.getDeclaredField("mMinHeight");
                d = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            e = true;
        }
        Field field = d;
        if (field == null) {
            return 0;
        }
        try {
            return ((Integer) field.get(view)).intValue();
        } catch (Exception unused2) {
            return 0;
        }
    }

    public static int m(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return d.e(view);
        }
        if (!c) {
            try {
                Field declaredField = View.class.getDeclaredField("mMinWidth");
                b = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            c = true;
        }
        Field field = b;
        if (field == null) {
            return 0;
        }
        try {
            return ((Integer) field.get(view)).intValue();
        } catch (Exception unused2) {
            return 0;
        }
    }

    public static String[] n(View view) {
        return Build.VERSION.SDK_INT >= 31 ? o.a(view) : (String[]) view.getTag(2131296877);
    }

    public static int o(View view) {
        return Build.VERSION.SDK_INT >= 17 ? e.e(view) : view.getPaddingRight();
    }

    public static int p(View view) {
        return Build.VERSION.SDK_INT >= 17 ? e.f(view) : view.getPaddingLeft();
    }

    public static Ty q(View view) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 23) {
            return j.a(view);
        }
        if (i2 >= 21) {
            return i.j(view);
        }
        return null;
    }

    public static String r(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return i.k(view);
        }
        return null;
    }

    public static boolean s(View view) {
        if (Build.VERSION.SDK_INT >= 19) {
            return g.b(view);
        }
        return view.getWindowToken() != null;
    }

    public static boolean t(View view) {
        if (Build.VERSION.SDK_INT >= 19) {
            return g.c(view);
        }
        return view.getWidth() > 0 && view.getHeight() > 0;
    }

    public static void u(int i2, View view) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z = e(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if ((Build.VERSION.SDK_INT >= 19 ? g.a(view) : 0) != 0 || z) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z ? 32 : 2048);
                g.g(accessibilityEventObtain, i2);
                if (z) {
                    accessibilityEventObtain.getText().add(e(view));
                    if (j(view) == 0) {
                        L(view, 1);
                    }
                    for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                        if (j((View) parent) == 4) {
                            L(view, 2);
                            break;
                        }
                    }
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i2 != 32) {
                if (view.getParent() != null) {
                    try {
                        g.e(view.getParent(), view, view, i2);
                        return;
                    } catch (AbstractMethodError e2) {
                        Log.e("ViewCompat", view.getParent().getClass().getSimpleName().concat(" does not fully implement ViewParent"), e2);
                        return;
                    }
                }
                return;
            }
            AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
            view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.setEventType(32);
            g.g(accessibilityEventObtain2, i2);
            accessibilityEventObtain2.setSource(view);
            view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.getText().add(e(view));
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
        }
    }

    public static void v(int i2, View view) {
        boolean z;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 23) {
            view.offsetLeftAndRight(i2);
            return;
        }
        if (i3 < 21) {
            view.offsetLeftAndRight(i2);
            if (view.getVisibility() == 0) {
                O(view);
                Object parent = view.getParent();
                if (parent instanceof View) {
                    O((View) parent);
                    return;
                }
                return;
            }
            return;
        }
        Rect rectH = h();
        Object parent2 = view.getParent();
        if (parent2 instanceof View) {
            View view2 = (View) parent2;
            rectH.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            z = !rectH.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        } else {
            z = false;
        }
        view.offsetLeftAndRight(i2);
        if (view.getVisibility() == 0) {
            O(view);
            Object parent3 = view.getParent();
            if (parent3 instanceof View) {
                O((View) parent3);
            }
        }
        if (z && rectH.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
            ((View) parent2).invalidate(rectH);
        }
    }

    public static void w(int i2, View view) {
        boolean z;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 23) {
            view.offsetTopAndBottom(i2);
            return;
        }
        if (i3 < 21) {
            view.offsetTopAndBottom(i2);
            if (view.getVisibility() == 0) {
                O(view);
                Object parent = view.getParent();
                if (parent instanceof View) {
                    O((View) parent);
                    return;
                }
                return;
            }
            return;
        }
        Rect rectH = h();
        Object parent2 = view.getParent();
        if (parent2 instanceof View) {
            View view2 = (View) parent2;
            rectH.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            z = !rectH.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        } else {
            z = false;
        }
        view.offsetTopAndBottom(i2);
        if (view.getVisibility() == 0) {
            O(view);
            Object parent3 = view.getParent();
            if (parent3 instanceof View) {
                O((View) parent3);
            }
        }
        if (z && rectH.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
            ((View) parent2).invalidate(rectH);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Aa x(View view, Aa aa) {
        if (Log.isLoggable("ViewCompat", 3)) {
            V0.u(aa);
            view.getClass();
            view.getId();
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return o.b(view, aa);
        }
        Nn nn = (Nn) view.getTag(2131296876);
        On on = k;
        if (nn == null) {
            if (view instanceof On) {
                on = (On) view;
            }
            return on.a(aa);
        }
        Aa aaA = nn.a(view, aa);
        if (aaA == null) {
            return null;
        }
        if (view instanceof On) {
            on = (On) view;
        }
        return on.a(aaA);
    }

    public static void y(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            d.k(view);
        } else {
            view.postInvalidate();
        }
    }

    public static void z(View view, Runnable runnable) {
        if (Build.VERSION.SDK_INT >= 16) {
            d.m(view, runnable);
        } else {
            view.postDelayed(runnable, ValueAnimator.getFrameDelay());
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    public static class a implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {
        public final WeakHashMap<View, Boolean> b = new WeakHashMap<>();

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            if (Build.VERSION.SDK_INT < 28) {
                WeakHashMap<View, Boolean> weakHashMap = this.b;
                for (Map.Entry<View, Boolean> entry : weakHashMap.entrySet()) {
                    View key = entry.getKey();
                    boolean zBooleanValue = entry.getValue().booleanValue();
                    boolean z = key.isShown() && key.getWindowVisibility() == 0;
                    if (zBooleanValue != z) {
                        Fx.u(z ? 16 : 32, key);
                        weakHashMap.put(key, Boolean.valueOf(z));
                    }
                }
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
        }
    }
}
