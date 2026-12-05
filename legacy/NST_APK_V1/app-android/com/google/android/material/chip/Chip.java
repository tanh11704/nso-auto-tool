package com.google.android.material.chip;

import android.R;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatCheckBox;
import com.mascotcapsule.micro3d.v3.Graphics3D;
import defpackage.AbstractC0713s4;
import defpackage.As;
import defpackage.C0102b0;
import defpackage.C0449kr;
import defpackage.C0494m0;
import defpackage.C0509mf;
import defpackage.C0515ml;
import defpackage.C0548ni;
import defpackage.C0628pq;
import defpackage.C0659ql;
import defpackage.C0776tv;
import defpackage.C0803um;
import defpackage.C0845vs;
import defpackage.C0920xv;
import defpackage.C0956yv;
import defpackage.D4;
import defpackage.Da;
import defpackage.Dc;
import defpackage.F8;
import defpackage.Fv;
import defpackage.Fx;
import defpackage.H8;
import defpackage.InterfaceC0100az;
import defpackage.InterfaceC0337hl;
import defpackage.InterfaceC0848vv;
import defpackage.Xd;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import javax.microedition.amms.control.audioeffect.ReverbSourceControl;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Chip extends AppCompatCheckBox implements com.google.android.material.chip.a.InterfaceC0041a, As, Checkable {
    public static final Rect x = new Rect();
    public static final int[] y = {R.attr.state_selected};
    public static final int[] z = {R.attr.state_checkable};
    public com.google.android.material.chip.a f;
    public InsetDrawable g;
    public RippleDrawable h;
    public View.OnClickListener i;
    public CompoundButton.OnCheckedChangeListener j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public int p;
    public int q;
    public CharSequence r;
    public final b s;
    public boolean t;
    public final Rect u;
    public final RectF v;
    public final a w;

    public class b extends Xd {
        public b(Chip chip) {
            super(chip);
        }

        @Override // defpackage.Xd
        public final void l(ArrayList arrayList) {
            boolean z = false;
            arrayList.add(0);
            Rect rect = Chip.x;
            Chip chip = Chip.this;
            if (chip.d()) {
                com.google.android.material.chip.a aVar = chip.f;
                if (aVar != null && aVar.L) {
                    z = true;
                }
                if (!z || chip.i == null) {
                    return;
                }
                arrayList.add(1);
            }
        }

        @Override // defpackage.Xd
        public final void o(int i, C0494m0 c0494m0) {
            AccessibilityNodeInfo accessibilityNodeInfo = c0494m0.a;
            if (i != 1) {
                accessibilityNodeInfo.setContentDescription("");
                accessibilityNodeInfo.setBoundsInParent(Chip.x);
                return;
            }
            Chip chip = Chip.this;
            CharSequence closeIconContentDescription = chip.getCloseIconContentDescription();
            if (closeIconContentDescription != null) {
                accessibilityNodeInfo.setContentDescription(closeIconContentDescription);
            } else {
                CharSequence text = chip.getText();
                accessibilityNodeInfo.setContentDescription(chip.getContext().getString(2131820844, TextUtils.isEmpty(text) ? "" : text).trim());
            }
            accessibilityNodeInfo.setBoundsInParent(chip.getCloseIconTouchBoundsInt());
            c0494m0.b(C0494m0.a.e);
            accessibilityNodeInfo.setEnabled(chip.isEnabled());
        }
    }

    public Chip(Context context, AttributeSet attributeSet) {
        int resourceId;
        super(C0659ql.a(context, attributeSet, 2130968788, 2131887143), attributeSet, 2130968788);
        this.u = new Rect();
        this.v = new RectF();
        this.w = new a();
        Context context2 = getContext();
        if (attributeSet != null) {
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background") != null) {
                Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
                throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
                throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
                throw new UnsupportedOperationException("Chip does not support multi-line text");
            }
            if (attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627) != 8388627) {
                Log.w("Chip", "Chip text must be vertically center and start aligned");
            }
        }
        com.google.android.material.chip.a aVar = new com.google.android.material.chip.a(context2, attributeSet);
        int[] iArr = C0628pq.c;
        TypedArray typedArrayD = Fv.d(aVar.f0, attributeSet, iArr, 2130968788, 2131887143, new int[0]);
        aVar.G0 = typedArrayD.hasValue(37);
        Context context3 = aVar.f0;
        ColorStateList colorStateListB = C0515ml.b(context3, typedArrayD, 24);
        if (aVar.y != colorStateListB) {
            aVar.y = colorStateListB;
            aVar.onStateChange(aVar.getState());
        }
        ColorStateList colorStateListB2 = C0515ml.b(context3, typedArrayD, 11);
        if (aVar.z != colorStateListB2) {
            aVar.z = colorStateListB2;
            aVar.onStateChange(aVar.getState());
        }
        float dimension = typedArrayD.getDimension(19, 0.0f);
        if (aVar.A != dimension) {
            aVar.A = dimension;
            aVar.invalidateSelf();
            aVar.y();
        }
        if (typedArrayD.hasValue(12)) {
            aVar.E(typedArrayD.getDimension(12, 0.0f));
        }
        aVar.J(C0515ml.b(context3, typedArrayD, 22));
        aVar.K(typedArrayD.getDimension(23, 0.0f));
        aVar.T(C0515ml.b(context3, typedArrayD, 36));
        String text = typedArrayD.getText(5);
        text = text == null ? "" : text;
        if (!TextUtils.equals(aVar.F, text)) {
            aVar.F = text;
            aVar.l0.d = true;
            aVar.invalidateSelf();
            aVar.y();
        }
        C0776tv c0776tv = (!typedArrayD.hasValue(0) || (resourceId = typedArrayD.getResourceId(0, 0)) == 0) ? null : new C0776tv(context3, resourceId);
        c0776tv.k = typedArrayD.getDimension(1, c0776tv.k);
        int i = Build.VERSION.SDK_INT;
        if (i < 23) {
            c0776tv.j = C0515ml.b(context3, typedArrayD, 2);
        }
        aVar.U(c0776tv);
        int i2 = typedArrayD.getInt(3, 0);
        if (i2 == 1) {
            aVar.D0 = TextUtils.TruncateAt.START;
        } else if (i2 == 2) {
            aVar.D0 = TextUtils.TruncateAt.MIDDLE;
        } else if (i2 == 3) {
            aVar.D0 = TextUtils.TruncateAt.END;
        }
        aVar.I(typedArrayD.getBoolean(18, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            aVar.I(typedArrayD.getBoolean(15, false));
        }
        aVar.F(C0515ml.c(context3, typedArrayD, 14));
        if (typedArrayD.hasValue(17)) {
            aVar.H(C0515ml.b(context3, typedArrayD, 17));
        }
        aVar.G(typedArrayD.getDimension(16, -1.0f));
        aVar.Q(typedArrayD.getBoolean(31, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            aVar.Q(typedArrayD.getBoolean(26, false));
        }
        aVar.L(C0515ml.c(context3, typedArrayD, 25));
        aVar.P(C0515ml.b(context3, typedArrayD, 30));
        aVar.N(typedArrayD.getDimension(28, 0.0f));
        aVar.A(typedArrayD.getBoolean(6, false));
        aVar.D(typedArrayD.getBoolean(10, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            aVar.D(typedArrayD.getBoolean(8, false));
        }
        aVar.B(C0515ml.c(context3, typedArrayD, 7));
        if (typedArrayD.hasValue(9)) {
            aVar.C(C0515ml.b(context3, typedArrayD, 9));
        }
        aVar.V = C0803um.a(context3, typedArrayD, 39);
        aVar.W = C0803um.a(context3, typedArrayD, 33);
        float dimension2 = typedArrayD.getDimension(21, 0.0f);
        if (aVar.X != dimension2) {
            aVar.X = dimension2;
            aVar.invalidateSelf();
            aVar.y();
        }
        aVar.S(typedArrayD.getDimension(35, 0.0f));
        aVar.R(typedArrayD.getDimension(34, 0.0f));
        float dimension3 = typedArrayD.getDimension(41, 0.0f);
        if (aVar.a0 != dimension3) {
            aVar.a0 = dimension3;
            aVar.invalidateSelf();
            aVar.y();
        }
        float dimension4 = typedArrayD.getDimension(40, 0.0f);
        if (aVar.b0 != dimension4) {
            aVar.b0 = dimension4;
            aVar.invalidateSelf();
            aVar.y();
        }
        aVar.O(typedArrayD.getDimension(29, 0.0f));
        aVar.M(typedArrayD.getDimension(27, 0.0f));
        float dimension5 = typedArrayD.getDimension(13, 0.0f);
        if (aVar.e0 != dimension5) {
            aVar.e0 = dimension5;
            aVar.invalidateSelf();
            aVar.y();
        }
        aVar.F0 = typedArrayD.getDimensionPixelSize(4, ReverbSourceControl.DISCONNECT);
        typedArrayD.recycle();
        Fv.a(context2, attributeSet, 2130968788, 2131887143);
        Fv.b(context2, attributeSet, iArr, 2130968788, 2131887143, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, 2130968788, 2131887143);
        this.o = typedArrayObtainStyledAttributes.getBoolean(32, false);
        this.q = (int) Math.ceil(typedArrayObtainStyledAttributes.getDimension(20, (float) Math.ceil(TypedValue.applyDimension(1, 48, getContext().getResources().getDisplayMetrics()))));
        typedArrayObtainStyledAttributes.recycle();
        setChipDrawable(aVar);
        aVar.k(Fx.g(this));
        Fv.a(context2, attributeSet, 2130968788, 2131887143);
        Fv.b(context2, attributeSet, iArr, 2130968788, 2131887143, new int[0]);
        TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(attributeSet, iArr, 2130968788, 2131887143);
        if (i < 23) {
            setTextColor(C0515ml.b(context2, typedArrayObtainStyledAttributes2, 2));
        }
        boolean zHasValue = typedArrayObtainStyledAttributes2.hasValue(37);
        typedArrayObtainStyledAttributes2.recycle();
        this.s = new b(this);
        f();
        if (!zHasValue && i >= 21) {
            setOutlineProvider(new F8(this));
        }
        setChecked(this.k);
        setText(aVar.F);
        setEllipsize(aVar.D0);
        j();
        if (!this.f.E0) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        i();
        if (this.o) {
            setMinHeight(this.q);
        }
        this.p = Fx.k(this);
        super.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: D8
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                CompoundButton.OnCheckedChangeListener onCheckedChangeListener = this.a.j;
                if (onCheckedChangeListener != null) {
                    onCheckedChangeListener.onCheckedChanged(compoundButton, z2);
                }
            }
        });
    }

    private RectF getCloseIconTouchBounds() {
        RectF rectF = this.v;
        rectF.setEmpty();
        if (d() && this.i != null) {
            com.google.android.material.chip.a aVar = this.f;
            Rect bounds = aVar.getBounds();
            rectF.setEmpty();
            if (aVar.X()) {
                float f = aVar.e0 + aVar.d0 + aVar.P + aVar.c0 + aVar.b0;
                if (Dc.b(aVar) == 0) {
                    float f2 = bounds.right;
                    rectF.right = f2;
                    rectF.left = f2 - f;
                } else {
                    float f3 = bounds.left;
                    rectF.left = f3;
                    rectF.right = f3 + f;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
        }
        return rectF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        int i = (int) closeIconTouchBounds.left;
        int i2 = (int) closeIconTouchBounds.top;
        int i3 = (int) closeIconTouchBounds.right;
        int i4 = (int) closeIconTouchBounds.bottom;
        Rect rect = this.u;
        rect.set(i, i2, i3, i4);
        return rect;
    }

    private C0776tv getTextAppearance() {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            return aVar.l0.f;
        }
        return null;
    }

    private void setCloseIconHovered(boolean z2) {
        if (this.m != z2) {
            this.m = z2;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z2) {
        if (this.l != z2) {
            this.l = z2;
            refreshDrawableState();
        }
    }

    @Override // com.google.android.material.chip.a.InterfaceC0041a
    public final void a() {
        c(this.q);
        requestLayout();
        if (Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    public final void c(int i) {
        this.q = i;
        if (!this.o) {
            InsetDrawable insetDrawable = this.g;
            if (insetDrawable == null) {
                g();
                return;
            } else {
                if (insetDrawable != null) {
                    this.g = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    g();
                    return;
                }
                return;
            }
        }
        int iMax = Math.max(0, i - ((int) this.f.A));
        int iMax2 = Math.max(0, i - this.f.getIntrinsicWidth());
        if (iMax2 <= 0 && iMax <= 0) {
            InsetDrawable insetDrawable2 = this.g;
            if (insetDrawable2 == null) {
                g();
                return;
            } else {
                if (insetDrawable2 != null) {
                    this.g = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    g();
                    return;
                }
                return;
            }
        }
        int i2 = iMax2 > 0 ? iMax2 / 2 : 0;
        int i3 = iMax > 0 ? iMax / 2 : 0;
        if (this.g != null) {
            Rect rect = new Rect();
            this.g.getPadding(rect);
            if (rect.top == i3 && rect.bottom == i3 && rect.left == i2 && rect.right == i2) {
                g();
                return;
            }
        }
        if (Build.VERSION.SDK_INT >= 16) {
            if (getMinHeight() != i) {
                setMinHeight(i);
            }
            if (getMinWidth() != i) {
                setMinWidth(i);
            }
        } else {
            setMinHeight(i);
            setMinWidth(i);
        }
        this.g = new InsetDrawable((Drawable) this.f, i2, i3, i2, i3);
        g();
    }

    public final boolean d() {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            Object objB = aVar.M;
            if (objB == null) {
                objB = null;
            } else if (objB instanceof InterfaceC0100az) {
                objB = ((InterfaceC0100az) objB).b();
            }
            if (objB != null) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        int i;
        if (!this.t) {
            return super.dispatchHoverEvent(motionEvent);
        }
        b bVar = this.s;
        AccessibilityManager accessibilityManager = bVar.h;
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action == 7 || action == 9) {
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                Chip chip = Chip.this;
                int i2 = (chip.d() && chip.getCloseIconTouchBounds().contains(x2, y2)) ? 1 : 0;
                int i3 = bVar.m;
                if (i3 != i2) {
                    bVar.m = i2;
                    bVar.q(i2, 128);
                    bVar.q(i3, 256);
                }
                if (i2 != Integer.MIN_VALUE) {
                    return true;
                }
            } else if (action == 10 && (i = bVar.m) != Integer.MIN_VALUE) {
                if (i == Integer.MIN_VALUE) {
                    return true;
                }
                bVar.m = Graphics3D.COMMAND_END;
                bVar.q(i, 256);
                return true;
            }
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0058  */
    /* JADX WARN: Code duplicated, block: B:37:0x0068  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0071 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:43:0x007a  */
    /* JADX WARN: Code duplicated, block: B:46:0x0082  */
    @Override // android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int i;
        Chip chip;
        View.OnClickListener onClickListener;
        if (!this.t) {
            return super.dispatchKeyEvent(keyEvent);
        }
        b bVar = this.s;
        bVar.getClass();
        boolean zM = false;
        int i2 = 0;
        zM = false;
        zM = false;
        zM = false;
        zM = false;
        zM = false;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                int i3 = 66;
                if (keyCode != 66) {
                    switch (keyCode) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            if (keyEvent.hasNoModifiers()) {
                                if (keyCode == 19) {
                                    i3 = 33;
                                } else if (keyCode == 21) {
                                    i3 = 17;
                                } else if (keyCode != 22) {
                                    i3 = 130;
                                }
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                boolean z2 = false;
                                while (i2 < repeatCount && bVar.m(i3, null)) {
                                    i2++;
                                    z2 = true;
                                }
                                zM = z2;
                            }
                            break;
                        case 23:
                            if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                                i = bVar.l;
                                if (i != Integer.MIN_VALUE) {
                                    chip = Chip.this;
                                    if (i == 0) {
                                        chip.performClick();
                                    } else if (i == 1) {
                                        chip.playSoundEffect(0);
                                        onClickListener = chip.i;
                                        if (onClickListener != null) {
                                            onClickListener.onClick(chip);
                                        }
                                        if (chip.t) {
                                            chip.s.q(1, 1);
                                        }
                                    }
                                }
                                zM = true;
                            }
                            break;
                    }
                } else if (keyEvent.hasNoModifiers()) {
                    i = bVar.l;
                    if (i != Integer.MIN_VALUE) {
                        chip = Chip.this;
                        if (i == 0) {
                            chip.performClick();
                        } else if (i == 1) {
                            chip.playSoundEffect(0);
                            onClickListener = chip.i;
                            if (onClickListener != null) {
                                onClickListener.onClick(chip);
                            }
                            if (chip.t) {
                                chip.s.q(1, 1);
                            }
                        }
                    }
                    zM = true;
                }
            } else if (keyEvent.hasNoModifiers()) {
                zM = bVar.m(2, null);
            } else if (keyEvent.hasModifiers(1)) {
                zM = bVar.m(1, null);
            }
        }
        if (!zM || bVar.l == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean, int] */
    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        int i;
        int i2;
        super.drawableStateChanged();
        com.google.android.material.chip.a aVar = this.f;
        boolean z2 = false;
        if (aVar != null && com.google.android.material.chip.a.x(aVar.M)) {
            com.google.android.material.chip.a aVar2 = this.f;
            ?? IsEnabled = isEnabled();
            if (this.n) {
                i = IsEnabled;
                i = IsEnabled + 1;
            }
            i = IsEnabled;
            int i3 = i;
            if (this.m) {
                i3 = i + 1;
            }
            int i4 = i3;
            if (this.l) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (isChecked()) {
                i5 = i4 + 1;
            }
            int[] iArr = new int[i5];
            if (isEnabled()) {
                iArr[0] = 16842910;
                i2 = 1;
            } else {
                i2 = 0;
            }
            if (this.n) {
                iArr[i2] = 16842908;
                i2++;
            }
            if (this.m) {
                iArr[i2] = 16843623;
                i2++;
            }
            if (this.l) {
                iArr[i2] = 16842919;
                i2++;
            }
            if (isChecked()) {
                iArr[i2] = 16842913;
            }
            if (!Arrays.equals(aVar2.z0, iArr)) {
                aVar2.z0 = iArr;
                if (aVar2.X()) {
                    z2 = aVar2.z(aVar2.getState(), iArr);
                }
            }
        }
        if (z2) {
            invalidate();
        }
    }

    public final boolean e() {
        com.google.android.material.chip.a aVar = this.f;
        return aVar != null && aVar.R;
    }

    public final void f() {
        com.google.android.material.chip.a aVar;
        if (!d() || (aVar = this.f) == null || !aVar.L || this.i == null) {
            Fx.G(this, null);
            this.t = false;
        } else {
            Fx.G(this, this.s);
            this.t = true;
        }
    }

    public final void g() {
        if (C0449kr.a) {
            h();
            return;
        }
        com.google.android.material.chip.a aVar = this.f;
        if (!aVar.A0) {
            aVar.A0 = true;
            aVar.B0 = C0449kr.a(aVar.E);
            aVar.onStateChange(aVar.getState());
        }
        Fx.J(this, getBackgroundDrawable());
        i();
        if (getBackgroundDrawable() == this.g && this.f.getCallback() == null) {
            this.f.setCallback(this.g);
        }
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.r)) {
            return this.r;
        }
        if (!e()) {
            return isClickable() ? "android.widget.Button" : "android.view.View";
        }
        ViewParent parent = getParent();
        if (!(parent instanceof H8)) {
            return "android.widget.Button";
        }
        ((H8) parent).getClass();
        throw null;
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.g;
        return insetDrawable == null ? this.f : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            return aVar.T;
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            return aVar.U;
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            return aVar.z;
        }
        return null;
    }

    public float getChipCornerRadius() {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            return Math.max(0.0f, aVar.v());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.f;
    }

    public float getChipEndPadding() {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            return aVar.e0;
        }
        return 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.graphics.drawable.Drawable] */
    public Drawable getChipIcon() {
        Object objB;
        com.google.android.material.chip.a aVar = this.f;
        if (aVar == null || (objB = aVar.H) == null) {
            return null;
        }
        if (objB instanceof InterfaceC0100az) {
            objB = ((InterfaceC0100az) objB).b();
        }
        return objB;
    }

    public float getChipIconSize() {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            return aVar.J;
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            return aVar.I;
        }
        return null;
    }

    public float getChipMinHeight() {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            return aVar.A;
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            return aVar.X;
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            return aVar.C;
        }
        return null;
    }

    public float getChipStrokeWidth() {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            return aVar.D;
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.graphics.drawable.Drawable] */
    public Drawable getCloseIcon() {
        Object objB;
        com.google.android.material.chip.a aVar = this.f;
        if (aVar == null || (objB = aVar.M) == null) {
            return null;
        }
        if (objB instanceof InterfaceC0100az) {
            objB = ((InterfaceC0100az) objB).b();
        }
        return objB;
    }

    public CharSequence getCloseIconContentDescription() {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            return aVar.Q;
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            return aVar.d0;
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            return aVar.P;
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            return aVar.c0;
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            return aVar.O;
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            return aVar.D0;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final void getFocusedRect(Rect rect) {
        if (this.t) {
            b bVar = this.s;
            if (bVar.l == 1 || bVar.k == 1) {
                rect.set(getCloseIconTouchBoundsInt());
                return;
            }
        }
        super.getFocusedRect(rect);
    }

    public C0803um getHideMotionSpec() {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            return aVar.W;
        }
        return null;
    }

    public float getIconEndPadding() {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            return aVar.Z;
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            return aVar.Y;
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            return aVar.E;
        }
        return null;
    }

    public C0845vs getShapeAppearanceModel() {
        return this.f.b.a;
    }

    public C0803um getShowMotionSpec() {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            return aVar.V;
        }
        return null;
    }

    public float getTextEndPadding() {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            return aVar.b0;
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            return aVar.a0;
        }
        return 0.0f;
    }

    public final void h() {
        this.h = new RippleDrawable(C0449kr.a(this.f.E), getBackgroundDrawable(), null);
        com.google.android.material.chip.a aVar = this.f;
        if (aVar.A0) {
            aVar.A0 = false;
            aVar.B0 = null;
            aVar.onStateChange(aVar.getState());
        }
        Fx.J(this, this.h);
        i();
    }

    public final void i() {
        com.google.android.material.chip.a aVar;
        if (TextUtils.isEmpty(getText()) || (aVar = this.f) == null) {
            return;
        }
        int iU = (int) (aVar.u() + aVar.e0 + aVar.b0);
        com.google.android.material.chip.a aVar2 = this.f;
        int iT = (int) (aVar2.t() + aVar2.X + aVar2.a0);
        if (this.g != null) {
            Rect rect = new Rect();
            this.g.getPadding(rect);
            iT += rect.left;
            iU += rect.right;
        }
        Fx.N(this, iT, getPaddingTop(), iU, getPaddingBottom());
    }

    public final void j() {
        TextPaint paint = getPaint();
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            paint.drawableState = aVar.getState();
        }
        C0776tv textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.e(getContext(), paint, this.w);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C0509mf.D(this, this.f);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, y);
        }
        if (e()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, z);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z2, int i, Rect rect) {
        super.onFocusChanged(z2, i, rect);
        if (this.t) {
            b bVar = this.s;
            int i2 = bVar.l;
            if (i2 != Integer.MIN_VALUE) {
                bVar.j(i2);
            }
            if (z2) {
                bVar.m(i, rect);
            }
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        accessibilityNodeInfo.setCheckable(e());
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof H8) {
            H8 h8 = (H8) getParent();
            if (!h8.d) {
                i = -1;
                break;
            }
            int i2 = 0;
            i = 0;
            while (true) {
                if (i2 >= h8.getChildCount()) {
                    i = -1;
                    break;
                }
                View childAt = h8.getChildAt(i2);
                if ((childAt instanceof Chip) && h8.getChildAt(i2).getVisibility() == 0) {
                    if (((Chip) childAt) == this) {
                        break;
                    } else {
                        i++;
                    }
                }
                i2++;
            }
            Object tag = getTag(2131296758);
            C0494m0.c cVarA = C0494m0.c.a(isChecked(), tag instanceof Integer ? ((Integer) tag).intValue() : -1, 1, i, 1);
            if (Build.VERSION.SDK_INT >= 19) {
                accessibilityNodeInfo.setCollectionItemInfo(C0102b0.i(cVarA.a));
            }
        }
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    @TargetApi(24)
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i) {
        if (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) {
            return PointerIcon.getSystemIcon(getContext(), 1002);
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    @TargetApi(17)
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        if (this.p != i) {
            this.p = i;
            i();
        }
    }

    @Override // android.widget.TextView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z2;
        int actionMasked = motionEvent.getActionMasked();
        boolean zContains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                    }
                } else if (this.l) {
                    if (!zContains) {
                        setCloseIconPressed(false);
                    }
                    z2 = true;
                }
                z2 = false;
            } else {
                if (this.l) {
                    playSoundEffect(0);
                    View.OnClickListener onClickListener = this.i;
                    if (onClickListener != null) {
                        onClickListener.onClick(this);
                    }
                    if (this.t) {
                        this.s.q(1, 1);
                    }
                    z2 = true;
                }
                setCloseIconPressed(false);
            }
            z2 = false;
            setCloseIconPressed(false);
        } else if (zContains) {
            setCloseIconPressed(true);
            z2 = true;
        } else {
            z2 = false;
        }
        return z2 || super.onTouchEvent(motionEvent);
    }

    public void setAccessibilityClassName(CharSequence charSequence) {
        this.r = charSequence;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.h) {
            super.setBackground(drawable);
        } else {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.h) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundResource(int i) {
        Log.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z2) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            aVar.A(z2);
        }
    }

    public void setCheckableResource(int i) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            aVar.A(aVar.f0.getResources().getBoolean(i));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z2) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar == null) {
            this.k = z2;
        } else if (aVar.R) {
            super.setChecked(z2);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            aVar.B(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z2) {
        setCheckedIconVisible(z2);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i) {
        setCheckedIconVisible(i);
    }

    public void setCheckedIconResource(int i) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            aVar.B(C0548ni.s(aVar.f0, i));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            aVar.C(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            aVar.C(Da.c(aVar.f0, i));
        }
    }

    public void setCheckedIconVisible(int i) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            aVar.D(aVar.f0.getResources().getBoolean(i));
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar == null || aVar.z == colorStateList) {
            return;
        }
        aVar.z = colorStateList;
        aVar.onStateChange(aVar.getState());
    }

    public void setChipBackgroundColorResource(int i) {
        ColorStateList colorStateListC;
        com.google.android.material.chip.a aVar = this.f;
        if (aVar == null || aVar.z == (colorStateListC = Da.c(aVar.f0, i))) {
            return;
        }
        aVar.z = colorStateListC;
        aVar.onStateChange(aVar.getState());
    }

    @Deprecated
    public void setChipCornerRadius(float f) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            aVar.E(f);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            aVar.E(aVar.f0.getResources().getDimension(i));
        }
    }

    public void setChipDrawable(com.google.android.material.chip.a aVar) {
        com.google.android.material.chip.a aVar2 = this.f;
        if (aVar2 != aVar) {
            if (aVar2 != null) {
                aVar2.C0 = new WeakReference<>(null);
            }
            this.f = aVar;
            aVar.E0 = false;
            aVar.C0 = new WeakReference<>(this);
            c(this.q);
        }
    }

    public void setChipEndPadding(float f) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar == null || aVar.e0 == f) {
            return;
        }
        aVar.e0 = f;
        aVar.invalidateSelf();
        aVar.y();
    }

    public void setChipEndPaddingResource(int i) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            float dimension = aVar.f0.getResources().getDimension(i);
            if (aVar.e0 != dimension) {
                aVar.e0 = dimension;
                aVar.invalidateSelf();
                aVar.y();
            }
        }
    }

    public void setChipIcon(Drawable drawable) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            aVar.F(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z2) {
        setChipIconVisible(z2);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i) {
        setChipIconVisible(i);
    }

    public void setChipIconResource(int i) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            aVar.F(C0548ni.s(aVar.f0, i));
        }
    }

    public void setChipIconSize(float f) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            aVar.G(f);
        }
    }

    public void setChipIconSizeResource(int i) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            aVar.G(aVar.f0.getResources().getDimension(i));
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            aVar.H(colorStateList);
        }
    }

    public void setChipIconTintResource(int i) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            aVar.H(Da.c(aVar.f0, i));
        }
    }

    public void setChipIconVisible(int i) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            aVar.I(aVar.f0.getResources().getBoolean(i));
        }
    }

    public void setChipMinHeight(float f) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar == null || aVar.A == f) {
            return;
        }
        aVar.A = f;
        aVar.invalidateSelf();
        aVar.y();
    }

    public void setChipMinHeightResource(int i) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            float dimension = aVar.f0.getResources().getDimension(i);
            if (aVar.A != dimension) {
                aVar.A = dimension;
                aVar.invalidateSelf();
                aVar.y();
            }
        }
    }

    public void setChipStartPadding(float f) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar == null || aVar.X == f) {
            return;
        }
        aVar.X = f;
        aVar.invalidateSelf();
        aVar.y();
    }

    public void setChipStartPaddingResource(int i) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            float dimension = aVar.f0.getResources().getDimension(i);
            if (aVar.X != dimension) {
                aVar.X = dimension;
                aVar.invalidateSelf();
                aVar.y();
            }
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            aVar.J(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            aVar.J(Da.c(aVar.f0, i));
        }
    }

    public void setChipStrokeWidth(float f) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            aVar.K(f);
        }
    }

    public void setChipStrokeWidthResource(int i) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            aVar.K(aVar.f0.getResources().getDimension(i));
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i) {
        setText(getResources().getString(i));
    }

    public void setCloseIcon(Drawable drawable) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            aVar.L(drawable);
        }
        f();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar == null || aVar.Q == charSequence) {
            return;
        }
        String str = D4.d;
        D4 d4 = C0956yv.a(Locale.getDefault()) == 1 ? D4.g : D4.f;
        InterfaceC0848vv interfaceC0848vv = d4.c;
        aVar.Q = d4.c(charSequence);
        aVar.invalidateSelf();
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z2) {
        setCloseIconVisible(z2);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i) {
        setCloseIconVisible(i);
    }

    public void setCloseIconEndPadding(float f) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            aVar.M(f);
        }
    }

    public void setCloseIconEndPaddingResource(int i) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            aVar.M(aVar.f0.getResources().getDimension(i));
        }
    }

    public void setCloseIconResource(int i) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            aVar.L(C0548ni.s(aVar.f0, i));
        }
        f();
    }

    public void setCloseIconSize(float f) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            aVar.N(f);
        }
    }

    public void setCloseIconSizeResource(int i) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            aVar.N(aVar.f0.getResources().getDimension(i));
        }
    }

    public void setCloseIconStartPadding(float f) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            aVar.O(f);
        }
    }

    public void setCloseIconStartPaddingResource(int i) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            aVar.O(aVar.f0.getResources().getDimension(i));
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            aVar.P(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            aVar.P(Da.c(aVar.f0, i));
        }
    }

    public void setCloseIconVisible(int i) {
        setCloseIconVisible(getResources().getBoolean(i));
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i3 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i, i2, i3, i4);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i3 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i, i2, i3, i4);
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            aVar.k(f);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            aVar.D0 = truncateAt;
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z2) {
        this.o = z2;
        c(this.q);
    }

    @Override // android.widget.TextView
    public void setGravity(int i) {
        if (i != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i);
        }
    }

    public void setHideMotionSpec(C0803um c0803um) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            aVar.W = c0803um;
        }
    }

    public void setHideMotionSpecResource(int i) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            aVar.W = C0803um.b(aVar.f0, i);
        }
    }

    public void setIconEndPadding(float f) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            aVar.R(f);
        }
    }

    public void setIconEndPaddingResource(int i) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            aVar.R(aVar.f0.getResources().getDimension(i));
        }
    }

    public void setIconStartPadding(float f) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            aVar.S(f);
        }
    }

    public void setIconStartPaddingResource(int i) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            aVar.S(aVar.f0.getResources().getDimension(i));
        }
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        if (this.f != null && Build.VERSION.SDK_INT >= 17) {
            super.setLayoutDirection(i);
        }
    }

    @Override // android.widget.TextView
    public void setLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(i);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(i);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i) {
        super.setMaxWidth(i);
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            aVar.F0 = i;
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(i);
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.j = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.i = onClickListener;
        f();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            aVar.T(colorStateList);
        }
        if (this.f.A0) {
            return;
        }
        h();
    }

    public void setRippleColorResource(int i) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            aVar.T(Da.c(aVar.f0, i));
            if (this.f.A0) {
                return;
            }
            h();
        }
    }

    @Override // defpackage.As
    public void setShapeAppearanceModel(C0845vs c0845vs) {
        this.f.setShapeAppearanceModel(c0845vs);
    }

    public void setShowMotionSpec(C0803um c0803um) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            aVar.V = c0803um;
        }
    }

    public void setShowMotionSpecResource(int i) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            aVar.V = C0803um.b(aVar.f0, i);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z2) {
        if (!z2) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setSingleLine(z2);
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(aVar.E0 ? null : charSequence, bufferType);
        com.google.android.material.chip.a aVar2 = this.f;
        if (aVar2 == null || TextUtils.equals(aVar2.F, charSequence)) {
            return;
        }
        aVar2.F = charSequence;
        aVar2.l0.d = true;
        aVar2.invalidateSelf();
        aVar2.y();
    }

    public void setTextAppearance(C0776tv c0776tv) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            aVar.U(c0776tv);
        }
        j();
    }

    public void setTextAppearanceResource(int i) {
        setTextAppearance(getContext(), i);
    }

    public void setTextEndPadding(float f) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar == null || aVar.b0 == f) {
            return;
        }
        aVar.b0 = f;
        aVar.invalidateSelf();
        aVar.y();
    }

    public void setTextEndPaddingResource(int i) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            float dimension = aVar.f0.getResources().getDimension(i);
            if (aVar.b0 != dimension) {
                aVar.b0 = dimension;
                aVar.invalidateSelf();
                aVar.y();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i, float f) {
        super.setTextSize(i, f);
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            float fApplyDimension = TypedValue.applyDimension(i, f, getResources().getDisplayMetrics());
            C0920xv c0920xv = aVar.l0;
            C0776tv c0776tv = c0920xv.f;
            if (c0776tv != null) {
                c0776tv.k = fApplyDimension;
                c0920xv.a.setTextSize(fApplyDimension);
                aVar.a();
            }
        }
        j();
    }

    public void setTextStartPadding(float f) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar == null || aVar.a0 == f) {
            return;
        }
        aVar.a0 = f;
        aVar.invalidateSelf();
        aVar.y();
    }

    public void setTextStartPaddingResource(int i) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            float dimension = aVar.f0.getResources().getDimension(i);
            if (aVar.a0 != dimension) {
                aVar.a0 = dimension;
                aVar.invalidateSelf();
                aVar.y();
            }
        }
    }

    public void setCloseIconVisible(boolean z2) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            aVar.Q(z2);
        }
        f();
    }

    public void setCheckedIconVisible(boolean z2) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            aVar.D(z2);
        }
    }

    public void setChipIconVisible(boolean z2) {
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            aVar.I(z2);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            aVar.U(new C0776tv(aVar.f0, i));
        }
        j();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i) {
        super.setTextAppearance(i);
        com.google.android.material.chip.a aVar = this.f;
        if (aVar != null) {
            aVar.U(new C0776tv(aVar.f0, i));
        }
        j();
    }

    public class a extends AbstractC0713s4 {
        public a() {
        }

        @Override // defpackage.AbstractC0713s4
        public final void h(Typeface typeface, boolean z) {
            Chip chip = Chip.this;
            com.google.android.material.chip.a aVar = chip.f;
            chip.setText(aVar.E0 ? aVar.F : chip.getText());
            chip.requestLayout();
            chip.invalidate();
        }

        @Override // defpackage.AbstractC0713s4
        public final void g(int i) {
        }
    }

    public void setInternalOnCheckedChangeListener(InterfaceC0337hl<Chip> interfaceC0337hl) {
    }
}
