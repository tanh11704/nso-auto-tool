package defpackage;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: renamed from: y2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatTextView.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class C0927y2 extends TextView implements Xv, InterfaceC0097aw {
    public final M1 b;
    public final C0855w2 c;
    public final C0819v2 d;
    public C0318h2 e;
    public boolean f;
    public b g;
    public Future<C0341hp> h;

    /* JADX INFO: renamed from: y2$a */
    /* JADX INFO: compiled from: AppCompatTextView.java */
    public interface a {
        void a(int i);

        void b(int i);
    }

    /* JADX INFO: renamed from: y2$c */
    /* JADX INFO: compiled from: AppCompatTextView.java */
    public class c extends b {
        public c() {
            super();
        }

        @Override // defpackage.C0927y2.b, defpackage.C0927y2.a
        public final void a(int i) {
            C0927y2.super.setLastBaselineToBottomHeight(i);
        }

        @Override // defpackage.C0927y2.b, defpackage.C0927y2.a
        public final void b(int i) {
            C0927y2.super.setFirstBaselineToTopHeight(i);
        }
    }

    public C0927y2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    private C0318h2 getEmojiTextViewHelper() {
        if (this.e == null) {
            this.e = new C0318h2(this);
        }
        return this.e;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        M1 m1 = this.b;
        if (m1 != null) {
            m1.a();
        }
        C0855w2 c0855w2 = this.c;
        if (c0855w2 != null) {
            c0855w2.b();
        }
    }

    public final void f() {
        Future<C0341hp> future = this.h;
        if (future != null) {
            try {
                this.h = null;
                C0992zv.f(this, future.get());
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (C0456ky.b) {
            return super.getAutoSizeMaxTextSize();
        }
        C0855w2 c0855w2 = this.c;
        if (c0855w2 != null) {
            return Math.round(c0855w2.i.e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (C0456ky.b) {
            return super.getAutoSizeMinTextSize();
        }
        C0855w2 c0855w2 = this.c;
        if (c0855w2 != null) {
            return Math.round(c0855w2.i.d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (C0456ky.b) {
            return super.getAutoSizeStepGranularity();
        }
        C0855w2 c0855w2 = this.c;
        if (c0855w2 != null) {
            return Math.round(c0855w2.i.c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (C0456ky.b) {
            return super.getAutoSizeTextAvailableSizes();
        }
        C0855w2 c0855w2 = this.c;
        return c0855w2 != null ? c0855w2.i.f : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (C0456ky.b) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        C0855w2 c0855w2 = this.c;
        if (c0855w2 != null) {
            return c0855w2.i.a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return C0992zv.h(super.getCustomSelectionActionModeCallback());
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public a getSuperCaller() {
        if (this.g == null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 28) {
                this.g = new c();
            } else if (i >= 26) {
                this.g = new b();
            }
        }
        return this.g;
    }

    @Override // defpackage.Xv
    public ColorStateList getSupportBackgroundTintList() {
        M1 m1 = this.b;
        if (m1 != null) {
            return m1.b();
        }
        return null;
    }

    @Override // defpackage.Xv
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        M1 m1 = this.b;
        if (m1 != null) {
            return m1.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.c.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.c.e();
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        f();
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        C0819v2 c0819v2;
        if (Build.VERSION.SDK_INT >= 28 || (c0819v2 = this.d) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = c0819v2.b;
        return textClassifier == null ? C0819v2.a.a(c0819v2.a) : textClassifier;
    }

    public C0341hp.a getTextMetricsParamsCompat() {
        return C0992zv.b(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.c.getClass();
        C0855w2.h(this, inputConnectionOnCreateInputConnection, editorInfo);
        C0505mb.F(inputConnectionOnCreateInputConnection, editorInfo, this);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        C0855w2 c0855w2 = this.c;
        if (c0855w2 == null || C0456ky.b) {
            return;
        }
        c0855w2.i.b();
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        f();
        super.onMeasure(i, i2);
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        C0855w2 c0855w2 = this.c;
        if (c0855w2 == null || C0456ky.b) {
            return;
        }
        C0963z2 c0963z2 = c0855w2.i;
        if (c0963z2.h()) {
            c0963z2.b();
        }
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) {
        if (C0456ky.b) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        C0855w2 c0855w2 = this.c;
        if (c0855w2 != null) {
            c0855w2.i(i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        if (C0456ky.b) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        C0855w2 c0855w2 = this.c;
        if (c0855w2 != null) {
            c0855w2.j(iArr, i);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (C0456ky.b) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        C0855w2 c0855w2 = this.c;
        if (c0855w2 != null) {
            c0855w2.k(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        M1 m1 = this.b;
        if (m1 != null) {
            m1.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        M1 m1 = this.b;
        if (m1 != null) {
            m1.f(i);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C0855w2 c0855w2 = this.c;
        if (c0855w2 != null) {
            c0855w2.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C0855w2 c0855w2 = this.c;
        if (c0855w2 != null) {
            c0855w2.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C0855w2 c0855w2 = this.c;
        if (c0855w2 != null) {
            c0855w2.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C0855w2 c0855w2 = this.c;
        if (c0855w2 != null) {
            c0855w2.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(C0992zv.i(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().d(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().b(i);
        } else {
            C0992zv.d(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().a(i);
        } else {
            C0992zv.e(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i) {
        C0509mf.f(i);
        int fontMetricsInt = getPaint().getFontMetricsInt(null);
        if (i != fontMetricsInt) {
            setLineSpacing(i - fontMetricsInt, 1.0f);
        }
    }

    public void setPrecomputedText(C0341hp c0341hp) {
        C0992zv.f(this, c0341hp);
    }

    @Override // defpackage.Xv
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        M1 m1 = this.b;
        if (m1 != null) {
            m1.h(colorStateList);
        }
    }

    @Override // defpackage.Xv
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        M1 m1 = this.b;
        if (m1 != null) {
            m1.i(mode);
        }
    }

    @Override // defpackage.InterfaceC0097aw
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C0855w2 c0855w2 = this.c;
        c0855w2.l(colorStateList);
        c0855w2.b();
    }

    @Override // defpackage.InterfaceC0097aw
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C0855w2 c0855w2 = this.c;
        c0855w2.m(mode);
        c0855w2.b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C0855w2 c0855w2 = this.c;
        if (c0855w2 != null) {
            c0855w2.g(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        C0819v2 c0819v2;
        if (Build.VERSION.SDK_INT >= 28 || (c0819v2 = this.d) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            c0819v2.b = textClassifier;
        }
    }

    public void setTextFuture(Future<C0341hp> future) {
        this.h = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(C0341hp.a aVar) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 18) {
            TextDirectionHeuristic textDirectionHeuristic = aVar.b;
            int i2 = 1;
            if (textDirectionHeuristic != TextDirectionHeuristics.FIRSTSTRONG_RTL && textDirectionHeuristic != TextDirectionHeuristics.FIRSTSTRONG_LTR) {
                if (textDirectionHeuristic == TextDirectionHeuristics.ANYRTL_LTR) {
                    i2 = 2;
                } else if (textDirectionHeuristic == TextDirectionHeuristics.LTR) {
                    i2 = 3;
                } else if (textDirectionHeuristic == TextDirectionHeuristics.RTL) {
                    i2 = 4;
                } else if (textDirectionHeuristic == TextDirectionHeuristics.LOCALE) {
                    i2 = 5;
                } else if (textDirectionHeuristic == TextDirectionHeuristics.FIRSTSTRONG_LTR) {
                    i2 = 6;
                } else if (textDirectionHeuristic == TextDirectionHeuristics.FIRSTSTRONG_RTL) {
                    i2 = 7;
                }
            }
            C0992zv.b.h(this, i2);
        }
        if (i >= 23) {
            getPaint().set(aVar.a);
            C0992zv.c.e(this, aVar.c);
            C0992zv.c.h(this, aVar.d);
        } else {
            float textScaleX = aVar.a.getTextScaleX();
            getPaint().set(aVar.a);
            if (textScaleX == getTextScaleX()) {
                setTextScaleX((textScaleX / 2.0f) + 1.0f);
            }
            setTextScaleX(textScaleX);
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i, float f) {
        boolean z = C0456ky.b;
        if (z) {
            super.setTextSize(i, f);
            return;
        }
        C0855w2 c0855w2 = this.c;
        if (c0855w2 == null || z) {
            return;
        }
        C0963z2 c0963z2 = c0855w2.i;
        if (c0963z2.h()) {
            return;
        }
        c0963z2.i(i, f);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0043  */
    @Override // android.widget.TextView
    public final void setTypeface(Typeface typeface, int i) {
        if (this.f) {
            return;
        }
        Typeface typefaceCreate = null;
        if (typeface != null && i > 0) {
            Context context = getContext();
            Ww ww = Ow.a;
            if (context == null) {
                throw new IllegalArgumentException("Context cannot be null");
            }
            if (Build.VERSION.SDK_INT < 21) {
                Ww ww2 = Ow.a;
                ww2.getClass();
                long jG = Ww.g(typeface);
                C0401jf.c cVar = jG == 0 ? null : ww2.a.get(Long.valueOf(jG));
                typefaceCreate = cVar != null ? ww2.a(context, cVar, context.getResources(), i) : null;
                if (typefaceCreate == null) {
                    typefaceCreate = Typeface.create(typeface, i);
                }
            } else {
                typefaceCreate = Typeface.create(typeface, i);
            }
        }
        this.f = true;
        if (typefaceCreate != null) {
            typeface = typefaceCreate;
        }
        try {
            super.setTypeface(typeface, i);
        } finally {
            this.f = false;
        }
    }

    public C0927y2(Context context, AttributeSet attributeSet, int i) {
        super(Tv.a(context), attributeSet, i);
        this.f = false;
        this.g = null;
        Gv.a(getContext(), this);
        M1 m1 = new M1(this);
        this.b = m1;
        m1.d(attributeSet, i);
        C0855w2 c0855w2 = new C0855w2(this);
        this.c = c0855w2;
        c0855w2.f(attributeSet, i);
        c0855w2.b();
        this.d = new C0819v2(this);
        getEmojiTextViewHelper().b(attributeSet, i);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i != 0 ? C0548ni.s(context, i) : null, i2 != 0 ? C0548ni.s(context, i2) : null, i3 != 0 ? C0548ni.s(context, i3) : null, i4 != 0 ? C0548ni.s(context, i4) : null);
        C0855w2 c0855w2 = this.c;
        if (c0855w2 != null) {
            c0855w2.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i != 0 ? C0548ni.s(context, i) : null, i2 != 0 ? C0548ni.s(context, i2) : null, i3 != 0 ? C0548ni.s(context, i3) : null, i4 != 0 ? C0548ni.s(context, i4) : null);
        C0855w2 c0855w2 = this.c;
        if (c0855w2 != null) {
            c0855w2.b();
        }
    }

    /* JADX INFO: renamed from: y2$b */
    /* JADX INFO: compiled from: AppCompatTextView.java */
    public class b implements a {
        public b() {
        }

        @Override // defpackage.C0927y2.a
        public void a(int i) {
        }

        @Override // defpackage.C0927y2.a
        public void b(int i) {
        }
    }
}
