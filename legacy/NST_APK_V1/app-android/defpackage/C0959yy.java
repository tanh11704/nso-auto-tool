package defpackage;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: yy, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Visibility.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0959yy extends Aw {
    public final /* synthetic */ ViewGroup a;
    public final /* synthetic */ View b;
    public final /* synthetic */ View c;
    public final /* synthetic */ AbstractC0995zy d;

    public C0959yy(AbstractC0995zy abstractC0995zy, ViewGroup viewGroup, View view, View view2) {
        this.d = abstractC0995zy;
        this.a = viewGroup;
        this.b = view;
        this.c = view2;
    }

    @Override // defpackage.Aw, defpackage.AbstractC0921xw.d
    public final void b() {
        Lx.a(this.a).e(this.b);
    }

    @Override // defpackage.Aw, defpackage.AbstractC0921xw.d
    public final void c() {
        View view = this.b;
        if (view.getParent() == null) {
            Lx.a(this.a).b(view);
        } else {
            this.d.c();
        }
    }

    @Override // defpackage.AbstractC0921xw.d
    public final void d(AbstractC0921xw abstractC0921xw) {
        this.c.setTag(2131296761, null);
        Lx.a(this.a).e(this.b);
        abstractC0921xw.u(this);
    }
}
