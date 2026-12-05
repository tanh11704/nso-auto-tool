package defpackage;

import android.os.Bundle;
import android.view.View;
import androidx.preference.c;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.x;

/* JADX INFO: renamed from: jp, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PreferenceRecyclerViewAccessibilityDelegate.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
@Deprecated
public final class C0411jp extends x {
    public final RecyclerView f;
    public final x.a g;
    public final a h;

    /* JADX INFO: renamed from: jp$a */
    /* JADX INFO: compiled from: PreferenceRecyclerViewAccessibilityDelegate.java */
    public class a extends L {
        public a() {
        }

        @Override // defpackage.L
        public final void d(View view, C0494m0 c0494m0) {
            RecyclerView recyclerView;
            C0411jp c0411jp = C0411jp.this;
            c0411jp.g.d(view, c0494m0);
            RecyclerView recyclerView2 = c0411jp.f;
            recyclerView2.getClass();
            RecyclerView.A aI = RecyclerView.I(view);
            int iF = -1;
            if (aI != null && (recyclerView = aI.s) != null) {
                iF = recyclerView.F(aI);
            }
            RecyclerView.e adapter = recyclerView2.getAdapter();
            if (adapter instanceof c) {
                ((c) adapter).i(iF);
            }
        }

        @Override // defpackage.L
        public final boolean g(View view, int i, Bundle bundle) {
            return C0411jp.this.g.g(view, i, bundle);
        }
    }

    public C0411jp(RecyclerView recyclerView) {
        super(recyclerView);
        this.g = this.e;
        this.h = new a();
        this.f = recyclerView;
    }

    @Override // androidx.recyclerview.widget.x
    public final L j() {
        return this.h;
    }
}
