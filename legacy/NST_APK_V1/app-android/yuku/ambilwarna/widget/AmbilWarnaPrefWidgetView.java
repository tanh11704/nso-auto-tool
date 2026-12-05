package yuku.ambilwarna.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class AmbilWarnaPrefWidgetView extends View {
    public final Paint b;
    public final float c;
    public final float d;

    public AmbilWarnaPrefWidgetView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        float f = context.getResources().getDisplayMetrics().density;
        this.c = (float) Math.floor((24.0f * f) + 0.5f);
        float fFloor = (float) Math.floor((f * 1.0f) + 0.5f);
        this.d = fFloor;
        Paint paint = new Paint();
        this.b = paint;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(fFloor);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f = this.c;
        float f2 = this.d;
        canvas.drawRect(f2, f2, f - f2, f - f2, this.b);
    }
}
