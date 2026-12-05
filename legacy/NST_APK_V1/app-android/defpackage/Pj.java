package defpackage;

import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: ListFuture.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Pj implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ Xj c;
    public final /* synthetic */ Qj d;

    public Pj(Qj qj, int i, Xj xj) {
        this.d = qj;
        this.b = i;
        this.c = xj;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        C0607p5.a aVar;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        int i = this.b;
        Xj xj = this.c;
        Qj qj = this.d;
        AtomicInteger atomicInteger = qj.e;
        ArrayList arrayList7 = qj.c;
        boolean zIsDone = qj.isDone();
        boolean z = qj.d;
        if (zIsDone || arrayList7 == null) {
            C0509mf.i("Future was done before all dependencies completed", z);
            return;
        }
        try {
            C0509mf.i("Tried to set value from future which is not done", xj.isDone());
            arrayList7.set(i, C0797ug.b(xj));
            int iDecrementAndGet = atomicInteger.decrementAndGet();
            C0509mf.i("Less than 0 remaining futures", iDecrementAndGet >= 0);
            if (iDecrementAndGet == 0) {
                if (arrayList6 != null) {
                    aVar = qj.g;
                    arrayList2 = new ArrayList(arrayList6);
                    aVar.a(arrayList2);
                }
            }
        } catch (Error e) {
            qj.g.b(e);
            int iDecrementAndGet2 = atomicInteger.decrementAndGet();
            C0509mf.i("Less than 0 remaining futures", iDecrementAndGet2 >= 0);
            if (iDecrementAndGet2 == 0) {
                if (arrayList5 != null) {
                    aVar = qj.g;
                    arrayList2 = new ArrayList(arrayList5);
                }
            }
        } catch (RuntimeException e2) {
            if (z) {
                qj.g.b(e2);
            }
            int iDecrementAndGet3 = atomicInteger.decrementAndGet();
            C0509mf.i("Less than 0 remaining futures", iDecrementAndGet3 >= 0);
            if (iDecrementAndGet3 == 0) {
                if (arrayList4 != null) {
                    aVar = qj.g;
                    arrayList2 = new ArrayList(arrayList4);
                }
            }
        } catch (CancellationException unused) {
            if (z) {
                qj.cancel(false);
            }
            int iDecrementAndGet4 = atomicInteger.decrementAndGet();
            C0509mf.i("Less than 0 remaining futures", iDecrementAndGet4 >= 0);
            if (iDecrementAndGet4 == 0) {
                if (arrayList3 != null) {
                    aVar = qj.g;
                    arrayList2 = new ArrayList(arrayList3);
                }
            }
        } catch (ExecutionException e3) {
            if (z) {
                qj.g.b(e3.getCause());
            }
            int iDecrementAndGet5 = atomicInteger.decrementAndGet();
            C0509mf.i("Less than 0 remaining futures", iDecrementAndGet5 >= 0);
            if (iDecrementAndGet5 == 0) {
                if (arrayList != null) {
                    aVar = qj.g;
                    arrayList2 = new ArrayList(arrayList);
                }
            }
        } finally {
            int iDecrementAndGet6 = atomicInteger.decrementAndGet();
            C0509mf.i("Less than 0 remaining futures", iDecrementAndGet6 >= 0);
            if (iDecrementAndGet6 == 0) {
                ArrayList arrayList8 = qj.c;
                if (arrayList8 != null) {
                    qj.g.a(new ArrayList(arrayList8));
                } else {
                    C0509mf.i(null, qj.isDone());
                }
            }
        }
    }
}
