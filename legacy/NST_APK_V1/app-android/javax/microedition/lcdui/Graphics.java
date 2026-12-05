package javax.microedition.lcdui;

import android.graphics.Bitmap;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Build;
import android.util.Log;
import com.arthenica.mobileffmpeg.Config;
import com.vodafone.v10.graphics.j3d.Effect3D;
import com.vodafone.v10.graphics.j3d.Figure;
import com.vodafone.v10.graphics.j3d.FigureLayout;
import com.vodafone.v10.graphics.j3d.Graphics3D;
import defpackage.Yt;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Graphics implements Graphics3D, com.motorola.graphics.j3d.Graphics3D, com.jblend.graphics.j3d.Graphics3D {
    public static final int BASELINE = 64;
    public static final int BOTTOM = 32;
    public static final int DOTTED = 1;
    public static final int HCENTER = 1;
    public static final int LEFT = 4;
    public static final int RIGHT = 8;
    public static final int SOLID = 0;
    public static final int TOP = 16;
    public static final int VCENTER = 2;
    private final android.graphics.Canvas canvas;
    private final Rect clip;
    private final DashPathEffect dashPathEffect;
    private final Paint drawPaint;
    private final Paint fillPaint;
    private Font font;
    private com.mascotcapsule.micro3d.v3.Graphics3D g3d;
    private final Image image;
    private final Path path;
    private final Rect rect;
    private final RectF rectF;
    private int stroke;
    private int translateX;
    private int translateY;

    public Graphics(Image image) {
        Paint paint = new Paint();
        this.drawPaint = paint;
        Paint paint2 = new Paint();
        this.fillPaint = paint2;
        Rect rect = new Rect();
        this.clip = rect;
        this.rect = new Rect();
        this.rectF = new RectF();
        this.path = new Path();
        this.dashPathEffect = new DashPathEffect(new float[]{5.0f, 5.0f}, 0.0f);
        this.stroke = 0;
        this.font = Font.getDefaultFont();
        this.image = image;
        android.graphics.Canvas canvas = new android.graphics.Canvas(image.getBitmap());
        this.canvas = canvas;
        canvas.save();
        canvas.clipRect(image.getBounds());
        canvas.getClipBounds(rect);
        paint.setStyle(Paint.Style.STROKE);
        paint2.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(false);
        paint2.setAntiAlias(false);
    }

    private Path computePath(int[] iArr, int i, int[] iArr2, int i2, int i3) {
        this.path.reset();
        this.path.moveTo(iArr[i], iArr2[i2]);
        for (int i4 = 1; i4 < i3; i4++) {
            this.path.lineTo(iArr[i + i4], iArr2[i2 + i4]);
        }
        this.path.close();
        return this.path;
    }

    public void clipRect(int i, int i2, int i3, int i4) {
        this.clip.set(i, i2, i3 + i, i4 + i2);
        this.canvas.clipRect(this.clip);
        this.canvas.getClipBounds(this.clip);
    }

    public void copyArea(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        float f;
        float f2;
        if (i3 <= 0 || i4 <= 0) {
            return;
        }
        int[] iArr = new int[i3 * i4];
        this.image.getBitmap().getPixels(iArr, 0, i3, i, i2, i3, i4);
        if ((i7 & 8) != 0) {
            f = i5 - i3;
        } else {
            f = (i7 & 1) != 0 ? i5 - (i3 / 2.0f) : i5;
        }
        float f3 = f;
        if ((i7 & 32) != 0) {
            f2 = i6 - i4;
        } else {
            f2 = (i7 & 2) != 0 ? i6 - (i4 / 2.0f) : i6;
        }
        this.canvas.drawBitmap(iArr, 0, i3, f3, f2, i3, i4, false, (Paint) null);
    }

    public void drawArc(int i, int i2, int i3, int i4, int i5, int i6) {
        if (i3 < 0 || i4 < 0) {
            return;
        }
        this.rectF.set(i, i2, i + i3, i2 + i4);
        this.canvas.drawArc(this.rectF, -i5, -i6, false, this.drawPaint);
    }

    public void drawChar(char c, int i, int i2, int i3) {
        drawChars(new char[]{c}, 0, 1, i, i2, i3);
    }

    public void drawChars(char[] cArr, int i, int i2, int i3, int i4, int i5) {
        float f;
        float f2;
        float f3;
        Paint paint = this.font.paint;
        if ((i5 & 8) != 0) {
            paint.setTextAlign(Paint.Align.RIGHT);
        } else if ((i5 & 1) != 0) {
            paint.setTextAlign(Paint.Align.CENTER);
        } else {
            paint.setTextAlign(Paint.Align.LEFT);
        }
        if ((i5 & 32) == 0) {
            if ((i5 & 2) != 0) {
                Font font = this.font;
                f3 = i4 - ((font.descent + font.ascent) / 2.0f);
            } else if ((i5 & 64) != 0) {
                f3 = i4;
            } else {
                f = i4;
                f2 = this.font.ascent;
            }
            float f4 = f3;
            paint.setColor(this.fillPaint.getColor());
            this.canvas.drawText(cArr, i, i2, i3, f4, paint);
        }
        f = i4;
        f2 = this.font.descent;
        f3 = f - f2;
        float f5 = f3;
        paint.setColor(this.fillPaint.getColor());
        this.canvas.drawText(cArr, i, i2, i3, f5, paint);
    }

    @Override // com.vodafone.v10.graphics.j3d.Graphics3D
    public synchronized void drawFigure(Figure figure, int i, int i2, FigureLayout figureLayout, Effect3D effect3D) {
        try {
            if (this.g3d == null) {
                this.g3d = new com.mascotcapsule.micro3d.v3.Graphics3D();
            }
            this.g3d.bind(this);
            this.g3d.drawFigure(figure, i, i2, figureLayout, effect3D);
            this.g3d.release(this);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001d  */
    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    /* JADX WARN: Code duplicated, block: B:15:0x0028  */
    public void drawImage(Image image, int i, int i2, int i3) {
        float width;
        float height;
        if ((i3 & 8) == 0) {
            if ((i3 & 1) != 0) {
                width = i - (image.getWidth() / 2.0f);
            }
            if ((i3 & 32) != 0) {
                if ((i3 & 2) != 0) {
                    height = i2 - (image.getHeight() / 2.0f);
                }
                this.canvas.drawBitmap(image.getBitmap(), width, height, (Paint) null);
            }
            i2 -= image.getHeight();
            height = i2;
            this.canvas.drawBitmap(image.getBitmap(), width, height, (Paint) null);
        }
        i -= image.getWidth();
        width = i;
        if ((i3 & 32) != 0) {
            if ((i3 & 2) != 0) {
                height = i2 - (image.getHeight() / 2.0f);
            }
            this.canvas.drawBitmap(image.getBitmap(), width, height, (Paint) null);
        }
        i2 -= image.getHeight();
        height = i2;
        this.canvas.drawBitmap(image.getBitmap(), width, height, (Paint) null);
    }

    public void drawLine(int i, int i2, int i3, int i4) {
        if (i3 >= i) {
            i3++;
        } else {
            i++;
        }
        if (i4 >= i2) {
            i4++;
        } else {
            i2++;
        }
        this.canvas.drawLine(i, i2, i3, i4, this.drawPaint);
    }

    public void drawPolygon(int[] iArr, int i, int[] iArr2, int i2, int i3) {
        if (i3 > 0) {
            this.canvas.drawPath(computePath(iArr, i, iArr2, i2, i3), this.drawPaint);
        }
    }

    public void drawRGB(int[] iArr, int i, int i2, int i3, int i4, int i5, int i6, boolean z) {
        iArr.getClass();
        if (i5 == 0 || i6 == 0) {
            return;
        }
        if (i < 0 || i > iArr.length) {
            throw new ArrayIndexOutOfBoundsException();
        }
        if (i5 < 0 || i6 < 0) {
            Log.w(getClass().getSimpleName(), "drawRGB: width=" + i5 + ", height=" + i6);
        }
        if (i2 > 0) {
            if (((i6 - 1) * i2) + i + i5 > iArr.length) {
                throw new ArrayIndexOutOfBoundsException();
            }
        } else if (i + i5 > iArr.length || ((i6 - 1) * i2) + i < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int[] iArr2 = new int[i6 * i5];
        int i7 = z ? 0 : -16777216;
        for (int i8 = 0; i8 < i6; i8++) {
            int i9 = (i8 * i2) + i;
            int i10 = i8 * i5;
            int i11 = 0;
            while (i11 < i5) {
                iArr2[i10 + i11] = iArr[i9] | i7;
                i11++;
                i9++;
            }
        }
        this.canvas.drawBitmap(iArr2, 0, i5, i3, i4, i5, i6, true, (Paint) null);
    }

    public void drawRect(int i, int i2, int i3, int i4) {
        if (i3 < 0 || i4 < 0) {
            return;
        }
        this.canvas.drawRect(i, i2, i + i3, i2 + i4, this.drawPaint);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x008a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0091  */
    /* JADX WARN: Code duplicated, block: B:31:0x0095  */
    /* JADX WARN: Code duplicated, block: B:32:0x009c  */
    public void drawRegion(Image image, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        float f;
        float f2;
        float f3;
        float f4;
        float fWidth;
        float f5;
        float f6;
        float fHeight;
        if (i3 <= 0 || i4 <= 0) {
            return;
        }
        Rect rect = this.rect;
        RectF rectF = this.rectF;
        rect.set(i, i2, i + i3, i2 + i4);
        Matrix matrix = new Matrix();
        switch (i5) {
            case 0:
                if ((i8 & 8) != 0) {
                    f = i6 - i3;
                } else {
                    f = (i8 & 1) != 0 ? i6 - (i3 / 2.0f) : i6;
                }
                if ((i8 & 32) != 0) {
                    f2 = i7 - i4;
                } else {
                    f2 = (i8 & 2) != 0 ? i7 - (i4 / 2.0f) : i7;
                }
                rectF.set(f, f2, i3 + f, i4 + f2);
                this.canvas.drawBitmap(image.getBitmap(), rect, rectF, (Paint) null);
                return;
            case 1:
                matrix.preRotate(180.0f);
                matrix.preScale(-1.0f, 1.0f);
                break;
            case 2:
                matrix.preScale(-1.0f, 1.0f);
                break;
            case 3:
                matrix.preRotate(180.0f);
                break;
            case 4:
                matrix.preRotate(270.0f);
                matrix.preScale(-1.0f, 1.0f);
                break;
            case 5:
                matrix.preRotate(90.0f);
                break;
            case 6:
                matrix.preRotate(270.0f);
                break;
            case 7:
                matrix.preRotate(90.0f);
                matrix.preScale(-1.0f, 1.0f);
                break;
            default:
                throw new IllegalArgumentException(Yt.c(i5, "Illegal transform="));
        }
        float f7 = i3;
        float f8 = i4;
        rectF.set(0.0f, 0.0f, f7, f8);
        matrix.mapRect(rectF);
        try {
            if ((i8 & 8) == 0) {
                if ((i8 & 1) != 0) {
                    f4 = i6;
                    fWidth = rectF.width() / 2.0f;
                } else {
                    f3 = i6;
                }
                if ((i8 & 32) != 0) {
                    if ((i8 & 2) != 0) {
                        f6 = i7;
                        fHeight = rectF.height() / 2.0f;
                    } else {
                        f5 = i7;
                    }
                    matrix.postTranslate(Math.round(f3 - rectF.left), Math.round(f5 - rectF.top));
                    rectF.set(0.0f, 0.0f, f7, f8);
                    this.canvas.save();
                    this.canvas.concat(matrix);
                    this.canvas.drawBitmap(image.getBitmap(), rect, rectF, (Paint) null);
                    return;
                }
                f6 = i7;
                fHeight = rectF.height();
                f5 = f6 - fHeight;
                matrix.postTranslate(Math.round(f3 - rectF.left), Math.round(f5 - rectF.top));
                rectF.set(0.0f, 0.0f, f7, f8);
                this.canvas.save();
                this.canvas.concat(matrix);
                this.canvas.drawBitmap(image.getBitmap(), rect, rectF, (Paint) null);
                return;
            }
            f4 = i6;
            fWidth = rectF.width();
            if ((i8 & 32) != 0) {
                if ((i8 & 2) != 0) {
                    f6 = i7;
                    fHeight = rectF.height() / 2.0f;
                } else {
                    f5 = i7;
                }
                matrix.postTranslate(Math.round(f3 - rectF.left), Math.round(f5 - rectF.top));
                rectF.set(0.0f, 0.0f, f7, f8);
                this.canvas.save();
                this.canvas.concat(matrix);
                this.canvas.drawBitmap(image.getBitmap(), rect, rectF, (Paint) null);
                return;
            }
            f6 = i7;
            fHeight = rectF.height();
            this.canvas.drawBitmap(image.getBitmap(), rect, rectF, (Paint) null);
            return;
        } finally {
            this.canvas.restore();
        }
        f3 = f4 - fWidth;
        f5 = f6 - fHeight;
        matrix.postTranslate(Math.round(f3 - rectF.left), Math.round(f5 - rectF.top));
        rectF.set(0.0f, 0.0f, f7, f8);
        this.canvas.save();
        this.canvas.concat(matrix);
    }

    public void drawRoundRect(int i, int i2, int i3, int i4, int i5, int i6) {
        if (i3 < 0 || i4 < 0) {
            return;
        }
        this.rectF.set(i, i2, i + i3, i2 + i4);
        this.canvas.drawRoundRect(this.rectF, i5 * 0.5f, i6 * 0.5f, this.drawPaint);
    }

    public void drawString(String str, int i, int i2, int i3) {
        float f;
        float f2;
        float f3;
        Paint paint = this.font.paint;
        if ((i3 & 8) != 0) {
            paint.setTextAlign(Paint.Align.RIGHT);
        } else if ((i3 & 1) != 0) {
            paint.setTextAlign(Paint.Align.CENTER);
        } else {
            paint.setTextAlign(Paint.Align.LEFT);
        }
        if ((i3 & 32) == 0) {
            if ((i3 & 2) != 0) {
                Font font = this.font;
                f3 = i2 - ((font.descent + font.ascent) / 2.0f);
            } else if ((i3 & 64) != 0) {
                f3 = i2;
            } else {
                f = i2;
                f2 = this.font.ascent;
            }
            paint.setColor(this.fillPaint.getColor());
            this.canvas.drawText(str, i, f3, paint);
        }
        f = i2;
        f2 = this.font.descent;
        f3 = f - f2;
        paint.setColor(this.fillPaint.getColor());
        this.canvas.drawText(str, i, f3, paint);
    }

    public void drawSubstring(String str, int i, int i2, int i3, int i4, int i5) {
        float f;
        float f2;
        float f3;
        Paint paint = this.font.paint;
        if ((i5 & 8) != 0) {
            paint.setTextAlign(Paint.Align.RIGHT);
        } else if ((i5 & 1) != 0) {
            paint.setTextAlign(Paint.Align.CENTER);
        } else {
            paint.setTextAlign(Paint.Align.LEFT);
        }
        if ((i5 & 32) == 0) {
            if ((i5 & 2) != 0) {
                Font font = this.font;
                f3 = i4 - ((font.descent + font.ascent) / 2.0f);
            } else if ((i5 & 64) != 0) {
                f3 = i4;
            } else {
                f = i4;
                f2 = this.font.ascent;
            }
            float f4 = f3;
            paint.setColor(this.fillPaint.getColor());
            this.canvas.drawText(str, i, i + i2, i3, f4, paint);
        }
        f = i4;
        f2 = this.font.descent;
        f3 = f - f2;
        float f5 = f3;
        paint.setColor(this.fillPaint.getColor());
        this.canvas.drawText(str, i, i + i2, i3, f5, paint);
    }

    public void fillArc(int i, int i2, int i3, int i4, int i5, int i6) {
        if (i3 <= 0 || i4 <= 0) {
            return;
        }
        this.rectF.set(i, i2, i + i3, i2 + i4);
        this.canvas.drawArc(this.rectF, -i5, -i6, true, this.fillPaint);
    }

    public void fillPolygon(int[] iArr, int i, int[] iArr2, int i2, int i3) {
        if (i3 > 0) {
            this.canvas.drawPath(computePath(iArr, i, iArr2, i2, i3), this.fillPaint);
        }
    }

    public void fillRect(int i, int i2, int i3, int i4) {
        if (i3 <= 0 || i4 <= 0) {
            return;
        }
        this.canvas.drawRect(i, i2, i + i3, i2 + i4, this.fillPaint);
    }

    public void fillRoundRect(int i, int i2, int i3, int i4, int i5, int i6) {
        if (i3 < 0 || i4 < 0) {
            return;
        }
        this.rectF.set(i, i2, i + i3, i2 + i4);
        this.canvas.drawRoundRect(this.rectF, i5 * 0.5f, i6 * 0.5f, this.fillPaint);
    }

    public void fillTriangle(int i, int i2, int i3, int i4, int i5, int i6) {
        fillPolygon(new int[]{i, i3, i5}, 0, new int[]{i2, i4, i6}, 0, 3);
    }

    public void flush(Image image, int i, int i2, int i3, int i4) {
        this.rect.set(i, i2, i3 + i, i4 + i2);
        android.graphics.Canvas canvas = this.canvas;
        Bitmap bitmap = image.getBitmap();
        Rect rect = this.rect;
        canvas.drawBitmap(bitmap, rect, rect, (Paint) null);
    }

    public Bitmap getBitmap() {
        return this.image.getBitmap();
    }

    public int getBlueComponent() {
        return this.drawPaint.getColor() & Config.RETURN_CODE_CANCEL;
    }

    public android.graphics.Canvas getCanvas() {
        return this.canvas;
    }

    public int getClipHeight() {
        return this.clip.height();
    }

    public int getClipWidth() {
        return this.clip.width();
    }

    public int getClipX() {
        return this.clip.left;
    }

    public int getClipY() {
        return this.clip.top;
    }

    public int getColor() {
        return this.drawPaint.getColor();
    }

    public Font getFont() {
        return this.font;
    }

    public int getGrayScale() {
        int color = this.drawPaint.getColor();
        int i = (color >> 16) & Config.RETURN_CODE_CANCEL;
        int i2 = ((color >> 8) & Config.RETURN_CODE_CANCEL) * 38545;
        return (((color & Config.RETURN_CODE_CANCEL) * 7486) + (i2 + (i * 19634))) >> 16;
    }

    public int getGreenComponent() {
        return (this.drawPaint.getColor() >> 8) & Config.RETURN_CODE_CANCEL;
    }

    public void getPixels(int[] iArr, int i, int i2, int i3, int i4, int i5, int i6) {
        Bitmap bitmap = this.image.getBitmap();
        bitmap.getPixels(iArr, i, i2, i3, i4, Math.min(i5, bitmap.getWidth() - i3), Math.min(i6, bitmap.getHeight() - i4));
    }

    public int getRedComponent() {
        return (this.drawPaint.getColor() >> 16) & Config.RETURN_CODE_CANCEL;
    }

    public int getStrokeStyle() {
        return this.stroke;
    }

    public int getTranslateX() {
        return this.translateX;
    }

    public int getTranslateY() {
        return this.translateY;
    }

    public void reset(float f, float f2, float f3, float f4) {
        setColor(0);
        setFont(Font.getDefaultFont());
        setStrokeStyle(0);
        this.canvas.restoreToCount(1);
        this.canvas.save();
        this.canvas.clipRect(f, f2, f3, f4);
        this.canvas.getClipBounds(this.clip);
        this.translateX = 0;
        this.translateY = 0;
    }

    public void setClip(int i, int i2, int i3, int i4) {
        this.clip.set(i, i2, i3 + i, i4 + i2);
        if (Build.VERSION.SDK_INT >= 28) {
            this.canvas.restore();
            this.canvas.save();
            this.canvas.translate(this.translateX, this.translateY);
            this.canvas.clipRect(this.clip);
        } else {
            this.canvas.clipRect(this.clip, Region.Op.REPLACE);
        }
        this.canvas.getClipBounds(this.clip);
    }

    public void setColor(int i) {
        setColorAlpha(i | (-16777216));
    }

    public void setColorAlpha(int i) {
        this.drawPaint.setColor(i);
        this.fillPaint.setColor(i);
    }

    public void setFont(Font font) {
        if (font == null) {
            font = Font.getDefaultFont();
        }
        this.font = font;
    }

    public void setGrayScale(int i) {
        setColor(i, i, i);
    }

    public void setStrokeStyle(int i) {
        this.stroke = i;
        if (i == 1) {
            this.drawPaint.setPathEffect(this.dashPathEffect);
        } else {
            this.drawPaint.setPathEffect(null);
        }
    }

    public void translate(int i, int i2) {
        this.translateX += i;
        this.translateY += i2;
        this.canvas.translate(i, i2);
        this.canvas.getClipBounds(this.clip);
    }

    public void setColor(int i, int i2, int i3) {
        this.drawPaint.setARGB(Config.RETURN_CODE_CANCEL, i, i2, i3);
        this.fillPaint.setARGB(Config.RETURN_CODE_CANCEL, i, i2, i3);
    }

    @Override // com.motorola.graphics.j3d.Graphics3D
    public synchronized void drawFigure(com.motorola.graphics.j3d.Figure figure, int i, int i2, com.motorola.graphics.j3d.FigureLayout figureLayout, com.motorola.graphics.j3d.Effect3D effect3D) {
        try {
            if (this.g3d == null) {
                this.g3d = new com.mascotcapsule.micro3d.v3.Graphics3D();
            }
            this.g3d.bind(this);
            this.g3d.drawFigure(figure, i, i2, figureLayout, effect3D);
            this.g3d.release(this);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.jblend.graphics.j3d.Graphics3D
    public synchronized void drawFigure(com.jblend.graphics.j3d.Figure figure, int i, int i2, com.jblend.graphics.j3d.FigureLayout figureLayout, com.jblend.graphics.j3d.Effect3D effect3D) {
        try {
            if (this.g3d == null) {
                this.g3d = new com.mascotcapsule.micro3d.v3.Graphics3D();
            }
            this.g3d.bind(this);
            this.g3d.drawFigure(figure, i, i2, figureLayout, effect3D);
            this.g3d.release(this);
        } catch (Throwable th) {
            throw th;
        }
    }

    public int getDisplayColor(int i) {
        return i;
    }
}
