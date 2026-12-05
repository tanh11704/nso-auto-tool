package defpackage;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.android.material.datepicker.c;
import com.google.android.material.datepicker.g;
import java.util.Calendar;

/* JADX INFO: compiled from: MaterialCalendar.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Wk implements View.OnClickListener {
    public final /* synthetic */ g b;
    public final /* synthetic */ c c;

    public Wk(c cVar, g gVar) {
        this.c = cVar;
        this.b = gVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        c cVar = this.c;
        int iH0 = ((LinearLayoutManager) cVar.g0.getLayoutManager()).H0() - 1;
        if (iH0 >= 0) {
            Calendar calendarC = C0706rx.c(this.b.c.b.b);
            calendarC.add(2, iH0);
            cVar.g0(new C0660qm(calendarC));
        }
    }
}
