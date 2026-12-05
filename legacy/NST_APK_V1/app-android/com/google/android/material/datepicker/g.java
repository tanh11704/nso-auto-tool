package com.google.android.material.datepicker;

import android.R;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.AbstractC0363ib;
import defpackage.C0660qm;
import defpackage.C0706rx;
import defpackage.Ex;
import defpackage.Fx;
import defpackage.InterfaceC0327hb;
import java.util.Calendar;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: MonthsPagerAdapter.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class g extends RecyclerView.e<a> {
    public final com.google.android.material.datepicker.a c;
    public final InterfaceC0327hb<?> d;
    public final AbstractC0363ib e;
    public final c.d f;
    public final int g;

    /* JADX INFO: compiled from: MonthsPagerAdapter.java */
    public static class a extends RecyclerView.A {
        public final TextView u;
        public final MaterialCalendarGridView v;

        public a(LinearLayout linearLayout, boolean z) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(2131296656);
            this.u = textView;
            AtomicInteger atomicInteger = Fx.a;
            new Ex().d(textView, Boolean.TRUE);
            this.v = (MaterialCalendarGridView) linearLayout.findViewById(2131296651);
            if (z) {
                return;
            }
            textView.setVisibility(8);
        }
    }

    public g(ContextThemeWrapper contextThemeWrapper, InterfaceC0327hb interfaceC0327hb, com.google.android.material.datepicker.a aVar, AbstractC0363ib abstractC0363ib, c.C0043c c0043c) {
        C0660qm c0660qm = aVar.b;
        C0660qm c0660qm2 = aVar.e;
        if (c0660qm.b.compareTo(c0660qm2.b) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (c0660qm2.b.compareTo(aVar.c.b) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        this.g = (contextThemeWrapper.getResources().getDimensionPixelSize(2131165794) * e.h) + (d.k0(contextThemeWrapper, R.attr.windowFullscreen) ? contextThemeWrapper.getResources().getDimensionPixelSize(2131165794) : 0);
        this.c = aVar;
        this.d = interfaceC0327hb;
        this.e = abstractC0363ib;
        this.f = c0043c;
        f(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.e
    public final int a() {
        return this.c.h;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.e
    public final long b(int i) {
        Calendar calendarC = C0706rx.c(this.c.b.b);
        calendarC.add(2, i);
        return new C0660qm(calendarC).b.getTimeInMillis();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.e
    public final void d(RecyclerView.A a2, int i) {
        a aVar = (a) a2;
        com.google.android.material.datepicker.a aVar2 = this.c;
        Calendar calendarC = C0706rx.c(aVar2.b.b);
        calendarC.add(2, i);
        C0660qm c0660qm = new C0660qm(calendarC);
        aVar.u.setText(c0660qm.n());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) aVar.v.findViewById(2131296651);
        if (materialCalendarGridView.a() == null || !c0660qm.equals(materialCalendarGridView.a().b)) {
            e eVar = new e(c0660qm, this.d, aVar2, this.e);
            materialCalendarGridView.setNumColumns(c0660qm.e);
            materialCalendarGridView.setAdapter((ListAdapter) eVar);
        } else {
            materialCalendarGridView.invalidate();
            e eVarA = materialCalendarGridView.a();
            Iterator<Long> it = eVarA.d.iterator();
            while (it.hasNext()) {
                eVarA.f(materialCalendarGridView, it.next().longValue());
            }
            InterfaceC0327hb<?> interfaceC0327hb = eVarA.c;
            if (interfaceC0327hb != null) {
                Iterator<Long> it2 = interfaceC0327hb.h().iterator();
                while (it2.hasNext()) {
                    eVarA.f(materialCalendarGridView, it2.next().longValue());
                }
                eVarA.d = interfaceC0327hb.h();
            }
        }
        materialCalendarGridView.setOnItemClickListener(new f(this, materialCalendarGridView));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.e
    public final RecyclerView.A e(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(2131492961, viewGroup, false);
        if (!d.k0(viewGroup.getContext(), R.attr.windowFullscreen)) {
            return new a(linearLayout, false);
        }
        linearLayout.setLayoutParams(new RecyclerView.n(-1, this.g));
        return new a(linearLayout, true);
    }
}
