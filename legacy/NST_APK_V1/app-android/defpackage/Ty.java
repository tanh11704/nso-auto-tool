package defpackage;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: WindowInsetsCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Ty {
    public static final Ty b;
    public final k a;

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    @SuppressLint({"SoonBlockedPrivateApi"})
    public static class a {
        public static final Field a;
        public static final Field b;
        public static final Field c;
        public static final boolean d;

        static {
            try {
                Field declaredField = View.class.getDeclaredField("mAttachInfo");
                a = declaredField;
                declaredField.setAccessible(true);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                Field declaredField2 = cls.getDeclaredField("mStableInsets");
                b = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = cls.getDeclaredField("mContentInsets");
                c = declaredField3;
                declaredField3.setAccessible(true);
                d = true;
            } catch (ReflectiveOperationException e) {
                Log.w("WindowInsetsCompat", "Failed to get visible insets from AttachInfo " + e.getMessage(), e);
            }
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    public static class d extends c {
        public d() {
        }

        @Override // Ty.e
        public void c(int i, C0476li c0476li) {
            this.c.setInsets(l.a(i), c0476li.d());
        }

        public d(Ty ty) {
            super(ty);
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    public static class e {
        public final Ty a;
        public C0476li[] b;

        public e() {
            this(new Ty());
        }

        public final void a() {
            C0476li[] c0476liArr = this.b;
            if (c0476liArr != null) {
                C0476li c0476liF = c0476liArr[0];
                C0476li c0476liF2 = c0476liArr[1];
                Ty ty = this.a;
                if (c0476liF2 == null) {
                    c0476liF2 = ty.a.f(2);
                }
                if (c0476liF == null) {
                    c0476liF = ty.a.f(1);
                }
                g(C0476li.a(c0476liF, c0476liF2));
                C0476li c0476li = this.b[4];
                if (c0476li != null) {
                    f(c0476li);
                }
                C0476li c0476li2 = this.b[5];
                if (c0476li2 != null) {
                    d(c0476li2);
                }
                C0476li c0476li3 = this.b[6];
                if (c0476li3 != null) {
                    h(c0476li3);
                }
            }
        }

        public Ty b() {
            a();
            return this.a;
        }

        public void c(int i, C0476li c0476li) {
            char c;
            if (this.b == null) {
                this.b = new C0476li[9];
            }
            for (int i2 = 1; i2 <= 256; i2 <<= 1) {
                if ((i & i2) != 0) {
                    C0476li[] c0476liArr = this.b;
                    if (i2 != 1) {
                        c = 2;
                        if (i2 == 2) {
                            c = 1;
                        } else if (i2 != 4) {
                            c = '\b';
                            if (i2 == 8) {
                                c = 3;
                            } else if (i2 == 16) {
                                c = 4;
                            } else if (i2 == 32) {
                                c = 5;
                            } else if (i2 == 64) {
                                c = 6;
                            } else if (i2 == 128) {
                                c = 7;
                            } else if (i2 != 256) {
                                throw new IllegalArgumentException(Yt.c(i2, "type needs to be >= FIRST and <= LAST, type="));
                            }
                        }
                    } else {
                        c = 0;
                    }
                    c0476liArr[c] = c0476li;
                }
            }
        }

        public e(Ty ty) {
            this.a = ty;
        }

        public void d(C0476li c0476li) {
        }

        public void e(C0476li c0476li) {
        }

        public void f(C0476li c0476li) {
        }

        public void g(C0476li c0476li) {
        }

        public void h(C0476li c0476li) {
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    public static class f extends k {
        public static boolean h = false;
        public static Method i;
        public static Class<?> j;
        public static Field k;
        public static Field l;
        public final WindowInsets c;
        public C0476li[] d;
        public C0476li e;
        public Ty f;
        public C0476li g;

        public f(Ty ty, WindowInsets windowInsets) {
            super(ty);
            this.e = null;
            this.c = windowInsets;
        }

        @SuppressLint({"WrongConstant"})
        private C0476li r(int i2, boolean z) {
            C0476li c0476liA = C0476li.e;
            for (int i3 = 1; i3 <= 256; i3 <<= 1) {
                if ((i2 & i3) != 0) {
                    c0476liA = C0476li.a(c0476liA, s(i3, z));
                }
            }
            return c0476liA;
        }

        private C0476li t() {
            Ty ty = this.f;
            return ty != null ? ty.a.h() : C0476li.e;
        }

        private C0476li u(View view) {
            if (Build.VERSION.SDK_INT >= 30) {
                throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            }
            if (!h) {
                v();
            }
            Method method = i;
            if (method != null && j != null && k != null) {
                try {
                    Object objInvoke = method.invoke(view, null);
                    if (objInvoke == null) {
                        Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                        return null;
                    }
                    Rect rect = (Rect) k.get(l.get(objInvoke));
                    if (rect != null) {
                        return C0476li.b(rect.left, rect.top, rect.right, rect.bottom);
                    }
                    return null;
                } catch (ReflectiveOperationException e) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
                }
            }
            return null;
        }

        @SuppressLint({"PrivateApi"})
        private static void v() {
            try {
                i = View.class.getDeclaredMethod("getViewRootImpl", null);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                j = cls;
                k = cls.getDeclaredField("mVisibleInsets");
                l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
                k.setAccessible(true);
                l.setAccessible(true);
            } catch (ReflectiveOperationException e) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
            }
            h = true;
        }

        @Override // Ty.k
        public void d(View view) {
            C0476li c0476liU = u(view);
            if (c0476liU == null) {
                c0476liU = C0476li.e;
            }
            w(c0476liU);
        }

        @Override // Ty.k
        public boolean equals(Object obj) {
            if (!super.equals(obj)) {
                return false;
            }
            C0476li c0476li = this.g;
            C0476li c0476li2 = ((f) obj).g;
            return c0476li == c0476li2 || (c0476li != null && c0476li.equals(c0476li2));
        }

        @Override // Ty.k
        public C0476li f(int i2) {
            return r(i2, false);
        }

        @Override // Ty.k
        public final C0476li j() {
            if (this.e == null) {
                this.e = C0476li.b(this.c.getSystemWindowInsetLeft(), this.c.getSystemWindowInsetTop(), this.c.getSystemWindowInsetRight(), this.c.getSystemWindowInsetBottom());
            }
            return this.e;
        }

        @Override // Ty.k
        public Ty l(int i2, int i3, int i4, int i5) {
            e bVar;
            Ty tyG = Ty.g(null, this.c);
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 30) {
                bVar = new d(tyG);
            } else if (i6 >= 29) {
                bVar = new c(tyG);
            } else {
                bVar = i6 >= 20 ? new b(tyG) : new e(tyG);
            }
            bVar.g(Ty.e(j(), i2, i3, i4, i5));
            bVar.e(Ty.e(h(), i2, i3, i4, i5));
            return bVar.b();
        }

        @Override // Ty.k
        public boolean n() {
            return this.c.isRound();
        }

        @Override // Ty.k
        public void o(C0476li[] c0476liArr) {
            this.d = c0476liArr;
        }

        @Override // Ty.k
        public void p(Ty ty) {
            this.f = ty;
        }

        public C0476li s(int i2, boolean z) {
            C0476li c0476liH;
            int i3;
            if (i2 == 1) {
                return z ? C0476li.b(0, Math.max(t().b, j().b), 0, 0) : C0476li.b(0, j().b, 0, 0);
            }
            if (i2 == 2) {
                if (z) {
                    C0476li c0476liT = t();
                    C0476li c0476liH2 = h();
                    return C0476li.b(Math.max(c0476liT.a, c0476liH2.a), 0, Math.max(c0476liT.c, c0476liH2.c), Math.max(c0476liT.d, c0476liH2.d));
                }
                C0476li c0476liJ = j();
                Ty ty = this.f;
                c0476liH = ty != null ? ty.a.h() : null;
                int iMin = c0476liJ.d;
                if (c0476liH != null) {
                    iMin = Math.min(iMin, c0476liH.d);
                }
                return C0476li.b(c0476liJ.a, 0, c0476liJ.c, iMin);
            }
            C0476li c0476li = C0476li.e;
            if (i2 == 8) {
                C0476li[] c0476liArr = this.d;
                c0476liH = c0476liArr != null ? c0476liArr[3] : null;
                if (c0476liH != null) {
                    return c0476liH;
                }
                C0476li c0476liJ2 = j();
                C0476li c0476liT2 = t();
                int i4 = c0476liJ2.d;
                if (i4 > c0476liT2.d) {
                    return C0476li.b(0, 0, 0, i4);
                }
                C0476li c0476li2 = this.g;
                return (c0476li2 == null || c0476li2.equals(c0476li) || (i3 = this.g.d) <= c0476liT2.d) ? c0476li : C0476li.b(0, 0, 0, i3);
            }
            if (i2 == 16) {
                return i();
            }
            if (i2 == 32) {
                return g();
            }
            if (i2 == 64) {
                return k();
            }
            if (i2 != 128) {
                return c0476li;
            }
            Ty ty2 = this.f;
            C0757tc c0757tcE = ty2 != null ? ty2.a.e() : e();
            if (c0757tcE == null) {
                return c0476li;
            }
            int i5 = Build.VERSION.SDK_INT;
            return C0476li.b(i5 >= 28 ? C0757tc.a.d(c0757tcE.a) : 0, i5 >= 28 ? C0757tc.a.f(c0757tcE.a) : 0, i5 >= 28 ? C0757tc.a.e(c0757tcE.a) : 0, i5 >= 28 ? C0757tc.a.c(c0757tcE.a) : 0);
        }

        public void w(C0476li c0476li) {
            this.g = c0476li;
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    public static class g extends f {
        public C0476li m;

        public g(Ty ty, WindowInsets windowInsets) {
            super(ty, windowInsets);
            this.m = null;
        }

        @Override // Ty.k
        public Ty b() {
            return Ty.g(null, this.c.consumeStableInsets());
        }

        @Override // Ty.k
        public Ty c() {
            return Ty.g(null, this.c.consumeSystemWindowInsets());
        }

        @Override // Ty.k
        public final C0476li h() {
            if (this.m == null) {
                this.m = C0476li.b(this.c.getStableInsetLeft(), this.c.getStableInsetTop(), this.c.getStableInsetRight(), this.c.getStableInsetBottom());
            }
            return this.m;
        }

        @Override // Ty.k
        public boolean m() {
            return this.c.isConsumed();
        }

        @Override // Ty.k
        public void q(C0476li c0476li) {
            this.m = c0476li;
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    public static class h extends g {
        public h(Ty ty, WindowInsets windowInsets) {
            super(ty, windowInsets);
        }

        @Override // Ty.k
        public Ty a() {
            return Ty.g(null, this.c.consumeDisplayCutout());
        }

        @Override // Ty.k
        public C0757tc e() {
            DisplayCutout displayCutout = this.c.getDisplayCutout();
            if (displayCutout == null) {
                return null;
            }
            return new C0757tc(displayCutout);
        }

        @Override // Ty.f, Ty.k
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            WindowInsets windowInsets = this.c;
            WindowInsets windowInsets2 = hVar.c;
            if (windowInsets == windowInsets2 || (windowInsets != null && windowInsets.equals(windowInsets2))) {
                C0476li c0476li = this.g;
                C0476li c0476li2 = hVar.g;
                if (c0476li == c0476li2) {
                    return true;
                }
                if (c0476li != null && c0476li.equals(c0476li2)) {
                    return true;
                }
            }
            return false;
        }

        @Override // Ty.k
        public int hashCode() {
            return this.c.hashCode();
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    public static final class l {
        public static int a(int i) {
            int iStatusBars;
            int i2 = 0;
            for (int i3 = 1; i3 <= 256; i3 <<= 1) {
                if ((i & i3) != 0) {
                    if (i3 == 1) {
                        iStatusBars = WindowInsets.Type.statusBars();
                    } else if (i3 == 2) {
                        iStatusBars = WindowInsets.Type.navigationBars();
                    } else if (i3 == 4) {
                        iStatusBars = WindowInsets.Type.captionBar();
                    } else if (i3 == 8) {
                        iStatusBars = WindowInsets.Type.ime();
                    } else if (i3 == 16) {
                        iStatusBars = WindowInsets.Type.systemGestures();
                    } else if (i3 == 32) {
                        iStatusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i3 == 64) {
                        iStatusBars = WindowInsets.Type.tappableElement();
                    } else if (i3 == 128) {
                        iStatusBars = WindowInsets.Type.displayCutout();
                    }
                    i2 |= iStatusBars;
                }
            }
            return i2;
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            b = j.q;
        } else {
            b = k.b;
        }
    }

    public Ty(WindowInsets windowInsets) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            this.a = new j(this, windowInsets);
            return;
        }
        if (i2 >= 29) {
            this.a = new i(this, windowInsets);
            return;
        }
        if (i2 >= 28) {
            this.a = new h(this, windowInsets);
            return;
        }
        if (i2 >= 21) {
            this.a = new g(this, windowInsets);
        } else if (i2 >= 20) {
            this.a = new f(this, windowInsets);
        } else {
            this.a = new k(this);
        }
    }

    public static C0476li e(C0476li c0476li, int i2, int i3, int i4, int i5) {
        int iMax = Math.max(0, c0476li.a - i2);
        int iMax2 = Math.max(0, c0476li.b - i3);
        int iMax3 = Math.max(0, c0476li.c - i4);
        int iMax4 = Math.max(0, c0476li.d - i5);
        return (iMax == i2 && iMax2 == i3 && iMax3 == i4 && iMax4 == i5) ? c0476li : C0476li.b(iMax, iMax2, iMax3, iMax4);
    }

    public static Ty g(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        Ty ty = new Ty(C0793uc.e(windowInsets));
        if (view != null && Fx.s(view)) {
            Ty tyQ = Fx.q(view);
            k kVar = ty.a;
            kVar.p(tyQ);
            kVar.d(view.getRootView());
        }
        return ty;
    }

    @Deprecated
    public final int a() {
        return this.a.j().d;
    }

    @Deprecated
    public final int b() {
        return this.a.j().a;
    }

    @Deprecated
    public final int c() {
        return this.a.j().c;
    }

    @Deprecated
    public final int d() {
        return this.a.j().b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Ty) {
            return C0876wn.a(this.a, ((Ty) obj).a);
        }
        return false;
    }

    public final WindowInsets f() {
        k kVar = this.a;
        if (kVar instanceof f) {
            return ((f) kVar).c;
        }
        return null;
    }

    public final int hashCode() {
        k kVar = this.a;
        if (kVar == null) {
            return 0;
        }
        return kVar.hashCode();
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    public static class b extends e {
        public static Field e = null;
        public static boolean f = false;
        public static Constructor<WindowInsets> g = null;
        public static boolean h = false;
        public WindowInsets c;
        public C0476li d;

        public b() {
            this.c = i();
        }

        private static WindowInsets i() {
            if (!f) {
                try {
                    e = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException unused) {
                }
                f = true;
            }
            Field field = e;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get(null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException unused2) {
                }
            }
            if (!h) {
                try {
                    g = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException unused3) {
                }
                h = true;
            }
            Constructor<WindowInsets> constructor = g;
            if (constructor != null) {
                try {
                    return constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException unused4) {
                }
            }
            return null;
        }

        @Override // Ty.e
        public Ty b() {
            a();
            Ty tyG = Ty.g(null, this.c);
            C0476li[] c0476liArr = this.b;
            k kVar = tyG.a;
            kVar.o(c0476liArr);
            kVar.q(this.d);
            return tyG;
        }

        @Override // Ty.e
        public void e(C0476li c0476li) {
            this.d = c0476li;
        }

        @Override // Ty.e
        public void g(C0476li c0476li) {
            WindowInsets windowInsets = this.c;
            if (windowInsets != null) {
                this.c = windowInsets.replaceSystemWindowInsets(c0476li.a, c0476li.b, c0476li.c, c0476li.d);
            }
        }

        public b(Ty ty) {
            super(ty);
            this.c = ty.f();
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    public static class c extends e {
        public final WindowInsets.Builder c;

        public c() {
            this.c = new WindowInsets.Builder();
        }

        @Override // Ty.e
        public Ty b() {
            a();
            Ty tyG = Ty.g(null, this.c.build());
            tyG.a.o(this.b);
            return tyG;
        }

        @Override // Ty.e
        public void d(C0476li c0476li) {
            this.c.setMandatorySystemGestureInsets(c0476li.d());
        }

        @Override // Ty.e
        public void e(C0476li c0476li) {
            this.c.setStableInsets(c0476li.d());
        }

        @Override // Ty.e
        public void f(C0476li c0476li) {
            this.c.setSystemGestureInsets(c0476li.d());
        }

        @Override // Ty.e
        public void g(C0476li c0476li) {
            this.c.setSystemWindowInsets(c0476li.d());
        }

        @Override // Ty.e
        public void h(C0476li c0476li) {
            this.c.setTappableElementInsets(c0476li.d());
        }

        public c(Ty ty) {
            WindowInsets.Builder builder;
            super(ty);
            WindowInsets windowInsetsF = ty.f();
            if (windowInsetsF != null) {
                builder = new WindowInsets.Builder(windowInsetsF);
            } else {
                builder = new WindowInsets.Builder();
            }
            this.c = builder;
        }
    }

    public Ty() {
        this.a = new k(this);
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    public static class i extends h {
        public C0476li n;
        public C0476li o;
        public C0476li p;

        public i(Ty ty, WindowInsets windowInsets) {
            super(ty, windowInsets);
            this.n = null;
            this.o = null;
            this.p = null;
        }

        @Override // Ty.k
        public C0476li g() {
            if (this.o == null) {
                this.o = C0476li.c(this.c.getMandatorySystemGestureInsets());
            }
            return this.o;
        }

        @Override // Ty.k
        public C0476li i() {
            if (this.n == null) {
                this.n = C0476li.c(this.c.getSystemGestureInsets());
            }
            return this.n;
        }

        @Override // Ty.k
        public C0476li k() {
            if (this.p == null) {
                this.p = C0476li.c(this.c.getTappableElementInsets());
            }
            return this.p;
        }

        @Override // Ty.f, Ty.k
        public Ty l(int i, int i2, int i3, int i4) {
            return Ty.g(null, this.c.inset(i, i2, i3, i4));
        }

        @Override // Ty.g, Ty.k
        public void q(C0476li c0476li) {
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    public static class j extends i {
        public static final Ty q = Ty.g(null, WindowInsets.CONSUMED);

        public j(Ty ty, WindowInsets windowInsets) {
            super(ty, windowInsets);
        }

        @Override // Ty.f, Ty.k
        public C0476li f(int i) {
            return C0476li.c(this.c.getInsets(l.a(i)));
        }

        @Override // Ty.f, Ty.k
        public final void d(View view) {
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    public static class k {
        public static final Ty b;
        public final Ty a;

        static {
            e bVar;
            int i = Build.VERSION.SDK_INT;
            if (i >= 30) {
                bVar = new d();
            } else if (i >= 29) {
                bVar = new c();
            } else {
                bVar = i >= 20 ? new b() : new e();
            }
            b = bVar.b().a.a().a.b().a.c();
        }

        public k(Ty ty) {
            this.a = ty;
        }

        public Ty a() {
            return this.a;
        }

        public Ty b() {
            return this.a;
        }

        public Ty c() {
            return this.a;
        }

        public C0757tc e() {
            return null;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof k)) {
                return false;
            }
            k kVar = (k) obj;
            return n() == kVar.n() && m() == kVar.m() && C0876wn.a(j(), kVar.j()) && C0876wn.a(h(), kVar.h()) && C0876wn.a(e(), kVar.e());
        }

        public C0476li f(int i) {
            return C0476li.e;
        }

        public C0476li g() {
            return j();
        }

        public C0476li h() {
            return C0476li.e;
        }

        public int hashCode() {
            return C0876wn.b(Boolean.valueOf(n()), Boolean.valueOf(m()), j(), h(), e());
        }

        public C0476li i() {
            return j();
        }

        public C0476li j() {
            return C0476li.e;
        }

        public C0476li k() {
            return j();
        }

        public Ty l(int i, int i2, int i3, int i4) {
            return b;
        }

        public boolean m() {
            return false;
        }

        public boolean n() {
            return false;
        }

        public void d(View view) {
        }

        public void o(C0476li[] c0476liArr) {
        }

        public void p(Ty ty) {
        }

        public void q(C0476li c0476li) {
        }
    }
}
