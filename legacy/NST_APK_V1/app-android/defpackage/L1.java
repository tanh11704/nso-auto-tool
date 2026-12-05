package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;

/* JADX INFO: compiled from: AppCompatAutoCompleteTextView.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class L1 extends AutoCompleteTextView implements Xv, InterfaceC0097aw {
    public static final int[] e = {R.attr.popupBackground};
    public final M1 b;
    public final C0855w2 c;
    public final C0282g2 d;

    public L1(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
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

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return C0992zv.h(super.getCustomSelectionActionModeCallback());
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

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        C0505mb.F(inputConnectionOnCreateInputConnection, editorInfo, this);
        C0257fd c0257fd = (C0257fd) this.d.c;
        if (inputConnectionOnCreateInputConnection != null) {
            return c0257fd.a.b(inputConnectionOnCreateInputConnection, editorInfo);
        }
        c0257fd.getClass();
        return null;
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
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(C0992zv.i(callback, this));
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i) {
        setDropDownBackgroundDrawable(C0548ni.s(getContext(), i));
    }

    public void setEmojiCompatEnabled(boolean z) {
        ((C0257fd) this.d.c).a.c(z);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.d.c(keyListener));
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
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C0855w2 c0855w2 = this.c;
        if (c0855w2 != null) {
            c0855w2.g(context, i);
        }
    }

    public L1(Context context, AttributeSet attributeSet, int i) {
        super(Tv.a(context), attributeSet, 2130968643);
        Gv.a(getContext(), this);
        Wv wvE = Wv.e(getContext(), attributeSet, e, 2130968643, 0);
        if (wvE.b.hasValue(0)) {
            setDropDownBackgroundDrawable(wvE.b(0));
        }
        wvE.f();
        M1 m1 = new M1(this);
        this.b = m1;
        m1.d(attributeSet, 2130968643);
        C0855w2 c0855w2 = new C0855w2(this);
        this.c = c0855w2;
        c0855w2.f(attributeSet, 2130968643);
        c0855w2.b();
        C0282g2 c0282g2 = new C0282g2(this);
        this.d = c0282g2;
        c0282g2.d(attributeSet, 2130968643);
        KeyListener keyListener = getKeyListener();
        if (!(keyListener instanceof NumberKeyListener)) {
            boolean zIsFocusable = super.isFocusable();
            boolean zIsClickable = super.isClickable();
            boolean zIsLongClickable = super.isLongClickable();
            int inputType = super.getInputType();
            KeyListener keyListenerC = c0282g2.c(keyListener);
            if (keyListenerC == keyListener) {
                return;
            }
            super.setKeyListener(keyListenerC);
            super.setRawInputType(inputType);
            super.setFocusable(zIsFocusable);
            super.setClickable(zIsClickable);
            super.setLongClickable(zIsLongClickable);
        }
    }
}
