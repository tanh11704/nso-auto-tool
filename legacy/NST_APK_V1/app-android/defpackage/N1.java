package defpackage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;

/* JADX INFO: compiled from: AppCompatButton.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class N1 extends Button implements Xv, InterfaceC0097aw {
    public final M1 b;
    public final C0855w2 c;
    public C0318h2 d;

    public N1(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 2130968730);
    }

    private C0318h2 getEmojiTextViewHelper() {
        if (this.d == null) {
            this.d = new C0318h2(this);
        }
        return this.d;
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

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        C0855w2 c0855w2 = this.c;
        if (c0855w2 == null || C0456ky.b) {
            return;
        }
        c0855w2.i.b();
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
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

    public void setSupportAllCaps(boolean z) {
        C0855w2 c0855w2 = this.c;
        if (c0855w2 != null) {
            c0855w2.a.setAllCaps(z);
        }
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

    public N1(Context context, AttributeSet attributeSet, int i) {
        super(Tv.a(context), attributeSet, i);
        Gv.a(getContext(), this);
        M1 m1 = new M1(this);
        this.b = m1;
        m1.d(attributeSet, i);
        C0855w2 c0855w2 = new C0855w2(this);
        this.c = c0855w2;
        c0855w2.f(attributeSet, i);
        c0855w2.b();
        getEmojiTextViewHelper().b(attributeSet, i);
    }
}
