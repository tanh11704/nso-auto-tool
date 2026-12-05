package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.opengl.Matrix;
import android.util.Size;
import android.view.Surface;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: SurfaceOutputImpl.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Bu implements Au {
    public final Surface c;
    public final int d;
    public final Size e;
    public final float[] f;
    public InterfaceC0863wa<Au.a> g;
    public Executor h;
    public final C0607p5.d k;
    public C0607p5.a<Void> l;
    public final InterfaceC0573o7 m;
    public final Object b = new Object();
    public boolean i = false;
    public boolean j = false;

    public Bu(Surface surface, int i, Size size, Size size2, Rect rect, int i2, boolean z, InterfaceC0573o7 interfaceC0573o7) {
        float[] fArr = new float[16];
        this.f = fArr;
        float[] fArr2 = new float[16];
        this.c = surface;
        this.d = i;
        this.e = size;
        Rect rect2 = new Rect(rect);
        this.m = interfaceC0573o7;
        Matrix.setIdentityM(fArr, 0);
        C0509mf.w(fArr);
        C0509mf.v(fArr, i2);
        if (z) {
            Matrix.translateM(fArr, 0, 1.0f, 0.0f, 0.0f);
            Matrix.scaleM(fArr, 0, -1.0f, 1.0f, 1.0f);
        }
        Size sizeF = C0777tw.f(size2, i2);
        float f = 0;
        android.graphics.Matrix matrixA = C0777tw.a(new RectF(f, f, size2.getWidth(), size2.getHeight()), new RectF(f, f, sizeF.getWidth(), sizeF.getHeight()), i2, z);
        RectF rectF = new RectF(rect2);
        matrixA.mapRect(rectF);
        float width = rectF.left / sizeF.getWidth();
        float height = ((sizeF.getHeight() - rectF.height()) - rectF.top) / sizeF.getHeight();
        float fWidth = rectF.width() / sizeF.getWidth();
        float fHeight = rectF.height() / sizeF.getHeight();
        Matrix.translateM(fArr, 0, width, height, 0.0f);
        Matrix.scaleM(fArr, 0, fWidth, fHeight, 1.0f);
        Matrix.setIdentityM(fArr2, 0);
        C0509mf.w(fArr2);
        if (interfaceC0573o7 != null) {
            C0509mf.i("Camera has no transform.", interfaceC0573o7.h());
            C0509mf.v(fArr2, interfaceC0573o7.a().a());
            if (interfaceC0573o7.e()) {
                Matrix.translateM(fArr2, 0, 1.0f, 0.0f, 0.0f);
                Matrix.scaleM(fArr2, 0, -1.0f, 1.0f, 1.0f);
            }
        }
        Matrix.invertM(fArr2, 0, fArr2, 0);
        Matrix.multiplyMM(fArr, 0, fArr2, 0, fArr, 0);
        this.k = C0607p5.a(new S2(24, this));
    }

    public final void a() {
        Executor executor;
        InterfaceC0863wa<Au.a> interfaceC0863wa;
        AtomicReference atomicReference = new AtomicReference();
        synchronized (this.b) {
            try {
                if (this.h == null || (interfaceC0863wa = this.g) == null) {
                    this.i = true;
                } else if (!this.j) {
                    atomicReference.set(interfaceC0863wa);
                    executor = this.h;
                    this.i = false;
                }
                executor = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (executor != null) {
            try {
                executor.execute(new RunnableC0459l1(this, 22, atomicReference));
            } catch (RejectedExecutionException unused) {
                C0622pk.e(3, C0622pk.f("SurfaceOutputImpl"));
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.b) {
            try {
                if (!this.j) {
                    this.j = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.l.a(null);
    }

    @Override // defpackage.Au
    public final int getFormat() {
        return this.d;
    }

    @Override // defpackage.Au
    public final Size getSize() {
        return this.e;
    }

    @Override // defpackage.Au
    public final void k(float[] fArr, float[] fArr2) {
        Matrix.multiplyMM(fArr, 0, fArr2, 0, this.f, 0);
    }

    @Override // defpackage.Au
    public final Surface w(Jg jg, E7 e7) {
        boolean z;
        synchronized (this.b) {
            this.h = jg;
            this.g = e7;
            z = this.i;
        }
        if (z) {
            a();
        }
        return this.c;
    }
}
