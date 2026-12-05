package defpackage;

import android.os.Build;
import android.text.format.DateUtils;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.datepicker.c;
import com.google.android.material.datepicker.g;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: renamed from: bl, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MaterialCalendar.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0123bl extends RecyclerView.q {
    public final /* synthetic */ g a;
    public final /* synthetic */ MaterialButton b;
    public final /* synthetic */ c c;

    public C0123bl(c cVar, g gVar, MaterialButton materialButton) {
        this.c = cVar;
        this.a = gVar;
        this.b = materialButton;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 0) {
            CharSequence text = this.b.getText();
            if (Build.VERSION.SDK_INT >= 16) {
                recyclerView.announceForAccessibility(text);
            } else {
                recyclerView.sendAccessibilityEvent(2048);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int iH0;
        c cVar = this.c;
        if (i < 0) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) cVar.g0.getLayoutManager();
            View viewJ0 = linearLayoutManager.J0(0, linearLayoutManager.v(), false);
            iH0 = viewJ0 == null ? -1 : RecyclerView.m.E(viewJ0);
        } else {
            iH0 = ((LinearLayoutManager) cVar.g0.getLayoutManager()).H0();
        }
        g gVar = this.a;
        Calendar calendarC = C0706rx.c(gVar.c.b.b);
        calendarC.add(2, iH0);
        cVar.c0 = new C0660qm(calendarC);
        Calendar calendarC2 = C0706rx.c(gVar.c.b.b);
        calendarC2.add(2, iH0);
        calendarC2.set(5, 1);
        Calendar calendarC3 = C0706rx.c(calendarC2);
        calendarC3.get(2);
        calendarC3.get(1);
        calendarC3.getMaximum(7);
        calendarC3.getActualMaximum(5);
        calendarC3.getTimeInMillis();
        long timeInMillis = calendarC3.getTimeInMillis();
        this.b.setText(Build.VERSION.SDK_INT >= 24 ? C0706rx.b("yMMMM", Locale.getDefault()).format(new Date(timeInMillis)) : DateUtils.formatDateTime(null, timeInMillis, 8228));
    }
}
