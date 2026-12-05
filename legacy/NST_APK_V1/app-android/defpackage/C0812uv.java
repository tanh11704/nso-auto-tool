package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;

/* JADX INFO: renamed from: uv, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TextAppearance.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0812uv extends AbstractC0713s4 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ TextPaint d;
    public final /* synthetic */ AbstractC0713s4 e;
    public final /* synthetic */ C0776tv f;

    public C0812uv(C0776tv c0776tv, Context context, TextPaint textPaint, AbstractC0713s4 abstractC0713s4) {
        this.f = c0776tv;
        this.c = context;
        this.d = textPaint;
        this.e = abstractC0713s4;
    }

    @Override // defpackage.AbstractC0713s4
    public final void g(int i) {
        this.e.g(i);
    }

    @Override // defpackage.AbstractC0713s4
    public final void h(Typeface typeface, boolean z) {
        this.f.g(this.c, this.d, typeface);
        this.e.h(typeface, z);
    }
}
