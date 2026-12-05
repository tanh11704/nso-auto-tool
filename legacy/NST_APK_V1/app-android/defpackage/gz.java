package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.c;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: YearGridAdapter.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class gz extends RecyclerView.e<a> {
    public final c<?> c;

    /* JADX INFO: compiled from: YearGridAdapter.java */
    public static class a extends RecyclerView.A {
        public final TextView u;

        public a(TextView textView) {
            super(textView);
            this.u = textView;
        }
    }

    public gz(c<?> cVar) {
        this.c = cVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.e
    public final int a() {
        return this.c.a0.g;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.e
    public final void d(RecyclerView.A a2, int i) {
        c<?> cVar = this.c;
        int i2 = cVar.a0.b.d + i;
        String str = String.format(Locale.getDefault(), "%d", Integer.valueOf(i2));
        TextView textView = ((a) a2).u;
        textView.setText(str);
        Context context = textView.getContext();
        textView.setContentDescription(C0706rx.d().get(1) == i2 ? String.format(context.getString(2131820863), Integer.valueOf(i2)) : String.format(context.getString(2131820864), Integer.valueOf(i2)));
        C0535n5 c0535n5 = cVar.e0;
        Calendar calendarD = C0706rx.d();
        C0499m5 c0499m5 = calendarD.get(1) == i2 ? c0535n5.f : c0535n5.d;
        Iterator<Long> it = cVar.Z.h().iterator();
        while (it.hasNext()) {
            calendarD.setTimeInMillis(it.next().longValue());
            if (calendarD.get(1) == i2) {
                c0499m5 = c0535n5.e;
            }
        }
        c0499m5.b(textView);
        textView.setOnClickListener(new fz(this, i2));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.e
    public final RecyclerView.A e(ViewGroup viewGroup, int i) {
        return new a((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(2131492965, viewGroup, false));
    }
}
