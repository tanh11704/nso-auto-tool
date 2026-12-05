package com.google.android.material.datepicker;

import android.view.View;
import android.widget.AdapterView;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.Pn;
import java.util.Iterator;

/* JADX INFO: compiled from: MonthsPagerAdapter.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class f implements AdapterView.OnItemClickListener {
    public final /* synthetic */ MaterialCalendarGridView b;
    public final /* synthetic */ g c;

    public f(g gVar, MaterialCalendarGridView materialCalendarGridView) {
        this.c = gVar;
        this.b = materialCalendarGridView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        MaterialCalendarGridView materialCalendarGridView = this.b;
        e eVarA = materialCalendarGridView.a();
        if (i < eVarA.b() || i > eVarA.d()) {
            return;
        }
        c.d dVar = this.c.f;
        long jLongValue = materialCalendarGridView.a().getItem(i).longValue();
        c cVar = c.this;
        if (cVar.a0.d.e(jLongValue)) {
            cVar.Z.a();
            Iterator it = cVar.X.iterator();
            while (it.hasNext()) {
                ((Pn) it.next()).a(cVar.Z.i());
            }
            cVar.g0.getAdapter().a.b();
            RecyclerView recyclerView = cVar.f0;
            if (recyclerView != null) {
                recyclerView.getAdapter().a.b();
            }
        }
    }
}
