package defpackage;

import android.view.View;
import com.google.android.material.sidesheet.SideSheetBehavior;
import javax.microedition.lcdui.Form;

/* JADX INFO: renamed from: qf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class RunnableC0653qf implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ RunnableC0653qf(int i, int i2, Object obj) {
        this.b = i2;
        this.d = obj;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                ((Form) this.d).lambda$delete$3(this.c);
                break;
            case 1:
                ((Yq.f) this.d).b(this.c);
                break;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.d;
                View view = (View) sideSheetBehavior.o.get();
                if (view != null) {
                    sideSheetBehavior.u(view, this.c, false);
                }
                break;
        }
    }
}
