package com.google.android.material.textfield;

import android.annotation.SuppressLint;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.google.android.material.internal.CheckableImageButton;
import defpackage.AbstractC0974zd;
import defpackage.Bv;
import defpackage.C0182d9;
import defpackage.C0184db;
import defpackage.C0267fn;
import defpackage.C0403jh;
import defpackage.C0420jy;
import defpackage.C0515ml;
import defpackage.C0548ni;
import defpackage.C0697ro;
import defpackage.C0927y2;
import defpackage.C0992zv;
import defpackage.Fx;
import defpackage.Mc;
import defpackage.N;
import defpackage.O;
import defpackage.Qk;
import defpackage.Wv;
import defpackage.Yt;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: EndCompoundLayout.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
@SuppressLint({"ViewConstructor"})
public final class a extends LinearLayout {
    public final TextInputLayout b;
    public final FrameLayout c;
    public final CheckableImageButton d;
    public ColorStateList e;
    public PorterDuff.Mode f;
    public View.OnLongClickListener g;
    public final CheckableImageButton h;
    public final d i;
    public int j;
    public final LinkedHashSet<TextInputLayout.h> k;
    public ColorStateList l;
    public PorterDuff.Mode m;
    public int n;
    public ImageView.ScaleType o;
    public View.OnLongClickListener p;
    public CharSequence q;
    public final C0927y2 r;
    public boolean s;
    public EditText t;
    public final AccessibilityManager u;
    public O v;
    public final C0049a w;

    /* JADX INFO: renamed from: com.google.android.material.textfield.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EndCompoundLayout.java */
    public class C0049a extends Bv {
        public C0049a() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            a.this.b().a();
        }

        @Override // defpackage.Bv, android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            a.this.b().b();
        }
    }

    /* JADX INFO: compiled from: EndCompoundLayout.java */
    public class b implements TextInputLayout.g {
        public b() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.g
        public final void a(TextInputLayout textInputLayout) {
            a aVar = a.this;
            if (aVar.t == textInputLayout.getEditText()) {
                return;
            }
            EditText editText = aVar.t;
            C0049a c0049a = aVar.w;
            if (editText != null) {
                editText.removeTextChangedListener(c0049a);
                if (aVar.t.getOnFocusChangeListener() == aVar.b().e()) {
                    aVar.t.setOnFocusChangeListener(null);
                }
            }
            EditText editText2 = textInputLayout.getEditText();
            aVar.t = editText2;
            if (editText2 != null) {
                editText2.addTextChangedListener(c0049a);
            }
            aVar.b().m(aVar.t);
            aVar.i(aVar.b());
        }
    }

    /* JADX INFO: compiled from: EndCompoundLayout.java */
    public class c implements View.OnAttachStateChangeListener {
        public c() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            AccessibilityManager accessibilityManager;
            a aVar = a.this;
            if (aVar.v == null || (accessibilityManager = aVar.u) == null || !Fx.s(aVar)) {
                return;
            }
            O o = aVar.v;
            if (Build.VERSION.SDK_INT >= 19) {
                N.a(accessibilityManager, o);
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            AccessibilityManager accessibilityManager;
            a aVar = a.this;
            O o = aVar.v;
            if (o == null || (accessibilityManager = aVar.u) == null || Build.VERSION.SDK_INT < 19) {
                return;
            }
            N.b(accessibilityManager, o);
        }
    }

    /* JADX INFO: compiled from: EndCompoundLayout.java */
    public static class d {
        public final SparseArray<AbstractC0974zd> a = new SparseArray<>();
        public final a b;
        public final int c;
        public final int d;

        public d(a aVar, Wv wv) {
            this.b = aVar;
            TypedArray typedArray = wv.b;
            this.c = typedArray.getResourceId(26, 0);
            this.d = typedArray.getResourceId(50, 0);
        }
    }

    public a(TextInputLayout textInputLayout, Wv wv) {
        CharSequence text;
        super(textInputLayout.getContext());
        this.j = 0;
        this.k = new LinkedHashSet<>();
        this.w = new C0049a();
        b bVar = new b();
        this.u = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.b = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        CheckableImageButton checkableImageButtonA = a(this, layoutInflaterFrom, 2131296892);
        this.d = checkableImageButtonA;
        CheckableImageButton checkableImageButtonA2 = a(frameLayout, layoutInflaterFrom, 2131296891);
        this.h = checkableImageButtonA2;
        this.i = new d(this, wv);
        C0927y2 c0927y2 = new C0927y2(getContext(), null);
        this.r = c0927y2;
        TypedArray typedArray = wv.b;
        if (typedArray.hasValue(36)) {
            this.e = C0515ml.a(getContext(), wv, 36);
        }
        if (typedArray.hasValue(37)) {
            this.f = C0420jy.b(typedArray.getInt(37, -1), null);
        }
        if (typedArray.hasValue(35)) {
            h(wv.b(35));
        }
        checkableImageButtonA.setContentDescription(getResources().getText(2131820735));
        Fx.L(checkableImageButtonA, 2);
        checkableImageButtonA.setClickable(false);
        checkableImageButtonA.setPressable(false);
        checkableImageButtonA.setFocusable(false);
        if (!typedArray.hasValue(51)) {
            if (typedArray.hasValue(30)) {
                this.l = C0515ml.a(getContext(), wv, 30);
            }
            if (typedArray.hasValue(31)) {
                this.m = C0420jy.b(typedArray.getInt(31, -1), null);
            }
        }
        if (typedArray.hasValue(28)) {
            f(typedArray.getInt(28, 0));
            if (typedArray.hasValue(25) && checkableImageButtonA2.getContentDescription() != (text = typedArray.getText(25))) {
                checkableImageButtonA2.setContentDescription(text);
            }
            checkableImageButtonA2.setCheckable(typedArray.getBoolean(24, true));
        } else if (typedArray.hasValue(51)) {
            if (typedArray.hasValue(52)) {
                this.l = C0515ml.a(getContext(), wv, 52);
            }
            if (typedArray.hasValue(53)) {
                this.m = C0420jy.b(typedArray.getInt(53, -1), null);
            }
            f(typedArray.getBoolean(51, false) ? 1 : 0);
            CharSequence text2 = typedArray.getText(49);
            if (checkableImageButtonA2.getContentDescription() != text2) {
                checkableImageButtonA2.setContentDescription(text2);
            }
        }
        int dimensionPixelSize = typedArray.getDimensionPixelSize(27, getResources().getDimensionPixelSize(2131165869));
        if (dimensionPixelSize < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (dimensionPixelSize != this.n) {
            this.n = dimensionPixelSize;
            checkableImageButtonA2.setMinimumWidth(dimensionPixelSize);
            checkableImageButtonA2.setMinimumHeight(dimensionPixelSize);
            checkableImageButtonA.setMinimumWidth(dimensionPixelSize);
            checkableImageButtonA.setMinimumHeight(dimensionPixelSize);
        }
        if (typedArray.hasValue(29)) {
            ImageView.ScaleType scaleTypeB = C0403jh.b(typedArray.getInt(29, -1));
            this.o = scaleTypeB;
            checkableImageButtonA2.setScaleType(scaleTypeB);
            checkableImageButtonA.setScaleType(scaleTypeB);
        }
        c0927y2.setVisibility(8);
        c0927y2.setId(2131296899);
        c0927y2.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        Fx.H(c0927y2, 1);
        C0992zv.g(c0927y2, typedArray.getResourceId(70, 0));
        if (typedArray.hasValue(71)) {
            c0927y2.setTextColor(wv.a(71));
        }
        CharSequence text3 = typedArray.getText(69);
        this.q = TextUtils.isEmpty(text3) ? null : text3;
        c0927y2.setText(text3);
        m();
        frameLayout.addView(checkableImageButtonA2);
        addView(c0927y2);
        addView(frameLayout);
        addView(checkableImageButtonA);
        textInputLayout.d0.add(bVar);
        if (textInputLayout.e != null) {
            bVar.a(textInputLayout);
        }
        addOnAttachStateChangeListener(new c());
    }

    public final CheckableImageButton a(ViewGroup viewGroup, LayoutInflater layoutInflater, int i) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(2131492915, viewGroup, false);
        checkableImageButton.setId(i);
        C0403jh.d(checkableImageButton);
        if (C0515ml.d(getContext())) {
            Qk.a((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams(), 0);
        }
        return checkableImageButton;
    }

    public final AbstractC0974zd b() {
        AbstractC0974zd c0184db;
        int i = this.j;
        d dVar = this.i;
        SparseArray<AbstractC0974zd> sparseArray = dVar.a;
        AbstractC0974zd c0697ro = sparseArray.get(i);
        if (c0697ro == null) {
            a aVar = dVar.b;
            if (i == -1) {
                c0184db = new C0184db(aVar);
            } else if (i != 0) {
                if (i == 1) {
                    c0697ro = new C0697ro(aVar, dVar.d);
                } else if (i == 2) {
                    c0184db = new C0182d9(aVar);
                } else {
                    if (i != 3) {
                        throw new IllegalArgumentException(Yt.c(i, "Invalid end icon mode: "));
                    }
                    c0184db = new Mc(aVar);
                }
                sparseArray.append(i, c0697ro);
            } else {
                c0184db = new C0267fn(aVar);
            }
            c0697ro = c0184db;
            sparseArray.append(i, c0697ro);
        }
        return c0697ro;
    }

    public final boolean c() {
        return this.c.getVisibility() == 0 && this.h.getVisibility() == 0;
    }

    public final boolean d() {
        return this.d.getVisibility() == 0;
    }

    public final void e(boolean z) {
        boolean z2;
        boolean zIsActivated;
        boolean z3;
        AbstractC0974zd abstractC0974zdB = b();
        boolean zK = abstractC0974zdB.k();
        CheckableImageButton checkableImageButton = this.h;
        boolean z4 = true;
        if (!zK || (z3 = checkableImageButton.e) == abstractC0974zdB.l()) {
            z2 = false;
        } else {
            checkableImageButton.setChecked(!z3);
            z2 = true;
        }
        if (!(abstractC0974zdB instanceof Mc) || (zIsActivated = checkableImageButton.isActivated()) == abstractC0974zdB.j()) {
            z4 = z2;
        } else {
            checkableImageButton.setActivated(!zIsActivated);
        }
        if (z || z4) {
            C0403jh.c(this.b, checkableImageButton, this.l);
        }
    }

    public final void f(int i) {
        if (this.j == i) {
            return;
        }
        AbstractC0974zd abstractC0974zdB = b();
        O o = this.v;
        AccessibilityManager accessibilityManager = this.u;
        if (o != null && accessibilityManager != null && Build.VERSION.SDK_INT >= 19) {
            N.b(accessibilityManager, o);
        }
        this.v = null;
        abstractC0974zdB.s();
        this.j = i;
        Iterator<TextInputLayout.h> it = this.k.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        g(i != 0);
        AbstractC0974zd abstractC0974zdB2 = b();
        int iD = this.i.c;
        if (iD == 0) {
            iD = abstractC0974zdB2.d();
        }
        Drawable drawableS = iD != 0 ? C0548ni.s(getContext(), iD) : null;
        CheckableImageButton checkableImageButton = this.h;
        checkableImageButton.setImageDrawable(drawableS);
        TextInputLayout textInputLayout = this.b;
        if (drawableS != null) {
            C0403jh.a(textInputLayout, checkableImageButton, this.l, this.m);
            C0403jh.c(textInputLayout, checkableImageButton, this.l);
        }
        int iC = abstractC0974zdB2.c();
        CharSequence text = iC != 0 ? getResources().getText(iC) : null;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
        checkableImageButton.setCheckable(abstractC0974zdB2.k());
        if (!abstractC0974zdB2.i(textInputLayout.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + textInputLayout.getBoxBackgroundMode() + " is not supported by the end icon mode " + i);
        }
        abstractC0974zdB2.r();
        O oH = abstractC0974zdB2.h();
        this.v = oH;
        if (oH != null && accessibilityManager != null && Fx.s(this)) {
            O o2 = this.v;
            if (Build.VERSION.SDK_INT >= 19) {
                N.a(accessibilityManager, o2);
            }
        }
        View.OnClickListener onClickListenerF = abstractC0974zdB2.f();
        View.OnLongClickListener onLongClickListener = this.p;
        checkableImageButton.setOnClickListener(onClickListenerF);
        C0403jh.e(checkableImageButton, onLongClickListener);
        EditText editText = this.t;
        if (editText != null) {
            abstractC0974zdB2.m(editText);
            i(abstractC0974zdB2);
        }
        C0403jh.a(textInputLayout, checkableImageButton, this.l, this.m);
        e(true);
    }

    public final void g(boolean z) {
        if (c() != z) {
            this.h.setVisibility(z ? 0 : 8);
            j();
            l();
            this.b.p();
        }
    }

    public final void h(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.d;
        checkableImageButton.setImageDrawable(drawable);
        k();
        C0403jh.a(this.b, checkableImageButton, this.e, this.f);
    }

    public final void i(AbstractC0974zd abstractC0974zd) {
        if (this.t == null) {
            return;
        }
        if (abstractC0974zd.e() != null) {
            this.t.setOnFocusChangeListener(abstractC0974zd.e());
        }
        if (abstractC0974zd.g() != null) {
            this.h.setOnFocusChangeListener(abstractC0974zd.g());
        }
    }

    public final void j() {
        this.c.setVisibility((this.h.getVisibility() != 0 || d()) ? 8 : 0);
        setVisibility((c() || d() || ((this.q == null || this.s) ? '\b' : (char) 0) == 0) ? 0 : 8);
    }

    public final void k() {
        CheckableImageButton checkableImageButton = this.d;
        Drawable drawable = checkableImageButton.getDrawable();
        TextInputLayout textInputLayout = this.b;
        checkableImageButton.setVisibility((drawable != null && textInputLayout.k.q && textInputLayout.m()) ? 0 : 8);
        j();
        l();
        if (this.j != 0) {
            return;
        }
        textInputLayout.p();
    }

    public final void l() {
        TextInputLayout textInputLayout = this.b;
        if (textInputLayout.e == null) {
            return;
        }
        Fx.N(this.r, getContext().getResources().getDimensionPixelSize(2131165738), textInputLayout.e.getPaddingTop(), (c() || d()) ? 0 : Fx.o(textInputLayout.e), textInputLayout.e.getPaddingBottom());
    }

    public final void m() {
        C0927y2 c0927y2 = this.r;
        int visibility = c0927y2.getVisibility();
        int i = (this.q == null || this.s) ? 8 : 0;
        if (visibility != i) {
            b().p(i == 0);
        }
        j();
        c0927y2.setVisibility(i);
        this.b.p();
    }
}
