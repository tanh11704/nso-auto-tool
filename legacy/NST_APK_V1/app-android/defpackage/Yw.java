package defpackage;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import androidx.emoji2.text.c;
import androidx.emoji2.text.g;

/* JADX INFO: compiled from: TypefaceEmojiSpan.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Yw extends AbstractC0471ld {
    public Yw(C0435kd c0435kd) {
        super(c0435kd);
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, @SuppressLint({"UnknownNullness"}) CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        c.a().getClass();
        C0435kd c0435kd = this.b;
        g gVar = c0435kd.b;
        Typeface typeface = gVar.d;
        Typeface typeface2 = paint.getTypeface();
        paint.setTypeface(typeface);
        canvas.drawText(gVar.b, c0435kd.a * 2, 2, f, i4, paint);
        paint.setTypeface(typeface2);
    }
}
