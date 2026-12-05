package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: RequestQueue.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Rq {
    public final AtomicInteger a;
    public final HashSet b;
    public final PriorityBlockingQueue<Oq<?>> c;
    public final PriorityBlockingQueue<Oq<?>> d;
    public final InterfaceC0357i5 e;
    public final Sm f;
    public final InterfaceC0164cr g;
    public final Tm[] h;
    public C0463l5 i;
    public final ArrayList j;
    public final ArrayList k;

    /* JADX INFO: compiled from: RequestQueue.java */
    public interface a {
        void a();
    }

    /* JADX INFO: compiled from: RequestQueue.java */
    @Deprecated
    public interface b<T> {
        void a();
    }

    public Rq(C0578oc c0578oc, A4 a4) {
        Ld ld = new Ld(new Handler(Looper.getMainLooper()));
        this.a = new AtomicInteger();
        this.b = new HashSet();
        this.c = new PriorityBlockingQueue<>();
        this.d = new PriorityBlockingQueue<>();
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.e = c0578oc;
        this.f = a4;
        this.h = new Tm[4];
        this.g = ld;
    }

    public final void a(Oq<?> oq, int i) {
        synchronized (this.k) {
            try {
                Iterator it = this.k.iterator();
                while (it.hasNext()) {
                    ((a) it.next()).a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
