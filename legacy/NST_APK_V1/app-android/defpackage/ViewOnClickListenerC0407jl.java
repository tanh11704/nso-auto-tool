package defpackage;

import android.view.View;
import com.google.android.material.datepicker.d;

/* JADX INFO: renamed from: jl, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MaterialDatePicker.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class ViewOnClickListenerC0407jl implements View.OnClickListener {
    public final /* synthetic */ d b;

    public ViewOnClickListenerC0407jl(d dVar) {
        this.b = dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        d dVar = this.b;
        dVar.J0.setEnabled(dVar.i0().f());
        dVar.H0.toggle();
        dVar.m0(dVar.H0);
        dVar.l0();
    }
}
