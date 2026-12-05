package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.o;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.google.android.material.carousel.b;

/* JADX INFO: renamed from: p8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CarouselLayoutManager.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0610p8 extends o {
    public final /* synthetic */ CarouselLayoutManager q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0610p8(CarouselLayoutManager carouselLayoutManager, Context context) {
        super(context);
        this.q = carouselLayoutManager;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.w
    public final PointF a(int i) {
        CarouselLayoutManager carouselLayoutManager = this.q;
        b bVar = carouselLayoutManager.u;
        if (bVar == null) {
            return null;
        }
        return new PointF(carouselLayoutManager.D0(bVar.a, i) - carouselLayoutManager.p, 0.0f);
    }

    @Override // androidx.recyclerview.widget.o
    public final int f(int i, View view) {
        CarouselLayoutManager carouselLayoutManager = this.q;
        return (int) (carouselLayoutManager.p - carouselLayoutManager.D0(carouselLayoutManager.u.a, RecyclerView.m.E(view)));
    }
}
