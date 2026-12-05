package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextPaint;
import android.util.TypedValue;

/* JADX INFO: renamed from: tv, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TextAppearance.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0776tv {
    public final ColorStateList a;
    public final String b;
    public final int c;
    public final int d;
    public final float e;
    public final float f;
    public final float g;
    public final boolean h;
    public final float i;
    public ColorStateList j;
    public float k;
    public final int l;
    public boolean m = false;
    public Typeface n;

    /* JADX INFO: renamed from: tv$a */
    /* JADX INFO: compiled from: TextAppearance.java */
    public class a extends Yq.f {
        public final /* synthetic */ AbstractC0713s4 a;

        public a(AbstractC0713s4 abstractC0713s4) {
            this.a = abstractC0713s4;
        }

        @Override // Yq.f
        public final void b(int i) {
            C0776tv.this.m = true;
            this.a.g(i);
        }

        @Override // Yq.f
        public final void c(Typeface typeface) {
            C0776tv c0776tv = C0776tv.this;
            c0776tv.n = Typeface.create(typeface, c0776tv.c);
            c0776tv.m = true;
            this.a.h(c0776tv.n, false);
        }
    }

    public C0776tv(Context context, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, C0628pq.A);
        this.k = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        this.j = C0515ml.b(context, typedArrayObtainStyledAttributes, 3);
        C0515ml.b(context, typedArrayObtainStyledAttributes, 4);
        C0515ml.b(context, typedArrayObtainStyledAttributes, 5);
        this.c = typedArrayObtainStyledAttributes.getInt(2, 0);
        this.d = typedArrayObtainStyledAttributes.getInt(1, 1);
        int i2 = typedArrayObtainStyledAttributes.hasValue(12) ? 12 : 10;
        this.l = typedArrayObtainStyledAttributes.getResourceId(i2, 0);
        this.b = typedArrayObtainStyledAttributes.getString(i2);
        typedArrayObtainStyledAttributes.getBoolean(14, false);
        this.a = C0515ml.b(context, typedArrayObtainStyledAttributes, 6);
        this.e = typedArrayObtainStyledAttributes.getFloat(7, 0.0f);
        this.f = typedArrayObtainStyledAttributes.getFloat(8, 0.0f);
        this.g = typedArrayObtainStyledAttributes.getFloat(9, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        if (Build.VERSION.SDK_INT < 21) {
            this.h = false;
            this.i = 0.0f;
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i, C0628pq.r);
            this.h = typedArrayObtainStyledAttributes2.hasValue(0);
            this.i = typedArrayObtainStyledAttributes2.getFloat(0, 0.0f);
            typedArrayObtainStyledAttributes2.recycle();
        }
    }

    public final void a() {
        String str;
        Typeface typeface = this.n;
        int i = this.c;
        if (typeface == null && (str = this.b) != null) {
            this.n = Typeface.create(str, i);
        }
        if (this.n == null) {
            int i2 = this.d;
            if (i2 == 1) {
                this.n = Typeface.SANS_SERIF;
            } else if (i2 == 2) {
                this.n = Typeface.SERIF;
            } else if (i2 != 3) {
                this.n = Typeface.DEFAULT;
            } else {
                this.n = Typeface.MONOSPACE;
            }
            this.n = Typeface.create(this.n, i);
        }
    }

    public final Typeface b(Context context) {
        if (this.m) {
            return this.n;
        }
        if (!context.isRestricted()) {
            try {
                Typeface typefaceC = Yq.c(context, this.l);
                this.n = typefaceC;
                if (typefaceC != null) {
                    this.n = Typeface.create(typefaceC, this.c);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException | Exception unused) {
            }
        }
        a();
        this.m = true;
        return this.n;
    }

    public final void c(Context context, AbstractC0713s4 abstractC0713s4) {
        if (d(context)) {
            b(context);
        } else {
            a();
        }
        int i = this.l;
        if (i == 0) {
            this.m = true;
        }
        if (this.m) {
            abstractC0713s4.h(this.n, true);
            return;
        }
        try {
            a aVar = new a(abstractC0713s4);
            ThreadLocal<TypedValue> threadLocal = Yq.a;
            if (context.isRestricted()) {
                aVar.a(-4);
            } else {
                Yq.d(context, i, new TypedValue(), 0, aVar, false, false);
            }
        } catch (Resources.NotFoundException unused) {
            this.m = true;
            abstractC0713s4.g(1);
        } catch (Exception unused2) {
            this.m = true;
            abstractC0713s4.g(-3);
        }
    }

    public final boolean d(Context context) {
        Typeface typefaceD = null;
        int i = this.l;
        if (i != 0) {
            ThreadLocal<TypedValue> threadLocal = Yq.a;
            if (!context.isRestricted()) {
                typefaceD = Yq.d(context, i, new TypedValue(), 0, null, false, true);
            }
        }
        return typefaceD != null;
    }

    public final void e(Context context, TextPaint textPaint, AbstractC0713s4 abstractC0713s4) {
        f(context, textPaint, abstractC0713s4);
        ColorStateList colorStateList = this.j;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        ColorStateList colorStateList2 = this.a;
        textPaint.setShadowLayer(this.g, this.e, this.f, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public final void f(Context context, TextPaint textPaint, AbstractC0713s4 abstractC0713s4) {
        if (d(context)) {
            g(context, textPaint, b(context));
            return;
        }
        a();
        g(context, textPaint, this.n);
        c(context, new C0812uv(this, context, textPaint, abstractC0713s4));
    }

    public final void g(Context context, TextPaint textPaint, Typeface typeface) {
        Typeface typefaceA = Zw.a(context.getResources().getConfiguration(), typeface);
        if (typefaceA != null) {
            typeface = typefaceA;
        }
        textPaint.setTypeface(typeface);
        int style = (typeface.getStyle() ^ (-1)) & this.c;
        textPaint.setFakeBoldText((style & 1) != 0);
        textPaint.setTextSkewX((style & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.k);
        if (Build.VERSION.SDK_INT < 21 || !this.h) {
            return;
        }
        textPaint.setLetterSpacing(this.i);
    }
}
