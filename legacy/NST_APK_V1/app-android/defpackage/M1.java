package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: AppCompatBackgroundHelper.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class M1 {
    public final View a;
    public Uv d;
    public Uv e;
    public Uv f;
    public int c = -1;
    public final C0210e2 b = C0210e2.a();

    public M1(View view) {
        this.a = view;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        ColorStateList supportBackgroundTintList;
        PorterDuff.Mode supportBackgroundTintMode;
        View view = this.a;
        Drawable background = view.getBackground();
        if (background != null) {
            int i = Build.VERSION.SDK_INT;
            if (i <= 21 ? i == 21 : this.d != null) {
                if (this.f == null) {
                    this.f = new Uv();
                }
                Uv uv = this.f;
                uv.a = null;
                uv.d = false;
                uv.b = null;
                uv.c = false;
                AtomicInteger atomicInteger = Fx.a;
                if (i >= 21) {
                    supportBackgroundTintList = Fx.i.g(view);
                } else {
                    supportBackgroundTintList = view instanceof Xv ? ((Xv) view).getSupportBackgroundTintList() : null;
                }
                if (supportBackgroundTintList != null) {
                    uv.d = true;
                    uv.a = supportBackgroundTintList;
                }
                if (i >= 21) {
                    supportBackgroundTintMode = Fx.i.h(view);
                } else {
                    supportBackgroundTintMode = view instanceof Xv ? ((Xv) view).getSupportBackgroundTintMode() : null;
                }
                if (supportBackgroundTintMode != null) {
                    uv.c = true;
                    uv.b = supportBackgroundTintMode;
                }
                if (uv.d || uv.c) {
                    C0210e2.e(background, uv, view.getDrawableState());
                    return;
                }
            }
            Uv uv2 = this.e;
            if (uv2 != null) {
                C0210e2.e(background, uv2, view.getDrawableState());
                return;
            }
            Uv uv3 = this.d;
            if (uv3 != null) {
                C0210e2.e(background, uv3, view.getDrawableState());
            }
        }
    }

    public final ColorStateList b() {
        Uv uv = this.e;
        if (uv != null) {
            return uv.a;
        }
        return null;
    }

    public final PorterDuff.Mode c() {
        Uv uv = this.e;
        if (uv != null) {
            return uv.b;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(AttributeSet attributeSet, int i) {
        ColorStateList colorStateListI;
        View view = this.a;
        Context context = view.getContext();
        int[] iArr = C0664qq.A;
        Wv wvE = Wv.e(context, attributeSet, iArr, i, 0);
        TypedArray typedArray = wvE.b;
        View view2 = this.a;
        Fx.F(view2, view2.getContext(), iArr, attributeSet, wvE.b, i);
        try {
            if (typedArray.hasValue(0)) {
                this.c = typedArray.getResourceId(0, -1);
                C0210e2 c0210e2 = this.b;
                Context context2 = view.getContext();
                int i2 = this.c;
                synchronized (c0210e2) {
                    colorStateListI = c0210e2.a.i(context2, i2);
                }
                if (colorStateListI != null) {
                    g(colorStateListI);
                }
            }
            if (typedArray.hasValue(1)) {
                Fx.K(view, wvE.a(1));
            }
            if (typedArray.hasValue(2)) {
                PorterDuff.Mode modeD = Fc.d(typedArray.getInt(2, -1), null);
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 21) {
                    Fx.i.r(view, modeD);
                    if (i3 == 21) {
                        Drawable background = view.getBackground();
                        boolean z = (Fx.i.g(view) == null && Fx.i.h(view) == null) ? false : true;
                        if (background != null && z) {
                            if (background.isStateful()) {
                                background.setState(view.getDrawableState());
                            }
                            Fx.d.q(view, background);
                        }
                    }
                } else if (view instanceof Xv) {
                    ((Xv) view).setSupportBackgroundTintMode(modeD);
                }
            }
            wvE.f();
        } catch (Throwable th) {
            wvE.f();
            throw th;
        }
    }

    public final void e() {
        this.c = -1;
        g(null);
        a();
    }

    public final void f(int i) {
        ColorStateList colorStateListI;
        this.c = i;
        C0210e2 c0210e2 = this.b;
        if (c0210e2 != null) {
            Context context = this.a.getContext();
            synchronized (c0210e2) {
                colorStateListI = c0210e2.a.i(context, i);
            }
        } else {
            colorStateListI = null;
        }
        g(colorStateListI);
        a();
    }

    public final void g(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.d == null) {
                this.d = new Uv();
            }
            Uv uv = this.d;
            uv.a = colorStateList;
            uv.d = true;
        } else {
            this.d = null;
        }
        a();
    }

    public final void h(ColorStateList colorStateList) {
        if (this.e == null) {
            this.e = new Uv();
        }
        Uv uv = this.e;
        uv.a = colorStateList;
        uv.d = true;
        a();
    }

    public final void i(PorterDuff.Mode mode) {
        if (this.e == null) {
            this.e = new Uv();
        }
        Uv uv = this.e;
        uv.b = mode;
        uv.c = true;
        a();
    }
}
