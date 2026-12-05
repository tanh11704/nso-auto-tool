package com.google.android.material.theme;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatCheckBox;
import com.google.android.material.button.MaterialButton;
import defpackage.C0301gl;
import defpackage.C0479ll;
import defpackage.C0568o2;
import defpackage.C0623pl;
import defpackage.C0927y2;
import defpackage.C2;
import defpackage.L1;
import defpackage.N1;
import defpackage.Uk;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class MaterialComponentsViewInflater extends C2 {
    @Override // defpackage.C2
    public final L1 a(Context context, AttributeSet attributeSet) {
        return new Uk(context, attributeSet);
    }

    @Override // defpackage.C2
    public final N1 b(Context context, AttributeSet attributeSet) {
        return new MaterialButton(context, attributeSet);
    }

    @Override // defpackage.C2
    public final AppCompatCheckBox c(Context context, AttributeSet attributeSet) {
        return new C0301gl(context, attributeSet);
    }

    @Override // defpackage.C2
    public final C0568o2 d(Context context, AttributeSet attributeSet) {
        return new C0479ll(context, attributeSet);
    }

    @Override // defpackage.C2
    public final C0927y2 e(Context context, AttributeSet attributeSet) {
        return new C0623pl(context, attributeSet);
    }
}
