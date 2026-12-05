package defpackage;

import android.view.View;
import com.google.android.material.datepicker.c;

/* JADX INFO: renamed from: cl, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MaterialCalendar.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class ViewOnClickListenerC0158cl implements View.OnClickListener {
    public final /* synthetic */ c b;

    public ViewOnClickListenerC0158cl(c cVar) {
        this.b = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        c cVar = this.b;
        int i = cVar.d0;
        if (i == 2) {
            cVar.h0(1);
        } else if (i == 1) {
            cVar.h0(2);
        }
    }
}
