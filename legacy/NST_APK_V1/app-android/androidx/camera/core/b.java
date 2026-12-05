package androidx.camera.core;

import android.media.Image;
import defpackage.Eh;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: ForwardingImageProxy.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class b implements c {
    public final c c;
    public final Object b = new Object();
    public final HashSet d = new HashSet();

    /* JADX INFO: compiled from: ForwardingImageProxy.java */
    public interface a {
        void d(c cVar);
    }

    public b(c cVar) {
        this.c = cVar;
    }

    public final void a(a aVar) {
        synchronized (this.b) {
            this.d.add(aVar);
        }
    }

    @Override // androidx.camera.core.c
    public int b() {
        return this.c.b();
    }

    @Override // androidx.camera.core.c
    public int c() {
        return this.c.c();
    }

    @Override // java.lang.AutoCloseable
    public void close() throws Exception {
        HashSet hashSet;
        this.c.close();
        synchronized (this.b) {
            hashSet = new HashSet(this.d);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((a) it.next()).d(this);
        }
    }

    @Override // androidx.camera.core.c
    public final c.a[] f() {
        return this.c.f();
    }

    @Override // androidx.camera.core.c
    public final int getFormat() {
        return this.c.getFormat();
    }

    @Override // androidx.camera.core.c
    public Eh i() {
        return this.c.i();
    }

    @Override // androidx.camera.core.c
    public final Image s() {
        return this.c.s();
    }
}
