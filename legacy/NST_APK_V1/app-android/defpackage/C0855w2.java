package defpackage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: w2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatTextHelper.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0855w2 {
    public final TextView a;
    public Uv b;
    public Uv c;
    public Uv d;
    public Uv e;
    public Uv f;
    public Uv g;
    public Uv h;
    public final C0963z2 i;
    public int j = 0;
    public int k = -1;
    public Typeface l;
    public boolean m;

    /* JADX INFO: renamed from: w2$b */
    /* JADX INFO: compiled from: AppCompatTextHelper.java */
    public static class b {
        public static Drawable[] a(TextView textView) {
            return textView.getCompoundDrawablesRelative();
        }

        public static void b(TextView textView, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        }

        public static void c(TextView textView, Locale locale) {
            textView.setTextLocale(locale);
        }
    }

    /* JADX INFO: renamed from: w2$c */
    /* JADX INFO: compiled from: AppCompatTextHelper.java */
    public static class c {
        public static Locale a(String str) {
            return Locale.forLanguageTag(str);
        }
    }

    /* JADX INFO: renamed from: w2$d */
    /* JADX INFO: compiled from: AppCompatTextHelper.java */
    public static class d {
        public static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }

        public static void b(TextView textView, LocaleList localeList) {
            textView.setTextLocales(localeList);
        }
    }

    /* JADX INFO: renamed from: w2$e */
    /* JADX INFO: compiled from: AppCompatTextHelper.java */
    public static class e {
        public static int a(TextView textView) {
            return textView.getAutoSizeStepGranularity();
        }

        public static void b(TextView textView, int i, int i2, int i3, int i4) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
        }

        public static void c(TextView textView, int[] iArr, int i) {
            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
        }

        public static boolean d(TextView textView, String str) {
            return textView.setFontVariationSettings(str);
        }
    }

    /* JADX INFO: renamed from: w2$f */
    /* JADX INFO: compiled from: AppCompatTextHelper.java */
    public static class f {
        public static Typeface a(Typeface typeface, int i, boolean z) {
            return Typeface.create(typeface, i, z);
        }
    }

    public C0855w2(TextView textView) {
        this.a = textView;
        this.i = new C0963z2(textView);
    }

    public static Uv c(Context context, C0210e2 c0210e2, int i) {
        ColorStateList colorStateListI;
        synchronized (c0210e2) {
            colorStateListI = c0210e2.a.i(context, i);
        }
        if (colorStateListI == null) {
            return null;
        }
        Uv uv = new Uv();
        uv.d = true;
        uv.a = colorStateListI;
        return uv;
    }

    public static void h(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30 || inputConnection == null) {
            return;
        }
        CharSequence text = textView.getText();
        if (i >= 30) {
            C0115bd.a.a(editorInfo, text);
            return;
        }
        text.getClass();
        if (i >= 30) {
            C0115bd.a.a(editorInfo, text);
            return;
        }
        int i2 = editorInfo.initialSelStart;
        int i3 = editorInfo.initialSelEnd;
        int i4 = i2 > i3 ? i3 : i2;
        if (i2 <= i3) {
            i2 = i3;
        }
        int length = text.length();
        if (i4 < 0 || i2 > length) {
            C0115bd.a(editorInfo, null, 0, 0);
            return;
        }
        int i5 = editorInfo.inputType & 4095;
        if (i5 == 129 || i5 == 225 || i5 == 18) {
            C0115bd.a(editorInfo, null, 0, 0);
            return;
        }
        if (length <= 2048) {
            C0115bd.a(editorInfo, text, i4, i2);
            return;
        }
        int i6 = i2 - i4;
        int i7 = i6 > 1024 ? 0 : i6;
        int length2 = text.length() - i2;
        int i8 = 2048 - i7;
        double d2 = i8;
        Double.isNaN(d2);
        int iMin = Math.min(length2, i8 - Math.min(i4, (int) (d2 * 0.8d)));
        int iMin2 = Math.min(i4, i8 - iMin);
        int i9 = i4 - iMin2;
        if (Character.isLowSurrogate(text.charAt(i9))) {
            i9++;
            iMin2--;
        }
        if (Character.isHighSurrogate(text.charAt((i2 + iMin) - 1))) {
            iMin--;
        }
        int i10 = iMin2 + i7;
        C0115bd.a(editorInfo, i7 != i6 ? TextUtils.concat(text.subSequence(i9, i9 + iMin2), text.subSequence(i2, iMin + i2)) : text.subSequence(i9, i10 + iMin + i9), iMin2, i10);
    }

    public final void a(Drawable drawable, Uv uv) {
        if (drawable == null || uv == null) {
            return;
        }
        C0210e2.e(drawable, uv, this.a.getDrawableState());
    }

    public final void b() {
        Uv uv = this.b;
        TextView textView = this.a;
        if (uv != null || this.c != null || this.d != null || this.e != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            a(compoundDrawables[0], this.b);
            a(compoundDrawables[1], this.c);
            a(compoundDrawables[2], this.d);
            a(compoundDrawables[3], this.e);
        }
        if (Build.VERSION.SDK_INT >= 17) {
            if (this.f == null && this.g == null) {
                return;
            }
            Drawable[] drawableArrA = b.a(textView);
            a(drawableArrA[0], this.f);
            a(drawableArrA[2], this.g);
        }
    }

    public final ColorStateList d() {
        Uv uv = this.h;
        if (uv != null) {
            return uv.a;
        }
        return null;
    }

    public final PorterDuff.Mode e() {
        Uv uv = this.h;
        if (uv != null) {
            return uv.b;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"NewApi"})
    public final void f(AttributeSet attributeSet, int i) {
        String string;
        ColorStateList colorStateListA;
        boolean z;
        boolean z2;
        ColorStateList colorStateListA2;
        ColorStateList colorStateListA3;
        String string2;
        boolean z3;
        int i2;
        int i3;
        Drawable[] drawableArrA;
        Drawable drawable;
        ColorStateList colorStateList;
        int resourceId;
        int i4;
        int resourceId2;
        int i5;
        int i6;
        TextView textView = this.a;
        Context context = textView.getContext();
        C0210e2 c0210e2A = C0210e2.a();
        int[] iArr = C0664qq.h;
        Wv wvE = Wv.e(context, attributeSet, iArr, i, 0);
        Fx.F(textView, textView.getContext(), iArr, attributeSet, wvE.b, i);
        TypedArray typedArray = wvE.b;
        int resourceId3 = typedArray.getResourceId(0, -1);
        if (typedArray.hasValue(3)) {
            this.b = c(context, c0210e2A, typedArray.getResourceId(3, 0));
        }
        if (typedArray.hasValue(1)) {
            this.c = c(context, c0210e2A, typedArray.getResourceId(1, 0));
        }
        if (typedArray.hasValue(4)) {
            this.d = c(context, c0210e2A, typedArray.getResourceId(4, 0));
        }
        if (typedArray.hasValue(2)) {
            this.e = c(context, c0210e2A, typedArray.getResourceId(2, 0));
        }
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 17) {
            if (typedArray.hasValue(5)) {
                this.f = c(context, c0210e2A, typedArray.getResourceId(5, 0));
            }
            if (typedArray.hasValue(6)) {
                this.g = c(context, c0210e2A, typedArray.getResourceId(6, 0));
            }
        }
        wvE.f();
        boolean z4 = textView.getTransformationMethod() instanceof PasswordTransformationMethod;
        int[] iArr2 = C0664qq.x;
        if (resourceId3 != -1) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(resourceId3, iArr2);
            Wv wv = new Wv(context, typedArrayObtainStyledAttributes);
            if (z4 || !typedArrayObtainStyledAttributes.hasValue(14)) {
                z = false;
                z2 = false;
            } else {
                z = typedArrayObtainStyledAttributes.getBoolean(14, false);
                z2 = true;
            }
            n(context, wv);
            if (i7 < 23) {
                if (typedArrayObtainStyledAttributes.hasValue(3)) {
                    colorStateListA2 = wv.a(3);
                    i6 = 4;
                } else {
                    i6 = 4;
                    colorStateListA2 = null;
                }
                colorStateListA3 = typedArrayObtainStyledAttributes.hasValue(i6) ? wv.a(i6) : null;
                colorStateListA = typedArrayObtainStyledAttributes.hasValue(5) ? wv.a(5) : null;
            } else {
                colorStateListA = null;
                colorStateListA2 = null;
                colorStateListA3 = null;
            }
            if (typedArrayObtainStyledAttributes.hasValue(15)) {
                string2 = typedArrayObtainStyledAttributes.getString(15);
                i5 = 26;
            } else {
                i5 = 26;
                string2 = null;
            }
            string = (i7 < i5 || !typedArrayObtainStyledAttributes.hasValue(13)) ? null : typedArrayObtainStyledAttributes.getString(13);
            wv.f();
        } else {
            string = null;
            colorStateListA = null;
            z = false;
            z2 = false;
            colorStateListA2 = null;
            colorStateListA3 = null;
            string2 = null;
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i, 0);
        Wv wv2 = new Wv(context, typedArrayObtainStyledAttributes2);
        if (z4 || !typedArrayObtainStyledAttributes2.hasValue(14)) {
            z3 = z;
            i2 = 23;
        } else {
            z3 = typedArrayObtainStyledAttributes2.getBoolean(14, false);
            i2 = 23;
            z2 = true;
        }
        if (i7 < i2) {
            if (typedArrayObtainStyledAttributes2.hasValue(3)) {
                colorStateListA2 = wv2.a(3);
            }
            if (typedArrayObtainStyledAttributes2.hasValue(4)) {
                colorStateListA3 = wv2.a(4);
            }
            if (typedArrayObtainStyledAttributes2.hasValue(5)) {
                colorStateListA = wv2.a(5);
            }
        }
        ColorStateList colorStateList2 = colorStateListA2;
        ColorStateList colorStateList3 = colorStateListA3;
        if (typedArrayObtainStyledAttributes2.hasValue(15)) {
            string2 = typedArrayObtainStyledAttributes2.getString(15);
        }
        String string3 = string;
        String str = string2;
        if (i7 >= 26 && typedArrayObtainStyledAttributes2.hasValue(13)) {
            string3 = typedArrayObtainStyledAttributes2.getString(13);
        }
        String str2 = string3;
        if (i7 >= 28 && typedArrayObtainStyledAttributes2.hasValue(0) && typedArrayObtainStyledAttributes2.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        n(context, wv2);
        wv2.f();
        if (colorStateList2 != null) {
            textView.setTextColor(colorStateList2);
        }
        if (colorStateList3 != null) {
            textView.setHintTextColor(colorStateList3);
        }
        if (colorStateListA != null) {
            textView.setLinkTextColor(colorStateListA);
        }
        if (!z4 && z2) {
            textView.setAllCaps(z3);
        }
        Typeface typeface = this.l;
        if (typeface != null) {
            if (this.k == -1) {
                textView.setTypeface(typeface, this.j);
            } else {
                textView.setTypeface(typeface);
            }
        }
        if (str2 != null) {
            e.d(textView, str2);
        }
        if (str == null) {
            i3 = 0;
        } else {
            if (i7 >= 24) {
                d.b(textView, d.a(str));
            } else if (i7 >= 21) {
                i3 = 0;
                b.c(textView, c.a(str.split(",")[0]));
            }
            i3 = 0;
        }
        int[] iArr3 = C0664qq.i;
        C0963z2 c0963z2 = this.i;
        Context context2 = c0963z2.j;
        TypedArray typedArrayObtainStyledAttributes3 = context2.obtainStyledAttributes(attributeSet, iArr3, i, i3);
        TextView textView2 = c0963z2.i;
        Fx.F(textView2, textView2.getContext(), iArr3, attributeSet, typedArrayObtainStyledAttributes3, i);
        if (typedArrayObtainStyledAttributes3.hasValue(5)) {
            c0963z2.a = typedArrayObtainStyledAttributes3.getInt(5, 0);
        }
        float dimension = typedArrayObtainStyledAttributes3.hasValue(4) ? typedArrayObtainStyledAttributes3.getDimension(4, -1.0f) : -1.0f;
        float dimension2 = typedArrayObtainStyledAttributes3.hasValue(2) ? typedArrayObtainStyledAttributes3.getDimension(2, -1.0f) : -1.0f;
        float dimension3 = typedArrayObtainStyledAttributes3.hasValue(1) ? typedArrayObtainStyledAttributes3.getDimension(1, -1.0f) : -1.0f;
        if (typedArrayObtainStyledAttributes3.hasValue(3) && (resourceId2 = typedArrayObtainStyledAttributes3.getResourceId(3, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes3.getResources().obtainTypedArray(resourceId2);
            int length = typedArrayObtainTypedArray.length();
            int[] iArr4 = new int[length];
            if (length > 0) {
                for (int i8 = 0; i8 < length; i8++) {
                    iArr4[i8] = typedArrayObtainTypedArray.getDimensionPixelSize(i8, -1);
                }
                c0963z2.f = C0963z2.c(iArr4);
                c0963z2.k();
            }
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes3.recycle();
        if (!c0963z2.l()) {
            c0963z2.a = 0;
        } else if (c0963z2.a == 1) {
            if (!c0963z2.g) {
                DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    i4 = 2;
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                } else {
                    i4 = 2;
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(i4, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                c0963z2.m(dimension2, dimension3, dimension);
            }
            c0963z2.j();
        }
        if (C0456ky.b && c0963z2.a != 0) {
            int[] iArr5 = c0963z2.f;
            if (iArr5.length > 0) {
                if (e.a(textView) != -1.0f) {
                    e.b(textView, Math.round(c0963z2.d), Math.round(c0963z2.e), Math.round(c0963z2.c), 0);
                } else {
                    e.c(textView, iArr5, 0);
                }
            }
        }
        TypedArray typedArrayObtainStyledAttributes4 = context.obtainStyledAttributes(attributeSet, iArr3);
        int resourceId4 = typedArrayObtainStyledAttributes4.getResourceId(8, -1);
        Drawable drawableB = resourceId4 != -1 ? c0210e2A.b(context, resourceId4) : null;
        int resourceId5 = typedArrayObtainStyledAttributes4.getResourceId(13, -1);
        Drawable drawableB2 = resourceId5 != -1 ? c0210e2A.b(context, resourceId5) : null;
        int resourceId6 = typedArrayObtainStyledAttributes4.getResourceId(9, -1);
        Drawable drawableB3 = resourceId6 != -1 ? c0210e2A.b(context, resourceId6) : null;
        int resourceId7 = typedArrayObtainStyledAttributes4.getResourceId(6, -1);
        Drawable drawableB4 = resourceId7 != -1 ? c0210e2A.b(context, resourceId7) : null;
        int resourceId8 = typedArrayObtainStyledAttributes4.getResourceId(10, -1);
        Drawable drawableB5 = resourceId8 != -1 ? c0210e2A.b(context, resourceId8) : null;
        int resourceId9 = typedArrayObtainStyledAttributes4.getResourceId(7, -1);
        Drawable drawableB6 = resourceId9 != -1 ? c0210e2A.b(context, resourceId9) : null;
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 17 && !(drawableB5 == null && drawableB6 == null)) {
            Drawable[] drawableArrA2 = b.a(textView);
            if (drawableB5 == null) {
                drawableB5 = drawableArrA2[0];
            }
            if (drawableB2 == null) {
                drawableB2 = drawableArrA2[1];
            }
            if (drawableB6 == null) {
                drawableB6 = drawableArrA2[2];
            }
            if (drawableB4 == null) {
                drawableB4 = drawableArrA2[3];
            }
            b.b(textView, drawableB5, drawableB2, drawableB6, drawableB4);
        } else if (drawableB != null || drawableB2 != null || drawableB3 != null || drawableB4 != null) {
            if (i9 < 17 || ((drawable = (drawableArrA = b.a(textView))[0]) == null && drawableArrA[2] == null)) {
                Drawable[] compoundDrawables = textView.getCompoundDrawables();
                if (drawableB == null) {
                    drawableB = compoundDrawables[0];
                }
                if (drawableB2 == null) {
                    drawableB2 = compoundDrawables[1];
                }
                if (drawableB3 == null) {
                    drawableB3 = compoundDrawables[2];
                }
                if (drawableB4 == null) {
                    drawableB4 = compoundDrawables[3];
                }
                textView.setCompoundDrawablesWithIntrinsicBounds(drawableB, drawableB2, drawableB3, drawableB4);
            } else {
                if (drawableB2 == null) {
                    drawableB2 = drawableArrA[1];
                }
                Drawable drawable2 = drawableArrA[2];
                if (drawableB4 == null) {
                    drawableB4 = drawableArrA[3];
                }
                b.b(textView, drawable, drawableB2, drawable2, drawableB4);
            }
        }
        if (typedArrayObtainStyledAttributes4.hasValue(11)) {
            if (!typedArrayObtainStyledAttributes4.hasValue(11) || (resourceId = typedArrayObtainStyledAttributes4.getResourceId(11, 0)) == 0 || (colorStateList = Da.c(context, resourceId)) == null) {
                colorStateList = typedArrayObtainStyledAttributes4.getColorStateList(11);
            }
            if (i9 >= 24) {
                C0992zv.c.f(textView, colorStateList);
            } else if (textView instanceof InterfaceC0097aw) {
                ((InterfaceC0097aw) textView).setSupportCompoundDrawablesTintList(colorStateList);
            }
        }
        if (typedArrayObtainStyledAttributes4.hasValue(12)) {
            PorterDuff.Mode modeD = Fc.d(typedArrayObtainStyledAttributes4.getInt(12, -1), null);
            if (i9 >= 24) {
                C0992zv.c.g(textView, modeD);
            } else if (textView instanceof InterfaceC0097aw) {
                ((InterfaceC0097aw) textView).setSupportCompoundDrawablesTintMode(modeD);
            }
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes4.getDimensionPixelSize(15, -1);
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes4.getDimensionPixelSize(18, -1);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes4.getDimensionPixelSize(19, -1);
        typedArrayObtainStyledAttributes4.recycle();
        if (dimensionPixelSize != -1) {
            C0992zv.d(textView, dimensionPixelSize);
        }
        if (dimensionPixelSize2 != -1) {
            C0992zv.e(textView, dimensionPixelSize2);
        }
        if (dimensionPixelSize3 != -1) {
            C0509mf.f(dimensionPixelSize3);
            int fontMetricsInt = textView.getPaint().getFontMetricsInt(null);
            if (dimensionPixelSize3 != fontMetricsInt) {
                textView.setLineSpacing(dimensionPixelSize3 - fontMetricsInt, 1.0f);
            }
        }
    }

    public final void g(Context context, int i) {
        String string;
        ColorStateList colorStateListA;
        ColorStateList colorStateListA2;
        ColorStateList colorStateListA3;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, C0664qq.x);
        Wv wv = new Wv(context, typedArrayObtainStyledAttributes);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(14);
        TextView textView = this.a;
        if (zHasValue) {
            textView.setAllCaps(typedArrayObtainStyledAttributes.getBoolean(14, false));
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 23) {
            if (typedArrayObtainStyledAttributes.hasValue(3) && (colorStateListA3 = wv.a(3)) != null) {
                textView.setTextColor(colorStateListA3);
            }
            if (typedArrayObtainStyledAttributes.hasValue(5) && (colorStateListA2 = wv.a(5)) != null) {
                textView.setLinkTextColor(colorStateListA2);
            }
            if (typedArrayObtainStyledAttributes.hasValue(4) && (colorStateListA = wv.a(4)) != null) {
                textView.setHintTextColor(colorStateListA);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(0) && typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        n(context, wv);
        if (i2 >= 26 && typedArrayObtainStyledAttributes.hasValue(13) && (string = typedArrayObtainStyledAttributes.getString(13)) != null) {
            e.d(textView, string);
        }
        wv.f();
        Typeface typeface = this.l;
        if (typeface != null) {
            textView.setTypeface(typeface, this.j);
        }
    }

    public final void i(int i, int i2, int i3, int i4) {
        C0963z2 c0963z2 = this.i;
        if (c0963z2.l()) {
            DisplayMetrics displayMetrics = c0963z2.j.getResources().getDisplayMetrics();
            c0963z2.m(TypedValue.applyDimension(i4, i, displayMetrics), TypedValue.applyDimension(i4, i2, displayMetrics), TypedValue.applyDimension(i4, i3, displayMetrics));
            if (c0963z2.j()) {
                c0963z2.b();
            }
        }
    }

    public final void j(int[] iArr, int i) {
        C0963z2 c0963z2 = this.i;
        if (c0963z2.l()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = c0963z2.j.getResources().getDisplayMetrics();
                    for (int i2 = 0; i2 < length; i2++) {
                        iArrCopyOf[i2] = Math.round(TypedValue.applyDimension(i, iArr[i2], displayMetrics));
                    }
                }
                c0963z2.f = C0963z2.c(iArrCopyOf);
                if (!c0963z2.k()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                c0963z2.g = false;
            }
            if (c0963z2.j()) {
                c0963z2.b();
            }
        }
    }

    public final void k(int i) {
        C0963z2 c0963z2 = this.i;
        if (c0963z2.l()) {
            if (i == 0) {
                c0963z2.a = 0;
                c0963z2.d = -1.0f;
                c0963z2.e = -1.0f;
                c0963z2.c = -1.0f;
                c0963z2.f = new int[0];
                c0963z2.b = false;
                return;
            }
            if (i != 1) {
                throw new IllegalArgumentException(Yt.c(i, "Unknown auto-size text type: "));
            }
            DisplayMetrics displayMetrics = c0963z2.j.getResources().getDisplayMetrics();
            c0963z2.m(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (c0963z2.j()) {
                c0963z2.b();
            }
        }
    }

    public final void l(ColorStateList colorStateList) {
        if (this.h == null) {
            this.h = new Uv();
        }
        Uv uv = this.h;
        uv.a = colorStateList;
        uv.d = colorStateList != null;
        this.b = uv;
        this.c = uv;
        this.d = uv;
        this.e = uv;
        this.f = uv;
        this.g = uv;
    }

    public final void m(PorterDuff.Mode mode) {
        if (this.h == null) {
            this.h = new Uv();
        }
        Uv uv = this.h;
        uv.b = mode;
        uv.c = mode != null;
        this.b = uv;
        this.c = uv;
        this.d = uv;
        this.e = uv;
        this.f = uv;
        this.g = uv;
    }

    public final void n(Context context, Wv wv) {
        String string;
        int i = this.j;
        TypedArray typedArray = wv.b;
        this.j = typedArray.getInt(2, i);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            int i3 = typedArray.getInt(11, -1);
            this.k = i3;
            if (i3 != -1) {
                this.j &= 2;
            }
        }
        if (!typedArray.hasValue(10) && !typedArray.hasValue(12)) {
            if (typedArray.hasValue(1)) {
                this.m = false;
                int i4 = typedArray.getInt(1, 1);
                if (i4 == 1) {
                    this.l = Typeface.SANS_SERIF;
                    return;
                } else if (i4 == 2) {
                    this.l = Typeface.SERIF;
                    return;
                } else {
                    if (i4 != 3) {
                        return;
                    }
                    this.l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.l = null;
        int i5 = typedArray.hasValue(12) ? 12 : 10;
        int i6 = this.k;
        int i7 = this.j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceD = wv.d(i5, this.j, new a(i6, i7, new WeakReference(this.a)));
                if (typefaceD != null) {
                    if (i2 < 28 || this.k == -1) {
                        this.l = typefaceD;
                    } else {
                        this.l = f.a(Typeface.create(typefaceD, 0), this.k, (this.j & 2) != 0);
                    }
                }
                this.m = this.l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.l != null || (string = typedArray.getString(i5)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.k == -1) {
            this.l = Typeface.create(string, this.j);
        } else {
            this.l = f.a(Typeface.create(string, 0), this.k, (this.j & 2) != 0);
        }
    }

    /* JADX INFO: renamed from: w2$a */
    /* JADX INFO: compiled from: AppCompatTextHelper.java */
    public class a extends Yq.f {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;
        public final /* synthetic */ WeakReference c;

        public a(int i, int i2, WeakReference weakReference) {
            this.a = i;
            this.b = i2;
            this.c = weakReference;
        }

        @Override // Yq.f
        public final void c(Typeface typeface) {
            int i;
            if (Build.VERSION.SDK_INT >= 28 && (i = this.a) != -1) {
                typeface = f.a(typeface, i, (this.b & 2) != 0);
            }
            C0855w2 c0855w2 = C0855w2.this;
            if (c0855w2.m) {
                c0855w2.l = typeface;
                TextView textView = (TextView) this.c.get();
                if (textView != null) {
                    if (Fx.s(textView)) {
                        textView.post(new RunnableC0891x2(textView, typeface, c0855w2.j));
                    } else {
                        textView.setTypeface(typeface, c0855w2.j);
                    }
                }
            }
        }

        @Override // Yq.f
        public final void b(int i) {
        }
    }
}
