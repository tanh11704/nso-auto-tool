package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: DeferrableSurfaces.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Jb {
    public static void a(List<Eb> list) {
        Iterator<Eb> it = list.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    public static void b(List<Eb> list) throws Eb.a {
        if (list.isEmpty()) {
            return;
        }
        int i = 0;
        do {
            try {
                list.get(i).d();
                i++;
            } catch (Eb.a e) {
                for (int i2 = i - 1; i2 >= 0; i2--) {
                    list.get(i2).b();
                }
                throw e;
            }
        } while (i < list.size());
    }

    public static C0607p5.d c(List list, final Executor executor, final ScheduledExecutorService scheduledExecutorService) {
        final ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(C0797ug.d(((Eb) it.next()).c()));
        }
        return C0607p5.a(new C0607p5.c() { // from class: Fb
            public final /* synthetic */ long e = 5000;
            public final /* synthetic */ boolean f = false;

            @Override // defpackage.C0607p5.c
            public final Object e(final C0607p5.a aVar) {
                final Qj qj = new Qj(new ArrayList(arrayList), false, C0505mb.p());
                final Executor executor2 = executor;
                final long j = this.e;
                ScheduledFuture<?> scheduledFutureSchedule = scheduledExecutorService.schedule(new Runnable() { // from class: Gb
                    @Override // java.lang.Runnable
                    public final void run() {
                        final long j2 = j;
                        final Qj qj2 = (Qj) qj;
                        final C0607p5.a aVar2 = aVar;
                        executor2.execute(new Runnable() { // from class: Hb
                            @Override // java.lang.Runnable
                            public final void run() {
                                Xj xj = qj2;
                                if (xj.isDone()) {
                                    return;
                                }
                                aVar2.b(new TimeoutException("Cannot complete surfaceList within " + j2));
                                xj.cancel(true);
                            }
                        });
                    }
                }, j, TimeUnit.MILLISECONDS);
                I i = new I(13, qj);
                Vq<Void> vq = aVar.c;
                if (vq != null) {
                    vq.a(i, executor2);
                }
                qj.a(new C0797ug.b(qj, new Ib(this.f, aVar, scheduledFutureSchedule)), executor2);
                return "surfaceList";
            }
        });
    }
}
