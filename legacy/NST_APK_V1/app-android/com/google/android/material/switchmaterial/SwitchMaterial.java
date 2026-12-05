package com.google.android.material.switchmaterial;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.appcompat.widget.SwitchCompat;
import defpackage.C0150cd;
import defpackage.C0628pq;
import defpackage.C0659ql;
import defpackage.Fv;
import defpackage.Fx;
import defpackage.Vi;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class SwitchMaterial extends SwitchCompat {
    public static final int[][] b0 = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
    public final C0150cd U;
    public ColorStateList V;
    public ColorStateList W;
    public boolean a0;

    public SwitchMaterial(Context context, AttributeSet attributeSet) {
        super(C0659ql.a(context, attributeSet, 2130969667, 2131887155), attributeSet, 0);
        Context context2 = getContext();
        this.U = new C0150cd(context2);
        int[] iArr = C0628pq.z;
        Fv.a(context2, attributeSet, 2130969667, 2131887155);
        Fv.b(context2, attributeSet, iArr, 2130969667, 2131887155, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, 2130969667, 2131887155);
        this.a0 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    private ColorStateList getMaterialThemeColorsThumbTintList() {
        if (this.V == null) {
            int iG = Vi.g(2130968869, this);
            int iG2 = Vi.g(2130968828, this);
            float dimension = getResources().getDimension(2131165921);
            C0150cd c0150cd = this.U;
            if (c0150cd.a) {
                float fG = 0.0f;
                for (ViewParent parent = getParent(); parent instanceof View; parent = parent.getParent()) {
                    fG += Fx.g((View) parent);
                }
                dimension += fG;
            }
            int iA = c0150cd.a(iG, dimension);
            this.V = new ColorStateList(b0, new int[]{Vi.m(iG, iG2, 1.0f), iA, Vi.m(iG, iG2, 0.38f), iA});
        }
        return this.V;
    }

    private ColorStateList getMaterialThemeColorsTrackTintList() {
        if (this.W == null) {
            int iG = Vi.g(2130968869, this);
            int iG2 = Vi.g(2130968828, this);
            int iG3 = Vi.g(2130968847, this);
            this.W = new ColorStateList(b0, new int[]{Vi.m(iG, iG2, 0.54f), Vi.m(iG, iG3, 0.32f), Vi.m(iG, iG2, 0.12f), Vi.m(iG, iG3, 0.12f)});
        }
        return this.W;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a0 && getThumbTintList() == null) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
        }
        if (this.a0 && getTrackTintList() == null) {
            setTrackTintList(getMaterialThemeColorsTrackTintList());
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.a0 = z;
        if (z) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
            setTrackTintList(getMaterialThemeColorsTrackTintList());
        } else {
            setThumbTintList(null);
            setTrackTintList(null);
        }
    }
}
