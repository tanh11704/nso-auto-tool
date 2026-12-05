package defpackage;

import androidx.lifecycle.c;
import androidx.lifecycle.d;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: MenuHostHelper.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Fl {
    public final Runnable a;
    public final CopyOnWriteArrayList<Ll> b = new CopyOnWriteArrayList<>();
    public final HashMap c = new HashMap();

    /* JADX INFO: compiled from: MenuHostHelper.java */
    public static class a {
        public final c a;
        public d b;

        public a(c cVar, d dVar) {
            this.a = cVar;
            this.b = dVar;
            cVar.a(dVar);
        }
    }

    public Fl(Runnable runnable) {
        this.a = runnable;
    }

    public final void a(Ll ll) {
        this.b.remove(ll);
        a aVar = (a) this.c.remove(ll);
        if (aVar != null) {
            aVar.a.c(aVar.b);
            aVar.b = null;
        }
        this.a.run();
    }
}
