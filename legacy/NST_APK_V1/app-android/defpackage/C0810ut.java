package defpackage;

import android.annotation.SuppressLint;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: renamed from: ut, reason: case insensitive filesystem */
/* JADX INFO: compiled from: StartCompoundLayout.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
@SuppressLint({"ViewConstructor"})
public final class C0810ut extends LinearLayout {
    public final TextInputLayout b;
    public final C0927y2 c;
    public CharSequence d;
    public final CheckableImageButton e;
    public ColorStateList f;
    public PorterDuff.Mode g;
    public int h;
    public ImageView.ScaleType i;
    public View.OnLongClickListener j;
    public boolean k;

    public C0810ut(TextInputLayout textInputLayout, Wv wv) {
        CharSequence text;
        super(textInputLayout.getContext());
        this.b = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(2131492916, (ViewGroup) this, false);
        this.e = checkableImageButton;
        C0403jh.d(checkableImageButton);
        C0927y2 c0927y2 = new C0927y2(getContext(), null);
        this.c = c0927y2;
        if (C0515ml.d(getContext())) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams();
            if (Build.VERSION.SDK_INT >= 17) {
                Qk.a.g(marginLayoutParams, 0);
            } else {
                marginLayoutParams.rightMargin = 0;
            }
        }
        View.OnLongClickListener onLongClickListener = this.j;
        checkableImageButton.setOnClickListener(null);
        C0403jh.e(checkableImageButton, onLongClickListener);
        this.j = null;
        checkableImageButton.setOnLongClickListener(null);
        C0403jh.e(checkableImageButton, null);
        TypedArray typedArray = wv.b;
        if (typedArray.hasValue(67)) {
            this.f = C0515ml.a(getContext(), wv, 67);
        }
        if (typedArray.hasValue(68)) {
            this.g = C0420jy.b(typedArray.getInt(68, -1), null);
        }
        if (typedArray.hasValue(64)) {
            a(wv.b(64));
            if (typedArray.hasValue(63) && checkableImageButton.getContentDescription() != (text = typedArray.getText(63))) {
                checkableImageButton.setContentDescription(text);
            }
            checkableImageButton.setCheckable(typedArray.getBoolean(62, true));
        }
        int dimensionPixelSize = typedArray.getDimensionPixelSize(65, getResources().getDimensionPixelSize(2131165869));
        if (dimensionPixelSize < 0) {
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (dimensionPixelSize != this.h) {
            this.h = dimensionPixelSize;
            checkableImageButton.setMinimumWidth(dimensionPixelSize);
            checkableImageButton.setMinimumHeight(dimensionPixelSize);
        }
        if (typedArray.hasValue(66)) {
            ImageView.ScaleType scaleTypeB = C0403jh.b(typedArray.getInt(66, -1));
            this.i = scaleTypeB;
            checkableImageButton.setScaleType(scaleTypeB);
        }
        c0927y2.setVisibility(8);
        c0927y2.setId(2131296898);
        c0927y2.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        Fx.H(c0927y2, 1);
        C0992zv.g(c0927y2, typedArray.getResourceId(58, 0));
        if (typedArray.hasValue(59)) {
            c0927y2.setTextColor(wv.a(59));
        }
        CharSequence text2 = typedArray.getText(57);
        this.d = TextUtils.isEmpty(text2) ? null : text2;
        c0927y2.setText(text2);
        d();
        addView(checkableImageButton);
        addView(c0927y2);
    }

    public final void a(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.e;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            ColorStateList colorStateList = this.f;
            PorterDuff.Mode mode = this.g;
            TextInputLayout textInputLayout = this.b;
            C0403jh.a(textInputLayout, checkableImageButton, colorStateList, mode);
            b(true);
            C0403jh.c(textInputLayout, checkableImageButton, this.f);
            return;
        }
        b(false);
        View.OnLongClickListener onLongClickListener = this.j;
        checkableImageButton.setOnClickListener(null);
        C0403jh.e(checkableImageButton, onLongClickListener);
        this.j = null;
        checkableImageButton.setOnLongClickListener(null);
        C0403jh.e(checkableImageButton, null);
        if (checkableImageButton.getContentDescription() != null) {
            checkableImageButton.setContentDescription(null);
        }
    }

    public final void b(boolean z) {
        CheckableImageButton checkableImageButton = this.e;
        if ((checkableImageButton.getVisibility() == 0) != z) {
            checkableImageButton.setVisibility(z ? 0 : 8);
            c();
            d();
        }
    }

    public final void c() {
        EditText editText = this.b.e;
        if (editText == null) {
            return;
        }
        Fx.N(this.c, this.e.getVisibility() == 0 ? 0 : Fx.p(editText), editText.getCompoundPaddingTop(), getContext().getResources().getDimensionPixelSize(2131165738), editText.getCompoundPaddingBottom());
    }

    public final void d() {
        int i = (this.d == null || this.k) ? 8 : 0;
        setVisibility((this.e.getVisibility() == 0 || i == 0) ? 0 : 8);
        this.c.setVisibility(i);
        this.b.p();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        c();
    }
}
