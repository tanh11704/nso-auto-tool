package defpackage;

import android.os.Process;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;

/* JADX INFO: renamed from: l5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CacheDispatcher.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0463l5 extends Thread {
    public static final boolean h = Ey.a;
    public final BlockingQueue<Oq<?>> b;
    public final BlockingQueue<Oq<?>> c;
    public final InterfaceC0357i5 d;
    public final InterfaceC0164cr e;
    public volatile boolean f = false;
    public final Gy g;

    public C0463l5(PriorityBlockingQueue priorityBlockingQueue, PriorityBlockingQueue priorityBlockingQueue2, C0578oc c0578oc, Ld ld) {
        this.b = priorityBlockingQueue;
        this.c = priorityBlockingQueue2;
        this.d = c0578oc;
        this.e = ld;
        this.g = new Gy(this, priorityBlockingQueue2, ld);
    }

    private void a() throws InterruptedException {
        Oq<?> oqTake = this.b.take();
        oqTake.a("cache-queue-take");
        oqTake.l(1);
        try {
            oqTake.h();
            InterfaceC0357i5.a aVarA = ((C0578oc) this.d).a(oqTake.e());
            if (aVarA == null) {
                oqTake.a("cache-miss");
                if (!this.g.a(oqTake)) {
                    this.c.put(oqTake);
                }
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (aVarA.e < jCurrentTimeMillis) {
                    oqTake.a("cache-hit-expired");
                    oqTake.m = aVarA;
                    if (!this.g.a(oqTake)) {
                        this.c.put(oqTake);
                    }
                } else {
                    oqTake.a("cache-hit");
                    C0129br<?> c0129brK = oqTake.k(new Vm(aVarA.a, aVarA.g));
                    oqTake.a("cache-hit-parsed");
                    if (!(c0129brK.c == null)) {
                        oqTake.a("cache-parsing-failed");
                        InterfaceC0357i5 interfaceC0357i5 = this.d;
                        String strE = oqTake.e();
                        C0578oc c0578oc = (C0578oc) interfaceC0357i5;
                        synchronized (c0578oc) {
                            InterfaceC0357i5.a aVarA2 = c0578oc.a(strE);
                            if (aVarA2 != null) {
                                aVarA2.f = 0L;
                                aVarA2.e = 0L;
                                c0578oc.f(strE, aVarA2);
                            }
                        }
                        oqTake.m = null;
                        if (!this.g.a(oqTake)) {
                            this.c.put(oqTake);
                        }
                    } else if (aVarA.f < jCurrentTimeMillis) {
                        oqTake.a("cache-hit-refresh-needed");
                        oqTake.m = aVarA;
                        c0129brK.d = true;
                        if (this.g.a(oqTake)) {
                            ((Ld) this.e).a(oqTake, c0129brK, null);
                        } else {
                            ((Ld) this.e).a(oqTake, c0129brK, new RunnableC0427k5(this, oqTake));
                        }
                    } else {
                        ((Ld) this.e).a(oqTake, c0129brK, null);
                    }
                }
            }
            oqTake.l(2);
        } catch (Throwable th) {
            oqTake.l(2);
            throw th;
        }
    }

    public final void b() {
        this.f = true;
        interrupt();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        if (h) {
            Ey.c("start new dispatcher", new Object[0]);
        }
        Process.setThreadPriority(10);
        ((C0578oc) this.d).d();
        while (true) {
            try {
                a();
            } catch (InterruptedException unused) {
                if (this.f) {
                    Thread.currentThread().interrupt();
                    return;
                }
                Ey.b("Ignoring spurious interrupt of CacheDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }
}
