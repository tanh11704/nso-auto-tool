package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.CheckBox;
import defpackage.C0318h2;
import defpackage.C0548ni;
import defpackage.C0855w2;
import defpackage.Gv;
import defpackage.InterfaceC0097aw;
import defpackage.M1;
import defpackage.Q9;
import defpackage.R1;
import defpackage.Tv;
import defpackage.Xv;
import defpackage.Zv;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class AppCompatCheckBox extends CheckBox implements Zv, Xv, InterfaceC0097aw {
    public final R1 b;
    public final M1 c;
    public final C0855w2 d;
    public C0318h2 e;

    public AppCompatCheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 2130968758);
    }

    private C0318h2 getEmojiTextViewHelper() {
        if (this.e == null) {
            this.e = new C0318h2(this);
        }
        return this.e;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        M1 m1 = this.c;
        if (m1 != null) {
            m1.a();
        }
        C0855w2 c0855w2 = this.d;
        if (c0855w2 != null) {
            c0855w2.b();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        Drawable drawableA;
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        R1 r1 = this.b;
        return (r1 == null || Build.VERSION.SDK_INT >= 17 || (drawableA = Q9.a(r1.a)) == null) ? compoundPaddingLeft : compoundPaddingLeft + drawableA.getIntrinsicWidth();
    }

    @Override // defpackage.Xv
    public ColorStateList getSupportBackgroundTintList() {
        M1 m1 = this.c;
        if (m1 != null) {
            return m1.b();
        }
        return null;
    }

    @Override // defpackage.Xv
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        M1 m1 = this.c;
        if (m1 != null) {
            return m1.c();
        }
        return null;
    }

    @Override // defpackage.Zv
    public ColorStateList getSupportButtonTintList() {
        R1 r1 = this.b;
        if (r1 != null) {
            return r1.b;
        }
        return null;
    }

    @Override // defpackage.Zv
    public PorterDuff.Mode getSupportButtonTintMode() {
        R1 r1 = this.b;
        if (r1 != null) {
            return r1.c;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.d.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.d.e();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        M1 m1 = this.c;
        if (m1 != null) {
            m1.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        M1 m1 = this.c;
        if (m1 != null) {
            m1.f(i);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        R1 r1 = this.b;
        if (r1 != null) {
            if (r1.f) {
                r1.f = false;
            } else {
                r1.f = true;
                r1.a();
            }
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C0855w2 c0855w2 = this.d;
        if (c0855w2 != null) {
            c0855w2.b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C0855w2 c0855w2 = this.d;
        if (c0855w2 != null) {
            c0855w2.b();
        }
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().d(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    @Override // defpackage.Xv
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        M1 m1 = this.c;
        if (m1 != null) {
            m1.h(colorStateList);
        }
    }

    @Override // defpackage.Xv
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        M1 m1 = this.c;
        if (m1 != null) {
            m1.i(mode);
        }
    }

    @Override // defpackage.Zv
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        R1 r1 = this.b;
        if (r1 != null) {
            r1.b = colorStateList;
            r1.d = true;
            r1.a();
        }
    }

    @Override // defpackage.Zv
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        R1 r1 = this.b;
        if (r1 != null) {
            r1.c = mode;
            r1.e = true;
            r1.a();
        }
    }

    @Override // defpackage.InterfaceC0097aw
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C0855w2 c0855w2 = this.d;
        c0855w2.l(colorStateList);
        c0855w2.b();
    }

    @Override // defpackage.InterfaceC0097aw
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C0855w2 c0855w2 = this.d;
        c0855w2.m(mode);
        c0855w2.b();
    }

    public AppCompatCheckBox(Context context, AttributeSet attributeSet, int i) {
        super(Tv.a(context), attributeSet, i);
        Gv.a(getContext(), this);
        R1 r1 = new R1(this);
        this.b = r1;
        r1.b(attributeSet, i);
        M1 m1 = new M1(this);
        this.c = m1;
        m1.d(attributeSet, i);
        C0855w2 c0855w2 = new C0855w2(this);
        this.d = c0855w2;
        c0855w2.f(attributeSet, i);
        getEmojiTextViewHelper().b(attributeSet, i);
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(C0548ni.s(getContext(), i));
    }
}
