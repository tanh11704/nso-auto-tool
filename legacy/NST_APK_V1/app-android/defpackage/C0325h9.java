package defpackage;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;

/* JADX INFO: renamed from: h9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CollapsingTextHelper.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0325h9 {
    public static final boolean i0;
    public CharSequence A;
    public CharSequence B;
    public boolean C;
    public boolean E;
    public Bitmap F;
    public Paint G;
    public float H;
    public float I;
    public float J;
    public float K;
    public float L;
    public int M;
    public int[] N;
    public boolean O;
    public final TextPaint P;
    public final TextPaint Q;
    public TimeInterpolator R;
    public TimeInterpolator S;
    public float T;
    public float U;
    public float V;
    public ColorStateList W;
    public float X;
    public float Y;
    public float Z;
    public final View a;
    public StaticLayout a0;
    public float b;
    public float b0;
    public final Rect c;
    public float c0;
    public final Rect d;
    public float d0;
    public final RectF e;
    public CharSequence e0;
    public ColorStateList j;
    public ColorStateList k;
    public float l;
    public float m;
    public float n;
    public float o;
    public float p;
    public float q;
    public Typeface r;
    public Typeface s;
    public Typeface t;
    public Typeface u;
    public Typeface v;
    public Typeface w;
    public Typeface x;
    public L7 y;
    public int f = 16;
    public int g = 16;
    public float h = 15.0f;
    public float i = 15.0f;
    public final TextUtils.TruncateAt z = TextUtils.TruncateAt.END;
    public final boolean D = true;
    public final int f0 = 1;
    public final float g0 = 1.0f;
    public final int h0 = At.m;

    static {
        i0 = Build.VERSION.SDK_INT < 18;
    }

    public C0325h9(View view) {
        this.a = view;
        TextPaint textPaint = new TextPaint(129);
        this.P = textPaint;
        this.Q = new TextPaint(textPaint);
        this.d = new Rect();
        this.c = new Rect();
        this.e = new RectF();
        h(view.getContext().getResources().getConfiguration());
    }

    public static int a(int i, int i2, float f) {
        float f2 = 1.0f - f;
        return Color.argb(Math.round((Color.alpha(i2) * f) + (Color.alpha(i) * f2)), Math.round((Color.red(i2) * f) + (Color.red(i) * f2)), Math.round((Color.green(i2) * f) + (Color.green(i) * f2)), Math.round((Color.blue(i2) * f) + (Color.blue(i) * f2)));
    }

    public static float g(float f, float f2, float f3, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f3 = timeInterpolator.getInterpolation(f3);
        }
        return C0854w1.a(f, f2, f3);
    }

    public final boolean b(CharSequence charSequence) {
        boolean z = Fx.k(this.a) == 1;
        if (this.D) {
            return (z ? C0884wv.d : C0884wv.c).b(charSequence, charSequence.length());
        }
        return z;
    }

    public final void c(float f) {
        Rect rect = this.c;
        float f2 = rect.left;
        Rect rect2 = this.d;
        float fG = g(f2, rect2.left, f, this.R);
        RectF rectF = this.e;
        rectF.left = fG;
        rectF.top = g(this.l, this.m, f, this.R);
        rectF.right = g(rect.right, rect2.right, f, this.R);
        rectF.bottom = g(rect.bottom, rect2.bottom, f, this.R);
        this.p = g(this.n, this.o, f, this.R);
        this.q = g(this.l, this.m, f, this.R);
        m(f);
        C0472le c0472le = C0854w1.b;
        this.c0 = 1.0f - g(0.0f, 1.0f, 1.0f - f, c0472le);
        View view = this.a;
        Fx.y(view);
        this.d0 = g(1.0f, 0.0f, f, c0472le);
        Fx.y(view);
        ColorStateList colorStateList = this.k;
        ColorStateList colorStateList2 = this.j;
        TextPaint textPaint = this.P;
        if (colorStateList != colorStateList2) {
            textPaint.setColor(a(f(colorStateList2), f(this.k), f));
        } else {
            textPaint.setColor(f(colorStateList));
        }
        if (Build.VERSION.SDK_INT >= 21) {
            float f3 = this.X;
            float f4 = this.Y;
            if (f3 != f4) {
                textPaint.setLetterSpacing(g(f4, f3, f, c0472le));
            } else {
                textPaint.setLetterSpacing(f3);
            }
        }
        this.J = C0854w1.a(0.0f, this.T, f);
        this.K = C0854w1.a(0.0f, this.U, f);
        this.L = C0854w1.a(0.0f, this.V, f);
        int iA = a(0, f(this.W), f);
        this.M = iA;
        textPaint.setShadowLayer(this.J, this.K, this.L, iA);
        Fx.y(view);
    }

    public final void d(float f, boolean z) {
        float f2;
        float f3;
        Typeface typeface;
        boolean z2;
        StaticLayout staticLayoutA;
        Layout.Alignment alignment;
        if (this.A == null) {
            return;
        }
        float fWidth = this.d.width();
        float fWidth2 = this.c.width();
        if (Math.abs(f - 1.0f) < 1.0E-5f) {
            f2 = this.i;
            f3 = this.X;
            this.H = 1.0f;
            typeface = this.r;
        } else {
            float f4 = this.h;
            float f5 = this.Y;
            Typeface typeface2 = this.u;
            if (Math.abs(f - 0.0f) < 1.0E-5f) {
                this.H = 1.0f;
            } else {
                this.H = g(this.h, this.i, f, this.S) / this.h;
            }
            float f6 = this.i / this.h;
            fWidth = (!z && fWidth2 * f6 > fWidth) ? Math.min(fWidth / f6, fWidth2) : fWidth2;
            f2 = f4;
            f3 = f5;
            typeface = typeface2;
        }
        TextPaint textPaint = this.P;
        if (fWidth > 0.0f) {
            boolean z3 = this.I != f2;
            boolean z4 = this.Z != f3;
            boolean z5 = this.x != typeface;
            StaticLayout staticLayout = this.a0;
            z2 = z3 || z4 || (staticLayout != null && (fWidth > ((float) staticLayout.getWidth()) ? 1 : (fWidth == ((float) staticLayout.getWidth()) ? 0 : -1)) != 0) || z5 || this.O;
            this.I = f2;
            this.Z = f3;
            this.x = typeface;
            this.O = false;
            textPaint.setLinearText(this.H != 1.0f);
        } else {
            z2 = false;
        }
        if (this.B == null || z2) {
            textPaint.setTextSize(this.I);
            textPaint.setTypeface(this.x);
            if (Build.VERSION.SDK_INT >= 21) {
                textPaint.setLetterSpacing(this.Z);
            }
            boolean zB = b(this.A);
            this.C = zB;
            int i = this.f0;
            if (i <= 1 || zB || this.E) {
                i = 1;
            }
            try {
                if (i == 1) {
                    alignment = Layout.Alignment.ALIGN_NORMAL;
                } else {
                    int iA = C0941yg.a(this.f, zB ? 1 : 0) & 7;
                    if (iA == 1) {
                        alignment = Layout.Alignment.ALIGN_CENTER;
                    } else if (iA != 5) {
                        alignment = this.C ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
                    } else {
                        alignment = this.C ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
                    }
                }
                At at = new At(this.A, textPaint, (int) fWidth);
                at.l = this.z;
                at.k = zB;
                at.e = alignment;
                at.j = false;
                at.f = i;
                float f7 = this.g0;
                at.g = 0.0f;
                at.h = f7;
                at.i = this.h0;
                staticLayoutA = at.a();
            } catch (At.a e) {
                Log.e("CollapsingTextHelper", e.getCause().getMessage(), e);
                staticLayoutA = null;
            }
            staticLayoutA.getClass();
            this.a0 = staticLayoutA;
            this.B = staticLayoutA.getText();
        }
    }

    public final float e() {
        TextPaint textPaint = this.Q;
        textPaint.setTextSize(this.i);
        textPaint.setTypeface(this.r);
        if (Build.VERSION.SDK_INT >= 21) {
            textPaint.setLetterSpacing(this.X);
        }
        return -textPaint.ascent();
    }

    public final int f(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.N;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    public final void h(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            Typeface typeface = this.t;
            if (typeface != null) {
                this.s = Zw.a(configuration, typeface);
            }
            Typeface typeface2 = this.w;
            if (typeface2 != null) {
                this.v = Zw.a(configuration, typeface2);
            }
            Typeface typeface3 = this.s;
            if (typeface3 == null) {
                typeface3 = this.t;
            }
            this.r = typeface3;
            Typeface typeface4 = this.v;
            if (typeface4 == null) {
                typeface4 = this.w;
            }
            this.u = typeface4;
            i(true);
        }
    }

    public final void i(boolean z) {
        StaticLayout staticLayout;
        View view = this.a;
        if ((view.getHeight() <= 0 || view.getWidth() <= 0) && !z) {
            return;
        }
        d(1.0f, z);
        CharSequence charSequence = this.B;
        TextPaint textPaint = this.P;
        if (charSequence != null && (staticLayout = this.a0) != null) {
            this.e0 = TextUtils.ellipsize(charSequence, textPaint, staticLayout.getWidth(), this.z);
        }
        CharSequence charSequence2 = this.e0;
        float fMeasureText = 0.0f;
        if (charSequence2 != null) {
            this.b0 = textPaint.measureText(charSequence2, 0, charSequence2.length());
        } else {
            this.b0 = 0.0f;
        }
        int iA = C0941yg.a(this.g, this.C ? 1 : 0);
        int i = iA & 112;
        Rect rect = this.d;
        if (i == 48) {
            this.m = rect.top;
        } else if (i != 80) {
            this.m = rect.centerY() - ((textPaint.descent() - textPaint.ascent()) / 2.0f);
        } else {
            this.m = textPaint.ascent() + rect.bottom;
        }
        int i2 = iA & 8388615;
        if (i2 == 1) {
            this.o = rect.centerX() - (this.b0 / 2.0f);
        } else if (i2 != 5) {
            this.o = rect.left;
        } else {
            this.o = rect.right - this.b0;
        }
        d(0.0f, z);
        StaticLayout staticLayout2 = this.a0;
        float height = staticLayout2 != null ? staticLayout2.getHeight() : 0.0f;
        StaticLayout staticLayout3 = this.a0;
        if (staticLayout3 == null || this.f0 <= 1) {
            CharSequence charSequence3 = this.B;
            if (charSequence3 != null) {
                fMeasureText = textPaint.measureText(charSequence3, 0, charSequence3.length());
            }
        } else {
            fMeasureText = staticLayout3.getWidth();
        }
        StaticLayout staticLayout4 = this.a0;
        if (staticLayout4 != null) {
            staticLayout4.getLineCount();
        }
        int iA2 = C0941yg.a(this.f, this.C ? 1 : 0);
        int i3 = iA2 & 112;
        Rect rect2 = this.c;
        if (i3 == 48) {
            this.l = rect2.top;
        } else if (i3 != 80) {
            this.l = rect2.centerY() - (height / 2.0f);
        } else {
            this.l = textPaint.descent() + (rect2.bottom - height);
        }
        int i4 = iA2 & 8388615;
        if (i4 == 1) {
            this.n = rect2.centerX() - (fMeasureText / 2.0f);
        } else if (i4 != 5) {
            this.n = rect2.left;
        } else {
            this.n = rect2.right - fMeasureText;
        }
        Bitmap bitmap = this.F;
        if (bitmap != null) {
            bitmap.recycle();
            this.F = null;
        }
        m(this.b);
        c(this.b);
    }

    public final void j(ColorStateList colorStateList) {
        if (this.k == colorStateList && this.j == colorStateList) {
            return;
        }
        this.k = colorStateList;
        this.j = colorStateList;
        i(false);
    }

    public final boolean k(Typeface typeface) {
        L7 l7 = this.y;
        if (l7 != null) {
            l7.e = true;
        }
        if (this.t == typeface) {
            return false;
        }
        this.t = typeface;
        Typeface typefaceA = Zw.a(this.a.getContext().getResources().getConfiguration(), typeface);
        this.s = typefaceA;
        if (typefaceA == null) {
            typefaceA = this.t;
        }
        this.r = typefaceA;
        return true;
    }

    public final void l(float f) {
        if (f < 0.0f) {
            f = 0.0f;
        } else if (f > 1.0f) {
            f = 1.0f;
        }
        if (f != this.b) {
            this.b = f;
            c(f);
        }
    }

    public final void m(float f) {
        boolean z = false;
        d(f, false);
        if (i0 && this.H != 1.0f) {
            z = true;
        }
        this.E = z;
        if (z && this.F == null && !this.c.isEmpty() && !TextUtils.isEmpty(this.B)) {
            c(0.0f);
            int width = this.a0.getWidth();
            int height = this.a0.getHeight();
            if (width > 0 && height > 0) {
                this.F = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                this.a0.draw(new Canvas(this.F));
                if (this.G == null) {
                    this.G = new Paint(3);
                }
            }
        }
        Fx.y(this.a);
    }

    public final void n(Typeface typeface) {
        boolean z;
        boolean zK = k(typeface);
        if (this.w != typeface) {
            this.w = typeface;
            Typeface typefaceA = Zw.a(this.a.getContext().getResources().getConfiguration(), typeface);
            this.v = typefaceA;
            if (typefaceA == null) {
                typefaceA = this.w;
            }
            this.u = typefaceA;
            z = true;
        } else {
            z = false;
        }
        if (zK || z) {
            i(false);
        }
    }
}
