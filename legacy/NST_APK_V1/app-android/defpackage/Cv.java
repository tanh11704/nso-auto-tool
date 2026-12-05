package defpackage;

import android.graphics.SurfaceTexture;
import android.view.TextureView;

/* JADX INFO: compiled from: TextureViewImplementation.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Cv implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ Dv a;

    /* JADX INFO: compiled from: TextureViewImplementation.java */
    public class a implements InterfaceC0725sg<Iu.c> {
        public final /* synthetic */ SurfaceTexture b;

        public a(SurfaceTexture surfaceTexture) {
            this.b = surfaceTexture;
        }

        @Override // defpackage.InterfaceC0725sg
        public final void a(Throwable th) {
            throw new IllegalStateException("SurfaceReleaseFuture did not complete nicely.", th);
        }

        @Override // defpackage.InterfaceC0725sg
        public final void onSuccess(Iu.c cVar) {
            C0509mf.i("Unexpected result from SurfaceRequest. Surface was provided twice.", cVar.a() != 3);
            C0622pk.a("TextureViewImpl");
            this.b.release();
            Dv dv = Cv.this.a;
            if (dv.j != null) {
                dv.j = null;
            }
        }
    }

    public Cv(Dv dv) {
        this.a = dv;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        C0622pk.a("TextureViewImpl");
        Dv dv = this.a;
        dv.f = surfaceTexture;
        if (dv.g == null) {
            dv.i();
            return;
        }
        dv.h.getClass();
        V0.u(dv.h);
        C0622pk.a("TextureViewImpl");
        dv.h.i.a();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        Dv dv = this.a;
        dv.f = null;
        C0607p5.d dVar = dv.g;
        if (dVar == null) {
            C0622pk.a("TextureViewImpl");
            return true;
        }
        a aVar = new a(surfaceTexture);
        dVar.a(new C0797ug.b(dVar, aVar), Da.e(dv.e.getContext()));
        dv.j = surfaceTexture;
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        C0622pk.a("TextureViewImpl");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        C0607p5.a<Void> andSet = this.a.k.getAndSet(null);
        if (andSet != null) {
            andSet.a(null);
        }
    }
}
