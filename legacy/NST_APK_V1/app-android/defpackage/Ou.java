package defpackage;

import android.graphics.Bitmap;
import android.os.Handler;
import android.util.Size;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.widget.FrameLayout;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SurfaceViewImplementation.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Ou extends AbstractC0950yp {
    public SurfaceView e;
    public final b f;

    /* JADX INFO: compiled from: SurfaceViewImplementation.java */
    public static class a {
        public static void a(SurfaceView surfaceView, Bitmap bitmap, PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener, Handler handler) {
            PixelCopy.request(surfaceView, bitmap, onPixelCopyFinishedListener, handler);
        }
    }

    /* JADX INFO: compiled from: SurfaceViewImplementation.java */
    public class b implements SurfaceHolder.Callback {
        public Size b;
        public Iu c;
        public Iu d;
        public AbstractC0950yp.a e;
        public Size f;
        public boolean g = false;
        public boolean h = false;

        public b() {
        }

        public final void a() {
            Iu iu = this.c;
            if (iu != null) {
                V0.u(iu);
                C0622pk.a("SurfaceViewImpl");
                this.c.c();
            }
        }

        public final boolean b() {
            Ou ou = Ou.this;
            Surface surface = ou.e.getHolder().getSurface();
            if (this.g || this.c == null) {
                return false;
            }
            Size size = this.b;
            Size size2 = this.f;
            if (size != size2 && (size == null || !size.equals(size2))) {
                return false;
            }
            C0622pk.a("SurfaceViewImpl");
            AbstractC0950yp.a aVar = this.e;
            Iu iu = this.c;
            iu.getClass();
            iu.a(surface, Da.e(ou.e.getContext()), new Y7(4, aVar));
            this.g = true;
            ou.d = true;
            ou.g();
            return true;
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            C0622pk.a("SurfaceViewImpl");
            this.f = new Size(i2, i3);
            b();
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceCreated(SurfaceHolder surfaceHolder) {
            Iu iu;
            C0622pk.a("SurfaceViewImpl");
            if (!this.h || (iu = this.d) == null) {
                return;
            }
            iu.c();
            iu.g.a(null);
            this.d = null;
            this.h = false;
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            C0622pk.a("SurfaceViewImpl");
            if (this.g) {
                Iu iu = this.c;
                if (iu != null) {
                    V0.u(iu);
                    C0622pk.a("SurfaceViewImpl");
                    this.c.i.a();
                }
            } else {
                a();
            }
            this.h = true;
            Iu iu2 = this.c;
            if (iu2 != null) {
                this.d = iu2;
            }
            this.g = false;
            this.c = null;
            this.e = null;
            this.f = null;
            this.b = null;
        }
    }

    public Ou(FrameLayout frameLayout, C0806up c0806up) {
        super(frameLayout, c0806up);
        this.f = new b();
    }

    @Override // defpackage.AbstractC0950yp
    public final View b() {
        return this.e;
    }

    @Override // defpackage.AbstractC0950yp
    public final Bitmap c() {
        SurfaceView surfaceView = this.e;
        if (surfaceView == null || surfaceView.getHolder().getSurface() == null || !this.e.getHolder().getSurface().isValid()) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.e.getWidth(), this.e.getHeight(), Bitmap.Config.ARGB_8888);
        SurfaceView surfaceView2 = this.e;
        a.a(surfaceView2, bitmapCreateBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: Nu
            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
            public final void onPixelCopyFinished(int i) {
                if (i == 0) {
                    C0622pk.a("SurfaceViewImpl");
                    return;
                }
                C0622pk.b("SurfaceViewImpl", "PreviewView.SurfaceViewImplementation.getBitmap() failed with error " + i);
            }
        }, surfaceView2.getHandler());
        return bitmapCreateBitmap;
    }

    @Override // defpackage.AbstractC0950yp
    public final void f(Iu iu, C0181d8 c0181d8) {
        SurfaceView surfaceView = this.e;
        Size size = this.a;
        Size size2 = iu.b;
        boolean z = size == size2 || (size != null && size.equals(size2));
        if (surfaceView == null || !z) {
            this.a = iu.b;
            FrameLayout frameLayout = this.b;
            frameLayout.getClass();
            this.a.getClass();
            SurfaceView surfaceView2 = new SurfaceView(frameLayout.getContext());
            this.e = surfaceView2;
            surfaceView2.setLayoutParams(new FrameLayout.LayoutParams(this.a.getWidth(), this.a.getHeight()));
            frameLayout.removeAllViews();
            frameLayout.addView(this.e);
            this.e.getHolder().addCallback(this.f);
        }
        Executor executorE = Da.e(this.e.getContext());
        I i = new I(28, c0181d8);
        Vq<Void> vq = iu.h.c;
        if (vq != null) {
            vq.a(i, executorE);
        }
        this.e.post(new D6(this, iu, c0181d8, 6));
    }

    @Override // defpackage.AbstractC0950yp
    public final Xj<Void> h() {
        return Th.c.c;
    }

    @Override // defpackage.AbstractC0950yp
    public final void d() {
    }

    @Override // defpackage.AbstractC0950yp
    public final void e() {
    }
}
