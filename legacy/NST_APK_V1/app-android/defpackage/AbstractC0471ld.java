package defpackage;

import android.annotation.SuppressLint;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* JADX INFO: renamed from: ld, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EmojiSpan.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class AbstractC0471ld extends ReplacementSpan {
    public final C0435kd b;
    public final Paint.FontMetricsInt a = new Paint.FontMetricsInt();
    public float c = 1.0f;

    public AbstractC0471ld(C0435kd c0435kd) {
        C0509mf.g("metadata cannot be null", c0435kd);
        this.b = c0435kd;
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, @SuppressLint({"UnknownNullness"}) CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Paint.FontMetricsInt fontMetricsInt2 = this.a;
        paint.getFontMetricsInt(fontMetricsInt2);
        float fAbs = Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f;
        C0435kd c0435kd = this.b;
        Nl nlC = c0435kd.c();
        int iA = nlC.a(14);
        this.c = fAbs / (iA != 0 ? nlC.b.getShort(iA + nlC.a) : (short) 0);
        Nl nlC2 = c0435kd.c();
        int iA2 = nlC2.a(14);
        if (iA2 != 0) {
            nlC2.b.getShort(iA2 + nlC2.a);
        }
        Nl nlC3 = c0435kd.c();
        int iA3 = nlC3.a(12);
        short s = (short) ((iA3 != 0 ? nlC3.b.getShort(iA3 + nlC3.a) : (short) 0) * this.c);
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return s;
    }
}
