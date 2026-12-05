package defpackage;

import android.view.ViewTreeObserver;
import com.google.android.material.floatingactionbutton.d;

/* JADX INFO: compiled from: FloatingActionButtonImpl.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Ie implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ d b;

    public Ie(d dVar) {
        this.b = dVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        d dVar = this.b;
        float rotation = dVar.w.getRotation();
        if (dVar.p == rotation) {
            return true;
        }
        dVar.p = rotation;
        dVar.q();
        return true;
    }
}
