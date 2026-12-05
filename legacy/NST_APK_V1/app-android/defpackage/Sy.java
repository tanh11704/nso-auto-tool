package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: WindowInsetsAnimationCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Sy {
    public e a;

    /* JADX INFO: compiled from: WindowInsetsAnimationCompat.java */
    public static abstract class b {
        public WindowInsets a;
        public final int b = 0;

        public abstract Ty a(Ty ty, List<Sy> list);
    }

    /* JADX INFO: compiled from: WindowInsetsAnimationCompat.java */
    public static class c extends e {

        /* JADX INFO: compiled from: WindowInsetsAnimationCompat.java */
        public static class a implements View.OnApplyWindowInsetsListener {
            public final b a;
            public Ty b;

            /* JADX INFO: renamed from: Sy$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: WindowInsetsAnimationCompat.java */
            public class C0009a implements ValueAnimator.AnimatorUpdateListener {
                public final /* synthetic */ Sy a;
                public final /* synthetic */ Ty b;
                public final /* synthetic */ Ty c;
                public final /* synthetic */ int d;
                public final /* synthetic */ View e;

                public C0009a(Sy sy, Ty ty, Ty ty2, int i, View view) {
                    this.a = sy;
                    this.b = ty;
                    this.c = ty2;
                    this.d = i;
                    this.e = view;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    Ty.e bVar;
                    float animatedFraction = valueAnimator.getAnimatedFraction();
                    Sy sy = this.a;
                    sy.a.d(animatedFraction);
                    float fB = sy.a.b();
                    int i = Build.VERSION.SDK_INT;
                    Ty ty = this.b;
                    if (i >= 30) {
                        bVar = new Ty.d(ty);
                    } else if (i >= 29) {
                        bVar = new Ty.c(ty);
                    } else {
                        bVar = i >= 20 ? new Ty.b(ty) : new Ty.e(ty);
                    }
                    for (int i2 = 1; i2 <= 256; i2 <<= 1) {
                        if ((this.d & i2) == 0) {
                            bVar.c(i2, ty.a.f(i2));
                        } else {
                            C0476li c0476liF = ty.a.f(i2);
                            C0476li c0476liF2 = this.c.a.f(i2);
                            float f = 1.0f - fB;
                            double d = (c0476liF.a - c0476liF2.a) * f;
                            Double.isNaN(d);
                            int i3 = (int) (d + 0.5d);
                            double d2 = (c0476liF.b - c0476liF2.b) * f;
                            Double.isNaN(d2);
                            double d3 = (c0476liF.c - c0476liF2.c) * f;
                            Double.isNaN(d3);
                            int i4 = (int) (d3 + 0.5d);
                            double d4 = (c0476liF.d - c0476liF2.d) * f;
                            Double.isNaN(d4);
                            bVar.c(i2, Ty.e(c0476liF, i3, (int) (d2 + 0.5d), i4, (int) (d4 + 0.5d)));
                        }
                    }
                    c.g(this.e, bVar.b(), Collections.singletonList(sy));
                }
            }

            /* JADX INFO: compiled from: WindowInsetsAnimationCompat.java */
            public class b extends AnimatorListenerAdapter {
                public final /* synthetic */ Sy a;
                public final /* synthetic */ View b;

                public b(Sy sy, View view) {
                    this.a = sy;
                    this.b = view;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    Sy sy = this.a;
                    sy.a.d(1.0f);
                    c.e(sy, this.b);
                }
            }

            /* JADX INFO: renamed from: Sy$c$a$c, reason: collision with other inner class name */
            /* JADX INFO: compiled from: WindowInsetsAnimationCompat.java */
            public class RunnableC0010c implements Runnable {
                public final /* synthetic */ View b;
                public final /* synthetic */ Sy c;
                public final /* synthetic */ a d;
                public final /* synthetic */ ValueAnimator e;

                public RunnableC0010c(View view, Sy sy, a aVar, ValueAnimator valueAnimator) {
                    this.b = view;
                    this.c = sy;
                    this.d = aVar;
                    this.e = valueAnimator;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    c.h(this.b, this.c, this.d);
                    this.e.start();
                }
            }

            public a(View view, C0512mi c0512mi) {
                Ty tyB;
                this.a = c0512mi;
                Ty tyQ = Fx.q(view);
                if (tyQ != null) {
                    int i = Build.VERSION.SDK_INT;
                    tyB = (i >= 30 ? new Ty.d(tyQ) : i >= 29 ? new Ty.c(tyQ) : i >= 20 ? new Ty.b(tyQ) : new Ty.e(tyQ)).b();
                } else {
                    tyB = null;
                }
                this.b = tyB;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                Ty.k kVar;
                WindowInsets windowInsets2;
                if (!view.isLaidOut()) {
                    this.b = Ty.g(view, windowInsets);
                    return c.i(view, windowInsets);
                }
                Ty tyG = Ty.g(view, windowInsets);
                if (this.b == null) {
                    this.b = Fx.q(view);
                }
                if (this.b == null) {
                    this.b = tyG;
                    return c.i(view, windowInsets);
                }
                b bVarJ = c.j(view);
                if (bVarJ != null && ((windowInsets2 = bVarJ.a) == windowInsets || (windowInsets2 != null && windowInsets2.equals(windowInsets)))) {
                    return c.i(view, windowInsets);
                }
                Ty ty = this.b;
                int i = 1;
                int i2 = 0;
                while (true) {
                    kVar = tyG.a;
                    if (i > 256) {
                        break;
                    }
                    if (!kVar.f(i).equals(ty.a.f(i))) {
                        i2 |= i;
                    }
                    i <<= 1;
                }
                if (i2 == 0) {
                    return c.i(view, windowInsets);
                }
                Ty ty2 = this.b;
                Sy sy = new Sy(i2, new DecelerateInterpolator(), 160L);
                sy.a.d(0.0f);
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(sy.a.a());
                C0476li c0476liF = kVar.f(i2);
                C0476li c0476liF2 = ty2.a.f(i2);
                int iMin = Math.min(c0476liF.a, c0476liF2.a);
                int i3 = c0476liF.b;
                int i4 = c0476liF2.b;
                int iMin2 = Math.min(i3, i4);
                int i5 = c0476liF.c;
                int i6 = c0476liF2.c;
                int iMin3 = Math.min(i5, i6);
                int i7 = c0476liF.d;
                int i8 = i2;
                int i9 = c0476liF2.d;
                a aVar = new a(C0476li.b(iMin, iMin2, iMin3, Math.min(i7, i9)), C0476li.b(Math.max(c0476liF.a, c0476liF2.a), Math.max(i3, i4), Math.max(i5, i6), Math.max(i7, i9)));
                c.f(view, sy, windowInsets, false);
                duration.addUpdateListener(new C0009a(sy, tyG, ty2, i8, view));
                duration.addListener(new b(sy, view));
                Un.a(view, new RunnableC0010c(view, sy, aVar, duration));
                this.b = tyG;
                return c.i(view, windowInsets);
            }
        }

        public c(int i, DecelerateInterpolator decelerateInterpolator, long j) {
            super(i, decelerateInterpolator, j);
        }

        public static void e(Sy sy, View view) {
            b bVarJ = j(view);
            if (bVarJ != null) {
                ((C0512mi) bVarJ).c.setTranslationY(0.0f);
                if (bVarJ.b == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    e(sy, viewGroup.getChildAt(i));
                }
            }
        }

        public static void f(View view, Sy sy, WindowInsets windowInsets, boolean z) {
            b bVarJ = j(view);
            if (bVarJ != null) {
                bVarJ.a = windowInsets;
                if (!z) {
                    C0512mi c0512mi = (C0512mi) bVarJ;
                    View view2 = c0512mi.c;
                    int[] iArr = c0512mi.f;
                    view2.getLocationOnScreen(iArr);
                    c0512mi.d = iArr[1];
                    z = bVarJ.b == 0;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    f(viewGroup.getChildAt(i), sy, windowInsets, z);
                }
            }
        }

        public static void g(View view, Ty ty, List<Sy> list) {
            b bVarJ = j(view);
            if (bVarJ != null) {
                bVarJ.a(ty, list);
                if (bVarJ.b == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    g(viewGroup.getChildAt(i), ty, list);
                }
            }
        }

        public static void h(View view, Sy sy, a aVar) {
            b bVarJ = j(view);
            if (bVarJ != null) {
                C0512mi c0512mi = (C0512mi) bVarJ;
                View view2 = c0512mi.c;
                int[] iArr = c0512mi.f;
                view2.getLocationOnScreen(iArr);
                int i = c0512mi.d - iArr[1];
                c0512mi.e = i;
                view2.setTranslationY(i);
                if (bVarJ.b == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                    h(viewGroup.getChildAt(i2), sy, aVar);
                }
            }
        }

        public static WindowInsets i(View view, WindowInsets windowInsets) {
            return view.getTag(2131296875) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }

        public static b j(View view) {
            Object tag = view.getTag(2131296883);
            if (tag instanceof a) {
                return ((a) tag).a;
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: WindowInsetsAnimationCompat.java */
    public static class e {
        public final int a;
        public float b;
        public final Interpolator c;
        public final long d;

        public e(int i, DecelerateInterpolator decelerateInterpolator, long j) {
            this.a = i;
            this.c = decelerateInterpolator;
            this.d = j;
        }

        public long a() {
            return this.d;
        }

        public float b() {
            Interpolator interpolator = this.c;
            return interpolator != null ? interpolator.getInterpolation(this.b) : this.b;
        }

        public int c() {
            return this.a;
        }

        public void d(float f) {
            this.b = f;
        }
    }

    public Sy(int i, DecelerateInterpolator decelerateInterpolator, long j) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            this.a = new d(i, decelerateInterpolator, j);
        } else if (i2 >= 21) {
            this.a = new c(i, decelerateInterpolator, j);
        } else {
            this.a = new e(0, decelerateInterpolator, j);
        }
    }

    /* JADX INFO: compiled from: WindowInsetsAnimationCompat.java */
    public static class d extends e {
        public final WindowInsetsAnimation e;

        /* JADX INFO: compiled from: WindowInsetsAnimationCompat.java */
        public static class a extends WindowInsetsAnimation.Callback {
            public final b a;
            public List<Sy> b;
            public ArrayList<Sy> c;
            public final HashMap<WindowInsetsAnimation, Sy> d;

            public a(C0512mi c0512mi) {
                super(c0512mi.b);
                this.d = new HashMap<>();
                this.a = c0512mi;
            }

            public final Sy a(WindowInsetsAnimation windowInsetsAnimation) {
                Sy sy = this.d.get(windowInsetsAnimation);
                if (sy == null) {
                    sy = new Sy(0, null, 0L);
                    if (Build.VERSION.SDK_INT >= 30) {
                        sy.a = new d(windowInsetsAnimation);
                    }
                    this.d.put(windowInsetsAnimation, sy);
                }
                return sy;
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
                b bVar = this.a;
                a(windowInsetsAnimation);
                ((C0512mi) bVar).c.setTranslationY(0.0f);
                this.d.remove(windowInsetsAnimation);
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
                b bVar = this.a;
                a(windowInsetsAnimation);
                C0512mi c0512mi = (C0512mi) bVar;
                View view = c0512mi.c;
                int[] iArr = c0512mi.f;
                view.getLocationOnScreen(iArr);
                c0512mi.d = iArr[1];
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public final WindowInsets onProgress(WindowInsets windowInsets, List<WindowInsetsAnimation> list) {
                ArrayList<Sy> arrayList = this.c;
                if (arrayList == null) {
                    ArrayList<Sy> arrayList2 = new ArrayList<>(list.size());
                    this.c = arrayList2;
                    this.b = Collections.unmodifiableList(arrayList2);
                } else {
                    arrayList.clear();
                }
                for (int size = list.size() - 1; size >= 0; size--) {
                    WindowInsetsAnimation windowInsetsAnimationG = W.g(list.get(size));
                    Sy syA = a(windowInsetsAnimationG);
                    syA.a.d(windowInsetsAnimationG.getFraction());
                    this.c.add(syA);
                }
                b bVar = this.a;
                Ty tyG = Ty.g(null, windowInsets);
                bVar.a(tyG, this.b);
                return tyG.f();
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
                b bVar = this.a;
                a(windowInsetsAnimation);
                a aVar = new a(bounds);
                C0512mi c0512mi = (C0512mi) bVar;
                View view = c0512mi.c;
                int[] iArr = c0512mi.f;
                view.getLocationOnScreen(iArr);
                int i = c0512mi.d - iArr[1];
                c0512mi.e = i;
                view.setTranslationY(i);
                return d.e(aVar);
            }
        }

        public d(WindowInsetsAnimation windowInsetsAnimation) {
            super(0, null, 0L);
            this.e = windowInsetsAnimation;
        }

        public static WindowInsetsAnimation.Bounds e(a aVar) {
            return new WindowInsetsAnimation.Bounds(aVar.a.d(), aVar.b.d());
        }

        @Override // Sy.e
        public final long a() {
            return this.e.getDurationMillis();
        }

        @Override // Sy.e
        public final float b() {
            return this.e.getInterpolatedFraction();
        }

        @Override // Sy.e
        public final int c() {
            return this.e.getTypeMask();
        }

        @Override // Sy.e
        public final void d(float f) {
            this.e.setFraction(f);
        }

        public d(int i, DecelerateInterpolator decelerateInterpolator, long j) {
            this(new WindowInsetsAnimation(i, decelerateInterpolator, j));
        }
    }

    /* JADX INFO: compiled from: WindowInsetsAnimationCompat.java */
    public static final class a {
        public final C0476li a;
        public final C0476li b;

        public a(C0476li c0476li, C0476li c0476li2) {
            this.a = c0476li;
            this.b = c0476li2;
        }

        public final String toString() {
            return "Bounds{lower=" + this.a + " upper=" + this.b + "}";
        }

        public a(WindowInsetsAnimation.Bounds bounds) {
            this.a = C0476li.c(bounds.getLowerBound());
            this.b = C0476li.c(bounds.getUpperBound());
        }
    }
}
