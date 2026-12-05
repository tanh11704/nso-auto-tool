package defpackage;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.c;
import java.util.Calendar;

/* JADX INFO: compiled from: MaterialCalendar.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Zk extends RecyclerView.l {
    public final Calendar a = C0706rx.e(null);
    public final Calendar b = C0706rx.e(null);
    public final /* synthetic */ c c;

    public Zk(c cVar) {
        this.c = cVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void d(Canvas canvas, RecyclerView recyclerView) {
        Long l;
        if ((recyclerView.getAdapter() instanceof gz) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
            gz gzVar = (gz) recyclerView.getAdapter();
            GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
            c cVar = this.c;
            for (C0626po<Long, Long> c0626po : cVar.Z.d()) {
                Long l2 = c0626po.a;
                if (l2 != null && (l = c0626po.b) != null) {
                    long jLongValue = l2.longValue();
                    Calendar calendar = this.a;
                    calendar.setTimeInMillis(jLongValue);
                    long jLongValue2 = l.longValue();
                    Calendar calendar2 = this.b;
                    calendar2.setTimeInMillis(jLongValue2);
                    int i = calendar.get(1) - gzVar.c.a0.b.d;
                    int i2 = calendar2.get(1) - gzVar.c.a0.b.d;
                    View viewQ = gridLayoutManager.q(i);
                    View viewQ2 = gridLayoutManager.q(i2);
                    int i3 = gridLayoutManager.F;
                    int i4 = i / i3;
                    int i5 = i2 / i3;
                    int i6 = i4;
                    while (i6 <= i5) {
                        View viewQ3 = gridLayoutManager.q(gridLayoutManager.F * i6);
                        if (viewQ3 != null) {
                            canvas.drawRect((i6 != i4 || viewQ == null) ? 0 : (viewQ.getWidth() / 2) + viewQ.getLeft(), viewQ3.getTop() + cVar.e0.d.a.top, (i6 != i5 || viewQ2 == null) ? recyclerView.getWidth() : (viewQ2.getWidth() / 2) + viewQ2.getLeft(), viewQ3.getBottom() - cVar.e0.d.a.bottom, cVar.e0.h);
                        }
                        i6++;
                    }
                }
            }
        }
    }
}
