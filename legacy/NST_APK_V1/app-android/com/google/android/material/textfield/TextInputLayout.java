package com.google.android.material.textfield;

import android.R;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.LinearInterpolator;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.arthenica.mobileffmpeg.Config;
import com.google.android.material.internal.CheckableImageButton;
import defpackage.AbstractC0421k;
import defpackage.Bw;
import defpackage.C0077ai;
import defpackage.C0120bi;
import defpackage.C0210e2;
import defpackage.C0255fb;
import defpackage.C0289g9;
import defpackage.C0325h9;
import defpackage.C0366ie;
import defpackage.C0403jh;
import defpackage.C0420jy;
import defpackage.C0457l;
import defpackage.C0494m0;
import defpackage.C0505mb;
import defpackage.C0509mf;
import defpackage.C0515ml;
import defpackage.C0548ni;
import defpackage.C0551nl;
import defpackage.C0628pq;
import defpackage.C0659ql;
import defpackage.C0776tv;
import defpackage.C0810ut;
import defpackage.C0826v9;
import defpackage.C0845vs;
import defpackage.C0854w1;
import defpackage.C0875wm;
import defpackage.C0927y2;
import defpackage.C0956yv;
import defpackage.C0992zv;
import defpackage.D4;
import defpackage.Da;
import defpackage.Dc;
import defpackage.Fc;
import defpackage.Fv;
import defpackage.Fx;
import defpackage.InterfaceC0848vv;
import defpackage.L;
import defpackage.L7;
import defpackage.La;
import defpackage.Mc;
import defpackage.P5;
import defpackage.Qk;
import defpackage.Sk;
import defpackage.Tb;
import defpackage.Uk;
import defpackage.Vi;
import defpackage.Wn;
import defpackage.Wv;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class TextInputLayout extends LinearLayout {
    public static final int[][] z0 = {new int[]{R.attr.state_pressed}, new int[0]};
    public ColorStateList A;
    public boolean B;
    public CharSequence C;
    public boolean D;
    public C0551nl E;
    public C0551nl F;
    public StateListDrawable G;
    public boolean H;
    public C0551nl I;
    public C0551nl J;
    public C0845vs K;
    public boolean L;
    public final int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public final Rect U;
    public final Rect V;
    public final RectF W;
    public Typeface a0;
    public final FrameLayout b;
    public ColorDrawable b0;
    public final C0810ut c;
    public int c0;
    public final com.google.android.material.textfield.a d;
    public final LinkedHashSet<g> d0;
    public EditText e;
    public ColorDrawable e0;
    public CharSequence f;
    public int f0;
    public int g;
    public Drawable g0;
    public int h;
    public ColorStateList h0;
    public int i;
    public ColorStateList i0;
    public int j;
    public int j0;
    public final C0077ai k;
    public int k0;
    public boolean l;
    public int l0;
    public int m;
    public ColorStateList m0;
    public boolean n;
    public int n0;
    public f o;
    public int o0;
    public C0927y2 p;
    public int p0;
    public int q;
    public int q0;
    public int r;
    public int r0;
    public CharSequence s;
    public boolean s0;
    public boolean t;
    public final C0325h9 t0;
    public C0927y2 u;
    public boolean u0;
    public ColorStateList v;
    public boolean v0;
    public int w;
    public ValueAnimator w0;
    public C0366ie x;
    public boolean x0;
    public C0366ie y;
    public boolean y0;
    public ColorStateList z;

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            CheckableImageButton checkableImageButton = TextInputLayout.this.d.h;
            checkableImageButton.performClick();
            checkableImageButton.jumpDrawablesToCurrentState();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            TextInputLayout.this.e.requestLayout();
        }
    }

    public class d implements ValueAnimator.AnimatorUpdateListener {
        public d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            TextInputLayout.this.t0.l(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public static class e extends L {
        public final TextInputLayout d;

        public e(TextInputLayout textInputLayout) {
            this.d = textInputLayout;
        }

        @Override // defpackage.L
        public final void d(View view, C0494m0 c0494m0) {
            C0927y2 c0927y2;
            CharSequence charSequence;
            View.AccessibilityDelegate accessibilityDelegate = this.a;
            AccessibilityNodeInfo accessibilityNodeInfo = c0494m0.a;
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            TextInputLayout textInputLayout = this.d;
            EditText editText = textInputLayout.getEditText();
            CharSequence text = editText != null ? editText.getText() : null;
            CharSequence hint = textInputLayout.getHint();
            CharSequence error = textInputLayout.getError();
            CharSequence placeholderText = textInputLayout.getPlaceholderText();
            int counterMaxLength = textInputLayout.getCounterMaxLength();
            CharSequence counterOverflowDescription = textInputLayout.getCounterOverflowDescription();
            boolean zIsEmpty = TextUtils.isEmpty(text);
            boolean z = !zIsEmpty;
            boolean z2 = true;
            boolean z3 = !TextUtils.isEmpty(hint);
            boolean z4 = !textInputLayout.s0;
            boolean z5 = !TextUtils.isEmpty(error);
            if (!z5 && TextUtils.isEmpty(counterOverflowDescription)) {
                z2 = false;
            }
            String string = z3 ? hint.toString() : "";
            C0810ut c0810ut = textInputLayout.c;
            C0927y2 c0927y3 = c0810ut.c;
            if (c0927y3.getVisibility() == 0) {
                int i = Build.VERSION.SDK_INT;
                if (i >= 17) {
                    accessibilityNodeInfo.setLabelFor(c0927y3);
                }
                if (i >= 22) {
                    accessibilityNodeInfo.setTraversalAfter(c0927y3);
                }
            } else if (Build.VERSION.SDK_INT >= 22) {
                accessibilityNodeInfo.setTraversalAfter(c0810ut.e);
            }
            if (z) {
                c0494m0.l(text);
            } else if (!TextUtils.isEmpty(string)) {
                c0494m0.l(string);
                if (z4 && placeholderText != null) {
                    c0494m0.l(string + ", " + ((Object) placeholderText));
                }
            } else if (placeholderText != null) {
                c0494m0.l(placeholderText);
            }
            if (!TextUtils.isEmpty(string)) {
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 26) {
                    c0494m0.k(string);
                } else {
                    if (z) {
                        string = ((Object) text) + ", " + string;
                    }
                    c0494m0.l(string);
                }
                if (i2 >= 26) {
                    accessibilityNodeInfo.setShowingHintText(zIsEmpty);
                } else {
                    c0494m0.h(4, zIsEmpty);
                }
            }
            if (text == null || text.length() != counterMaxLength) {
                counterMaxLength = -1;
            }
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 21) {
                accessibilityNodeInfo.setMaxTextLength(counterMaxLength);
            }
            if (z2) {
                if (!z5) {
                    charSequence = counterOverflowDescription;
                }
                if (i3 >= 21) {
                    charSequence = error;
                    accessibilityNodeInfo.setError(charSequence);
                }
            }
            charSequence = error;
            if (i3 >= 17 && (c0927y2 = textInputLayout.k.y) != null && i3 >= 17) {
                accessibilityNodeInfo.setLabelFor(c0927y2);
            }
            textInputLayout.d.b().n(c0494m0);
        }

        @Override // defpackage.L
        public final void e(View view, AccessibilityEvent accessibilityEvent) {
            super.e(view, accessibilityEvent);
            this.d.d.b().o(accessibilityEvent);
        }
    }

    public interface f {
    }

    public interface g {
        void a(TextInputLayout textInputLayout);
    }

    public interface h {
        void a();
    }

    public static class i extends AbstractC0421k {
        public static final Parcelable.Creator<i> CREATOR = new a();
        public CharSequence d;
        public boolean e;

        public class a implements Parcelable.ClassLoaderCreator<i> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final i createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new i(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new i[i];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new i(parcel, null);
            }
        }

        public i(Parcelable parcelable) {
            super(parcelable);
        }

        public final String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.d) + "}";
        }

        @Override // defpackage.AbstractC0421k, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            TextUtils.writeToParcel(this.d, parcel, i);
            parcel.writeInt(this.e ? 1 : 0);
        }

        public i(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.d = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.e = parcel.readInt() == 1;
        }
    }

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        super(C0659ql.a(context, attributeSet, 2130969760, 2131886946), attributeSet, 2130969760);
        this.g = -1;
        this.h = -1;
        this.i = -1;
        this.j = -1;
        this.k = new C0077ai(this);
        this.o = new Wn();
        this.U = new Rect();
        this.V = new Rect();
        this.W = new RectF();
        this.d0 = new LinkedHashSet<>();
        C0325h9 c0325h9 = new C0325h9(this);
        this.t0 = c0325h9;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.b = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        LinearInterpolator linearInterpolator = C0854w1.a;
        c0325h9.S = linearInterpolator;
        c0325h9.i(false);
        c0325h9.R = linearInterpolator;
        c0325h9.i(false);
        if (c0325h9.g != 8388659) {
            c0325h9.g = 8388659;
            c0325h9.i(false);
        }
        int[] iArr = C0628pq.C;
        Fv.a(context2, attributeSet, 2130969760, 2131886946);
        Fv.b(context2, attributeSet, iArr, 2130969760, 2131886946, 22, 20, 38, 43, 47);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, 2130969760, 2131886946);
        Wv wv = new Wv(context2, typedArrayObtainStyledAttributes);
        C0810ut c0810ut = new C0810ut(this, wv);
        this.c = c0810ut;
        this.B = typedArrayObtainStyledAttributes.getBoolean(46, true);
        setHint(typedArrayObtainStyledAttributes.getText(4));
        this.v0 = typedArrayObtainStyledAttributes.getBoolean(45, true);
        this.u0 = typedArrayObtainStyledAttributes.getBoolean(40, true);
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            setMinEms(typedArrayObtainStyledAttributes.getInt(6, -1));
        } else if (typedArrayObtainStyledAttributes.hasValue(3)) {
            setMinWidth(typedArrayObtainStyledAttributes.getDimensionPixelSize(3, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            setMaxEms(typedArrayObtainStyledAttributes.getInt(5, -1));
        } else if (typedArrayObtainStyledAttributes.hasValue(2)) {
            setMaxWidth(typedArrayObtainStyledAttributes.getDimensionPixelSize(2, -1));
        }
        this.K = new C0845vs(C0845vs.b(context2, attributeSet, 2130969760, 2131886946));
        this.M = context2.getResources().getDimensionPixelOffset(2131165927);
        this.O = typedArrayObtainStyledAttributes.getDimensionPixelOffset(9, 0);
        this.Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(16, context2.getResources().getDimensionPixelSize(2131165928));
        this.R = typedArrayObtainStyledAttributes.getDimensionPixelSize(17, context2.getResources().getDimensionPixelSize(2131165929));
        this.P = this.Q;
        float dimension = typedArrayObtainStyledAttributes.getDimension(13, -1.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(12, -1.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(10, -1.0f);
        float dimension4 = typedArrayObtainStyledAttributes.getDimension(11, -1.0f);
        C0845vs c0845vs = this.K;
        c0845vs.getClass();
        C0845vs.a aVar = new C0845vs.a(c0845vs);
        if (dimension >= 0.0f) {
            aVar.e = new C0457l(dimension);
        }
        if (dimension2 >= 0.0f) {
            aVar.f = new C0457l(dimension2);
        }
        if (dimension3 >= 0.0f) {
            aVar.g = new C0457l(dimension3);
        }
        if (dimension4 >= 0.0f) {
            aVar.h = new C0457l(dimension4);
        }
        this.K = new C0845vs(aVar);
        ColorStateList colorStateListA = C0515ml.a(context2, wv, 7);
        if (colorStateListA != null) {
            int defaultColor = colorStateListA.getDefaultColor();
            this.n0 = defaultColor;
            this.T = defaultColor;
            if (colorStateListA.isStateful()) {
                this.o0 = colorStateListA.getColorForState(new int[]{-16842910}, -1);
                this.p0 = colorStateListA.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.q0 = colorStateListA.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.p0 = this.n0;
                ColorStateList colorStateListC = Da.c(context2, 2131100340);
                this.o0 = colorStateListC.getColorForState(new int[]{-16842910}, -1);
                this.q0 = colorStateListC.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            this.T = 0;
            this.n0 = 0;
            this.o0 = 0;
            this.p0 = 0;
            this.q0 = 0;
        }
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            ColorStateList colorStateListA2 = wv.a(1);
            this.i0 = colorStateListA2;
            this.h0 = colorStateListA2;
        }
        ColorStateList colorStateListA3 = C0515ml.a(context2, wv, 14);
        this.l0 = typedArrayObtainStyledAttributes.getColor(14, 0);
        this.j0 = Da.b(context2, 2131100367);
        this.r0 = Da.b(context2, 2131100368);
        this.k0 = Da.b(context2, 2131100371);
        if (colorStateListA3 != null) {
            setBoxStrokeColorStateList(colorStateListA3);
        }
        if (typedArrayObtainStyledAttributes.hasValue(15)) {
            setBoxStrokeErrorColor(C0515ml.a(context2, wv, 15));
        }
        if (typedArrayObtainStyledAttributes.getResourceId(47, -1) != -1) {
            setHintTextAppearance(typedArrayObtainStyledAttributes.getResourceId(47, 0));
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(38, 0);
        CharSequence text = typedArrayObtainStyledAttributes.getText(33);
        int i2 = typedArrayObtainStyledAttributes.getInt(32, 1);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(34, false);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(43, 0);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(42, false);
        CharSequence text2 = typedArrayObtainStyledAttributes.getText(41);
        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(55, 0);
        CharSequence text3 = typedArrayObtainStyledAttributes.getText(54);
        boolean z3 = typedArrayObtainStyledAttributes.getBoolean(18, false);
        setCounterMaxLength(typedArrayObtainStyledAttributes.getInt(19, -1));
        this.r = typedArrayObtainStyledAttributes.getResourceId(22, 0);
        this.q = typedArrayObtainStyledAttributes.getResourceId(20, 0);
        setBoxBackgroundMode(typedArrayObtainStyledAttributes.getInt(8, 0));
        setErrorContentDescription(text);
        setErrorAccessibilityLiveRegion(i2);
        setCounterOverflowTextAppearance(this.q);
        setHelperTextTextAppearance(resourceId2);
        setErrorTextAppearance(resourceId);
        setCounterTextAppearance(this.r);
        setPlaceholderText(text3);
        setPlaceholderTextAppearance(resourceId3);
        if (typedArrayObtainStyledAttributes.hasValue(39)) {
            setErrorTextColor(wv.a(39));
        }
        if (typedArrayObtainStyledAttributes.hasValue(44)) {
            setHelperTextColor(wv.a(44));
        }
        if (typedArrayObtainStyledAttributes.hasValue(48)) {
            setHintTextColor(wv.a(48));
        }
        if (typedArrayObtainStyledAttributes.hasValue(23)) {
            setCounterTextColor(wv.a(23));
        }
        if (typedArrayObtainStyledAttributes.hasValue(21)) {
            setCounterOverflowTextColor(wv.a(21));
        }
        if (typedArrayObtainStyledAttributes.hasValue(56)) {
            setPlaceholderTextColor(wv.a(56));
        }
        com.google.android.material.textfield.a aVar2 = new com.google.android.material.textfield.a(this, wv);
        this.d = aVar2;
        boolean z4 = typedArrayObtainStyledAttributes.getBoolean(0, true);
        wv.f();
        Fx.L(this, 2);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26 && i3 >= 26) {
            Fx.k.l(this, 1);
        }
        frameLayout.addView(c0810ut);
        frameLayout.addView(aVar2);
        addView(frameLayout);
        setEnabled(z4);
        setHelperTextEnabled(z2);
        setErrorEnabled(z);
        setCounterEnabled(z3);
        setHelperText(text2);
    }

    private Drawable getEditTextBoxBackground() {
        Drawable layerDrawable;
        LayerDrawable layerDrawable2;
        EditText editText = this.e;
        if (!(editText instanceof AutoCompleteTextView) || C0505mb.B(editText)) {
            return this.E;
        }
        int iG = Vi.g(2130968829, this.e);
        int i2 = this.N;
        int[][] iArr = z0;
        if (i2 != 2) {
            if (i2 != 1) {
                return null;
            }
            C0551nl c0551nl = this.E;
            int i3 = this.T;
            int[] iArr2 = {Vi.m(iG, i3, 0.1f), i3};
            if (Build.VERSION.SDK_INT >= 21) {
                layerDrawable = new RippleDrawable(new ColorStateList(iArr, iArr2), c0551nl, c0551nl);
            } else {
                C0551nl c0551nl2 = new C0551nl(c0551nl.b.a);
                c0551nl2.l(new ColorStateList(iArr, iArr2));
                layerDrawable = new LayerDrawable(new Drawable[]{c0551nl, c0551nl2});
            }
            return layerDrawable;
        }
        Context context = getContext();
        C0551nl c0551nl3 = this.E;
        TypedValue typedValueC = Sk.c(2130968869, context, "TextInputLayout");
        int i4 = typedValueC.resourceId;
        int iB = i4 != 0 ? Da.b(context, i4) : typedValueC.data;
        C0551nl c0551nl4 = new C0551nl(c0551nl3.b.a);
        int iM = Vi.m(iG, iB, 0.1f);
        c0551nl4.l(new ColorStateList(iArr, new int[]{iM, 0}));
        if (Build.VERSION.SDK_INT >= 21) {
            c0551nl4.setTint(iB);
            ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iM, iB});
            C0551nl c0551nl5 = new C0551nl(c0551nl3.b.a);
            c0551nl5.setTint(-1);
            layerDrawable2 = new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, c0551nl4, c0551nl5), c0551nl3});
        } else {
            layerDrawable2 = new LayerDrawable(new Drawable[]{c0551nl4, c0551nl3});
        }
        return layerDrawable2;
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.G == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.G = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.G.addState(new int[0], f(false));
        }
        return this.G;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.F == null) {
            this.F = f(true);
        }
        return this.F;
    }

    public static void k(ViewGroup viewGroup, boolean z) {
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            childAt.setEnabled(z);
            if (childAt instanceof ViewGroup) {
                k((ViewGroup) childAt, z);
            }
        }
    }

    private void setEditText(EditText editText) {
        if (this.e != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (getEndIconMode() != 3) {
            boolean z = editText instanceof TextInputEditText;
        }
        this.e = editText;
        int i2 = this.g;
        if (i2 != -1) {
            setMinEms(i2);
        } else {
            setMinWidth(this.i);
        }
        int i3 = this.h;
        if (i3 != -1) {
            setMaxEms(i3);
        } else {
            setMaxWidth(this.j);
        }
        this.H = false;
        i();
        setTextInputAccessibilityDelegate(new e(this));
        Typeface typeface = this.e.getTypeface();
        C0325h9 c0325h9 = this.t0;
        c0325h9.n(typeface);
        float textSize = this.e.getTextSize();
        if (c0325h9.h != textSize) {
            c0325h9.h = textSize;
            c0325h9.i(false);
        }
        if (Build.VERSION.SDK_INT >= 21) {
            float letterSpacing = this.e.getLetterSpacing();
            if (c0325h9.Y != letterSpacing) {
                c0325h9.Y = letterSpacing;
                c0325h9.i(false);
            }
        }
        int gravity = this.e.getGravity();
        int i4 = (gravity & (-113)) | 48;
        if (c0325h9.g != i4) {
            c0325h9.g = i4;
            c0325h9.i(false);
        }
        if (c0325h9.f != gravity) {
            c0325h9.f = gravity;
            c0325h9.i(false);
        }
        this.e.addTextChangedListener(new a());
        if (this.h0 == null) {
            this.h0 = this.e.getHintTextColors();
        }
        if (this.B) {
            if (TextUtils.isEmpty(this.C)) {
                CharSequence hint = this.e.getHint();
                this.f = hint;
                setHint(hint);
                this.e.setHint((CharSequence) null);
            }
            this.D = true;
        }
        if (this.p != null) {
            n(this.e.getText());
        }
        q();
        this.k.b();
        this.c.bringToFront();
        com.google.android.material.textfield.a aVar = this.d;
        aVar.bringToFront();
        Iterator<g> it = this.d0.iterator();
        while (it.hasNext()) {
            it.next().a(this);
        }
        aVar.l();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        t(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.C)) {
            return;
        }
        this.C = charSequence;
        C0325h9 c0325h9 = this.t0;
        if (charSequence == null || !TextUtils.equals(c0325h9.A, charSequence)) {
            c0325h9.A = charSequence;
            c0325h9.B = null;
            Bitmap bitmap = c0325h9.F;
            if (bitmap != null) {
                bitmap.recycle();
                c0325h9.F = null;
            }
            c0325h9.i(false);
        }
        if (this.s0) {
            return;
        }
        j();
    }

    private void setPlaceholderTextEnabled(boolean z) {
        if (this.t == z) {
            return;
        }
        if (z) {
            C0927y2 c0927y2 = this.u;
            if (c0927y2 != null) {
                this.b.addView(c0927y2);
                this.u.setVisibility(0);
            }
        } else {
            C0927y2 c0927y3 = this.u;
            if (c0927y3 != null) {
                c0927y3.setVisibility(8);
            }
            this.u = null;
        }
        this.t = z;
    }

    public final void a(float f2) {
        C0325h9 c0325h9 = this.t0;
        if (c0325h9.b == f2) {
            return;
        }
        if (this.w0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.w0 = valueAnimator;
            valueAnimator.setInterpolator(C0875wm.d(getContext(), 2130969412, C0854w1.b));
            this.w0.setDuration(C0875wm.c(getContext(), 2130969402, 167));
            this.w0.addUpdateListener(new d());
        }
        this.w0.setFloatValues(c0325h9.b, f2);
        this.w0.start();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i2, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        FrameLayout frameLayout = this.b;
        frameLayout.addView(view, layoutParams2);
        frameLayout.setLayoutParams(layoutParams);
        s();
        setEditText((EditText) view);
    }

    public final void b() {
        int i2;
        int i3;
        C0551nl c0551nl = this.E;
        if (c0551nl == null) {
            return;
        }
        C0845vs c0845vs = c0551nl.b.a;
        C0845vs c0845vs2 = this.K;
        if (c0845vs != c0845vs2) {
            c0551nl.setShapeAppearanceModel(c0845vs2);
        }
        if (this.N == 2 && (i2 = this.P) > -1 && (i3 = this.S) != 0) {
            C0551nl c0551nl2 = this.E;
            c0551nl2.b.k = i2;
            c0551nl2.invalidateSelf();
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(i3);
            C0551nl.b bVar = c0551nl2.b;
            if (bVar.d != colorStateListValueOf) {
                bVar.d = colorStateListValueOf;
                c0551nl2.onStateChange(c0551nl2.getState());
            }
        }
        int iB = this.T;
        if (this.N == 1) {
            iB = C0826v9.b(this.T, Vi.h(getContext(), 2130968869, 0));
        }
        this.T = iB;
        this.E.l(ColorStateList.valueOf(iB));
        C0551nl c0551nl3 = this.I;
        if (c0551nl3 != null && this.J != null) {
            if (this.P > -1 && this.S != 0) {
                c0551nl3.l(this.e.isFocused() ? ColorStateList.valueOf(this.j0) : ColorStateList.valueOf(this.S));
                this.J.l(ColorStateList.valueOf(this.S));
            }
            invalidate();
        }
        r();
    }

    public final int c() {
        float fE;
        if (!this.B) {
            return 0;
        }
        int i2 = this.N;
        C0325h9 c0325h9 = this.t0;
        if (i2 == 0) {
            fE = c0325h9.e();
        } else {
            if (i2 != 2) {
                return 0;
            }
            fE = c0325h9.e() / 2.0f;
        }
        return (int) fE;
    }

    public final C0366ie d() {
        C0366ie c0366ie = new C0366ie();
        c0366ie.d = C0875wm.c(getContext(), 2130969404, 87);
        c0366ie.e = C0875wm.d(getContext(), 2130969414, C0854w1.a);
        return c0366ie;
    }

    @Override // android.view.ViewGroup, android.view.View
    @TargetApi(26)
    public final void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i2) {
        EditText editText = this.e;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i2);
            return;
        }
        if (this.f != null) {
            boolean z = this.D;
            this.D = false;
            CharSequence hint = editText.getHint();
            this.e.setHint(this.f);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i2);
                return;
            } finally {
                this.e.setHint(hint);
                this.D = z;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i2);
        onProvideAutofillVirtualStructure(viewStructure, i2);
        FrameLayout frameLayout = this.b;
        viewStructure.setChildCount(frameLayout.getChildCount());
        for (int i3 = 0; i3 < frameLayout.getChildCount(); i3++) {
            View childAt = frameLayout.getChildAt(i3);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i3);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i2);
            if (childAt == this.e) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        this.y0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.y0 = false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        C0551nl c0551nl;
        int i2;
        super.draw(canvas);
        boolean z = this.B;
        C0325h9 c0325h9 = this.t0;
        if (z) {
            c0325h9.getClass();
            int iSave = canvas.save();
            if (c0325h9.B != null) {
                RectF rectF = c0325h9.e;
                if (rectF.width() > 0.0f && rectF.height() > 0.0f) {
                    TextPaint textPaint = c0325h9.P;
                    textPaint.setTextSize(c0325h9.I);
                    float f2 = c0325h9.p;
                    float f3 = c0325h9.q;
                    boolean z2 = c0325h9.E && c0325h9.F != null;
                    float f4 = c0325h9.H;
                    if (f4 != 1.0f) {
                        canvas.scale(f4, f4, f2, f3);
                    }
                    if (z2) {
                        canvas.drawBitmap(c0325h9.F, f2, f3, c0325h9.G);
                        canvas.restoreToCount(iSave);
                    } else {
                        if (c0325h9.f0 <= 1 || c0325h9.C || c0325h9.E) {
                            canvas.translate(f2, f3);
                            c0325h9.a0.draw(canvas);
                        } else {
                            float lineStart = c0325h9.p - c0325h9.a0.getLineStart(0);
                            int alpha = textPaint.getAlpha();
                            canvas.translate(lineStart, f3);
                            float f5 = alpha;
                            textPaint.setAlpha((int) (c0325h9.d0 * f5));
                            int i3 = Build.VERSION.SDK_INT;
                            if (i3 >= 31) {
                                float f6 = c0325h9.J;
                                float f7 = c0325h9.K;
                                float f8 = c0325h9.L;
                                int i4 = c0325h9.M;
                                textPaint.setShadowLayer(f6, f7, f8, C0826v9.d(i4, (textPaint.getAlpha() * Color.alpha(i4)) / Config.RETURN_CODE_CANCEL));
                            }
                            c0325h9.a0.draw(canvas);
                            textPaint.setAlpha((int) (c0325h9.c0 * f5));
                            if (i3 >= 31) {
                                float f9 = c0325h9.J;
                                float f10 = c0325h9.K;
                                float f11 = c0325h9.L;
                                int i5 = c0325h9.M;
                                textPaint.setShadowLayer(f9, f10, f11, C0826v9.d(i5, (Color.alpha(i5) * textPaint.getAlpha()) / Config.RETURN_CODE_CANCEL));
                            }
                            int lineBaseline = c0325h9.a0.getLineBaseline(0);
                            CharSequence charSequence = c0325h9.e0;
                            float f12 = lineBaseline;
                            canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f12, textPaint);
                            if (i3 >= 31) {
                                textPaint.setShadowLayer(c0325h9.J, c0325h9.K, c0325h9.L, c0325h9.M);
                            }
                            String strTrim = c0325h9.e0.toString().trim();
                            if (strTrim.endsWith("…")) {
                                i2 = 0;
                                strTrim = strTrim.substring(0, strTrim.length() - 1);
                            } else {
                                i2 = 0;
                            }
                            String str = strTrim;
                            textPaint.setAlpha(alpha);
                            canvas.drawText(str, 0, Math.min(c0325h9.a0.getLineEnd(i2), str.length()), 0.0f, f12, (Paint) textPaint);
                        }
                        canvas.restoreToCount(iSave);
                    }
                }
            }
        }
        if (this.J == null || (c0551nl = this.I) == null) {
            return;
        }
        c0551nl.draw(canvas);
        if (this.e.isFocused()) {
            Rect bounds = this.J.getBounds();
            Rect bounds2 = this.I.getBounds();
            float f13 = c0325h9.b;
            int iCenterX = bounds2.centerX();
            bounds.left = C0854w1.c(iCenterX, bounds2.left, f13);
            bounds.right = C0854w1.c(iCenterX, bounds2.right, f13);
            this.J.draw(canvas);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002f  */
    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        boolean z;
        ColorStateList colorStateList;
        if (this.x0) {
            return;
        }
        this.x0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        C0325h9 c0325h9 = this.t0;
        if (c0325h9 != null) {
            c0325h9.N = drawableState;
            ColorStateList colorStateList2 = c0325h9.k;
            if ((colorStateList2 == null || !colorStateList2.isStateful()) && ((colorStateList = c0325h9.j) == null || !colorStateList.isStateful())) {
                z = false;
            } else {
                c0325h9.i(false);
                z = true;
            }
        } else {
            z = false;
        }
        if (this.e != null) {
            t(Fx.t(this) && isEnabled(), false);
        }
        q();
        w();
        if (z) {
            invalidate();
        }
        this.x0 = false;
    }

    public final boolean e() {
        return this.B && !TextUtils.isEmpty(this.C) && (this.E instanceof C0255fb);
    }

    public final C0551nl f(boolean z) {
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(2131165903);
        float f2 = z ? dimensionPixelOffset : 0.0f;
        EditText editText = this.e;
        float popupElevation = editText instanceof Uk ? ((Uk) editText).getPopupElevation() : getResources().getDimensionPixelOffset(2131165510);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(2131165840);
        C0845vs.a aVar = new C0845vs.a();
        aVar.e = new C0457l(f2);
        aVar.f = new C0457l(f2);
        aVar.h = new C0457l(dimensionPixelOffset);
        aVar.g = new C0457l(dimensionPixelOffset);
        C0845vs c0845vs = new C0845vs(aVar);
        Context context = getContext();
        Paint paint = C0551nl.x;
        TypedValue typedValueC = Sk.c(2130968869, context, C0551nl.class.getSimpleName());
        int i2 = typedValueC.resourceId;
        int iB = i2 != 0 ? Da.b(context, i2) : typedValueC.data;
        C0551nl c0551nl = new C0551nl();
        c0551nl.j(context);
        c0551nl.l(ColorStateList.valueOf(iB));
        c0551nl.k(popupElevation);
        c0551nl.setShapeAppearanceModel(c0845vs);
        C0551nl.b bVar = c0551nl.b;
        if (bVar.h == null) {
            bVar.h = new Rect();
        }
        c0551nl.b.h.set(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        c0551nl.invalidateSelf();
        return c0551nl;
    }

    public final int g(int i2, boolean z) {
        int compoundPaddingLeft = this.e.getCompoundPaddingLeft() + i2;
        return (getPrefixText() == null || z) ? compoundPaddingLeft : (compoundPaddingLeft - getPrefixTextView().getMeasuredWidth()) + getPrefixTextView().getPaddingLeft();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.e;
        if (editText == null) {
            return super.getBaseline();
        }
        return c() + getPaddingTop() + editText.getBaseline();
    }

    public C0551nl getBoxBackground() {
        int i2 = this.N;
        if (i2 == 1 || i2 == 2) {
            return this.E;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.T;
    }

    public int getBoxBackgroundMode() {
        return this.N;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.O;
    }

    public float getBoxCornerRadiusBottomEnd() {
        boolean zA = C0420jy.a(this);
        RectF rectF = this.W;
        return zA ? this.K.h.a(rectF) : this.K.g.a(rectF);
    }

    public float getBoxCornerRadiusBottomStart() {
        boolean zA = C0420jy.a(this);
        RectF rectF = this.W;
        return zA ? this.K.g.a(rectF) : this.K.h.a(rectF);
    }

    public float getBoxCornerRadiusTopEnd() {
        boolean zA = C0420jy.a(this);
        RectF rectF = this.W;
        return zA ? this.K.e.a(rectF) : this.K.f.a(rectF);
    }

    public float getBoxCornerRadiusTopStart() {
        boolean zA = C0420jy.a(this);
        RectF rectF = this.W;
        return zA ? this.K.f.a(rectF) : this.K.e.a(rectF);
    }

    public int getBoxStrokeColor() {
        return this.l0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.m0;
    }

    public int getBoxStrokeWidth() {
        return this.Q;
    }

    public int getBoxStrokeWidthFocused() {
        return this.R;
    }

    public int getCounterMaxLength() {
        return this.m;
    }

    public CharSequence getCounterOverflowDescription() {
        C0927y2 c0927y2;
        if (this.l && this.n && (c0927y2 = this.p) != null) {
            return c0927y2.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.A;
    }

    public ColorStateList getCounterTextColor() {
        return this.z;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.h0;
    }

    public EditText getEditText() {
        return this.e;
    }

    public CharSequence getEndIconContentDescription() {
        return this.d.h.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.d.h.getDrawable();
    }

    public int getEndIconMinSize() {
        return this.d.n;
    }

    public int getEndIconMode() {
        return this.d.j;
    }

    public ImageView.ScaleType getEndIconScaleType() {
        return this.d.o;
    }

    public CheckableImageButton getEndIconView() {
        return this.d.h;
    }

    public CharSequence getError() {
        C0077ai c0077ai = this.k;
        if (c0077ai.q) {
            return c0077ai.p;
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.k.t;
    }

    public CharSequence getErrorContentDescription() {
        return this.k.s;
    }

    public int getErrorCurrentTextColors() {
        C0927y2 c0927y2 = this.k.r;
        if (c0927y2 != null) {
            return c0927y2.getCurrentTextColor();
        }
        return -1;
    }

    public Drawable getErrorIconDrawable() {
        return this.d.d.getDrawable();
    }

    public CharSequence getHelperText() {
        C0077ai c0077ai = this.k;
        if (c0077ai.x) {
            return c0077ai.w;
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        C0927y2 c0927y2 = this.k.y;
        if (c0927y2 != null) {
            return c0927y2.getCurrentTextColor();
        }
        return -1;
    }

    public CharSequence getHint() {
        if (this.B) {
            return this.C;
        }
        return null;
    }

    public final float getHintCollapsedTextHeight() {
        return this.t0.e();
    }

    public final int getHintCurrentCollapsedTextColor() {
        C0325h9 c0325h9 = this.t0;
        return c0325h9.f(c0325h9.k);
    }

    public ColorStateList getHintTextColor() {
        return this.i0;
    }

    public f getLengthCounter() {
        return this.o;
    }

    public int getMaxEms() {
        return this.h;
    }

    public int getMaxWidth() {
        return this.j;
    }

    public int getMinEms() {
        return this.g;
    }

    public int getMinWidth() {
        return this.i;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.d.h.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.d.h.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.t) {
            return this.s;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.w;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.v;
    }

    public CharSequence getPrefixText() {
        return this.c.d;
    }

    public ColorStateList getPrefixTextColor() {
        return this.c.c.getTextColors();
    }

    public TextView getPrefixTextView() {
        return this.c.c;
    }

    public C0845vs getShapeAppearanceModel() {
        return this.K;
    }

    public CharSequence getStartIconContentDescription() {
        return this.c.e.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.c.e.getDrawable();
    }

    public int getStartIconMinSize() {
        return this.c.h;
    }

    public ImageView.ScaleType getStartIconScaleType() {
        return this.c.i;
    }

    public CharSequence getSuffixText() {
        return this.d.q;
    }

    public ColorStateList getSuffixTextColor() {
        return this.d.r.getTextColors();
    }

    public TextView getSuffixTextView() {
        return this.d.r;
    }

    public Typeface getTypeface() {
        return this.a0;
    }

    public final int h(int i2, boolean z) {
        int compoundPaddingRight = i2 - this.e.getCompoundPaddingRight();
        return (getPrefixText() == null || !z) ? compoundPaddingRight : compoundPaddingRight + (getPrefixTextView().getMeasuredWidth() - getPrefixTextView().getPaddingRight());
    }

    public final void i() {
        int i2 = this.N;
        if (i2 == 0) {
            this.E = null;
            this.I = null;
            this.J = null;
        } else if (i2 == 1) {
            this.E = new C0551nl(this.K);
            this.I = new C0551nl();
            this.J = new C0551nl();
        } else {
            if (i2 != 2) {
                throw new IllegalArgumentException(P5.m(new StringBuilder(), this.N, " is illegal; only @BoxBackgroundMode constants are supported."));
            }
            if (!this.B || (this.E instanceof C0255fb)) {
                this.E = new C0551nl(this.K);
            } else {
                C0845vs c0845vs = this.K;
                int i3 = C0255fb.z;
                if (c0845vs == null) {
                    c0845vs = new C0845vs();
                }
                C0255fb.a aVar = new C0255fb.a(c0845vs, new RectF());
                this.E = Build.VERSION.SDK_INT >= 18 ? new C0255fb.c(aVar) : new C0255fb.b(aVar);
            }
            this.I = null;
            this.J = null;
        }
        r();
        w();
        if (this.N == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                this.O = getResources().getDimensionPixelSize(2131165734);
            } else if (C0515ml.d(getContext())) {
                this.O = getResources().getDimensionPixelSize(2131165733);
            }
        }
        if (this.e != null && this.N == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                EditText editText = this.e;
                Fx.N(editText, Fx.p(editText), getResources().getDimensionPixelSize(2131165732), Fx.o(this.e), getResources().getDimensionPixelSize(2131165731));
            } else if (C0515ml.d(getContext())) {
                EditText editText2 = this.e;
                Fx.N(editText2, Fx.p(editText2), getResources().getDimensionPixelSize(2131165730), Fx.o(this.e), getResources().getDimensionPixelSize(2131165729));
            }
        }
        if (this.N != 0) {
            s();
        }
        EditText editText3 = this.e;
        if (editText3 instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText3;
            if (Build.VERSION.SDK_INT < 21 || autoCompleteTextView.getDropDownBackground() != null) {
                return;
            }
            int i4 = this.N;
            if (i4 == 2) {
                autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
            } else if (i4 == 1) {
                autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x008d  */
    public final void j() {
        float f2;
        float f3;
        float f4;
        RectF rectF;
        float f5;
        int i2;
        int i3;
        if (e()) {
            int width = this.e.getWidth();
            int gravity = this.e.getGravity();
            C0325h9 c0325h9 = this.t0;
            boolean zB = c0325h9.b(c0325h9.A);
            c0325h9.C = zB;
            Rect rect = c0325h9.d;
            if (gravity != 17 && (gravity & 7) != 1) {
                if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5) {
                    if (zB) {
                        i3 = rect.left;
                        f4 = i3;
                    } else {
                        f2 = rect.right;
                        f3 = c0325h9.b0;
                    }
                } else if (zB) {
                    f2 = rect.right;
                    f3 = c0325h9.b0;
                } else {
                    i3 = rect.left;
                    f4 = i3;
                }
                float fMax = Math.max(f4, rect.left);
                rectF = this.W;
                rectF.left = fMax;
                rectF.top = rect.top;
                if (gravity != 17 || (gravity & 7) == 1) {
                    f5 = (width / 2.0f) + (c0325h9.b0 / 2.0f);
                } else if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5) {
                    if (c0325h9.C) {
                        f5 = fMax + c0325h9.b0;
                    } else {
                        i2 = rect.right;
                        f5 = i2;
                    }
                } else if (c0325h9.C) {
                    i2 = rect.right;
                    f5 = i2;
                } else {
                    f5 = c0325h9.b0 + fMax;
                }
                rectF.right = Math.min(f5, rect.right);
                rectF.bottom = c0325h9.e() + rect.top;
                if (rectF.width() > 0.0f || rectF.height() <= 0.0f) {
                }
                float f6 = rectF.left;
                float f7 = this.M;
                rectF.left = f6 - f7;
                rectF.right += f7;
                rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.P);
                C0255fb c0255fb = (C0255fb) this.E;
                c0255fb.getClass();
                c0255fb.r(rectF.left, rectF.top, rectF.right, rectF.bottom);
                return;
            }
            f2 = width / 2.0f;
            f3 = c0325h9.b0 / 2.0f;
            f4 = f2 - f3;
            float fMax2 = Math.max(f4, rect.left);
            rectF = this.W;
            rectF.left = fMax2;
            rectF.top = rect.top;
            if (gravity != 17) {
                f5 = (width / 2.0f) + (c0325h9.b0 / 2.0f);
            } else {
                f5 = (width / 2.0f) + (c0325h9.b0 / 2.0f);
            }
            rectF.right = Math.min(f5, rect.right);
            rectF.bottom = c0325h9.e() + rect.top;
            if (rectF.width() > 0.0f) {
            }
        }
    }

    public final void l(TextView textView, int i2) {
        try {
            C0992zv.g(textView, i2);
            if (Build.VERSION.SDK_INT < 23 || textView.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        C0992zv.g(textView, 2131886524);
        textView.setTextColor(Da.b(getContext(), 2131099726));
    }

    public final boolean m() {
        C0077ai c0077ai = this.k;
        return (c0077ai.o != 1 || c0077ai.r == null || TextUtils.isEmpty(c0077ai.p)) ? false : true;
    }

    public final void n(Editable editable) {
        ((Wn) this.o).getClass();
        int length = editable != null ? editable.length() : 0;
        boolean z = this.n;
        int i2 = this.m;
        String string = null;
        if (i2 == -1) {
            this.p.setText(String.valueOf(length));
            this.p.setContentDescription(null);
            this.n = false;
        } else {
            this.n = length > i2;
            Context context = getContext();
            this.p.setContentDescription(context.getString(this.n ? 2131820714 : 2131820713, Integer.valueOf(length), Integer.valueOf(this.m)));
            if (z != this.n) {
                o();
            }
            String str = D4.d;
            D4 d4 = C0956yv.a(Locale.getDefault()) == 1 ? D4.g : D4.f;
            C0927y2 c0927y2 = this.p;
            String string2 = getContext().getString(2131820715, Integer.valueOf(length), Integer.valueOf(this.m));
            if (string2 == null) {
                d4.getClass();
            } else {
                InterfaceC0848vv interfaceC0848vv = d4.c;
                string = d4.c(string2).toString();
            }
            c0927y2.setText(string);
        }
        if (this.e == null || z == this.n) {
            return;
        }
        t(false, false);
        w();
        q();
    }

    public final void o() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        C0927y2 c0927y2 = this.p;
        if (c0927y2 != null) {
            l(c0927y2, this.n ? this.q : this.r);
            if (!this.n && (colorStateList2 = this.z) != null) {
                this.p.setTextColor(colorStateList2);
            }
            if (!this.n || (colorStateList = this.A) == null) {
                return;
            }
            this.p.setTextColor(colorStateList);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.t0.h(configuration);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        EditText editText = this.e;
        if (editText != null) {
            Rect rect = this.U;
            Tb.a(this, editText, rect);
            C0551nl c0551nl = this.I;
            if (c0551nl != null) {
                int i6 = rect.bottom;
                c0551nl.setBounds(rect.left, i6 - this.Q, rect.right, i6);
            }
            C0551nl c0551nl2 = this.J;
            if (c0551nl2 != null) {
                int i7 = rect.bottom;
                c0551nl2.setBounds(rect.left, i7 - this.R, rect.right, i7);
            }
            if (this.B) {
                float textSize = this.e.getTextSize();
                C0325h9 c0325h9 = this.t0;
                if (c0325h9.h != textSize) {
                    c0325h9.h = textSize;
                    c0325h9.i(false);
                }
                int gravity = this.e.getGravity();
                int i8 = (gravity & (-113)) | 48;
                if (c0325h9.g != i8) {
                    c0325h9.g = i8;
                    c0325h9.i(false);
                }
                if (c0325h9.f != gravity) {
                    c0325h9.f = gravity;
                    c0325h9.i(false);
                }
                if (this.e == null) {
                    throw new IllegalStateException();
                }
                boolean zA = C0420jy.a(this);
                int i9 = rect.bottom;
                Rect rect2 = this.V;
                rect2.bottom = i9;
                int i10 = this.N;
                if (i10 == 1) {
                    rect2.left = g(rect.left, zA);
                    rect2.top = rect.top + this.O;
                    rect2.right = h(rect.right, zA);
                } else if (i10 != 2) {
                    rect2.left = g(rect.left, zA);
                    rect2.top = getPaddingTop();
                    rect2.right = h(rect.right, zA);
                } else {
                    rect2.left = this.e.getPaddingLeft() + rect.left;
                    rect2.top = rect.top - c();
                    rect2.right = rect.right - this.e.getPaddingRight();
                }
                int i11 = rect2.left;
                int i12 = rect2.top;
                int i13 = rect2.right;
                int i14 = rect2.bottom;
                Rect rect3 = c0325h9.d;
                if (rect3.left != i11 || rect3.top != i12 || rect3.right != i13 || rect3.bottom != i14) {
                    rect3.set(i11, i12, i13, i14);
                    c0325h9.O = true;
                }
                if (this.e == null) {
                    throw new IllegalStateException();
                }
                TextPaint textPaint = c0325h9.Q;
                textPaint.setTextSize(c0325h9.h);
                textPaint.setTypeface(c0325h9.u);
                int i15 = Build.VERSION.SDK_INT;
                if (i15 >= 21) {
                    textPaint.setLetterSpacing(c0325h9.Y);
                }
                float f2 = -textPaint.ascent();
                rect2.left = this.e.getCompoundPaddingLeft() + rect.left;
                rect2.top = (this.N != 1 || (i15 >= 16 && this.e.getMinLines() > 1)) ? rect.top + this.e.getCompoundPaddingTop() : (int) (rect.centerY() - (f2 / 2.0f));
                rect2.right = rect.right - this.e.getCompoundPaddingRight();
                int compoundPaddingBottom = (this.N != 1 || (i15 >= 16 && this.e.getMinLines() > 1)) ? rect.bottom - this.e.getCompoundPaddingBottom() : (int) (rect2.top + f2);
                rect2.bottom = compoundPaddingBottom;
                int i16 = rect2.left;
                int i17 = rect2.top;
                int i18 = rect2.right;
                Rect rect4 = c0325h9.c;
                if (rect4.left != i16 || rect4.top != i17 || rect4.right != i18 || rect4.bottom != compoundPaddingBottom) {
                    rect4.set(i16, i17, i18, compoundPaddingBottom);
                    c0325h9.O = true;
                }
                c0325h9.i(false);
                if (!e() || this.s0) {
                    return;
                }
                j();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        EditText editText;
        int iMax;
        super.onMeasure(i2, i3);
        EditText editText2 = this.e;
        com.google.android.material.textfield.a aVar = this.d;
        boolean z = false;
        if (editText2 != null && this.e.getMeasuredHeight() < (iMax = Math.max(aVar.getMeasuredHeight(), this.c.getMeasuredHeight()))) {
            this.e.setMinimumHeight(iMax);
            z = true;
        }
        boolean zP = p();
        if (z || zP) {
            this.e.post(new c());
        }
        if (this.u != null && (editText = this.e) != null) {
            this.u.setGravity(editText.getGravity());
            this.u.setPadding(this.e.getCompoundPaddingLeft(), this.e.getCompoundPaddingTop(), this.e.getCompoundPaddingRight(), this.e.getCompoundPaddingBottom());
        }
        aVar.l();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof i)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        i iVar = (i) parcelable;
        super.onRestoreInstanceState(iVar.b);
        setError(iVar.d);
        if (iVar.e) {
            post(new b());
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onRtlPropertiesChanged(int i2) {
        super.onRtlPropertiesChanged(i2);
        boolean z = i2 == 1;
        if (z != this.L) {
            La la = this.K.e;
            RectF rectF = this.W;
            float fA = la.a(rectF);
            float fA2 = this.K.f.a(rectF);
            float fA3 = this.K.h.a(rectF);
            float fA4 = this.K.g.a(rectF);
            C0845vs c0845vs = this.K;
            C0548ni c0548ni = c0845vs.a;
            C0548ni c0548ni2 = c0845vs.b;
            C0548ni c0548ni3 = c0845vs.d;
            C0548ni c0548ni4 = c0845vs.c;
            C0845vs.a aVar = new C0845vs.a();
            aVar.a = c0548ni2;
            float fA5 = C0845vs.a.a(c0548ni2);
            if (fA5 != -1.0f) {
                aVar.e = new C0457l(fA5);
            }
            aVar.b = c0548ni;
            float fA6 = C0845vs.a.a(c0548ni);
            if (fA6 != -1.0f) {
                aVar.f = new C0457l(fA6);
            }
            aVar.d = c0548ni4;
            float fA7 = C0845vs.a.a(c0548ni4);
            if (fA7 != -1.0f) {
                aVar.h = new C0457l(fA7);
            }
            aVar.c = c0548ni3;
            float fA8 = C0845vs.a.a(c0548ni3);
            if (fA8 != -1.0f) {
                aVar.g = new C0457l(fA8);
            }
            aVar.e = new C0457l(fA2);
            aVar.f = new C0457l(fA);
            aVar.h = new C0457l(fA4);
            aVar.g = new C0457l(fA3);
            C0845vs c0845vs2 = new C0845vs(aVar);
            this.L = z;
            setShapeAppearanceModel(c0845vs2);
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        i iVar = new i(super.onSaveInstanceState());
        if (m()) {
            iVar.d = getError();
        }
        com.google.android.material.textfield.a aVar = this.d;
        iVar.e = aVar.j != 0 && aVar.h.e;
        return iVar;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0063  */
    /* JADX WARN: Code duplicated, block: B:25:0x0078  */
    public final boolean p() {
        boolean z;
        if (this.e == null) {
            return false;
        }
        CheckableImageButton checkableImageButton = null;
        boolean z2 = true;
        if (getStartIconDrawable() != null || (getPrefixText() != null && getPrefixTextView().getVisibility() == 0)) {
            C0810ut c0810ut = this.c;
            if (c0810ut.getMeasuredWidth() > 0) {
                int measuredWidth = c0810ut.getMeasuredWidth() - this.e.getPaddingLeft();
                if (this.b0 == null || this.c0 != measuredWidth) {
                    ColorDrawable colorDrawable = new ColorDrawable();
                    this.b0 = colorDrawable;
                    this.c0 = measuredWidth;
                    colorDrawable.setBounds(0, 0, measuredWidth, 1);
                }
                Drawable[] drawableArrA = C0992zv.a(this.e);
                Drawable drawable = drawableArrA[0];
                ColorDrawable colorDrawable2 = this.b0;
                if (drawable != colorDrawable2) {
                    C0992zv.c(this.e, colorDrawable2, drawableArrA[1], drawableArrA[2], drawableArrA[3]);
                    z = true;
                } else {
                    z = false;
                }
            } else if (this.b0 != null) {
                Drawable[] drawableArrA2 = C0992zv.a(this.e);
                C0992zv.c(this.e, null, drawableArrA2[1], drawableArrA2[2], drawableArrA2[3]);
                this.b0 = null;
                z = true;
            } else {
                z = false;
            }
        } else if (this.b0 != null) {
            Drawable[] drawableArrA3 = C0992zv.a(this.e);
            C0992zv.c(this.e, null, drawableArrA3[1], drawableArrA3[2], drawableArrA3[3]);
            this.b0 = null;
            z = true;
        } else {
            z = false;
        }
        com.google.android.material.textfield.a aVar = this.d;
        if ((aVar.d() || ((aVar.j != 0 && aVar.c()) || aVar.q != null)) && aVar.getMeasuredWidth() > 0) {
            int measuredWidth2 = aVar.r.getMeasuredWidth() - this.e.getPaddingRight();
            if (aVar.d()) {
                checkableImageButton = aVar.d;
            } else if (aVar.j != 0 && aVar.c()) {
                checkableImageButton = aVar.h;
            }
            if (checkableImageButton != null) {
                int measuredWidth3 = checkableImageButton.getMeasuredWidth() + measuredWidth2;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams();
                measuredWidth2 = (Build.VERSION.SDK_INT >= 17 ? Qk.a.c(marginLayoutParams) : marginLayoutParams.leftMargin) + measuredWidth3;
            }
            Drawable[] drawableArrA4 = C0992zv.a(this.e);
            ColorDrawable colorDrawable3 = this.e0;
            if (colorDrawable3 == null || this.f0 == measuredWidth2) {
                if (colorDrawable3 == null) {
                    ColorDrawable colorDrawable4 = new ColorDrawable();
                    this.e0 = colorDrawable4;
                    this.f0 = measuredWidth2;
                    colorDrawable4.setBounds(0, 0, measuredWidth2, 1);
                }
                Drawable drawable2 = drawableArrA4[2];
                ColorDrawable colorDrawable5 = this.e0;
                if (drawable2 != colorDrawable5) {
                    this.g0 = drawable2;
                    C0992zv.c(this.e, drawableArrA4[0], drawableArrA4[1], colorDrawable5, drawableArrA4[3]);
                } else {
                    z2 = z;
                }
            } else {
                this.f0 = measuredWidth2;
                colorDrawable3.setBounds(0, 0, measuredWidth2, 1);
                C0992zv.c(this.e, drawableArrA4[0], drawableArrA4[1], this.e0, drawableArrA4[3]);
            }
        } else {
            if (this.e0 == null) {
                return z;
            }
            Drawable[] drawableArrA5 = C0992zv.a(this.e);
            if (drawableArrA5[2] == this.e0) {
                C0992zv.c(this.e, drawableArrA5[0], drawableArrA5[1], this.g0, drawableArrA5[3]);
            } else {
                z2 = z;
            }
            this.e0 = null;
        }
        return z2;
    }

    public final void q() {
        Drawable background;
        C0927y2 c0927y2;
        EditText editText = this.e;
        if (editText == null || this.N != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        if (Fc.a(background)) {
            background = background.mutate();
        }
        if (m()) {
            background.setColorFilter(C0210e2.c(getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
        } else if (this.n && (c0927y2 = this.p) != null) {
            background.setColorFilter(C0210e2.c(c0927y2.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            Dc.a(background);
            this.e.refreshDrawableState();
        }
    }

    public final void r() {
        EditText editText = this.e;
        if (editText == null || this.E == null) {
            return;
        }
        if ((this.H || editText.getBackground() == null) && this.N != 0) {
            Fx.J(this.e, getEditTextBoxBackground());
            this.H = true;
        }
    }

    public final void s() {
        if (this.N != 1) {
            FrameLayout frameLayout = this.b;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
            int iC = c();
            if (iC != layoutParams.topMargin) {
                layoutParams.topMargin = iC;
                frameLayout.requestLayout();
            }
        }
    }

    public void setBoxBackgroundColor(int i2) {
        if (this.T != i2) {
            this.T = i2;
            this.n0 = i2;
            this.p0 = i2;
            this.q0 = i2;
            b();
        }
    }

    public void setBoxBackgroundColorResource(int i2) {
        setBoxBackgroundColor(Da.b(getContext(), i2));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.n0 = defaultColor;
        this.T = defaultColor;
        this.o0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.p0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.q0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        b();
    }

    public void setBoxBackgroundMode(int i2) {
        if (i2 == this.N) {
            return;
        }
        this.N = i2;
        if (this.e != null) {
            i();
        }
    }

    public void setBoxCollapsedPaddingTop(int i2) {
        this.O = i2;
    }

    public void setBoxCornerFamily(int i2) {
        C0845vs c0845vs = this.K;
        c0845vs.getClass();
        C0845vs.a aVar = new C0845vs.a(c0845vs);
        La la = this.K.e;
        C0548ni c0548niM = C0509mf.m(i2);
        aVar.a = c0548niM;
        float fA = C0845vs.a.a(c0548niM);
        if (fA != -1.0f) {
            aVar.e = new C0457l(fA);
        }
        aVar.e = la;
        La la2 = this.K.f;
        C0548ni c0548niM2 = C0509mf.m(i2);
        aVar.b = c0548niM2;
        float fA2 = C0845vs.a.a(c0548niM2);
        if (fA2 != -1.0f) {
            aVar.f = new C0457l(fA2);
        }
        aVar.f = la2;
        La la3 = this.K.h;
        C0548ni c0548niM3 = C0509mf.m(i2);
        aVar.d = c0548niM3;
        float fA3 = C0845vs.a.a(c0548niM3);
        if (fA3 != -1.0f) {
            aVar.h = new C0457l(fA3);
        }
        aVar.h = la3;
        La la4 = this.K.g;
        C0548ni c0548niM4 = C0509mf.m(i2);
        aVar.c = c0548niM4;
        float fA4 = C0845vs.a.a(c0548niM4);
        if (fA4 != -1.0f) {
            aVar.g = new C0457l(fA4);
        }
        aVar.g = la4;
        this.K = new C0845vs(aVar);
        b();
    }

    public void setBoxStrokeColor(int i2) {
        if (this.l0 != i2) {
            this.l0 = i2;
            w();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.j0 = colorStateList.getDefaultColor();
            this.r0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.k0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.l0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.l0 != colorStateList.getDefaultColor()) {
            this.l0 = colorStateList.getDefaultColor();
        }
        w();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.m0 != colorStateList) {
            this.m0 = colorStateList;
            w();
        }
    }

    public void setBoxStrokeWidth(int i2) {
        this.Q = i2;
        w();
    }

    public void setBoxStrokeWidthFocused(int i2) {
        this.R = i2;
        w();
    }

    public void setBoxStrokeWidthFocusedResource(int i2) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i2));
    }

    public void setBoxStrokeWidthResource(int i2) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i2));
    }

    public void setCounterEnabled(boolean z) {
        if (this.l != z) {
            C0077ai c0077ai = this.k;
            if (z) {
                C0927y2 c0927y2 = new C0927y2(getContext(), null);
                this.p = c0927y2;
                c0927y2.setId(2131296894);
                Typeface typeface = this.a0;
                if (typeface != null) {
                    this.p.setTypeface(typeface);
                }
                this.p.setMaxLines(1);
                c0077ai.a(this.p, 2);
                Qk.a((ViewGroup.MarginLayoutParams) this.p.getLayoutParams(), getResources().getDimensionPixelOffset(2131165930));
                o();
                if (this.p != null) {
                    EditText editText = this.e;
                    n(editText != null ? editText.getText() : null);
                }
            } else {
                c0077ai.g(this.p, 2);
                this.p = null;
            }
            this.l = z;
        }
    }

    public void setCounterMaxLength(int i2) {
        if (this.m != i2) {
            if (i2 > 0) {
                this.m = i2;
            } else {
                this.m = -1;
            }
            if (!this.l || this.p == null) {
                return;
            }
            EditText editText = this.e;
            n(editText == null ? null : editText.getText());
        }
    }

    public void setCounterOverflowTextAppearance(int i2) {
        if (this.q != i2) {
            this.q = i2;
            o();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.A != colorStateList) {
            this.A = colorStateList;
            o();
        }
    }

    public void setCounterTextAppearance(int i2) {
        if (this.r != i2) {
            this.r = i2;
            o();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.z != colorStateList) {
            this.z = colorStateList;
            o();
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.h0 = colorStateList;
        this.i0 = colorStateList;
        if (this.e != null) {
            t(false, false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        k(this, z);
        super.setEnabled(z);
    }

    public void setEndIconActivated(boolean z) {
        this.d.h.setActivated(z);
    }

    public void setEndIconCheckable(boolean z) {
        this.d.h.setCheckable(z);
    }

    public void setEndIconContentDescription(int i2) {
        com.google.android.material.textfield.a aVar = this.d;
        CharSequence text = i2 != 0 ? aVar.getResources().getText(i2) : null;
        CheckableImageButton checkableImageButton = aVar.h;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
    }

    public void setEndIconDrawable(int i2) {
        com.google.android.material.textfield.a aVar = this.d;
        Drawable drawableS = i2 != 0 ? C0548ni.s(aVar.getContext(), i2) : null;
        CheckableImageButton checkableImageButton = aVar.h;
        checkableImageButton.setImageDrawable(drawableS);
        if (drawableS != null) {
            ColorStateList colorStateList = aVar.l;
            PorterDuff.Mode mode = aVar.m;
            TextInputLayout textInputLayout = aVar.b;
            C0403jh.a(textInputLayout, checkableImageButton, colorStateList, mode);
            C0403jh.c(textInputLayout, checkableImageButton, aVar.l);
        }
    }

    public void setEndIconMinSize(int i2) {
        com.google.android.material.textfield.a aVar = this.d;
        if (i2 < 0) {
            aVar.getClass();
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (i2 != aVar.n) {
            aVar.n = i2;
            CheckableImageButton checkableImageButton = aVar.h;
            checkableImageButton.setMinimumWidth(i2);
            checkableImageButton.setMinimumHeight(i2);
            CheckableImageButton checkableImageButton2 = aVar.d;
            checkableImageButton2.setMinimumWidth(i2);
            checkableImageButton2.setMinimumHeight(i2);
        }
    }

    public void setEndIconMode(int i2) {
        this.d.f(i2);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        com.google.android.material.textfield.a aVar = this.d;
        View.OnLongClickListener onLongClickListener = aVar.p;
        CheckableImageButton checkableImageButton = aVar.h;
        checkableImageButton.setOnClickListener(onClickListener);
        C0403jh.e(checkableImageButton, onLongClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        com.google.android.material.textfield.a aVar = this.d;
        aVar.p = onLongClickListener;
        CheckableImageButton checkableImageButton = aVar.h;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        C0403jh.e(checkableImageButton, onLongClickListener);
    }

    public void setEndIconScaleType(ImageView.ScaleType scaleType) {
        com.google.android.material.textfield.a aVar = this.d;
        aVar.o = scaleType;
        aVar.h.setScaleType(scaleType);
        aVar.d.setScaleType(scaleType);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        com.google.android.material.textfield.a aVar = this.d;
        if (aVar.l != colorStateList) {
            aVar.l = colorStateList;
            C0403jh.a(aVar.b, aVar.h, colorStateList, aVar.m);
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        com.google.android.material.textfield.a aVar = this.d;
        if (aVar.m != mode) {
            aVar.m = mode;
            C0403jh.a(aVar.b, aVar.h, aVar.l, mode);
        }
    }

    public void setEndIconVisible(boolean z) {
        this.d.g(z);
    }

    public void setError(CharSequence charSequence) {
        C0077ai c0077ai = this.k;
        if (!c0077ai.q) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            c0077ai.f();
            return;
        }
        c0077ai.c();
        c0077ai.p = charSequence;
        c0077ai.r.setText(charSequence);
        int i2 = c0077ai.n;
        if (i2 != 1) {
            c0077ai.o = 1;
        }
        c0077ai.i(i2, c0077ai.o, c0077ai.h(c0077ai.r, charSequence));
    }

    public void setErrorAccessibilityLiveRegion(int i2) {
        C0077ai c0077ai = this.k;
        c0077ai.t = i2;
        C0927y2 c0927y2 = c0077ai.r;
        if (c0927y2 != null) {
            Fx.H(c0927y2, i2);
        }
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        C0077ai c0077ai = this.k;
        c0077ai.s = charSequence;
        C0927y2 c0927y2 = c0077ai.r;
        if (c0927y2 != null) {
            c0927y2.setContentDescription(charSequence);
        }
    }

    public void setErrorEnabled(boolean z) {
        C0077ai c0077ai = this.k;
        if (c0077ai.q == z) {
            return;
        }
        c0077ai.c();
        TextInputLayout textInputLayout = c0077ai.h;
        if (z) {
            C0927y2 c0927y2 = new C0927y2(c0077ai.g, null);
            c0077ai.r = c0927y2;
            c0927y2.setId(2131296895);
            if (Build.VERSION.SDK_INT >= 17) {
                c0077ai.r.setTextAlignment(5);
            }
            Typeface typeface = c0077ai.B;
            if (typeface != null) {
                c0077ai.r.setTypeface(typeface);
            }
            int i2 = c0077ai.u;
            c0077ai.u = i2;
            C0927y2 c0927y3 = c0077ai.r;
            if (c0927y3 != null) {
                textInputLayout.l(c0927y3, i2);
            }
            ColorStateList colorStateList = c0077ai.v;
            c0077ai.v = colorStateList;
            C0927y2 c0927y4 = c0077ai.r;
            if (c0927y4 != null && colorStateList != null) {
                c0927y4.setTextColor(colorStateList);
            }
            CharSequence charSequence = c0077ai.s;
            c0077ai.s = charSequence;
            C0927y2 c0927y5 = c0077ai.r;
            if (c0927y5 != null) {
                c0927y5.setContentDescription(charSequence);
            }
            int i3 = c0077ai.t;
            c0077ai.t = i3;
            C0927y2 c0927y6 = c0077ai.r;
            if (c0927y6 != null) {
                Fx.H(c0927y6, i3);
            }
            c0077ai.r.setVisibility(4);
            c0077ai.a(c0077ai.r, 0);
        } else {
            c0077ai.f();
            c0077ai.g(c0077ai.r, 0);
            c0077ai.r = null;
            textInputLayout.q();
            textInputLayout.w();
        }
        c0077ai.q = z;
    }

    public void setErrorIconDrawable(int i2) {
        com.google.android.material.textfield.a aVar = this.d;
        aVar.h(i2 != 0 ? C0548ni.s(aVar.getContext(), i2) : null);
        C0403jh.c(aVar.b, aVar.d, aVar.e);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        com.google.android.material.textfield.a aVar = this.d;
        CheckableImageButton checkableImageButton = aVar.d;
        View.OnLongClickListener onLongClickListener = aVar.g;
        checkableImageButton.setOnClickListener(onClickListener);
        C0403jh.e(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        com.google.android.material.textfield.a aVar = this.d;
        aVar.g = onLongClickListener;
        CheckableImageButton checkableImageButton = aVar.d;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        C0403jh.e(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        com.google.android.material.textfield.a aVar = this.d;
        if (aVar.e != colorStateList) {
            aVar.e = colorStateList;
            C0403jh.a(aVar.b, aVar.d, colorStateList, aVar.f);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        com.google.android.material.textfield.a aVar = this.d;
        if (aVar.f != mode) {
            aVar.f = mode;
            C0403jh.a(aVar.b, aVar.d, aVar.e, mode);
        }
    }

    public void setErrorTextAppearance(int i2) {
        C0077ai c0077ai = this.k;
        c0077ai.u = i2;
        C0927y2 c0927y2 = c0077ai.r;
        if (c0927y2 != null) {
            c0077ai.h.l(c0927y2, i2);
        }
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        C0077ai c0077ai = this.k;
        c0077ai.v = colorStateList;
        C0927y2 c0927y2 = c0077ai.r;
        if (c0927y2 == null || colorStateList == null) {
            return;
        }
        c0927y2.setTextColor(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z) {
        if (this.u0 != z) {
            this.u0 = z;
            t(false, false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        C0077ai c0077ai = this.k;
        if (zIsEmpty) {
            if (c0077ai.x) {
                setHelperTextEnabled(false);
                return;
            }
            return;
        }
        if (!c0077ai.x) {
            setHelperTextEnabled(true);
        }
        c0077ai.c();
        c0077ai.w = charSequence;
        c0077ai.y.setText(charSequence);
        int i2 = c0077ai.n;
        if (i2 != 2) {
            c0077ai.o = 2;
        }
        c0077ai.i(i2, c0077ai.o, c0077ai.h(c0077ai.y, charSequence));
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        C0077ai c0077ai = this.k;
        c0077ai.A = colorStateList;
        C0927y2 c0927y2 = c0077ai.y;
        if (c0927y2 == null || colorStateList == null) {
            return;
        }
        c0927y2.setTextColor(colorStateList);
    }

    public void setHelperTextEnabled(boolean z) {
        C0077ai c0077ai = this.k;
        if (c0077ai.x == z) {
            return;
        }
        c0077ai.c();
        if (z) {
            C0927y2 c0927y2 = new C0927y2(c0077ai.g, null);
            c0077ai.y = c0927y2;
            c0927y2.setId(2131296896);
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 17) {
                c0077ai.y.setTextAlignment(5);
            }
            Typeface typeface = c0077ai.B;
            if (typeface != null) {
                c0077ai.y.setTypeface(typeface);
            }
            c0077ai.y.setVisibility(4);
            Fx.H(c0077ai.y, 1);
            int i3 = c0077ai.z;
            c0077ai.z = i3;
            C0927y2 c0927y3 = c0077ai.y;
            if (c0927y3 != null) {
                C0992zv.g(c0927y3, i3);
            }
            ColorStateList colorStateList = c0077ai.A;
            c0077ai.A = colorStateList;
            C0927y2 c0927y4 = c0077ai.y;
            if (c0927y4 != null && colorStateList != null) {
                c0927y4.setTextColor(colorStateList);
            }
            c0077ai.a(c0077ai.y, 1);
            if (i2 >= 17) {
                c0077ai.y.setAccessibilityDelegate(new C0120bi(c0077ai));
            }
        } else {
            c0077ai.c();
            int i4 = c0077ai.n;
            if (i4 == 2) {
                c0077ai.o = 0;
            }
            c0077ai.i(i4, c0077ai.o, c0077ai.h(c0077ai.y, ""));
            c0077ai.g(c0077ai.y, 1);
            c0077ai.y = null;
            TextInputLayout textInputLayout = c0077ai.h;
            textInputLayout.q();
            textInputLayout.w();
        }
        c0077ai.x = z;
    }

    public void setHelperTextTextAppearance(int i2) {
        C0077ai c0077ai = this.k;
        c0077ai.z = i2;
        C0927y2 c0927y2 = c0077ai.y;
        if (c0927y2 != null) {
            C0992zv.g(c0927y2, i2);
        }
    }

    public void setHint(CharSequence charSequence) {
        if (this.B) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z) {
        this.v0 = z;
    }

    public void setHintEnabled(boolean z) {
        if (z != this.B) {
            this.B = z;
            if (z) {
                CharSequence hint = this.e.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.C)) {
                        setHint(hint);
                    }
                    this.e.setHint((CharSequence) null);
                }
                this.D = true;
            } else {
                this.D = false;
                if (!TextUtils.isEmpty(this.C) && TextUtils.isEmpty(this.e.getHint())) {
                    this.e.setHint(this.C);
                }
                setHintInternal(null);
            }
            if (this.e != null) {
                s();
            }
        }
    }

    public void setHintTextAppearance(int i2) {
        C0325h9 c0325h9 = this.t0;
        View view = c0325h9.a;
        C0776tv c0776tv = new C0776tv(view.getContext(), i2);
        ColorStateList colorStateList = c0776tv.j;
        if (colorStateList != null) {
            c0325h9.k = colorStateList;
        }
        float f2 = c0776tv.k;
        if (f2 != 0.0f) {
            c0325h9.i = f2;
        }
        ColorStateList colorStateList2 = c0776tv.a;
        if (colorStateList2 != null) {
            c0325h9.W = colorStateList2;
        }
        c0325h9.U = c0776tv.e;
        c0325h9.V = c0776tv.f;
        c0325h9.T = c0776tv.g;
        c0325h9.X = c0776tv.i;
        L7 l7 = c0325h9.y;
        if (l7 != null) {
            l7.e = true;
        }
        C0289g9 c0289g9 = new C0289g9(c0325h9);
        c0776tv.a();
        c0325h9.y = new L7(c0289g9, c0776tv.n);
        c0776tv.c(view.getContext(), c0325h9.y);
        c0325h9.i(false);
        this.i0 = c0325h9.k;
        if (this.e != null) {
            t(false, false);
            s();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.i0 != colorStateList) {
            if (this.h0 == null) {
                C0325h9 c0325h9 = this.t0;
                if (c0325h9.k != colorStateList) {
                    c0325h9.k = colorStateList;
                    c0325h9.i(false);
                }
            }
            this.i0 = colorStateList;
            if (this.e != null) {
                t(false, false);
            }
        }
    }

    public void setLengthCounter(f fVar) {
        this.o = fVar;
    }

    public void setMaxEms(int i2) {
        this.h = i2;
        EditText editText = this.e;
        if (editText == null || i2 == -1) {
            return;
        }
        editText.setMaxEms(i2);
    }

    public void setMaxWidth(int i2) {
        this.j = i2;
        EditText editText = this.e;
        if (editText == null || i2 == -1) {
            return;
        }
        editText.setMaxWidth(i2);
    }

    public void setMaxWidthResource(int i2) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i2));
    }

    public void setMinEms(int i2) {
        this.g = i2;
        EditText editText = this.e;
        if (editText == null || i2 == -1) {
            return;
        }
        editText.setMinEms(i2);
    }

    public void setMinWidth(int i2) {
        this.i = i2;
        EditText editText = this.e;
        if (editText == null || i2 == -1) {
            return;
        }
        editText.setMinWidth(i2);
    }

    public void setMinWidthResource(int i2) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i2));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i2) {
        com.google.android.material.textfield.a aVar = this.d;
        aVar.h.setContentDescription(i2 != 0 ? aVar.getResources().getText(i2) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i2) {
        com.google.android.material.textfield.a aVar = this.d;
        aVar.h.setImageDrawable(i2 != 0 ? C0548ni.s(aVar.getContext(), i2) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z) {
        com.google.android.material.textfield.a aVar = this.d;
        if (z && aVar.j != 1) {
            aVar.f(1);
        } else if (z) {
            aVar.getClass();
        } else {
            aVar.f(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        com.google.android.material.textfield.a aVar = this.d;
        aVar.l = colorStateList;
        C0403jh.a(aVar.b, aVar.h, colorStateList, aVar.m);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        com.google.android.material.textfield.a aVar = this.d;
        aVar.m = mode;
        C0403jh.a(aVar.b, aVar.h, aVar.l, mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.u == null) {
            C0927y2 c0927y2 = new C0927y2(getContext(), null);
            this.u = c0927y2;
            c0927y2.setId(2131296897);
            Fx.L(this.u, 2);
            C0366ie c0366ieD = d();
            this.x = c0366ieD;
            c0366ieD.c = 67L;
            this.y = d();
            setPlaceholderTextAppearance(this.w);
            setPlaceholderTextColor(this.v);
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.t) {
                setPlaceholderTextEnabled(true);
            }
            this.s = charSequence;
        }
        EditText editText = this.e;
        u(editText != null ? editText.getText() : null);
    }

    public void setPlaceholderTextAppearance(int i2) {
        this.w = i2;
        C0927y2 c0927y2 = this.u;
        if (c0927y2 != null) {
            C0992zv.g(c0927y2, i2);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.v != colorStateList) {
            this.v = colorStateList;
            C0927y2 c0927y2 = this.u;
            if (c0927y2 == null || colorStateList == null) {
                return;
            }
            c0927y2.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        C0810ut c0810ut = this.c;
        c0810ut.getClass();
        c0810ut.d = TextUtils.isEmpty(charSequence) ? null : charSequence;
        c0810ut.c.setText(charSequence);
        c0810ut.d();
    }

    public void setPrefixTextAppearance(int i2) {
        C0992zv.g(this.c.c, i2);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.c.c.setTextColor(colorStateList);
    }

    public void setShapeAppearanceModel(C0845vs c0845vs) {
        C0551nl c0551nl = this.E;
        if (c0551nl == null || c0551nl.b.a == c0845vs) {
            return;
        }
        this.K = c0845vs;
        b();
    }

    public void setStartIconCheckable(boolean z) {
        this.c.e.setCheckable(z);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.c.e;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(int i2) {
        setStartIconDrawable(i2 != 0 ? C0548ni.s(getContext(), i2) : null);
    }

    public void setStartIconMinSize(int i2) {
        C0810ut c0810ut = this.c;
        if (i2 < 0) {
            c0810ut.getClass();
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (i2 != c0810ut.h) {
            c0810ut.h = i2;
            CheckableImageButton checkableImageButton = c0810ut.e;
            checkableImageButton.setMinimumWidth(i2);
            checkableImageButton.setMinimumHeight(i2);
        }
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        C0810ut c0810ut = this.c;
        View.OnLongClickListener onLongClickListener = c0810ut.j;
        CheckableImageButton checkableImageButton = c0810ut.e;
        checkableImageButton.setOnClickListener(onClickListener);
        C0403jh.e(checkableImageButton, onLongClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        C0810ut c0810ut = this.c;
        c0810ut.j = onLongClickListener;
        CheckableImageButton checkableImageButton = c0810ut.e;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        C0403jh.e(checkableImageButton, onLongClickListener);
    }

    public void setStartIconScaleType(ImageView.ScaleType scaleType) {
        C0810ut c0810ut = this.c;
        c0810ut.i = scaleType;
        c0810ut.e.setScaleType(scaleType);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        C0810ut c0810ut = this.c;
        if (c0810ut.f != colorStateList) {
            c0810ut.f = colorStateList;
            C0403jh.a(c0810ut.b, c0810ut.e, colorStateList, c0810ut.g);
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        C0810ut c0810ut = this.c;
        if (c0810ut.g != mode) {
            c0810ut.g = mode;
            C0403jh.a(c0810ut.b, c0810ut.e, c0810ut.f, mode);
        }
    }

    public void setStartIconVisible(boolean z) {
        this.c.b(z);
    }

    public void setSuffixText(CharSequence charSequence) {
        com.google.android.material.textfield.a aVar = this.d;
        aVar.getClass();
        aVar.q = TextUtils.isEmpty(charSequence) ? null : charSequence;
        aVar.r.setText(charSequence);
        aVar.m();
    }

    public void setSuffixTextAppearance(int i2) {
        C0992zv.g(this.d.r, i2);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.d.r.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(e eVar) {
        EditText editText = this.e;
        if (editText != null) {
            Fx.G(editText, eVar);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.a0) {
            this.a0 = typeface;
            this.t0.n(typeface);
            C0077ai c0077ai = this.k;
            if (typeface != c0077ai.B) {
                c0077ai.B = typeface;
                C0927y2 c0927y2 = c0077ai.r;
                if (c0927y2 != null) {
                    c0927y2.setTypeface(typeface);
                }
                C0927y2 c0927y3 = c0077ai.y;
                if (c0927y3 != null) {
                    c0927y3.setTypeface(typeface);
                }
            }
            C0927y2 c0927y4 = this.p;
            if (c0927y4 != null) {
                c0927y4.setTypeface(typeface);
            }
        }
    }

    public final void t(boolean z, boolean z2) {
        ColorStateList colorStateList;
        C0927y2 c0927y2;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.e;
        boolean z3 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.e;
        boolean z4 = editText2 != null && editText2.hasFocus();
        ColorStateList colorStateList2 = this.h0;
        C0325h9 c0325h9 = this.t0;
        if (colorStateList2 != null) {
            c0325h9.j(colorStateList2);
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList3 = this.h0;
            c0325h9.j(ColorStateList.valueOf(colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.r0) : this.r0));
        } else if (m()) {
            C0927y2 c0927y3 = this.k.r;
            c0325h9.j(c0927y3 != null ? c0927y3.getTextColors() : null);
        } else if (this.n && (c0927y2 = this.p) != null) {
            c0325h9.j(c0927y2.getTextColors());
        } else if (z4 && (colorStateList = this.i0) != null && c0325h9.k != colorStateList) {
            c0325h9.k = colorStateList;
            c0325h9.i(false);
        }
        com.google.android.material.textfield.a aVar = this.d;
        C0810ut c0810ut = this.c;
        if (z3 || !this.u0 || (isEnabled() && z4)) {
            if (z2 || this.s0) {
                ValueAnimator valueAnimator = this.w0;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.w0.cancel();
                }
                if (z && this.v0) {
                    a(1.0f);
                } else {
                    c0325h9.l(1.0f);
                }
                this.s0 = false;
                if (e()) {
                    j();
                }
                EditText editText3 = this.e;
                u(editText3 != null ? editText3.getText() : null);
                c0810ut.k = false;
                c0810ut.d();
                aVar.s = false;
                aVar.m();
                return;
            }
            return;
        }
        if (z2 || !this.s0) {
            ValueAnimator valueAnimator2 = this.w0;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.w0.cancel();
            }
            if (z && this.v0) {
                a(0.0f);
            } else {
                c0325h9.l(0.0f);
            }
            if (e() && (!((C0255fb) this.E).y.v.isEmpty()) && e()) {
                ((C0255fb) this.E).r(0.0f, 0.0f, 0.0f, 0.0f);
            }
            this.s0 = true;
            C0927y2 c0927y4 = this.u;
            if (c0927y4 != null && this.t) {
                c0927y4.setText((CharSequence) null);
                Bw.a(this.y, this.b);
                this.u.setVisibility(4);
            }
            c0810ut.k = true;
            c0810ut.d();
            aVar.s = true;
            aVar.m();
        }
    }

    public final void u(Editable editable) {
        ((Wn) this.o).getClass();
        int length = editable != null ? editable.length() : 0;
        FrameLayout frameLayout = this.b;
        if (length != 0 || this.s0) {
            C0927y2 c0927y2 = this.u;
            if (c0927y2 == null || !this.t) {
                return;
            }
            c0927y2.setText((CharSequence) null);
            Bw.a(this.y, frameLayout);
            this.u.setVisibility(4);
            return;
        }
        if (this.u == null || !this.t || TextUtils.isEmpty(this.s)) {
            return;
        }
        this.u.setText(this.s);
        Bw.a(this.x, frameLayout);
        this.u.setVisibility(0);
        this.u.bringToFront();
        if (Build.VERSION.SDK_INT >= 16) {
            announceForAccessibility(this.s);
        }
    }

    public final void v(boolean z, boolean z2) {
        int defaultColor = this.m0.getDefaultColor();
        int colorForState = this.m0.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.m0.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z) {
            this.S = colorForState2;
        } else if (z2) {
            this.S = colorForState;
        } else {
            this.S = defaultColor;
        }
    }

    public final void w() {
        C0927y2 c0927y2;
        EditText editText;
        EditText editText2;
        if (this.E == null || this.N == 0) {
            return;
        }
        boolean z = false;
        boolean z2 = isFocused() || ((editText2 = this.e) != null && editText2.hasFocus());
        boolean z3 = isHovered() || ((editText = this.e) != null && editText.isHovered());
        if (m() || (this.p != null && this.n)) {
            z = true;
        }
        if (!isEnabled()) {
            this.S = this.r0;
        } else if (m()) {
            if (this.m0 != null) {
                v(z2, z3);
            } else {
                this.S = getErrorCurrentTextColors();
            }
        } else if (!this.n || (c0927y2 = this.p) == null) {
            if (z2) {
                this.S = this.l0;
            } else if (z3) {
                this.S = this.k0;
            } else {
                this.S = this.j0;
            }
        } else if (this.m0 != null) {
            v(z2, z3);
        } else {
            this.S = c0927y2.getCurrentTextColor();
        }
        if (Build.VERSION.SDK_INT >= 29) {
            Context context = getContext();
            TypedValue typedValueA = Sk.a(context, 2130968828);
            ColorStateList colorStateListValueOf = null;
            if (typedValueA != null) {
                int i2 = typedValueA.resourceId;
                if (i2 != 0) {
                    colorStateListValueOf = Da.c(context, i2);
                } else {
                    int i3 = typedValueA.data;
                    if (i3 != 0) {
                        colorStateListValueOf = ColorStateList.valueOf(i3);
                    }
                }
            }
            EditText editText3 = this.e;
            if (editText3 != null && editText3.getTextCursorDrawable() != null && colorStateListValueOf != null) {
                Drawable textCursorDrawable = this.e.getTextCursorDrawable();
                if (z) {
                    ColorStateList colorStateListValueOf2 = this.m0;
                    if (colorStateListValueOf2 == null) {
                        colorStateListValueOf2 = ColorStateList.valueOf(this.S);
                    }
                    colorStateListValueOf = colorStateListValueOf2;
                }
                Dc.h(textCursorDrawable, colorStateListValueOf);
            }
        }
        com.google.android.material.textfield.a aVar = this.d;
        aVar.k();
        CheckableImageButton checkableImageButton = aVar.d;
        ColorStateList colorStateList = aVar.e;
        TextInputLayout textInputLayout = aVar.b;
        C0403jh.c(textInputLayout, checkableImageButton, colorStateList);
        ColorStateList colorStateList2 = aVar.l;
        CheckableImageButton checkableImageButton2 = aVar.h;
        C0403jh.c(textInputLayout, checkableImageButton2, colorStateList2);
        if (aVar.b() instanceof Mc) {
            if (!textInputLayout.m() || checkableImageButton2.getDrawable() == null) {
                C0403jh.a(textInputLayout, checkableImageButton2, aVar.l, aVar.m);
            } else {
                Drawable drawableMutate = Dc.j(checkableImageButton2.getDrawable()).mutate();
                Dc.g(drawableMutate, textInputLayout.getErrorCurrentTextColors());
                checkableImageButton2.setImageDrawable(drawableMutate);
            }
        }
        C0810ut c0810ut = this.c;
        C0403jh.c(c0810ut.b, c0810ut.e, c0810ut.f);
        if (this.N == 2) {
            int i4 = this.P;
            if (z2 && isEnabled()) {
                this.P = this.R;
            } else {
                this.P = this.Q;
            }
            if (this.P != i4 && e() && !this.s0) {
                if (e()) {
                    ((C0255fb) this.E).r(0.0f, 0.0f, 0.0f, 0.0f);
                }
                j();
            }
        }
        if (this.N == 1) {
            if (!isEnabled()) {
                this.T = this.o0;
            } else if (z3 && !z2) {
                this.T = this.q0;
            } else if (z2) {
                this.T = this.p0;
            } else {
                this.T = this.n0;
            }
        }
        b();
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.c.a(drawable);
    }

    public void setHint(int i2) {
        setHint(i2 != 0 ? getResources().getText(i2) : null);
    }

    public void setStartIconContentDescription(int i2) {
        setStartIconContentDescription(i2 != 0 ? getResources().getText(i2) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.d.h.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.d.h.setImageDrawable(drawable);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.d.h(drawable);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.d.h;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(Drawable drawable) {
        com.google.android.material.textfield.a aVar = this.d;
        CheckableImageButton checkableImageButton = aVar.h;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            ColorStateList colorStateList = aVar.l;
            PorterDuff.Mode mode = aVar.m;
            TextInputLayout textInputLayout = aVar.b;
            C0403jh.a(textInputLayout, checkableImageButton, colorStateList, mode);
            C0403jh.c(textInputLayout, checkableImageButton, aVar.l);
        }
    }

    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            TextInputLayout textInputLayout = TextInputLayout.this;
            textInputLayout.t(!textInputLayout.y0, false);
            if (textInputLayout.l) {
                textInputLayout.n(editable);
            }
            if (textInputLayout.t) {
                textInputLayout.u(editable);
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }
}
