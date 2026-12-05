package javax.microedition.lcdui;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Rect;
import defpackage.C0446ko;
import defpackage.C0505mb;
import defpackage.P5;
import java.io.IOException;
import java.io.InputStream;
import javax.microedition.lcdui.game.Sprite;
import javax.microedition.shell.AppClassLoader;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Image {
    private Bitmap bitmap;
    private final Rect bounds;
    private Graphics graphics;
    private boolean isBlackWhiteAlpha;

    public Image(Bitmap bitmap) {
        bitmap.getClass();
        this.bitmap = bitmap;
        this.bounds = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
    }

    public static Image createImage(InputStream inputStream) throws IOException {
        Bitmap bitmapB;
        try {
            byte[] bArrM = C0505mb.M(inputStream);
            bitmapB = C0446ko.b(0, bArrM.length, bArrM);
        } catch (Exception e) {
            e.printStackTrace();
            bitmapB = null;
        }
        if (bitmapB != null) {
            return new Image(bitmapB);
        }
        throw new IOException("Can't decode image");
    }

    public static Image createRGBImage(int[] iArr, int i, int i2, boolean z) {
        if (!z) {
            int i3 = i * i2;
            int[] iArr2 = new int[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                iArr2[i4] = iArr[i4] | (-16777216);
            }
            iArr = iArr2;
        }
        return new Image(Bitmap.createBitmap(iArr, i, i2, Bitmap.Config.ARGB_8888));
    }

    public void copyTo(Image image) {
        android.graphics.Canvas canvas = image.getSingleGraphics().getCanvas();
        Bitmap bitmap = this.bitmap;
        Rect rect = this.bounds;
        canvas.drawBitmap(bitmap, rect, rect, (Paint) null);
    }

    public Bitmap getBitmap() {
        return this.bitmap;
    }

    public Rect getBounds() {
        return this.bounds;
    }

    public Graphics getGraphics() {
        return new Graphics(this);
    }

    public int getHeight() {
        return this.bounds.bottom;
    }

    public void getRGB(int[] iArr, int i, int i2, int i3, int i4, int i5, int i6) {
        this.bitmap.getPixels(iArr, i, i2, i3, i4, i5, i6);
    }

    public Graphics getSingleGraphics() {
        if (this.graphics == null) {
            this.graphics = getGraphics();
        }
        return this.graphics;
    }

    public int getWidth() {
        return this.bounds.right;
    }

    public boolean isBlackWhiteAlpha() {
        return this.isBlackWhiteAlpha;
    }

    public boolean isMutable() {
        return this.bitmap.isMutable();
    }

    public void setBlackWhiteAlpha(boolean z) {
        this.isBlackWhiteAlpha = z;
    }

    public void setSize(int i, int i2) {
        if (i <= this.bitmap.getWidth() && i2 <= this.bitmap.getHeight()) {
            Rect rect = this.bounds;
            rect.right = i;
            rect.bottom = i2;
            Graphics graphics = this.graphics;
            if (graphics != null) {
                graphics.reset(0.0f, 0.0f, i, i2);
                return;
            }
            return;
        }
        Bitmap bitmap = this.bitmap;
        this.bitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Rect rect2 = this.bounds;
        rect2.right = i;
        rect2.bottom = i2;
        Graphics graphics2 = this.graphics;
        if (graphics2 != null) {
            graphics2.reset(0.0f, 0.0f, i, i2);
            this.graphics.getCanvas().drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        }
    }

    public void copyTo(Image image, int i, int i2) {
        Rect rect = this.bounds;
        image.getSingleGraphics().getCanvas().drawBitmap(this.bitmap, this.bounds, new Rect(i, i2, rect.right + i, rect.bottom + i2), (Paint) null);
    }

    public static Image createImage(int i, int i2) {
        return createImage(i, i2, -1);
    }

    public static Image createImage(int i, int i2, int i3) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        if (i3 != 0) {
            bitmapCreateBitmap.eraseColor(i3);
        }
        return new Image(bitmapCreateBitmap);
    }

    public static Image createImage(String str) throws IOException {
        Bitmap bitmapB = null;
        InputStream resourceAsStream = AppClassLoader.getResourceAsStream(null, str);
        try {
            if (resourceAsStream == null) {
                throw new IOException("Can't read image: " + str);
            }
            try {
                byte[] bArrM = C0505mb.M(resourceAsStream);
                bitmapB = C0446ko.b(0, bArrM.length, bArrM);
            } catch (Exception e) {
                e.printStackTrace();
            }
            resourceAsStream.close();
            if (bitmapB != null) {
                return new Image(bitmapB);
            }
            throw new IOException(P5.l("Can't decode image: ", str));
        } catch (Throwable th) {
            if (resourceAsStream != null) {
                try {
                    resourceAsStream.close();
                } catch (Throwable th2) {
                    try {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    } catch (Exception unused) {
                    }
                }
            }
            throw th;
        }
    }

    public static Image createImage(byte[] bArr, int i, int i2) {
        Bitmap bitmapB = C0446ko.b(i, i2, bArr);
        if (bitmapB != null) {
            return new Image(bitmapB);
        }
        throw new IllegalArgumentException("Can't decode image");
    }

    public static Image createImage(Image image, int i, int i2, int i3, int i4, int i5) {
        return new Image(Bitmap.createBitmap(image.bitmap, i, i2, i3, i4, i5 == 0 ? null : Sprite.transformMatrix(i5, i3 / 2.0f, i4 / 2.0f), false));
    }

    public static Image createImage(Image image) {
        return image.isMutable() ? new Image(Bitmap.createBitmap(image.bitmap)) : image;
    }
}
