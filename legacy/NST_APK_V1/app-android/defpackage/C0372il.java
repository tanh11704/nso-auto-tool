package defpackage;

import android.view.View;

/* JADX INFO: renamed from: il, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MaterialDatePicker.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0372il implements Hn {
    public final /* synthetic */ int b;
    public final /* synthetic */ View c;
    public final /* synthetic */ int d;

    public C0372il(View view, int i, int i2) {
        this.b = i;
        this.c = view;
        this.d = i2;
    }

    @Override // defpackage.Hn
    public final Ty b(View view, Ty ty) {
        int i = ty.a.f(7).b;
        int i2 = this.b;
        View view2 = this.c;
        if (i2 >= 0) {
            view2.getLayoutParams().height = i2 + i;
            view2.setLayoutParams(view2.getLayoutParams());
        }
        view2.setPadding(view2.getPaddingLeft(), this.d + i, view2.getPaddingRight(), view2.getPaddingBottom());
        return ty;
    }
}
