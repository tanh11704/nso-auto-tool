package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.f;
import java.util.ArrayList;

/* JADX INFO: renamed from: eu, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SupportActionModeWrapper.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0238eu extends ActionMode {
    public final Context a;
    public final AbstractC0889x0 b;

    /* JADX INFO: renamed from: eu$a */
    /* JADX INFO: compiled from: SupportActionModeWrapper.java */
    public static class a implements AbstractC0889x0.a {
        public final ActionMode.Callback a;
        public final Context b;
        public final ArrayList<C0238eu> c = new ArrayList<>();
        public final Ms<Menu, Menu> d = new Ms<>();

        public a(Context context, ActionMode.Callback callback) {
            this.b = context;
            this.a = callback;
        }

        @Override // defpackage.AbstractC0889x0.a
        public final boolean a(AbstractC0889x0 abstractC0889x0, MenuItem menuItem) {
            return this.a.onActionItemClicked(e(abstractC0889x0), new Il(this.b, (InterfaceMenuItemC0346hu) menuItem));
        }

        @Override // defpackage.AbstractC0889x0.a
        public final boolean b(AbstractC0889x0 abstractC0889x0, Menu menu) {
            C0238eu c0238euE = e(abstractC0889x0);
            Ms<Menu, Menu> ms = this.d;
            Menu orDefault = ms.getOrDefault(menu, null);
            if (orDefault == null) {
                orDefault = new Ml(this.b, (InterfaceMenuC0274fu) menu);
                ms.put(menu, orDefault);
            }
            return this.a.onPrepareActionMode(c0238euE, orDefault);
        }

        @Override // defpackage.AbstractC0889x0.a
        public final void c(AbstractC0889x0 abstractC0889x0) {
            this.a.onDestroyActionMode(e(abstractC0889x0));
        }

        @Override // defpackage.AbstractC0889x0.a
        public final boolean d(AbstractC0889x0 abstractC0889x0, f fVar) {
            C0238eu c0238euE = e(abstractC0889x0);
            Ms<Menu, Menu> ms = this.d;
            Menu orDefault = ms.getOrDefault(fVar, null);
            if (orDefault == null) {
                orDefault = new Ml(this.b, fVar);
                ms.put(fVar, orDefault);
            }
            return this.a.onCreateActionMode(c0238euE, orDefault);
        }

        public final C0238eu e(AbstractC0889x0 abstractC0889x0) {
            ArrayList<C0238eu> arrayList = this.c;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                C0238eu c0238eu = arrayList.get(i);
                if (c0238eu != null && c0238eu.b == abstractC0889x0) {
                    return c0238eu;
                }
            }
            C0238eu c0238eu2 = new C0238eu(this.b, abstractC0889x0);
            arrayList.add(c0238eu2);
            return c0238eu2;
        }
    }

    public C0238eu(Context context, AbstractC0889x0 abstractC0889x0) {
        this.a = context;
        this.b = abstractC0889x0;
    }

    @Override // android.view.ActionMode
    public final void finish() {
        this.b.c();
    }

    @Override // android.view.ActionMode
    public final View getCustomView() {
        return this.b.d();
    }

    @Override // android.view.ActionMode
    public final Menu getMenu() {
        return new Ml(this.a, this.b.e());
    }

    @Override // android.view.ActionMode
    public final MenuInflater getMenuInflater() {
        return this.b.f();
    }

    @Override // android.view.ActionMode
    public final CharSequence getSubtitle() {
        return this.b.g();
    }

    @Override // android.view.ActionMode
    public final Object getTag() {
        return this.b.b;
    }

    @Override // android.view.ActionMode
    public final CharSequence getTitle() {
        return this.b.h();
    }

    @Override // android.view.ActionMode
    public final boolean getTitleOptionalHint() {
        return this.b.c;
    }

    @Override // android.view.ActionMode
    public final void invalidate() {
        this.b.i();
    }

    @Override // android.view.ActionMode
    public final boolean isTitleOptional() {
        return this.b.j();
    }

    @Override // android.view.ActionMode
    public final void setCustomView(View view) {
        this.b.k(view);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(CharSequence charSequence) {
        this.b.m(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTag(Object obj) {
        this.b.b = obj;
    }

    @Override // android.view.ActionMode
    public final void setTitle(CharSequence charSequence) {
        this.b.o(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTitleOptionalHint(boolean z) {
        this.b.p(z);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(int i) {
        this.b.l(i);
    }

    @Override // android.view.ActionMode
    public final void setTitle(int i) {
        this.b.n(i);
    }
}
