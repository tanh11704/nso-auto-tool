package androidx.camera.core;

import android.view.Surface;
import androidx.camera.core.b;
import androidx.camera.core.c;
import androidx.camera.core.e;
import defpackage.Dr;
import defpackage.J1;
import defpackage.Nh;
import defpackage.Rs;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SafeCloseImageReaderProxy.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class e implements Nh {
    public final Nh d;
    public final Surface e;
    public b.a f;
    public final Object a = new Object();
    public int b = 0;
    public boolean c = false;
    public final Dr g = new b.a() { // from class: Dr
        @Override // androidx.camera.core.b.a
        public final void d(c cVar) {
            b.a aVar;
            e eVar = this.a;
            synchronized (eVar.a) {
                try {
                    int i = eVar.b - 1;
                    eVar.b = i;
                    if (eVar.c && i == 0) {
                        eVar.close();
                    }
                    aVar = eVar.f;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (aVar != null) {
                aVar.d(cVar);
            }
        }
    };

    /* JADX WARN: Type inference failed for: r0v2, types: [Dr] */
    public e(Nh nh) {
        this.d = nh;
        this.e = nh.a();
    }

    @Override // defpackage.Nh
    public final Surface a() {
        Surface surfaceA;
        synchronized (this.a) {
            surfaceA = this.d.a();
        }
        return surfaceA;
    }

    @Override // defpackage.Nh
    public final int b() {
        int iB;
        synchronized (this.a) {
            iB = this.d.b();
        }
        return iB;
    }

    @Override // defpackage.Nh
    public final int c() {
        int iC;
        synchronized (this.a) {
            iC = this.d.c();
        }
        return iC;
    }

    @Override // defpackage.Nh
    public final void close() {
        synchronized (this.a) {
            try {
                Surface surface = this.e;
                if (surface != null) {
                    surface.release();
                }
                this.d.close();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        synchronized (this.a) {
            try {
                this.c = true;
                this.d.g();
                if (this.b == 0) {
                    close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.Nh
    public final c e() {
        Rs rs;
        synchronized (this.a) {
            c cVarE = this.d.e();
            if (cVarE != null) {
                this.b++;
                rs = new Rs(cVarE);
                rs.a(this.g);
            } else {
                rs = null;
            }
        }
        return rs;
    }

    @Override // defpackage.Nh
    public final int f() {
        int iF;
        synchronized (this.a) {
            iF = this.d.f();
        }
        return iF;
    }

    @Override // defpackage.Nh
    public final void g() {
        synchronized (this.a) {
            this.d.g();
        }
    }

    @Override // defpackage.Nh
    public final void h(Nh.a aVar, Executor executor) {
        synchronized (this.a) {
            this.d.h(new J1(this, 7, aVar), executor);
        }
    }

    @Override // defpackage.Nh
    public final int i() {
        int i;
        synchronized (this.a) {
            i = this.d.i();
        }
        return i;
    }

    @Override // defpackage.Nh
    public final c j() {
        Rs rs;
        synchronized (this.a) {
            c cVarJ = this.d.j();
            if (cVarJ != null) {
                this.b++;
                rs = new Rs(cVarJ);
                rs.a(this.g);
            } else {
                rs = null;
            }
        }
        return rs;
    }
}
