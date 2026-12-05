package androidx.recyclerview.widget;

import defpackage.C0795ue;

/* JADX INFO: compiled from: SortedListAdapterCallback.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class C<T2> extends B.b<T2> {
    public final RecyclerView.e a;

    public C(C0795ue c0795ue) {
        this.a = c0795ue;
    }

    @Override // defpackage.Uj
    public final void a(int i, int i2) {
        this.a.a.e(i, i2);
    }

    @Override // defpackage.Uj
    public final void b(int i, int i2) {
        this.a.a.d(i, i2);
    }

    @Override // androidx.recyclerview.widget.B.b, defpackage.Uj
    public final void c(int i, int i2, Object obj) {
        this.a.a.c(i, i2, obj);
    }
}
