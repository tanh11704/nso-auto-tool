package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;

/* JADX INFO: compiled from: BaseMenuPresenter.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class a implements j {
    public final Context b;
    public Context c;
    public f d;
    public final LayoutInflater e;
    public j.a f;
    public final int g = 2131492867;
    public final int h = 2131492866;
    public k i;

    public a(Context context) {
        this.b = context;
        this.e = LayoutInflater.from(context);
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean c(h hVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public final void i(j.a aVar) {
        this.f = aVar;
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean j(h hVar) {
        return false;
    }
}
