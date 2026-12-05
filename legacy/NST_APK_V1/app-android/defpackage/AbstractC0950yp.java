package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.Size;
import android.view.Display;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: renamed from: yp, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PreviewViewImplementation.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class AbstractC0950yp {
    public Size a;
    public final FrameLayout b;
    public final C0806up c;
    public boolean d = false;

    /* JADX INFO: renamed from: yp$a */
    /* JADX INFO: compiled from: PreviewViewImplementation.java */
    public interface a {
    }

    public AbstractC0950yp(FrameLayout frameLayout, C0806up c0806up) {
        this.b = frameLayout;
        this.c = c0806up;
    }

    public final Bitmap a() {
        Bitmap bitmapC = c();
        if (bitmapC == null) {
            return null;
        }
        FrameLayout frameLayout = this.b;
        Size size = new Size(frameLayout.getWidth(), frameLayout.getHeight());
        int layoutDirection = frameLayout.getLayoutDirection();
        C0806up c0806up = this.c;
        if (!c0806up.f()) {
            return bitmapC;
        }
        Matrix matrixD = c0806up.d();
        RectF rectFE = c0806up.e(size, layoutDirection);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(size.getWidth(), size.getHeight(), bitmapC.getConfig());
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Matrix matrix = new Matrix();
        matrix.postConcat(matrixD);
        matrix.postScale(rectFE.width() / c0806up.a.getWidth(), rectFE.height() / c0806up.a.getHeight());
        matrix.postTranslate(rectFE.left, rectFE.top);
        canvas.drawBitmap(bitmapC, matrix, new Paint(7));
        return bitmapCreateBitmap;
    }

    public abstract View b();

    public abstract Bitmap c();

    public abstract void d();

    public abstract void e();

    public abstract void f(Iu iu, C0181d8 c0181d8);

    public final void g() {
        View viewB = b();
        if (viewB == null || !this.d) {
            return;
        }
        FrameLayout frameLayout = this.b;
        Size size = new Size(frameLayout.getWidth(), frameLayout.getHeight());
        int layoutDirection = frameLayout.getLayoutDirection();
        C0806up c0806up = this.c;
        c0806up.getClass();
        if (size.getHeight() == 0 || size.getWidth() == 0) {
            C0622pk.g("PreviewTransform", "Transform not applied due to PreviewView size: " + size);
            return;
        }
        if (c0806up.f()) {
            if (viewB instanceof TextureView) {
                ((TextureView) viewB).setTransform(c0806up.d());
            } else {
                Display display = viewB.getDisplay();
                boolean z = false;
                boolean z2 = (!c0806up.g || display == null || display.getRotation() == c0806up.e) ? false : true;
                boolean z3 = c0806up.g;
                if (!z3) {
                    if ((!z3 ? c0806up.c : -C0548ni.x(c0806up.e)) != 0) {
                        z = true;
                    }
                }
                if (z2 || z) {
                    C0622pk.b("PreviewTransform", "Custom rotation not supported with SurfaceView/PERFORMANCE mode.");
                }
            }
            RectF rectFE = c0806up.e(size, layoutDirection);
            viewB.setPivotX(0.0f);
            viewB.setPivotY(0.0f);
            viewB.setScaleX(rectFE.width() / c0806up.a.getWidth());
            viewB.setScaleY(rectFE.height() / c0806up.a.getHeight());
            viewB.setTranslationX(rectFE.left - viewB.getLeft());
            viewB.setTranslationY(rectFE.top - viewB.getTop());
        }
    }

    public abstract Xj<Void> h();
}
