package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: Request.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class Oq<T> implements Comparable<Oq<T>> {
    public final Ey.a b;
    public final int c;
    public final String d;
    public final int e;
    public final Object f;
    public final C0129br.a g;
    public Integer h;
    public Rq i;
    public boolean j;
    public boolean k;
    public final C0864wb l;
    public InterfaceC0357i5.a m;
    public b n;

    /* JADX INFO: compiled from: Request.java */
    public class a implements Runnable {
        public final /* synthetic */ String b;
        public final /* synthetic */ long c;

        public a(String str, long j) {
            this.b = str;
            this.c = j;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Oq oq = Oq.this;
            oq.b.a(this.b, this.c);
            oq.b.b(oq.toString());
        }
    }

    /* JADX INFO: compiled from: Request.java */
    public interface b {
    }

    public Oq(J1 j1) {
        Uri uri;
        String host;
        this.b = Ey.a.c ? new Ey.a() : null;
        this.f = new Object();
        this.j = true;
        int iHashCode = 0;
        this.k = false;
        this.m = null;
        this.c = 1;
        this.d = "https://in.appcenter.ms/logs?Api-Version=1.0.0";
        this.g = j1;
        this.l = new C0864wb(0);
        if (!TextUtils.isEmpty("https://in.appcenter.ms/logs?Api-Version=1.0.0") && (uri = Uri.parse("https://in.appcenter.ms/logs?Api-Version=1.0.0")) != null && (host = uri.getHost()) != null) {
            iHashCode = host.hashCode();
        }
        this.e = iHashCode;
    }

    public final void a(String str) {
        if (Ey.a.c) {
            this.b.a(str, Thread.currentThread().getId());
        }
    }

    public abstract void b(T t);

    public final void c(String str) {
        Rq rq = this.i;
        if (rq != null) {
            synchronized (rq.b) {
                rq.b.remove(this);
            }
            synchronized (rq.j) {
                try {
                    Iterator it = rq.j.iterator();
                    while (it.hasNext()) {
                        ((Rq.b) it.next()).a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            rq.a(this, 5);
        }
        if (Ey.a.c) {
            long id = Thread.currentThread().getId();
            if (Looper.myLooper() != Looper.getMainLooper()) {
                new Handler(Looper.getMainLooper()).post(new a(str, id));
            } else {
                this.b.a(str, id);
                this.b.b(toString());
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        Oq oq = (Oq) obj;
        oq.getClass();
        return this.h.intValue() - oq.h.intValue();
    }

    public byte[] d() {
        return null;
    }

    public final String e() {
        String str = this.d;
        int i = this.c;
        if (i == 0 || i == -1) {
            return str;
        }
        return Integer.toString(i) + '-' + str;
    }

    public Map<String, String> f() {
        return Collections.emptyMap();
    }

    public final boolean g() {
        boolean z;
        synchronized (this.f) {
            z = this.k;
        }
        return z;
    }

    public final void h() {
        synchronized (this.f) {
        }
    }

    public final void i() {
        b bVar;
        synchronized (this.f) {
            bVar = this.n;
        }
        if (bVar != null) {
            ((Gy) bVar).b(this);
        }
    }

    public final void j(C0129br<?> c0129br) {
        b bVar;
        synchronized (this.f) {
            bVar = this.n;
        }
        if (bVar != null) {
            ((Gy) bVar).c(this, c0129br);
        }
    }

    public abstract C0129br<T> k(Vm vm);

    public final void l(int i) {
        Rq rq = this.i;
        if (rq != null) {
            rq.a(this, i);
        }
    }

    public final void m(b bVar) {
        synchronized (this.f) {
            this.n = bVar;
        }
    }

    public final String toString() {
        String str = "0x" + Integer.toHexString(this.e);
        StringBuilder sb = new StringBuilder("[ ] ");
        h();
        sb.append(this.d);
        sb.append(" ");
        sb.append(str);
        sb.append(" ");
        sb.append("NORMAL");
        sb.append(" ");
        sb.append(this.h);
        return sb.toString();
    }
}
