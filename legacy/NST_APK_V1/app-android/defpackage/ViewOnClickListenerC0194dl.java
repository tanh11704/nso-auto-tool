package defpackage;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.c;
import com.google.android.material.datepicker.g;
import java.util.Calendar;

/* JADX INFO: renamed from: dl, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MaterialCalendar.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class ViewOnClickListenerC0194dl implements View.OnClickListener {
    public final /* synthetic */ g b;
    public final /* synthetic */ c c;

    public ViewOnClickListenerC0194dl(c cVar, g gVar) {
        this.c = cVar;
        this.b = gVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        c cVar = this.c;
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) cVar.g0.getLayoutManager();
        View viewJ0 = linearLayoutManager.J0(0, linearLayoutManager.v(), false);
        int iE = (viewJ0 == null ? -1 : RecyclerView.m.E(viewJ0)) + 1;
        if (iE < cVar.g0.getAdapter().a()) {
            Calendar calendarC = C0706rx.c(this.b.c.b.b);
            calendarC.add(2, iE);
            cVar.g0(new C0660qm(calendarC));
        }
    }
}
