package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;

/* JADX INFO: compiled from: AppCompatCheckedTextView.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class P1 extends CheckedTextView implements Yv, Xv, InterfaceC0097aw {
    public final Q1 b;
    public final M1 c;
    public final C0855w2 d;
    public C0318h2 e;

    public P1(Context context, AttributeSet attributeSet) {
        int resourceId;
        int resourceId2;
        super(Tv.a(context), attributeSet, 2130968769);
        Gv.a(getContext(), this);
        C0855w2 c0855w2 = new C0855w2(this);
        this.d = c0855w2;
        c0855w2.f(attributeSet, 2130968769);
        c0855w2.b();
        M1 m1 = new M1(this);
        this.c = m1;
        m1.d(attributeSet, 2130968769);
        this.b = new Q1(this);
        Context context2 = getContext();
        int[] iArr = C0664qq.l;
        Wv wvE = Wv.e(context2, attributeSet, iArr, 2130968769, 0);
        TypedArray typedArray = wvE.b;
        Fx.F(this, getContext(), iArr, attributeSet, wvE.b, 2130968769);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    setCheckMarkDrawable(C0548ni.s(getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                    if (typedArray.hasValue(0)) {
                        setCheckMarkDrawable(C0548ni.s(getContext(), resourceId));
                    }
                }
            } else if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                setCheckMarkDrawable(C0548ni.s(getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
                ColorStateList colorStateListA = wvE.a(2);
                if (Build.VERSION.SDK_INT >= 21) {
                    C0933y8.a(this, colorStateListA);
                } else {
                    setSupportCheckMarkTintList(colorStateListA);
                }
            }
            if (typedArray.hasValue(3)) {
                PorterDuff.Mode modeD = Fc.d(typedArray.getInt(3, -1), null);
                if (Build.VERSION.SDK_INT >= 21) {
                    C0933y8.b(this, modeD);
                } else {
                    setSupportCheckMarkTintMode(modeD);
                }
            }
            wvE.f();
            getEmojiTextViewHelper().b(attributeSet, 2130968769);
        } catch (Throwable th) {
            wvE.f();
            throw th;
        }
    }

    private C0318h2 getEmojiTextViewHelper() {
        if (this.e == null) {
            this.e = new C0318h2(this);
        }
        return this.e;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0855w2 c0855w2 = this.d;
        if (c0855w2 != null) {
            c0855w2.b();
        }
        M1 m1 = this.c;
        if (m1 != null) {
            m1.a();
        }
        Q1 q1 = this.b;
        if (q1 != null) {
            q1.a();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return C0992zv.h(super.getCustomSelectionActionModeCallback());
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

    public ColorStateList getSupportCheckMarkTintList() {
        Q1 q1 = this.b;
        if (q1 != null) {
            return q1.b;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        Q1 q1 = this.b;
        if (q1 != null) {
            return q1.c;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.d.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.d.e();
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        C0505mb.F(inputConnectionOnCreateInputConnection, editorInfo, this);
        return inputConnectionOnCreateInputConnection;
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

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        Q1 q1 = this.b;
        if (q1 != null) {
            if (q1.f) {
                q1.f = false;
            } else {
                q1.f = true;
                q1.a();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C0855w2 c0855w2 = this.d;
        if (c0855w2 != null) {
            c0855w2.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C0855w2 c0855w2 = this.d;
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

    @Override // defpackage.Yv
    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        Q1 q1 = this.b;
        if (q1 != null) {
            q1.b = colorStateList;
            q1.d = true;
            q1.a();
        }
    }

    @Override // defpackage.Yv
    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        Q1 q1 = this.b;
        if (q1 != null) {
            q1.c = mode;
            q1.e = true;
            q1.a();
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

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C0855w2 c0855w2 = this.d;
        if (c0855w2 != null) {
            c0855w2.g(context, i);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(C0548ni.s(getContext(), i));
    }
}
