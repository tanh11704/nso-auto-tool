package defpackage;

import android.app.Dialog;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.d;

/* JADX INFO: compiled from: NewItemFragment.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class Zm extends DialogInterfaceOnCancelListenerC0256fc {
    public a n0 = null;

    /* JADX INFO: compiled from: NewItemFragment.java */
    public interface a {
    }

    @Override // defpackage.DialogInterfaceOnCancelListenerC0256fc
    public final Dialog g0() {
        d.a aVar = new d.a(g());
        AlertController.b bVar = aVar.a;
        bVar.v = null;
        bVar.u = 2131492982;
        aVar.h(2131820902);
        aVar.d(2131820903, null);
        aVar.f(2131820904, null);
        d dVarA = aVar.a();
        dVarA.setOnShowListener(new Ym(this));
        return dVarA;
    }

    public abstract boolean i0(String str);

    @Override // defpackage.ComponentCallbacksC0760tf
    public final void s() {
        this.F = true;
    }
}
