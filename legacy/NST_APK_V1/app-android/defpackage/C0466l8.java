package defpackage;

import android.content.res.ColorStateList;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: renamed from: l8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CardView.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class C0466l8 extends FrameLayout {
    public static final InterfaceC0574o8 d;
    public boolean b;
    public boolean c;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 21) {
            d = new C0538n8();
        } else if (i >= 17) {
            d = new C0502m8();
        } else {
            d = new C0505mb();
        }
        d.c();
    }

    public ColorStateList getCardBackgroundColor() {
        return d.n();
    }

    public float getCardElevation() {
        return d.l();
    }

    public int getContentPaddingBottom() {
        throw null;
    }

    public int getContentPaddingLeft() {
        throw null;
    }

    public int getContentPaddingRight() {
        throw null;
    }

    public int getContentPaddingTop() {
        throw null;
    }

    public float getMaxCardElevation() {
        return d.a();
    }

    public boolean getPreventCornerOverlap() {
        return this.c;
    }

    public float getRadius() {
        return d.h();
    }

    public boolean getUseCompatPadding() {
        return this.b;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        InterfaceC0574o8 interfaceC0574o8 = d;
        if (interfaceC0574o8 instanceof C0538n8) {
            super.onMeasure(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i);
        if (mode == Integer.MIN_VALUE || mode == 1073741824) {
            i = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(interfaceC0574o8.e()), View.MeasureSpec.getSize(i)), mode);
        }
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(interfaceC0574o8.d()), View.MeasureSpec.getSize(i2)), mode2);
        }
        super.onMeasure(i, i2);
    }

    public void setCardBackgroundColor(int i) {
        d.m(ColorStateList.valueOf(i));
        throw null;
    }

    public void setCardElevation(float f) {
        d.g(f);
    }

    public void setMaxCardElevation(float f) {
        d.j(f);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i) {
        super.setMinimumHeight(i);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i) {
        super.setMinimumWidth(i);
    }

    public void setPreventCornerOverlap(boolean z) {
        if (z != this.c) {
            this.c = z;
            d.b();
        }
    }

    public void setRadius(float f) {
        d.i(f);
    }

    public void setUseCompatPadding(boolean z) {
        if (this.b != z) {
            this.b = z;
            d.f();
        }
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        d.m(colorStateList);
        throw null;
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public final void setPaddingRelative(int i, int i2, int i3, int i4) {
    }
}
