package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import defpackage.AbstractC0363ib;
import defpackage.C0499m5;
import defpackage.C0535n5;
import defpackage.C0626po;
import defpackage.C0660qm;
import defpackage.C0706rx;
import defpackage.InterfaceC0327hb;
import java.text.DateFormat;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: compiled from: MonthAdapter.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class e extends BaseAdapter {
    public static final int h = C0706rx.e(null).getMaximum(4);
    public static final int i = (C0706rx.e(null).getMaximum(7) + C0706rx.e(null).getMaximum(5)) - 1;
    public final C0660qm b;
    public final InterfaceC0327hb<?> c;
    public Collection<Long> d;
    public C0535n5 e;
    public final a f;
    public final AbstractC0363ib g;

    public e(C0660qm c0660qm, InterfaceC0327hb<?> interfaceC0327hb, a aVar, AbstractC0363ib abstractC0363ib) {
        this.b = c0660qm;
        this.c = interfaceC0327hb;
        this.f = aVar;
        this.g = abstractC0363ib;
        this.d = interfaceC0327hb.h();
    }

    public final int b() {
        int firstDayOfWeek = this.f.f;
        C0660qm c0660qm = this.b;
        Calendar calendar = c0660qm.b;
        int i2 = calendar.get(7);
        if (firstDayOfWeek <= 0) {
            firstDayOfWeek = calendar.getFirstDayOfWeek();
        }
        int i3 = i2 - firstDayOfWeek;
        return i3 < 0 ? i3 + c0660qm.e : i3;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final Long getItem(int i2) {
        if (i2 < b() || i2 > d()) {
            return null;
        }
        int iB = (i2 - b()) + 1;
        Calendar calendarC = C0706rx.c(this.b.b);
        calendarC.set(5, iB);
        return Long.valueOf(calendarC.getTimeInMillis());
    }

    public final int d() {
        return (b() + this.b.f) - 1;
    }

    public final void e(TextView textView, long j, int i2) {
        boolean z;
        boolean z2;
        String str;
        C0499m5 c0499m5;
        boolean z3 = false;
        if (textView == null) {
            return;
        }
        Context context = textView.getContext();
        boolean z4 = C0706rx.d().getTimeInMillis() == j;
        InterfaceC0327hb<?> interfaceC0327hb = this.c;
        Iterator<C0626po<Long, Long>> it = interfaceC0327hb.d().iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            Long l = it.next().a;
            if (l != null && l.longValue() == j) {
                z = true;
                break;
            }
        }
        Iterator<C0626po<Long, Long>> it2 = interfaceC0327hb.d().iterator();
        while (true) {
            if (!it2.hasNext()) {
                z2 = false;
                break;
            }
            Long l2 = it2.next().b;
            if (l2 != null && l2.longValue() == j) {
                z2 = true;
                break;
            }
        }
        Calendar calendarD = C0706rx.d();
        Calendar calendarE = C0706rx.e(null);
        calendarE.setTimeInMillis(j);
        if (calendarD.get(1) == calendarE.get(1)) {
            Locale locale = Locale.getDefault();
            if (Build.VERSION.SDK_INT >= 24) {
                str = C0706rx.b("MMMEd", locale).format(new Date(j));
            } else {
                DateFormat dateInstance = DateFormat.getDateInstance(0, locale);
                dateInstance.setTimeZone(TimeZone.getTimeZone("UTC"));
                str = dateInstance.format(new Date(j));
            }
        } else {
            Locale locale2 = Locale.getDefault();
            if (Build.VERSION.SDK_INT >= 24) {
                str = C0706rx.b("yMMMEd", locale2).format(new Date(j));
            } else {
                DateFormat dateInstance2 = DateFormat.getDateInstance(0, locale2);
                dateInstance2.setTimeZone(TimeZone.getTimeZone("UTC"));
                str = dateInstance2.format(new Date(j));
            }
        }
        if (z4) {
            str = String.format(context.getString(2131820879), str);
        }
        if (z) {
            str = String.format(context.getString(2131820872), str);
        } else if (z2) {
            str = String.format(context.getString(2131820858), str);
        }
        textView.setContentDescription(str);
        if (this.f.d.e(j)) {
            textView.setEnabled(true);
            Iterator<Long> it3 = interfaceC0327hb.h().iterator();
            while (it3.hasNext()) {
                if (C0706rx.a(j) == C0706rx.a(it3.next().longValue())) {
                    z3 = true;
                    break;
                }
            }
            textView.setSelected(z3);
            if (z3) {
                c0499m5 = this.e.b;
            } else {
                c0499m5 = C0706rx.d().getTimeInMillis() == j ? this.e.c : this.e.a;
            }
        } else {
            textView.setEnabled(false);
            c0499m5 = this.e.g;
        }
        if (this.g == null || i2 == -1) {
            c0499m5.b(textView);
            return;
        }
        int i3 = this.b.d;
        c0499m5.b(textView);
        textView.setCompoundDrawables(null, null, null, null);
        textView.setContentDescription(str);
    }

    public final void f(MaterialCalendarGridView materialCalendarGridView, long j) {
        C0660qm c0660qmM = C0660qm.m(j);
        C0660qm c0660qm = this.b;
        if (c0660qmM.equals(c0660qm)) {
            Calendar calendarC = C0706rx.c(c0660qm.b);
            calendarC.setTimeInMillis(j);
            int i2 = calendarC.get(5);
            e((TextView) materialCalendarGridView.getChildAt((materialCalendarGridView.a().b() + (i2 - 1)) - materialCalendarGridView.getFirstVisiblePosition()), j, i2);
        }
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return i;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i2) {
        return i2 / this.b.e;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x005d  */
    @Override // android.widget.Adapter
    public final View getView(int i2, View view, ViewGroup viewGroup) {
        int i3;
        Context context = viewGroup.getContext();
        if (this.e == null) {
            this.e = new C0535n5(context);
        }
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(2131492956, viewGroup, false);
        }
        int iB = i2 - b();
        if (iB >= 0) {
            C0660qm c0660qm = this.b;
            if (iB >= c0660qm.f) {
                textView.setVisibility(8);
                textView.setEnabled(false);
                i3 = -1;
            } else {
                i3 = iB + 1;
                textView.setTag(c0660qm);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(i3)));
                textView.setVisibility(0);
                textView.setEnabled(true);
            }
        } else {
            textView.setVisibility(8);
            textView.setEnabled(false);
            i3 = -1;
        }
        Long item = getItem(i2);
        if (item != null) {
            e(textView, item.longValue(), i3);
        }
        return textView;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return true;
    }
}
