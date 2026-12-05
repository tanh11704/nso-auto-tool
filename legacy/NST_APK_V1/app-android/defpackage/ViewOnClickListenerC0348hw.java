package defpackage;

import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.e;

/* JADX INFO: renamed from: hw, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ToolbarWidgetWrapper.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class ViewOnClickListenerC0348hw implements View.OnClickListener {
    public final C0853w0 b;
    public final /* synthetic */ e c;

    public ViewOnClickListenerC0348hw(e eVar) {
        this.c = eVar;
        this.b = new C0853w0(eVar.a.getContext(), eVar.i);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        e eVar = this.c;
        Window.Callback callback = eVar.l;
        if (callback == null || !eVar.m) {
            return;
        }
        callback.onMenuItemSelected(0, this.b);
    }
}
