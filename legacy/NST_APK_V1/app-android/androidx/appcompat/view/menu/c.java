package androidx.appcompat.view.menu;

import android.view.MenuItem;

/* JADX INFO: compiled from: CascadingMenuPopup.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class c implements Runnable {
    public final /* synthetic */ b.d b;
    public final /* synthetic */ MenuItem c;
    public final /* synthetic */ f d;
    public final /* synthetic */ b.c e;

    public c(b.c cVar, b.d dVar, h hVar, f fVar) {
        this.e = cVar;
        this.b = dVar;
        this.c = hVar;
        this.d = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b.d dVar = this.b;
        if (dVar != null) {
            b.c cVar = this.e;
            b.this.B = true;
            dVar.b.c(false);
            b.this.B = false;
        }
        MenuItem menuItem = this.c;
        if (menuItem.isEnabled() && menuItem.hasSubMenu()) {
            this.d.q(menuItem, null, 4);
        }
    }
}
