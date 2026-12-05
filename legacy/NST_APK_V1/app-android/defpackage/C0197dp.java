package defpackage;

import android.view.MenuItem;
import androidx.appcompat.view.menu.f;
import ru.playsoftware.j2meloader.config.ConfigActivity;

/* JADX INFO: renamed from: dp, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PopupMenu.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0197dp implements f.a {
    public final /* synthetic */ C0269fp b;

    public C0197dp(C0269fp c0269fp) {
        this.b = c0269fp;
    }

    @Override // androidx.appcompat.view.menu.f.a
    public final boolean a(f fVar, MenuItem menuItem) {
        C0269fp.a aVar = this.b.c;
        if (aVar == null) {
            return false;
        }
        S2 s2 = (S2) aVar;
        s2.getClass();
        int i = ConfigActivity.q;
        ConfigActivity configActivity = (ConfigActivity) s2.c;
        configActivity.getClass();
        String string = menuItem.getTitle().toString();
        int iIndexOf = string.indexOf(" x ");
        configActivity.p.F.setText(string.substring(0, iIndexOf));
        configActivity.p.D.setText(string.substring(iIndexOf + 3));
        return true;
    }

    @Override // androidx.appcompat.view.menu.f.a
    public final void b(f fVar) {
    }
}
