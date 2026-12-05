package defpackage;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.util.Size;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: TextureViewImplementation.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Dv extends AbstractC0950yp {
    public TextureView e;
    public SurfaceTexture f;
    public C0607p5.d g;
    public Iu h;
    public boolean i;
    public SurfaceTexture j;
    public final AtomicReference<C0607p5.a<Void>> k;
    public AbstractC0950yp.a l;

    public Dv(FrameLayout frameLayout, C0806up c0806up) {
        super(frameLayout, c0806up);
        this.i = false;
        this.k = new AtomicReference<>();
    }

    @Override // defpackage.AbstractC0950yp
    public final View b() {
        return this.e;
    }

    @Override // defpackage.AbstractC0950yp
    public final Bitmap c() {
        TextureView textureView = this.e;
        if (textureView == null || !textureView.isAvailable()) {
            return null;
        }
        return this.e.getBitmap();
    }

    @Override // defpackage.AbstractC0950yp
    public final void d() {
        if (!this.i || this.j == null) {
            return;
        }
        SurfaceTexture surfaceTexture = this.e.getSurfaceTexture();
        SurfaceTexture surfaceTexture2 = this.j;
        if (surfaceTexture != surfaceTexture2) {
            this.e.setSurfaceTexture(surfaceTexture2);
            this.j = null;
            this.i = false;
        }
    }

    @Override // defpackage.AbstractC0950yp
    public final void e() {
        this.i = true;
    }

    @Override // defpackage.AbstractC0950yp
    public final void f(Iu iu, C0181d8 c0181d8) {
        this.a = iu.b;
        this.l = c0181d8;
        FrameLayout frameLayout = this.b;
        frameLayout.getClass();
        this.a.getClass();
        TextureView textureView = new TextureView(frameLayout.getContext());
        this.e = textureView;
        textureView.setLayoutParams(new FrameLayout.LayoutParams(this.a.getWidth(), this.a.getHeight()));
        this.e.setSurfaceTextureListener(new Cv(this));
        frameLayout.removeAllViews();
        frameLayout.addView(this.e);
        Iu iu2 = this.h;
        if (iu2 != null) {
            iu2.c();
        }
        this.h = iu;
        Executor executorE = Da.e(this.e.getContext());
        RunnableC0459l1 runnableC0459l1 = new RunnableC0459l1(this, 27, iu);
        Vq<Void> vq = iu.h.c;
        if (vq != null) {
            vq.a(runnableC0459l1, executorE);
        }
        i();
    }

    @Override // defpackage.AbstractC0950yp
    public final Xj<Void> h() {
        return C0607p5.a(new S2(27, this));
    }

    public final void i() {
        SurfaceTexture surfaceTexture;
        Size size = this.a;
        if (size == null || (surfaceTexture = this.f) == null || this.h == null) {
            return;
        }
        surfaceTexture.setDefaultBufferSize(size.getWidth(), this.a.getHeight());
        Surface surface = new Surface(this.f);
        Iu iu = this.h;
        C0607p5.d dVarA = C0607p5.a(new J1(this, 9, surface));
        this.g = dVarA;
        dVarA.c.a(new RunnableC0785u4(this, surface, dVarA, iu, 6), Da.e(this.e.getContext()));
        this.d = true;
        g();
    }
}
