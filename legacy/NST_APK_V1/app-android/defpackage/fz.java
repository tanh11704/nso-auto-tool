package defpackage;

import android.view.View;
import com.google.android.material.datepicker.a;
import com.google.android.material.datepicker.c;
import java.util.Calendar;

/* JADX INFO: compiled from: YearGridAdapter.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class fz implements View.OnClickListener {
    public final /* synthetic */ int b;
    public final /* synthetic */ gz c;

    public fz(gz gzVar, int i) {
        this.c = gzVar;
        this.b = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        gz gzVar = this.c;
        C0660qm c0660qmL = C0660qm.l(this.b, gzVar.c.c0.c);
        c<?> cVar = gzVar.c;
        a aVar = cVar.a0;
        C0660qm c0660qm = aVar.b;
        Calendar calendar = c0660qm.b;
        Calendar calendar2 = c0660qmL.b;
        if (calendar2.compareTo(calendar) < 0) {
            c0660qmL = c0660qm;
        } else {
            C0660qm c0660qm2 = aVar.c;
            if (calendar2.compareTo(c0660qm2.b) > 0) {
                c0660qmL = c0660qm2;
            }
        }
        cVar.g0(c0660qmL);
        cVar.h0(1);
    }
}
