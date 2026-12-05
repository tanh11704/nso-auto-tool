package com.google.android.material.button;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import defpackage.AbstractC0421k;
import defpackage.As;
import defpackage.C0413jr;
import defpackage.C0420jy;
import defpackage.C0449kr;
import defpackage.C0457l;
import defpackage.C0509mf;
import defpackage.C0515ml;
import defpackage.C0548ni;
import defpackage.C0628pq;
import defpackage.C0659ql;
import defpackage.C0845vs;
import defpackage.C0992zv;
import defpackage.Da;
import defpackage.Dc;
import defpackage.Fv;
import defpackage.Fx;
import defpackage.G8;
import defpackage.N1;
import defpackage.U;
import defpackage.Vk;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class MaterialButton extends N1 implements Checkable, As {
    public static final int[] s = {R.attr.state_checkable};
    public static final int[] t = {R.attr.state_checked};
    public final Vk e;
    public final LinkedHashSet<a> f;
    public b g;
    public PorterDuff.Mode h;
    public ColorStateList i;
    public Drawable j;
    public String k;
    public int l;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public boolean q;
    public int r;

    public interface a {
        void a();
    }

    public interface b {
    }

    public static class c extends AbstractC0421k {
        public static final Parcelable.Creator<c> CREATOR = new a();
        public boolean d;

        public class a implements Parcelable.ClassLoaderCreator<c> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final c createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new c(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new c[i];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new c(parcel, null);
            }
        }

        public c(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // defpackage.AbstractC0421k, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.d ? 1 : 0);
        }

        public c(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                c.class.getClassLoader();
            }
            this.d = parcel.readInt() == 1;
        }
    }

    public MaterialButton(Context context, AttributeSet attributeSet) {
        super(C0659ql.a(context, attributeSet, 2130969326, 2131887129), attributeSet, 2130969326);
        this.f = new LinkedHashSet<>();
        this.p = false;
        this.q = false;
        Context context2 = getContext();
        TypedArray typedArrayD = Fv.d(context2, attributeSet, C0628pq.k, 2130969326, 2131887129, new int[0]);
        this.o = typedArrayD.getDimensionPixelSize(12, 0);
        int i = typedArrayD.getInt(15, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.h = C0420jy.b(i, mode);
        this.i = C0515ml.b(getContext(), typedArrayD, 14);
        this.j = C0515ml.c(getContext(), typedArrayD, 10);
        this.r = typedArrayD.getInteger(11, 1);
        this.l = typedArrayD.getDimensionPixelSize(13, 0);
        Vk vk = new Vk(this, new C0845vs(C0845vs.b(context2, attributeSet, 2130969326, 2131887129)));
        this.e = vk;
        vk.c = typedArrayD.getDimensionPixelOffset(1, 0);
        vk.d = typedArrayD.getDimensionPixelOffset(2, 0);
        vk.e = typedArrayD.getDimensionPixelOffset(3, 0);
        vk.f = typedArrayD.getDimensionPixelOffset(4, 0);
        if (typedArrayD.hasValue(8)) {
            int dimensionPixelSize = typedArrayD.getDimensionPixelSize(8, -1);
            vk.g = dimensionPixelSize;
            C0845vs c0845vs = vk.b;
            float f = dimensionPixelSize;
            c0845vs.getClass();
            C0845vs.a aVar = new C0845vs.a(c0845vs);
            aVar.e = new C0457l(f);
            aVar.f = new C0457l(f);
            aVar.g = new C0457l(f);
            aVar.h = new C0457l(f);
            vk.c(new C0845vs(aVar));
            vk.p = true;
        }
        vk.h = typedArrayD.getDimensionPixelSize(20, 0);
        vk.i = C0420jy.b(typedArrayD.getInt(7, -1), mode);
        vk.j = C0515ml.b(getContext(), typedArrayD, 6);
        vk.k = C0515ml.b(getContext(), typedArrayD, 19);
        vk.l = C0515ml.b(getContext(), typedArrayD, 16);
        vk.q = typedArrayD.getBoolean(5, false);
        vk.t = typedArrayD.getDimensionPixelSize(9, 0);
        vk.r = typedArrayD.getBoolean(21, true);
        int iP = Fx.p(this);
        int paddingTop = getPaddingTop();
        int iO = Fx.o(this);
        int paddingBottom = getPaddingBottom();
        if (typedArrayD.hasValue(0)) {
            vk.o = true;
            setSupportBackgroundTintList(vk.j);
            setSupportBackgroundTintMode(vk.i);
        } else {
            vk.e();
        }
        Fx.N(this, iP + vk.c, paddingTop + vk.e, iO + vk.d, paddingBottom + vk.f);
        typedArrayD.recycle();
        setCompoundDrawablePadding(this.o);
        d(this.j != null);
    }

    private Layout.Alignment getActualTextAlignment() {
        if (Build.VERSION.SDK_INT < 17) {
            return getGravityTextAlignment();
        }
        int textAlignment = getTextAlignment();
        if (textAlignment == 1) {
            return getGravityTextAlignment();
        }
        if (textAlignment == 6 || textAlignment == 3) {
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        return textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        if (gravity != 1) {
            return (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        }
        return Layout.Alignment.ALIGN_CENTER;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float fMax = 0.0f;
        for (int i = 0; i < lineCount; i++) {
            fMax = Math.max(fMax, getLayout().getLineWidth(i));
        }
        return (int) Math.ceil(fMax);
    }

    public final boolean a() {
        Vk vk = this.e;
        return vk != null && vk.q;
    }

    public final boolean b() {
        Vk vk = this.e;
        return (vk == null || vk.o) ? false : true;
    }

    public final void c() {
        int i = this.r;
        boolean z = true;
        if (i != 1 && i != 2) {
            z = false;
        }
        if (z) {
            C0992zv.c(this, this.j, null, null, null);
            return;
        }
        if (i == 3 || i == 4) {
            C0992zv.c(this, null, null, this.j, null);
        } else if (i == 16 || i == 32) {
            C0992zv.c(this, null, this.j, null, null);
        }
    }

    public final void d(boolean z) {
        Drawable drawable = this.j;
        if (drawable != null) {
            Drawable drawableMutate = Dc.j(drawable).mutate();
            this.j = drawableMutate;
            Dc.h(drawableMutate, this.i);
            PorterDuff.Mode mode = this.h;
            if (mode != null) {
                Dc.i(this.j, mode);
            }
            int intrinsicWidth = this.l;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.j.getIntrinsicWidth();
            }
            int intrinsicHeight = this.l;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.j.getIntrinsicHeight();
            }
            Drawable drawable2 = this.j;
            int i = this.m;
            int i2 = this.n;
            drawable2.setBounds(i, i2, intrinsicWidth + i, intrinsicHeight + i2);
            this.j.setVisible(true, z);
        }
        if (z) {
            c();
            return;
        }
        Drawable[] drawableArrA = C0992zv.a(this);
        Drawable drawable3 = drawableArrA[0];
        Drawable drawable4 = drawableArrA[1];
        Drawable drawable5 = drawableArrA[2];
        int i3 = this.r;
        if (((i3 == 1 || i3 == 2) && drawable3 != this.j) || (((i3 == 3 || i3 == 4) && drawable5 != this.j) || ((i3 == 16 || i3 == 32) && drawable4 != this.j))) {
            c();
        }
    }

    public final void e(int i, int i2) {
        if (this.j == null || getLayout() == null) {
            return;
        }
        int i3 = this.r;
        if (!(i3 == 1 || i3 == 2) && i3 != 3 && i3 != 4) {
            if (i3 == 16 || i3 == 32) {
                this.m = 0;
                if (i3 == 16) {
                    this.n = 0;
                    d(false);
                    return;
                }
                int intrinsicHeight = this.l;
                if (intrinsicHeight == 0) {
                    intrinsicHeight = this.j.getIntrinsicHeight();
                }
                int iMax = Math.max(0, (((((i2 - getTextHeight()) - getPaddingTop()) - intrinsicHeight) - this.o) - getPaddingBottom()) / 2);
                if (this.n != iMax) {
                    this.n = iMax;
                    d(false);
                    return;
                }
                return;
            }
            return;
        }
        this.n = 0;
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        int i4 = this.r;
        if (i4 == 1 || i4 == 3 || ((i4 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i4 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
            this.m = 0;
            d(false);
            return;
        }
        int intrinsicWidth = this.l;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.j.getIntrinsicWidth();
        }
        int textLayoutWidth = ((((i - getTextLayoutWidth()) - Fx.o(this)) - intrinsicWidth) - this.o) - Fx.p(this);
        if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
            textLayoutWidth /= 2;
        }
        if ((Fx.k(this) == 1) != (this.r == 4)) {
            textLayoutWidth = -textLayoutWidth;
        }
        if (this.m != textLayoutWidth) {
            this.m = textLayoutWidth;
            d(false);
        }
    }

    public String getA11yClassName() {
        if (TextUtils.isEmpty(this.k)) {
            return (a() ? CompoundButton.class : Button.class).getName();
        }
        return this.k;
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (b()) {
            return this.e.g;
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.j;
    }

    public int getIconGravity() {
        return this.r;
    }

    public int getIconPadding() {
        return this.o;
    }

    public int getIconSize() {
        return this.l;
    }

    public ColorStateList getIconTint() {
        return this.i;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.h;
    }

    public int getInsetBottom() {
        return this.e.f;
    }

    public int getInsetTop() {
        return this.e.e;
    }

    public ColorStateList getRippleColor() {
        if (b()) {
            return this.e.l;
        }
        return null;
    }

    public C0845vs getShapeAppearanceModel() {
        if (b()) {
            return this.e.b;
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (b()) {
            return this.e.k;
        }
        return null;
    }

    public int getStrokeWidth() {
        if (b()) {
            return this.e.h;
        }
        return 0;
    }

    @Override // defpackage.N1, defpackage.Xv
    public ColorStateList getSupportBackgroundTintList() {
        return b() ? this.e.j : super.getSupportBackgroundTintList();
    }

    @Override // defpackage.N1, defpackage.Xv
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return b() ? this.e.i : super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.p;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (b()) {
            C0509mf.D(this, this.e.b(false));
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (a()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, s);
        }
        if (this.p) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, t);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // defpackage.N1, android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(this.p);
    }

    @Override // defpackage.N1, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(a());
        accessibilityNodeInfo.setChecked(this.p);
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // defpackage.N1, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Vk vk;
        super.onLayout(z, i, i2, i3, i4);
        if (Build.VERSION.SDK_INT == 21 && (vk = this.e) != null) {
            int i5 = i4 - i2;
            int i6 = i3 - i;
            Drawable drawable = vk.m;
            if (drawable != null) {
                drawable.setBounds(vk.c, vk.e, i6 - vk.d, i5 - vk.f);
            }
        }
        e(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof c)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        c cVar = (c) parcelable;
        super.onRestoreInstanceState(cVar.b);
        setChecked(cVar.d);
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        c cVar = new c(super.onSaveInstanceState());
        cVar.d = this.p;
        return cVar;
    }

    @Override // defpackage.N1, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        e(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (this.e.r) {
            toggle();
        }
        return super.performClick();
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.j != null) {
            if (this.j.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    public void setA11yClassName(String str) {
        this.k = str;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        if (!b()) {
            super.setBackgroundColor(i);
            return;
        }
        Vk vk = this.e;
        if (vk.b(false) != null) {
            vk.b(false).setTint(i);
        }
    }

    @Override // defpackage.N1, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (!b()) {
            super.setBackgroundDrawable(drawable);
            return;
        }
        if (drawable == getBackground()) {
            getBackground().setState(drawable.getState());
            return;
        }
        Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
        Vk vk = this.e;
        vk.o = true;
        ColorStateList colorStateList = vk.j;
        MaterialButton materialButton = vk.a;
        materialButton.setSupportBackgroundTintList(colorStateList);
        materialButton.setSupportBackgroundTintMode(vk.i);
        super.setBackgroundDrawable(drawable);
    }

    @Override // defpackage.N1, android.view.View
    public void setBackgroundResource(int i) {
        setBackgroundDrawable(i != 0 ? C0548ni.s(getContext(), i) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z) {
        if (b()) {
            this.e.q = z;
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (a() && isEnabled() && this.p != z) {
            this.p = z;
            refreshDrawableState();
            if (getParent() instanceof MaterialButtonToggleGroup) {
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) getParent();
                boolean z2 = this.p;
                if (!materialButtonToggleGroup.g) {
                    materialButtonToggleGroup.b(getId(), z2);
                }
            }
            if (this.q) {
                return;
            }
            this.q = true;
            Iterator<a> it = this.f.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
            this.q = false;
        }
    }

    public void setCornerRadius(int i) {
        if (b()) {
            Vk vk = this.e;
            if (vk.p && vk.g == i) {
                return;
            }
            vk.g = i;
            vk.p = true;
            C0845vs c0845vs = vk.b;
            float f = i;
            c0845vs.getClass();
            C0845vs.a aVar = new C0845vs.a(c0845vs);
            aVar.e = new C0457l(f);
            aVar.f = new C0457l(f);
            aVar.g = new C0457l(f);
            aVar.h = new C0457l(f);
            vk.c(new C0845vs(aVar));
        }
    }

    public void setCornerRadiusResource(int i) {
        if (b()) {
            setCornerRadius(getResources().getDimensionPixelSize(i));
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        if (b()) {
            this.e.b(false).k(f);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.j != drawable) {
            this.j = drawable;
            d(true);
            e(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i) {
        if (this.r != i) {
            this.r = i;
            e(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i) {
        if (this.o != i) {
            this.o = i;
            setCompoundDrawablePadding(i);
        }
    }

    public void setIconResource(int i) {
        setIcon(i != 0 ? C0548ni.s(getContext(), i) : null);
    }

    public void setIconSize(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.l != i) {
            this.l = i;
            d(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.i != colorStateList) {
            this.i = colorStateList;
            d(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.h != mode) {
            this.h = mode;
            d(false);
        }
    }

    public void setIconTintResource(int i) {
        setIconTint(Da.c(getContext(), i));
    }

    public void setInsetBottom(int i) {
        Vk vk = this.e;
        vk.d(vk.e, i);
    }

    public void setInsetTop(int i) {
        Vk vk = this.e;
        vk.d(i, vk.f);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(b bVar) {
        this.g = bVar;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        b bVar = this.g;
        if (bVar != null) {
            MaterialButtonToggleGroup.this.invalidate();
        }
        super.setPressed(z);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (b()) {
            Vk vk = this.e;
            if (vk.l != colorStateList) {
                vk.l = colorStateList;
                boolean z = Vk.u;
                MaterialButton materialButton = vk.a;
                if (z && U.t(materialButton.getBackground())) {
                    G8.h(materialButton.getBackground()).setColor(C0449kr.a(colorStateList));
                } else {
                    if (z || !(materialButton.getBackground() instanceof C0413jr)) {
                        return;
                    }
                    ((C0413jr) materialButton.getBackground()).setTintList(C0449kr.a(colorStateList));
                }
            }
        }
    }

    public void setRippleColorResource(int i) {
        if (b()) {
            setRippleColor(Da.c(getContext(), i));
        }
    }

    @Override // defpackage.As
    public void setShapeAppearanceModel(C0845vs c0845vs) {
        if (!b()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.e.c(c0845vs);
    }

    public void setShouldDrawSurfaceColorStroke(boolean z) {
        if (b()) {
            Vk vk = this.e;
            vk.n = z;
            vk.f();
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (b()) {
            Vk vk = this.e;
            if (vk.k != colorStateList) {
                vk.k = colorStateList;
                vk.f();
            }
        }
    }

    public void setStrokeColorResource(int i) {
        if (b()) {
            setStrokeColor(Da.c(getContext(), i));
        }
    }

    public void setStrokeWidth(int i) {
        if (b()) {
            Vk vk = this.e;
            if (vk.h != i) {
                vk.h = i;
                vk.f();
            }
        }
    }

    public void setStrokeWidthResource(int i) {
        if (b()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i));
        }
    }

    @Override // defpackage.N1, defpackage.Xv
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (!b()) {
            super.setSupportBackgroundTintList(colorStateList);
            return;
        }
        Vk vk = this.e;
        if (vk.j != colorStateList) {
            vk.j = colorStateList;
            if (vk.b(false) != null) {
                Dc.h(vk.b(false), vk.j);
            }
        }
    }

    @Override // defpackage.N1, defpackage.Xv
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (!b()) {
            super.setSupportBackgroundTintMode(mode);
            return;
        }
        Vk vk = this.e;
        if (vk.i != mode) {
            vk.i = mode;
            if (vk.b(false) == null || vk.i == null) {
                return;
            }
            Dc.i(vk.b(false), vk.i);
        }
    }

    @Override // android.view.View
    public void setTextAlignment(int i) {
        super.setTextAlignment(i);
        e(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z) {
        this.e.r = z;
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.p);
    }
}
