package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;

/* JADX INFO: compiled from: WaitingRequestManager.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Gy implements Oq.b {
    public final HashMap a = new HashMap();
    public final InterfaceC0164cr b;
    public final C0463l5 c;
    public final BlockingQueue<Oq<?>> d;

    public Gy(C0463l5 c0463l5, PriorityBlockingQueue priorityBlockingQueue, Ld ld) {
        this.b = ld;
        this.c = c0463l5;
        this.d = priorityBlockingQueue;
    }

    public final synchronized boolean a(Oq<?> oq) {
        try {
            String strE = oq.e();
            if (!this.a.containsKey(strE)) {
                this.a.put(strE, null);
                oq.m(this);
                if (Ey.a) {
                    Ey.a("new request, sending to network %s", strE);
                }
                return false;
            }
            List arrayList = (List) this.a.get(strE);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            oq.a("waiting-for-response");
            arrayList.add(oq);
            this.a.put(strE, arrayList);
            if (Ey.a) {
                Ey.a("Request for cacheKey=%s is in flight, putting on hold.", strE);
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b(Oq<?> oq) {
        BlockingQueue<Oq<?>> blockingQueue;
        try {
            String strE = oq.e();
            List list = (List) this.a.remove(strE);
            if (list != null && !list.isEmpty()) {
                if (Ey.a) {
                    Ey.c("%d waiting requests for cacheKey=%s; resend to network", Integer.valueOf(list.size()), strE);
                }
                Oq<?> oq2 = (Oq) list.remove(0);
                this.a.put(strE, list);
                oq2.m(this);
                if (this.c != null && (blockingQueue = this.d) != null) {
                    try {
                        blockingQueue.put(oq2);
                    } catch (InterruptedException e) {
                        Ey.b("Couldn't add request to queue. %s", e.toString());
                        Thread.currentThread().interrupt();
                        this.c.b();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void c(Oq<?> oq, C0129br<?> c0129br) {
        List list;
        InterfaceC0357i5.a aVar = c0129br.b;
        if (aVar == null || aVar.e < System.currentTimeMillis()) {
            b(oq);
            return;
        }
        String strE = oq.e();
        synchronized (this) {
            list = (List) this.a.remove(strE);
        }
        if (list != null) {
            if (Ey.a) {
                Ey.c("Releasing %d waiting requests for cacheKey=%s.", Integer.valueOf(list.size()), strE);
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((Ld) this.b).a((Oq) it.next(), c0129br, null);
            }
        }
    }
}
