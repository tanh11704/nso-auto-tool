package defpackage;

import androidx.appcompat.view.menu.h;
import androidx.appcompat.widget.Toolbar;
import androidx.camera.core.e;

/* JADX INFO: renamed from: ew, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class RunnableC0240ew implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ RunnableC0240ew(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                Toolbar.f fVar = ((Toolbar) this.c).N;
                h hVar = fVar == null ? null : fVar.c;
                if (hVar != null) {
                    hVar.collapseActionView();
                }
                break;
            case 1:
                ((ViewOnLongClickListenerC0418jw) this.c).c(false);
                break;
            case 2:
                Fw fw = (Fw) this.c;
                fw.c.removeCallbacks(fw.e);
                Runnable runnable = fw.g;
                fw.g = null;
                if (runnable != null) {
                    runnable.run();
                }
                break;
            default:
                ((e) this.c).d();
                break;
        }
    }
}
