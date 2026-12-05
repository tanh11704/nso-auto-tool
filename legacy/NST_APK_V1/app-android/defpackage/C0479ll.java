package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;

/* JADX INFO: renamed from: ll, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MaterialRadioButton.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0479ll extends C0568o2 {
    public static final int[][] h = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
    public ColorStateList f;
    public boolean g;

    public C0479ll(Context context, AttributeSet attributeSet) {
        super(C0659ql.a(context, attributeSet, 2130969526, 2131887154), attributeSet, 0);
        Context context2 = getContext();
        TypedArray typedArrayD = Fv.d(context2, attributeSet, C0628pq.p, 2130969526, 2131887154, new int[0]);
        if (typedArrayD.hasValue(0)) {
            Q9.b(this, C0515ml.b(context2, typedArrayD, 0));
        }
        this.g = typedArrayD.getBoolean(1, false);
        typedArrayD.recycle();
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f == null) {
            int iG = Vi.g(2130968828, this);
            int iG2 = Vi.g(2130968847, this);
            int iG3 = Vi.g(2130968869, this);
            this.f = new ColorStateList(h, new int[]{Vi.m(iG3, iG, 1.0f), Vi.m(iG3, iG2, 0.54f), Vi.m(iG3, iG2, 0.38f), Vi.m(iG3, iG2, 0.38f)});
        }
        return this.f;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.g) {
            if ((Build.VERSION.SDK_INT >= 21 ? Q9.a.a(this) : getSupportButtonTintList()) == null) {
                setUseMaterialThemeColors(true);
            }
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.g = z;
        if (z) {
            Q9.b(this, getMaterialThemeColorsTintList());
        } else {
            Q9.b(this, null);
        }
    }
}
