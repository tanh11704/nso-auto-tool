package defpackage;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: renamed from: jb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DaysOfWeekAdapter.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0397jb extends BaseAdapter {
    public static final int e;
    public final Calendar b;
    public final int c;
    public final int d;

    static {
        e = Build.VERSION.SDK_INT >= 26 ? 4 : 1;
    }

    public C0397jb() {
        Calendar calendarE = C0706rx.e(null);
        this.b = calendarE;
        this.c = calendarE.getMaximum(7);
        this.d = calendarE.getFirstDayOfWeek();
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.c;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        int i2 = this.c;
        if (i >= i2) {
            return null;
        }
        int i3 = i + this.d;
        if (i3 > i2) {
            i3 -= i2;
        }
        return Integer.valueOf(i3);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return 0L;
    }

    @Override // android.widget.Adapter
    @SuppressLint({"WrongConstant"})
    public final View getView(int i, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(2131492957, viewGroup, false);
        }
        int i2 = i + this.d;
        int i3 = this.c;
        if (i2 > i3) {
            i2 -= i3;
        }
        Calendar calendar = this.b;
        calendar.set(7, i2);
        textView.setText(calendar.getDisplayName(7, e, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(2131820857), calendar.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }

    public C0397jb(int i) {
        Calendar calendarE = C0706rx.e(null);
        this.b = calendarE;
        this.c = calendarE.getMaximum(7);
        this.d = i;
    }
}
