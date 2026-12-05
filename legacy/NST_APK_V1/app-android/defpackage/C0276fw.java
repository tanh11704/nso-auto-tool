package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.Window;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: fw, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ToolbarActionBar.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0276fw extends AbstractC0709s0 {
    public final androidx.appcompat.widget.e a;
    public final Window.Callback b;
    public final e c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final ArrayList<AbstractC0709s0.b> g = new ArrayList<>();
    public final a h = new a();

    /* JADX INFO: renamed from: fw$a */
    /* JADX INFO: compiled from: ToolbarActionBar.java */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C0276fw c0276fw = C0276fw.this;
            Window.Callback callback = c0276fw.b;
            Menu menuU = c0276fw.u();
            f fVar = menuU instanceof f ? (f) menuU : null;
            if (fVar != null) {
                fVar.x();
            }
            try {
                menuU.clear();
                if (!callback.onCreatePanelMenu(0, menuU) || !callback.onPreparePanel(0, null, menuU)) {
                    menuU.clear();
                }
            } finally {
                if (fVar != null) {
                    fVar.w();
                }
            }
        }
    }

    /* JADX INFO: renamed from: fw$b */
    /* JADX INFO: compiled from: ToolbarActionBar.java */
    public class b implements Toolbar.h {
        public b() {
        }
    }

    /* JADX INFO: renamed from: fw$c */
    /* JADX INFO: compiled from: ToolbarActionBar.java */
    public final class c implements j.a {
        public boolean b;

        public c() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final void a(f fVar, boolean z) {
            if (this.b) {
                return;
            }
            this.b = true;
            C0276fw c0276fw = C0276fw.this;
            c0276fw.a.i();
            c0276fw.b.onPanelClosed(108, fVar);
            this.b = false;
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final boolean b(f fVar) {
            C0276fw.this.b.onMenuOpened(108, fVar);
            return true;
        }
    }

    /* JADX INFO: renamed from: fw$d */
    /* JADX INFO: compiled from: ToolbarActionBar.java */
    public final class d implements f.a {
        public d() {
        }

        @Override // androidx.appcompat.view.menu.f.a
        public final boolean a(f fVar, MenuItem menuItem) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.f.a
        public final void b(f fVar) {
            androidx.appcompat.widget.a aVar;
            C0276fw c0276fw = C0276fw.this;
            ActionMenuView actionMenuView = c0276fw.a.a.b;
            boolean z = (actionMenuView == null || (aVar = actionMenuView.f) == null || !aVar.k()) ? false : true;
            Window.Callback callback = c0276fw.b;
            if (z) {
                callback.onPanelClosed(108, fVar);
            } else if (callback.onPreparePanel(0, null, fVar)) {
                callback.onMenuOpened(108, fVar);
            }
        }
    }

    /* JADX INFO: renamed from: fw$e */
    /* JADX INFO: compiled from: ToolbarActionBar.java */
    public class e implements U1.d {
        public e() {
        }
    }

    public C0276fw(Toolbar toolbar, CharSequence charSequence, Window.Callback callback) {
        b bVar = new b();
        toolbar.getClass();
        androidx.appcompat.widget.e eVar = new androidx.appcompat.widget.e(toolbar, false);
        this.a = eVar;
        callback.getClass();
        this.b = callback;
        eVar.l = callback;
        toolbar.setOnMenuItemClickListener(bVar);
        eVar.setWindowTitle(charSequence);
        this.c = new e();
    }

    @Override // defpackage.AbstractC0709s0
    public final boolean a() {
        return this.a.f();
    }

    @Override // defpackage.AbstractC0709s0
    public final boolean b() {
        androidx.appcompat.widget.e eVar = this.a;
        Toolbar.f fVar = eVar.a.N;
        if (fVar == null || fVar.c == null) {
            return false;
        }
        eVar.collapseActionView();
        return true;
    }

    @Override // defpackage.AbstractC0709s0
    public final void c(boolean z) {
        if (z == this.f) {
            return;
        }
        this.f = z;
        ArrayList<AbstractC0709s0.b> arrayList = this.g;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            arrayList.get(i).a();
        }
    }

    @Override // defpackage.AbstractC0709s0
    public final int d() {
        return this.a.b;
    }

    @Override // defpackage.AbstractC0709s0
    public final Context e() {
        return this.a.a.getContext();
    }

    @Override // defpackage.AbstractC0709s0
    public final void f() {
        this.a.j(8);
    }

    @Override // defpackage.AbstractC0709s0
    public final boolean g() {
        androidx.appcompat.widget.e eVar = this.a;
        Toolbar toolbar = eVar.a;
        a aVar = this.h;
        toolbar.removeCallbacks(aVar);
        Fx.z(eVar.a, aVar);
        return true;
    }

    @Override // defpackage.AbstractC0709s0
    public final void i() {
        this.a.a.removeCallbacks(this.h);
    }

    @Override // defpackage.AbstractC0709s0
    public final boolean j(int i, KeyEvent keyEvent) {
        Menu menuU = u();
        if (menuU == null) {
            return false;
        }
        menuU.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuU.performShortcut(i, keyEvent, 0);
    }

    @Override // defpackage.AbstractC0709s0
    public final boolean k(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            l();
        }
        return true;
    }

    @Override // defpackage.AbstractC0709s0
    public final boolean l() {
        return this.a.a.s();
    }

    @Override // defpackage.AbstractC0709s0
    public final void n(boolean z) {
        androidx.appcompat.widget.e eVar = this.a;
        eVar.l((eVar.b & (-5)) | 4);
    }

    @Override // defpackage.AbstractC0709s0
    public final void o(float f) {
        Toolbar toolbar = this.a.a;
        AtomicInteger atomicInteger = Fx.a;
        if (Build.VERSION.SDK_INT >= 21) {
            Fx.i.s(toolbar, f);
        }
    }

    @Override // defpackage.AbstractC0709s0
    public final void q() {
        androidx.appcompat.widget.e eVar = this.a;
        eVar.setTitle(eVar.a.getContext().getText(2131820961));
    }

    @Override // defpackage.AbstractC0709s0
    public final void r(String str) {
        this.a.setTitle(str);
    }

    @Override // defpackage.AbstractC0709s0
    public final void s(CharSequence charSequence) {
        this.a.setWindowTitle(charSequence);
    }

    public final Menu u() {
        boolean z = this.e;
        androidx.appcompat.widget.e eVar = this.a;
        if (!z) {
            c cVar = new c();
            d dVar = new d();
            Toolbar toolbar = eVar.a;
            toolbar.O = cVar;
            toolbar.P = dVar;
            ActionMenuView actionMenuView = toolbar.b;
            if (actionMenuView != null) {
                actionMenuView.g = cVar;
                actionMenuView.h = dVar;
            }
            this.e = true;
        }
        return eVar.a.getMenu();
    }

    @Override // defpackage.AbstractC0709s0
    public final void h() {
    }

    @Override // defpackage.AbstractC0709s0
    public final void m(boolean z) {
    }

    @Override // defpackage.AbstractC0709s0
    public final void p(boolean z) {
    }
}
