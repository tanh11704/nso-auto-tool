package javax.microedition.lcdui.graphics;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.TypedValue;
import javax.microedition.lcdui.Image;
import javax.microedition.util.ContextHolder;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class CanvasWrapper {
    private static final float TEXT_SIZE_KEYBOARD = 22.0f;
    private Canvas canvas;
    private final Paint drawPaint;
    private final Paint fillPaint;
    private final Paint imgPaint;
    private float textAscent;
    private float textCenterOffset;
    private float textHeight;
    private final Paint textPaint;
    private final float textSize;

    public CanvasWrapper(boolean z) {
        Paint paint = new Paint();
        this.drawPaint = paint;
        Paint paint2 = new Paint();
        this.fillPaint = paint2;
        Paint paint3 = new Paint();
        this.textPaint = paint3;
        Paint paint4 = new Paint();
        this.imgPaint = paint4;
        paint4.setFilterBitmap(z);
        paint.setStyle(Paint.Style.STROKE);
        paint2.setStyle(Paint.Style.FILL);
        Resources resources = ContextHolder.getAppContext().getResources();
        paint3.setTypeface(Typeface.createFromAsset(resources.getAssets(), "Roboto-Regular.ttf"));
        float fApplyDimension = TypedValue.applyDimension(2, TEXT_SIZE_KEYBOARD, resources.getDisplayMetrics());
        this.textSize = fApplyDimension;
        paint3.setTextSize(fApplyDimension);
        paint3.setTextAlign(Paint.Align.CENTER);
        this.textAscent = paint3.ascent();
        float fDescent = paint3.descent();
        float f = this.textAscent;
        this.textHeight = fDescent - f;
        this.textCenterOffset = (fDescent + f) / 2.0f;
    }

    public void bind(Canvas canvas) {
        this.canvas = canvas;
    }

    public void clear(int i) {
        this.canvas.drawColor(i, PorterDuff.Mode.SRC);
    }

    public void drawArc(RectF rectF, int i, int i2) {
        this.canvas.drawArc(rectF, i, i2, false, this.drawPaint);
    }

    public void drawBackgroundedText(String str) {
        float fMeasureText = this.textPaint.measureText(str);
        this.canvas.drawRect(0.0f, 0.0f, fMeasureText, this.textHeight, this.fillPaint);
        this.canvas.drawText(str, fMeasureText / 2.0f, -this.textAscent, this.textPaint);
    }

    public void drawImage(Image image, RectF rectF) {
        Bitmap bitmap = image.getBitmap();
        bitmap.prepareToDraw();
        this.canvas.drawBitmap(bitmap, image.getBounds(), rectF, this.imgPaint);
    }

    public void drawRect(RectF rectF) {
        this.canvas.drawRect(rectF, this.drawPaint);
    }

    public void drawRoundRect(RectF rectF, int i, int i2) {
        this.canvas.drawRoundRect(rectF, i, i2, this.drawPaint);
    }

    public void drawString(String str, float f, float f2) {
        this.canvas.drawText(str, f, f2 - this.textCenterOffset, this.textPaint);
    }

    public void fillArc(RectF rectF, int i, int i2) {
        this.canvas.drawArc(rectF, i, i2, false, this.fillPaint);
    }

    public void fillRect(RectF rectF) {
        this.canvas.drawRect(rectF, this.fillPaint);
    }

    public void fillRoundRect(RectF rectF, int i, int i2) {
        this.canvas.drawRoundRect(rectF, i, i2, this.fillPaint);
    }

    public float getTextHeight() {
        return this.textHeight;
    }

    public void setDrawColor(int i) {
        this.drawPaint.setColor(i);
    }

    public void setFillColor(int i) {
        this.fillPaint.setColor(i);
    }

    public void setTextAlign(Paint.Align align) {
        this.textPaint.setTextAlign(align);
    }

    public void setTextColor(int i) {
        this.textPaint.setColor(i);
    }

    public void setTextScale(float f) {
        this.textPaint.setTextSize(this.textSize * f);
        this.textAscent = this.textPaint.ascent();
        float fDescent = this.textPaint.descent();
        float f2 = this.textAscent;
        this.textHeight = fDescent - f2;
        this.textCenterOffset = (fDescent + f2) / 2.0f;
    }
}
