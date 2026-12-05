package defpackage;

import android.net.TrafficStats;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;

/* JADX INFO: compiled from: NetworkDispatcher.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Tm extends Thread {
    public final BlockingQueue<Oq<?>> b;
    public final Sm c;
    public final InterfaceC0357i5 d;
    public final InterfaceC0164cr e;
    public volatile boolean f = false;

    public Tm(PriorityBlockingQueue priorityBlockingQueue, A4 a4, C0578oc c0578oc, Ld ld) {
        this.b = priorityBlockingQueue;
        this.c = a4;
        this.d = c0578oc;
        this.e = ld;
    }

    private void a() throws InterruptedException {
        Oq<?> oqTake = this.b.take();
        InterfaceC0164cr interfaceC0164cr = this.e;
        SystemClock.elapsedRealtime();
        oqTake.l(3);
        try {
            try {
                try {
                    oqTake.a("network-queue-take");
                    oqTake.h();
                    TrafficStats.setThreadStatsTag(oqTake.e);
                    Vm vmA = ((A4) this.c).a(oqTake);
                    oqTake.a("network-http-complete");
                    if (vmA.d && oqTake.g()) {
                        oqTake.c("not-modified");
                        oqTake.i();
                    } else {
                        C0129br<?> c0129brK = oqTake.k(vmA);
                        oqTake.a("network-parse-complete");
                        if (oqTake.j && c0129brK.b != null) {
                            ((C0578oc) this.d).f(oqTake.e(), c0129brK.b);
                            oqTake.a("network-cache-written");
                        }
                        synchronized (oqTake.f) {
                            oqTake.k = true;
                        }
                        ((Ld) interfaceC0164cr).a(oqTake, c0129brK, null);
                        oqTake.j(c0129brK);
                    }
                } catch (Dy e) {
                    SystemClock.elapsedRealtime();
                    Ld ld = (Ld) interfaceC0164cr;
                    ld.getClass();
                    oqTake.a("post-error");
                    ld.a.execute(new Ld.b(oqTake, new C0129br(e), null));
                    oqTake.i();
                }
            } catch (Exception e2) {
                Log.e("Volley", Ey.a("Unhandled exception %s", e2.toString()), e2);
                Dy dy = new Dy(e2);
                SystemClock.elapsedRealtime();
                Ld ld2 = (Ld) interfaceC0164cr;
                ld2.getClass();
                oqTake.a("post-error");
                ld2.a.execute(new Ld.b(oqTake, new C0129br(dy), null));
                oqTake.i();
            }
            oqTake.l(4);
        } catch (Throwable th) {
            oqTake.l(4);
            throw th;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(10);
        while (true) {
            try {
                a();
            } catch (InterruptedException unused) {
                if (this.f) {
                    Thread.currentThread().interrupt();
                    return;
                }
                Ey.b("Ignoring spurious interrupt of NetworkDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }
}
