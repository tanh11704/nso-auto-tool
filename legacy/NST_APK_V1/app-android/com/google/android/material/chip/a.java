package com.google.android.material.chip;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import com.arthenica.mobileffmpeg.Config;
import defpackage.C0449kr;
import defpackage.C0457l;
import defpackage.C0551nl;
import defpackage.C0776tv;
import defpackage.C0803um;
import defpackage.C0826v9;
import defpackage.C0845vs;
import defpackage.C0920xv;
import defpackage.Dc;
import defpackage.Gc;
import defpackage.InterfaceC0100az;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: compiled from: ChipDrawable.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class a extends C0551nl implements Drawable.Callback, C0920xv.b {
    public static final int[] H0 = {R.attr.state_enabled};
    public static final ShapeDrawable I0 = new ShapeDrawable(new OvalShape());
    public float A;
    public boolean A0;
    public float B;
    public ColorStateList B0;
    public ColorStateList C;
    public WeakReference<InterfaceC0041a> C0;
    public float D;
    public TextUtils.TruncateAt D0;
    public ColorStateList E;
    public boolean E0;
    public CharSequence F;
    public int F0;
    public boolean G;
    public boolean G0;
    public Drawable H;
    public ColorStateList I;
    public float J;
    public boolean K;
    public boolean L;
    public Drawable M;
    public Drawable N;
    public ColorStateList O;
    public float P;
    public SpannableStringBuilder Q;
    public boolean R;
    public boolean S;
    public Drawable T;
    public ColorStateList U;
    public C0803um V;
    public C0803um W;
    public float X;
    public float Y;
    public float Z;
    public float a0;
    public float b0;
    public float c0;
    public float d0;
    public float e0;
    public final Context f0;
    public final Paint g0;
    public final Paint.FontMetrics h0;
    public final RectF i0;
    public final PointF j0;
    public final Path k0;
    public final C0920xv l0;
    public int m0;
    public int n0;
    public int o0;
    public int p0;
    public int q0;
    public int r0;
    public boolean s0;
    public int t0;
    public int u0;
    public ColorFilter v0;
    public PorterDuffColorFilter w0;
    public ColorStateList x0;
    public ColorStateList y;
    public PorterDuff.Mode y0;
    public ColorStateList z;
    public int[] z0;

    /* JADX INFO: renamed from: com.google.android.material.chip.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ChipDrawable.java */
    public interface InterfaceC0041a {
        void a();
    }

    public a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968788, 2131887143);
        this.B = -1.0f;
        this.g0 = new Paint(1);
        this.h0 = new Paint.FontMetrics();
        this.i0 = new RectF();
        this.j0 = new PointF();
        this.k0 = new Path();
        this.u0 = Config.RETURN_CODE_CANCEL;
        this.y0 = PorterDuff.Mode.SRC_IN;
        this.C0 = new WeakReference<>(null);
        j(context);
        this.f0 = context;
        C0920xv c0920xv = new C0920xv(this);
        this.l0 = c0920xv;
        this.F = "";
        c0920xv.a.density = context.getResources().getDisplayMetrics().density;
        int[] iArr = H0;
        setState(iArr);
        if (!Arrays.equals(this.z0, iArr)) {
            this.z0 = iArr;
            if (X()) {
                z(getState(), iArr);
            }
        }
        this.E0 = true;
        if (C0449kr.a) {
            I0.setTint(-1);
        }
    }

    public static void Y(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public static boolean w(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    public static boolean x(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    public final void A(boolean z) {
        if (this.R != z) {
            this.R = z;
            float fT = t();
            if (!z && this.s0) {
                this.s0 = false;
            }
            float fT2 = t();
            invalidateSelf();
            if (fT != fT2) {
                y();
            }
        }
    }

    public final void B(Drawable drawable) {
        if (this.T != drawable) {
            float fT = t();
            this.T = drawable;
            float fT2 = t();
            Y(this.T);
            r(this.T);
            invalidateSelf();
            if (fT != fT2) {
                y();
            }
        }
    }

    public final void C(ColorStateList colorStateList) {
        Drawable drawable;
        if (this.U != colorStateList) {
            this.U = colorStateList;
            if (this.S && (drawable = this.T) != null && this.R) {
                Dc.h(drawable, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void D(boolean z) {
        if (this.S != z) {
            boolean zV = V();
            this.S = z;
            boolean zV2 = V();
            if (zV != zV2) {
                if (zV2) {
                    r(this.T);
                } else {
                    Y(this.T);
                }
                invalidateSelf();
                y();
            }
        }
    }

    @Deprecated
    public final void E(float f) {
        if (this.B != f) {
            this.B = f;
            C0845vs c0845vs = this.b.a;
            c0845vs.getClass();
            C0845vs.a aVar = new C0845vs.a(c0845vs);
            aVar.e = new C0457l(f);
            aVar.f = new C0457l(f);
            aVar.g = new C0457l(f);
            aVar.h = new C0457l(f);
            setShapeAppearanceModel(new C0845vs(aVar));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    public final void F(Drawable drawable) {
        ?? B;
        Object obj = this.H;
        if (obj == null) {
            B = 0;
        } else if (obj instanceof InterfaceC0100az) {
            B = obj;
            B = ((InterfaceC0100az) obj).b();
        }
        if (B != drawable) {
            float fT = t();
            this.H = drawable != null ? Dc.j(drawable).mutate() : null;
            float fT2 = t();
            Y(B);
            if (W()) {
                r(this.H);
            }
            invalidateSelf();
            if (fT != fT2) {
                y();
            }
        }
    }

    public final void G(float f) {
        if (this.J != f) {
            float fT = t();
            this.J = f;
            float fT2 = t();
            invalidateSelf();
            if (fT != fT2) {
                y();
            }
        }
    }

    public final void H(ColorStateList colorStateList) {
        this.K = true;
        if (this.I != colorStateList) {
            this.I = colorStateList;
            if (W()) {
                Dc.h(this.H, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void I(boolean z) {
        if (this.G != z) {
            boolean zW = W();
            this.G = z;
            boolean zW2 = W();
            if (zW != zW2) {
                if (zW2) {
                    r(this.H);
                } else {
                    Y(this.H);
                }
                invalidateSelf();
                y();
            }
        }
    }

    public final void J(ColorStateList colorStateList) {
        if (this.C != colorStateList) {
            this.C = colorStateList;
            if (this.G0) {
                C0551nl.b bVar = this.b;
                if (bVar.d != colorStateList) {
                    bVar.d = colorStateList;
                    onStateChange(getState());
                }
            }
            onStateChange(getState());
        }
    }

    public final void K(float f) {
        if (this.D != f) {
            this.D = f;
            this.g0.setStrokeWidth(f);
            if (this.G0) {
                this.b.k = f;
                invalidateSelf();
            }
            invalidateSelf();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    public final void L(Drawable drawable) {
        ?? B;
        Object obj = this.M;
        if (obj == null) {
            B = 0;
        } else if (obj instanceof InterfaceC0100az) {
            B = obj;
            B = ((InterfaceC0100az) obj).b();
        }
        if (B != drawable) {
            float fU = u();
            this.M = drawable != null ? Dc.j(drawable).mutate() : null;
            if (C0449kr.a) {
                this.N = new RippleDrawable(C0449kr.a(this.E), this.M, I0);
            }
            float fU2 = u();
            Y(B);
            if (X()) {
                r(this.M);
            }
            invalidateSelf();
            if (fU != fU2) {
                y();
            }
        }
    }

    public final void M(float f) {
        if (this.d0 != f) {
            this.d0 = f;
            invalidateSelf();
            if (X()) {
                y();
            }
        }
    }

    public final void N(float f) {
        if (this.P != f) {
            this.P = f;
            invalidateSelf();
            if (X()) {
                y();
            }
        }
    }

    public final void O(float f) {
        if (this.c0 != f) {
            this.c0 = f;
            invalidateSelf();
            if (X()) {
                y();
            }
        }
    }

    public final void P(ColorStateList colorStateList) {
        if (this.O != colorStateList) {
            this.O = colorStateList;
            if (X()) {
                Dc.h(this.M, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void Q(boolean z) {
        if (this.L != z) {
            boolean zX = X();
            this.L = z;
            boolean zX2 = X();
            if (zX != zX2) {
                if (zX2) {
                    r(this.M);
                } else {
                    Y(this.M);
                }
                invalidateSelf();
                y();
            }
        }
    }

    public final void R(float f) {
        if (this.Z != f) {
            float fT = t();
            this.Z = f;
            float fT2 = t();
            invalidateSelf();
            if (fT != fT2) {
                y();
            }
        }
    }

    public final void S(float f) {
        if (this.Y != f) {
            float fT = t();
            this.Y = f;
            float fT2 = t();
            invalidateSelf();
            if (fT != fT2) {
                y();
            }
        }
    }

    public final void T(ColorStateList colorStateList) {
        if (this.E != colorStateList) {
            this.E = colorStateList;
            this.B0 = this.A0 ? C0449kr.a(colorStateList) : null;
            onStateChange(getState());
        }
    }

    public final void U(C0776tv c0776tv) {
        C0920xv c0920xv = this.l0;
        if (c0920xv.f != c0776tv) {
            c0920xv.f = c0776tv;
            if (c0776tv != null) {
                TextPaint textPaint = c0920xv.a;
                Context context = this.f0;
                C0920xv.a aVar = c0920xv.b;
                c0776tv.f(context, textPaint, aVar);
                C0920xv.b bVar = c0920xv.e.get();
                if (bVar != null) {
                    textPaint.drawableState = bVar.getState();
                }
                c0776tv.e(context, textPaint, aVar);
                c0920xv.d = true;
            }
            C0920xv.b bVar2 = c0920xv.e.get();
            if (bVar2 != null) {
                bVar2.a();
                bVar2.onStateChange(bVar2.getState());
            }
        }
    }

    public final boolean V() {
        return this.S && this.T != null && this.s0;
    }

    public final boolean W() {
        return this.G && this.H != null;
    }

    public final boolean X() {
        return this.L && this.M != null;
    }

    @Override // defpackage.C0920xv.b
    public final void a() {
        y();
        invalidateSelf();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v4 */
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
    @Override // defpackage.C0551nl, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i;
        int iSaveLayerAlpha;
        ?? r11;
        RectF rectF;
        int i2;
        int i3;
        float f;
        int iSave;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || (i = this.u0) == 0) {
            return;
        }
        if (i < 255) {
            float f2 = bounds.left;
            float f3 = bounds.top;
            float f4 = bounds.right;
            float f5 = bounds.bottom;
            iSaveLayerAlpha = Build.VERSION.SDK_INT > 21 ? canvas.saveLayerAlpha(f2, f3, f4, f5, i) : canvas.saveLayerAlpha(f2, f3, f4, f5, i, 31);
        } else {
            iSaveLayerAlpha = 0;
        }
        boolean z = this.G0;
        Paint paint = this.g0;
        RectF rectF2 = this.i0;
        if (!z) {
            paint.setColor(this.m0);
            paint.setStyle(Paint.Style.FILL);
            rectF2.set(bounds);
            canvas.drawRoundRect(rectF2, v(), v(), paint);
        }
        if (!this.G0) {
            paint.setColor(this.n0);
            paint.setStyle(Paint.Style.FILL);
            ColorFilter colorFilter = this.v0;
            if (colorFilter == null) {
                colorFilter = this.w0;
            }
            paint.setColorFilter(colorFilter);
            rectF2.set(bounds);
            canvas.drawRoundRect(rectF2, v(), v(), paint);
        }
        if (this.G0) {
            super.draw(canvas);
        }
        if (this.D > 0.0f && !this.G0) {
            paint.setColor(this.p0);
            paint.setStyle(Paint.Style.STROKE);
            if (!this.G0) {
                ColorFilter colorFilter2 = this.v0;
                if (colorFilter2 == null) {
                    colorFilter2 = this.w0;
                }
                paint.setColorFilter(colorFilter2);
            }
            float f6 = bounds.left;
            float f7 = this.D / 2.0f;
            rectF2.set(f6 + f7, bounds.top + f7, bounds.right - f7, bounds.bottom - f7);
            float f8 = this.B - (this.D / 2.0f);
            canvas.drawRoundRect(rectF2, f8, f8, paint);
        }
        paint.setColor(this.q0);
        paint.setStyle(Paint.Style.FILL);
        rectF2.set(bounds);
        if (this.G0) {
            RectF rectF3 = new RectF(bounds);
            Path path = this.k0;
            C0551nl.b bVar = this.b;
            this.s.a(bVar.a, bVar.j, rectF3, this.r, path);
            r11 = 0;
            f(canvas, paint, path, this.b.a, h());
        } else {
            canvas.drawRoundRect(rectF2, v(), v(), paint);
            r11 = 0;
        }
        if (W()) {
            s(bounds, rectF2);
            float f9 = rectF2.left;
            float f10 = rectF2.top;
            canvas.translate(f9, f10);
            this.H.setBounds(r11, r11, (int) rectF2.width(), (int) rectF2.height());
            this.H.draw(canvas);
            canvas.translate(-f9, -f10);
        }
        if (V()) {
            s(bounds, rectF2);
            float f11 = rectF2.left;
            float f12 = rectF2.top;
            canvas.translate(f11, f12);
            this.T.setBounds(r11, r11, (int) rectF2.width(), (int) rectF2.height());
            this.T.draw(canvas);
            canvas.translate(-f11, -f12);
        }
        if (!this.E0 || this.F == null) {
            rectF = rectF2;
            i2 = iSaveLayerAlpha;
            i3 = 0;
        } else {
            PointF pointF = this.j0;
            pointF.set(0.0f, 0.0f);
            Paint.Align align = Paint.Align.LEFT;
            CharSequence charSequence = this.F;
            C0920xv c0920xv = this.l0;
            if (charSequence != null) {
                float fT = t() + this.X + this.a0;
                if (Dc.b(this) == 0) {
                    pointF.x = bounds.left + fT;
                } else {
                    pointF.x = bounds.right - fT;
                    align = Paint.Align.RIGHT;
                }
                float fCenterY = bounds.centerY();
                TextPaint textPaint = c0920xv.a;
                Paint.FontMetrics fontMetrics = this.h0;
                textPaint.getFontMetrics(fontMetrics);
                pointF.y = fCenterY - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f);
            }
            rectF2.setEmpty();
            if (this.F != null) {
                float fT2 = t() + this.X + this.a0;
                float fU = u() + this.e0 + this.b0;
                if (Dc.b(this) == 0) {
                    rectF2.left = bounds.left + fT2;
                    rectF2.right = bounds.right - fU;
                } else {
                    rectF2.left = bounds.left + fU;
                    rectF2.right = bounds.right - fT2;
                }
                rectF2.top = bounds.top;
                rectF2.bottom = bounds.bottom;
            }
            C0776tv c0776tv = c0920xv.f;
            TextPaint textPaint2 = c0920xv.a;
            if (c0776tv != null) {
                textPaint2.drawableState = getState();
                c0920xv.f.e(this.f0, textPaint2, c0920xv.b);
            }
            textPaint2.setTextAlign(align);
            String string = this.F.toString();
            if (c0920xv.d) {
                float fMeasureText = string != null ? textPaint2.measureText((CharSequence) string, (int) r11, string.length()) : 0.0f;
                c0920xv.c = fMeasureText;
                c0920xv.d = r11;
                f = fMeasureText;
            } else {
                f = c0920xv.c;
            }
            boolean z2 = Math.round(f) > Math.round(rectF2.width());
            if (z2) {
                iSave = canvas.save();
                canvas.clipRect(rectF2);
            } else {
                iSave = 0;
            }
            CharSequence charSequenceEllipsize = this.F;
            if (z2 && this.D0 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, textPaint2, rectF2.width(), this.D0);
            }
            CharSequence charSequence2 = charSequenceEllipsize;
            int length = charSequence2.length();
            float f13 = pointF.x;
            float f14 = pointF.y;
            i3 = 0;
            rectF = rectF2;
            i2 = iSaveLayerAlpha;
            canvas.drawText(charSequence2, 0, length, f13, f14, textPaint2);
            if (z2) {
                canvas.restoreToCount(iSave);
            }
        }
        if (X()) {
            rectF.setEmpty();
            if (X()) {
                float f15 = this.e0 + this.d0;
                if (Dc.b(this) == 0) {
                    float f16 = bounds.right - f15;
                    rectF.right = f16;
                    rectF.left = f16 - this.P;
                } else {
                    float f17 = bounds.left + f15;
                    rectF.left = f17;
                    rectF.right = f17 + this.P;
                }
                float fExactCenterY = bounds.exactCenterY();
                float f18 = this.P;
                float f19 = fExactCenterY - (f18 / 2.0f);
                rectF.top = f19;
                rectF.bottom = f19 + f18;
            }
            float f20 = rectF.left;
            float f21 = rectF.top;
            canvas.translate(f20, f21);
            this.M.setBounds(i3, i3, (int) rectF.width(), (int) rectF.height());
            if (C0449kr.a) {
                this.N.setBounds(this.M.getBounds());
                this.N.jumpToCurrentState();
                this.N.draw(canvas);
            } else {
                this.M.draw(canvas);
            }
            canvas.translate(-f20, -f21);
        }
        if (this.u0 < 255) {
            canvas.restoreToCount(i2);
        }
    }

    @Override // defpackage.C0551nl, android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.u0;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.v0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) this.A;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        float fMeasureText;
        float fT = t() + this.X + this.a0;
        String string = this.F.toString();
        C0920xv c0920xv = this.l0;
        if (c0920xv.d) {
            fMeasureText = string == null ? 0.0f : c0920xv.a.measureText((CharSequence) string, 0, string.length());
            c0920xv.c = fMeasureText;
            c0920xv.d = false;
        } else {
            fMeasureText = c0920xv.c;
        }
        return Math.min(Math.round(u() + fMeasureText + fT + this.b0 + this.e0), this.F0);
    }

    @Override // defpackage.C0551nl, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // defpackage.C0551nl, android.graphics.drawable.Drawable
    @TargetApi(21)
    public final void getOutline(Outline outline) {
        if (this.G0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline.setRoundRect(0, 0, getIntrinsicWidth(), (int) this.A, this.B);
        } else {
            outline.setRoundRect(bounds, this.B);
        }
        outline.setAlpha(this.u0 / 255.0f);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // defpackage.C0551nl, android.graphics.drawable.Drawable
    public final boolean isStateful() {
        C0776tv c0776tv;
        ColorStateList colorStateList;
        return w(this.y) || w(this.z) || w(this.C) || (this.A0 && w(this.B0)) || (!((c0776tv = this.l0.f) == null || (colorStateList = c0776tv.j) == null || !colorStateList.isStateful()) || ((this.S && this.T != null && this.R) || x(this.H) || x(this.T) || w(this.x0)));
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i);
        if (W()) {
            zOnLayoutDirectionChanged |= Dc.f(this.H, i);
        }
        if (V()) {
            zOnLayoutDirectionChanged |= Dc.f(this.T, i);
        }
        if (X()) {
            zOnLayoutDirectionChanged |= Dc.f(this.M, i);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i) {
        boolean zOnLevelChange = super.onLevelChange(i);
        if (W()) {
            zOnLevelChange |= this.H.setLevel(i);
        }
        if (V()) {
            zOnLevelChange |= this.T.setLevel(i);
        }
        if (X()) {
            zOnLevelChange |= this.M.setLevel(i);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // defpackage.C0551nl, android.graphics.drawable.Drawable, defpackage.C0920xv.b
    public final boolean onStateChange(int[] iArr) {
        if (this.G0) {
            super.onStateChange(iArr);
        }
        return z(iArr, this.z0);
    }

    public final void r(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        Dc.f(drawable, Dc.b(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.M) {
            if (drawable.isStateful()) {
                drawable.setState(this.z0);
            }
            Dc.h(drawable, this.O);
            return;
        }
        Drawable drawable2 = this.H;
        if (drawable == drawable2 && this.K) {
            Dc.h(drawable2, this.I);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    public final void s(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (W() || V()) {
            float f = this.X + this.Y;
            Drawable drawable = this.s0 ? this.T : this.H;
            float intrinsicWidth = this.J;
            if (intrinsicWidth <= 0.0f && drawable != null) {
                intrinsicWidth = drawable.getIntrinsicWidth();
            }
            if (Dc.b(this) == 0) {
                float f2 = rect.left + f;
                rectF.left = f2;
                rectF.right = f2 + intrinsicWidth;
            } else {
                float f3 = rect.right - f;
                rectF.right = f3;
                rectF.left = f3 - intrinsicWidth;
            }
            Drawable drawable2 = this.s0 ? this.T : this.H;
            float fCeil = this.J;
            if (fCeil <= 0.0f && drawable2 != null) {
                fCeil = (float) Math.ceil(TypedValue.applyDimension(1, 24, this.f0.getResources().getDisplayMetrics()));
                if (drawable2.getIntrinsicHeight() <= fCeil) {
                    fCeil = drawable2.getIntrinsicHeight();
                }
            }
            float fExactCenterY = rect.exactCenterY() - (fCeil / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + fCeil;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    @Override // defpackage.C0551nl, android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (this.u0 != i) {
            this.u0 = i;
            invalidateSelf();
        }
    }

    @Override // defpackage.C0551nl, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.v0 != colorFilter) {
            this.v0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // defpackage.C0551nl, android.graphics.drawable.Drawable, defpackage.Sv
    public final void setTintList(ColorStateList colorStateList) {
        if (this.x0 != colorStateList) {
            this.x0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // defpackage.C0551nl, android.graphics.drawable.Drawable, defpackage.Sv
    public final void setTintMode(PorterDuff.Mode mode) {
        if (this.y0 != mode) {
            this.y0 = mode;
            this.w0 = Gc.c(this, this.x0, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (W()) {
            visible |= this.H.setVisible(z, z2);
        }
        if (V()) {
            visible |= this.T.setVisible(z, z2);
        }
        if (X()) {
            visible |= this.M.setVisible(z, z2);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    public final float t() {
        if (!W() && !V()) {
            return 0.0f;
        }
        float f = this.Y;
        Drawable drawable = this.s0 ? this.T : this.H;
        float intrinsicWidth = this.J;
        if (intrinsicWidth <= 0.0f && drawable != null) {
            intrinsicWidth = drawable.getIntrinsicWidth();
        }
        return intrinsicWidth + f + this.Z;
    }

    public final float u() {
        if (X()) {
            return this.c0 + this.P + this.d0;
        }
        return 0.0f;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public final float v() {
        return this.G0 ? this.b.a.e.a(h()) : this.B;
    }

    public final void y() {
        InterfaceC0041a interfaceC0041a = this.C0.get();
        if (interfaceC0041a != null) {
            interfaceC0041a.a();
        }
    }

    public final boolean z(int[] iArr, int[] iArr2) {
        boolean z;
        boolean z2;
        ColorStateList colorStateList;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList2 = this.y;
        int iD = d(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.m0) : 0);
        boolean state = true;
        if (this.m0 != iD) {
            this.m0 = iD;
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.z;
        int iD2 = d(colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.n0) : 0);
        if (this.n0 != iD2) {
            this.n0 = iD2;
            zOnStateChange = true;
        }
        int iB = C0826v9.b(iD2, iD);
        if ((this.o0 != iB) | (this.b.c == null)) {
            this.o0 = iB;
            l(ColorStateList.valueOf(iB));
            zOnStateChange = true;
        }
        ColorStateList colorStateList4 = this.C;
        int colorForState = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.p0) : 0;
        if (this.p0 != colorForState) {
            this.p0 = colorForState;
            zOnStateChange = true;
        }
        int colorForState2 = (this.B0 == null || !C0449kr.b(iArr)) ? 0 : this.B0.getColorForState(iArr, this.q0);
        if (this.q0 != colorForState2) {
            this.q0 = colorForState2;
            if (this.A0) {
                zOnStateChange = true;
            }
        }
        C0776tv c0776tv = this.l0.f;
        int colorForState3 = (c0776tv == null || (colorStateList = c0776tv.j) == null) ? 0 : colorStateList.getColorForState(iArr, this.r0);
        if (this.r0 != colorForState3) {
            this.r0 = colorForState3;
            zOnStateChange = true;
        }
        int[] state2 = getState();
        if (state2 != null) {
            int length = state2.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    if (state2[i] != 16842912) {
                        i++;
                    } else if (this.R) {
                        z = true;
                        break;
                    }
                }
                z = false;
                break;
            }
        } else {
            z = false;
            break;
        }
        if (this.s0 == z || this.T == null) {
            z2 = false;
        } else {
            float fT = t();
            this.s0 = z;
            if (fT != t()) {
                zOnStateChange = true;
                z2 = true;
            } else {
                zOnStateChange = true;
                z2 = false;
            }
        }
        ColorStateList colorStateList5 = this.x0;
        int colorForState4 = colorStateList5 != null ? colorStateList5.getColorForState(iArr, this.t0) : 0;
        if (this.t0 != colorForState4) {
            this.t0 = colorForState4;
            this.w0 = Gc.c(this, this.x0, this.y0);
        } else {
            state = zOnStateChange;
        }
        if (x(this.H)) {
            state |= this.H.setState(iArr);
        }
        if (x(this.T)) {
            state |= this.T.setState(iArr);
        }
        if (x(this.M)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.M.setState(iArr3);
        }
        if (C0449kr.a && x(this.N)) {
            state |= this.N.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z2) {
            y();
        }
        return state;
    }
}
