package defpackage;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.a;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: tt, reason: case insensitive filesystem */
/* JADX INFO: compiled from: StandaloneActionMode.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0774tt extends AbstractC0889x0 implements f.a {
    public final Context d;
    public final ActionBarContextView e;
    public final AbstractC0889x0.a f;
    public WeakReference<View> g;
    public boolean h;
    public final f i;

    public C0774tt(Context context, ActionBarContextView actionBarContextView, U1.f fVar) {
        this.d = context;
        this.e = actionBarContextView;
        this.f = fVar;
        f fVar2 = new f(actionBarContextView.getContext());
        fVar2.l = 1;
        this.i = fVar2;
        fVar2.e = this;
    }

    @Override // androidx.appcompat.view.menu.f.a
    public final boolean a(f fVar, MenuItem menuItem) {
        return this.f.a(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.f.a
    public final void b(f fVar) {
        i();
        a aVar = this.e.e;
        if (aVar != null) {
            aVar.l();
        }
    }

    @Override // defpackage.AbstractC0889x0
    public final void c() {
        if (this.h) {
            return;
        }
        this.h = true;
        this.f.c(this);
    }

    @Override // defpackage.AbstractC0889x0
    public final View d() {
        WeakReference<View> weakReference = this.g;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // defpackage.AbstractC0889x0
    public final f e() {
        return this.i;
    }

    @Override // defpackage.AbstractC0889x0
    public final MenuInflater f() {
        return new C0310gu(this.e.getContext());
    }

    @Override // defpackage.AbstractC0889x0
    public final CharSequence g() {
        return this.e.getSubtitle();
    }

    @Override // defpackage.AbstractC0889x0
    public final CharSequence h() {
        return this.e.getTitle();
    }

    @Override // defpackage.AbstractC0889x0
    public final void i() {
        this.f.b(this, this.i);
    }

    @Override // defpackage.AbstractC0889x0
    public final boolean j() {
        return this.e.t;
    }

    @Override // defpackage.AbstractC0889x0
    public final void k(View view) {
        this.e.setCustomView(view);
        this.g = view != null ? new WeakReference<>(view) : null;
    }

    @Override // defpackage.AbstractC0889x0
    public final void l(int i) {
        m(this.d.getString(i));
    }

    @Override // defpackage.AbstractC0889x0
    public final void m(CharSequence charSequence) {
        this.e.setSubtitle(charSequence);
    }

    @Override // defpackage.AbstractC0889x0
    public final void n(int i) {
        o(this.d.getString(i));
    }

    @Override // defpackage.AbstractC0889x0
    public final void o(CharSequence charSequence) {
        this.e.setTitle(charSequence);
    }

    @Override // defpackage.AbstractC0889x0
    public final void p(boolean z) {
        this.c = z;
        this.e.setTitleOptional(z);
    }
}
