package defpackage;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* JADX INFO: compiled from: BottomSheetBehavior.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class O4 implements InterfaceC0638q0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ BottomSheetBehavior b;

    public O4(BottomSheetBehavior bottomSheetBehavior, int i) {
        this.b = bottomSheetBehavior;
        this.a = i;
    }

    @Override // defpackage.InterfaceC0638q0
    public final boolean a(View view) {
        this.b.A(this.a);
        return true;
    }
}
