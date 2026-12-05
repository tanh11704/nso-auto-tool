package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import defpackage.C0670qw;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;
import javax.microedition.media.control.StopTimeControl;

/* JADX INFO: compiled from: GapWorker.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class m implements Runnable {
    public static final ThreadLocal<m> f = new ThreadLocal<>();
    public static final a g = new a();
    public long c;
    public long d;
    public final ArrayList<RecyclerView> b = new ArrayList<>();
    public final ArrayList<c> e = new ArrayList<>();

    /* JADX INFO: compiled from: GapWorker.java */
    public static class a implements Comparator<c> {
        /* JADX WARN: Code duplicated, block: B:13:0x0019 A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:14:0x001b A[RETURN, SYNTHETIC] */
        @Override // java.util.Comparator
        public final int compare(c cVar, c cVar2) {
            c cVar3 = cVar;
            c cVar4 = cVar2;
            RecyclerView recyclerView = cVar3.d;
            if ((recyclerView == null) != (cVar4.d == null)) {
                if (recyclerView == null) {
                    return 1;
                }
                return -1;
            }
            boolean z = cVar3.a;
            if (z != cVar4.a) {
                if (z) {
                    return -1;
                }
                return 1;
            }
            int i = cVar4.b - cVar3.b;
            if (i != 0) {
                return i;
            }
            int i2 = cVar3.c - cVar4.c;
            if (i2 != 0) {
                return i2;
            }
            return 0;
        }
    }

    /* JADX INFO: compiled from: GapWorker.java */
    @SuppressLint({"VisibleForTests"})
    public static class b implements RecyclerView.m.c {
        public int a;
        public int b;
        public int[] c;
        public int d;

        public final void a(int i, int i2) {
            if (i < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            }
            if (i2 < 0) {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
            int i3 = this.d;
            int i4 = i3 * 2;
            int[] iArr = this.c;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.c = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i4 >= iArr.length) {
                int[] iArr3 = new int[i3 * 4];
                this.c = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.c;
            iArr4[i4] = i;
            iArr4[i4 + 1] = i2;
            this.d++;
        }

        public final void b(RecyclerView recyclerView, boolean z) {
            this.d = 0;
            int[] iArr = this.c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.m mVar = recyclerView.n;
            if (recyclerView.m == null || mVar == null || !mVar.i) {
                return;
            }
            if (z) {
                if (!recyclerView.e.g()) {
                    mVar.i(recyclerView.m.a(), this);
                }
            } else if (!recyclerView.K()) {
                mVar.h(this.a, this.b, recyclerView.f0, this);
            }
            int i = this.d;
            if (i > mVar.j) {
                mVar.j = i;
                mVar.k = z;
                recyclerView.c.l();
            }
        }
    }

    /* JADX INFO: compiled from: GapWorker.java */
    public static class c {
        public boolean a;
        public int b;
        public int c;
        public RecyclerView d;
        public int e;
    }

    public static RecyclerView.A c(RecyclerView recyclerView, int i, long j) {
        int iH = recyclerView.f.h();
        for (int i2 = 0; i2 < iH; i2++) {
            RecyclerView.A aI = RecyclerView.I(recyclerView.f.g(i2));
            if (aI.d == i && !aI.g()) {
                return null;
            }
        }
        RecyclerView.s sVar = recyclerView.c;
        try {
            recyclerView.P();
            RecyclerView.A aJ = sVar.j(i, j);
            if (aJ != null) {
                if (!aJ.f() || aJ.g()) {
                    sVar.a(aJ, false);
                } else {
                    sVar.g(aJ.b);
                }
            }
            return aJ;
        } finally {
            recyclerView.Q(false);
        }
    }

    public final void a(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView.r && this.c == 0) {
            this.c = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        b bVar = recyclerView.e0;
        bVar.a = i;
        bVar.b = i2;
    }

    /* JADX WARN: Code duplicated, block: B:71:0x0134  */
    public final void b(long j) {
        c cVar;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        c cVar2;
        ArrayList<RecyclerView> arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView3 = arrayList.get(i2);
            if (recyclerView3.getWindowVisibility() == 0) {
                b bVar = recyclerView3.e0;
                bVar.b(recyclerView3, false);
                i += bVar.d;
            }
        }
        ArrayList<c> arrayList2 = this.e;
        arrayList2.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView4 = arrayList.get(i4);
            if (recyclerView4.getWindowVisibility() == 0) {
                b bVar2 = recyclerView4.e0;
                int iAbs = Math.abs(bVar2.b) + Math.abs(bVar2.a);
                for (int i5 = 0; i5 < bVar2.d * 2; i5 += 2) {
                    if (i3 >= arrayList2.size()) {
                        cVar2 = new c();
                        arrayList2.add(cVar2);
                    } else {
                        cVar2 = arrayList2.get(i3);
                    }
                    int[] iArr = bVar2.c;
                    int i6 = iArr[i5 + 1];
                    cVar2.a = i6 <= iAbs;
                    cVar2.b = iAbs;
                    cVar2.c = i6;
                    cVar2.d = recyclerView4;
                    cVar2.e = iArr[i5];
                    i3++;
                }
            }
        }
        Collections.sort(arrayList2, g);
        for (int i7 = 0; i7 < arrayList2.size() && (recyclerView = (cVar = arrayList2.get(i7)).d) != null; i7++) {
            RecyclerView.A aC = c(recyclerView, cVar.e, cVar.a ? StopTimeControl.RESET : j);
            if (aC != null && aC.c != null && aC.f() && !aC.g() && (recyclerView2 = aC.c.get()) != null) {
                if (recyclerView2.B && recyclerView2.f.h() != 0) {
                    RecyclerView.j jVar = recyclerView2.K;
                    if (jVar != null) {
                        jVar.e();
                    }
                    RecyclerView.m mVar = recyclerView2.n;
                    RecyclerView.s sVar = recyclerView2.c;
                    if (mVar != null) {
                        mVar.c0(sVar);
                        recyclerView2.n.d0(sVar);
                    }
                    sVar.a.clear();
                    sVar.e();
                }
                b bVar3 = recyclerView2.e0;
                bVar3.b(recyclerView2, true);
                if (bVar3.d != 0) {
                    try {
                        C0670qw.a("RV Nested Prefetch");
                        RecyclerView.x xVar = recyclerView2.f0;
                        RecyclerView.e eVar = recyclerView2.m;
                        xVar.d = 1;
                        xVar.e = eVar.a();
                        xVar.g = false;
                        xVar.h = false;
                        xVar.i = false;
                        for (int i8 = 0; i8 < bVar3.d * 2; i8 += 2) {
                            c(recyclerView2, bVar3.c[i8], j);
                        }
                        C0670qw.b();
                    } catch (Throwable th) {
                        C0670qw.b();
                        throw th;
                    }
                }
            }
            cVar.a = false;
            cVar.b = 0;
            cVar.c = 0;
            cVar.d = null;
            cVar.e = 0;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C0670qw.a("RV Prefetch");
            ArrayList<RecyclerView> arrayList = this.b;
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                long jMax = 0;
                for (int i = 0; i < size; i++) {
                    RecyclerView recyclerView = arrayList.get(i);
                    if (recyclerView.getWindowVisibility() == 0) {
                        jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                    }
                }
                if (jMax != 0) {
                    b(TimeUnit.MILLISECONDS.toNanos(jMax) + this.d);
                }
            }
        } finally {
            this.c = 0L;
            C0670qw.b();
        }
    }
}
