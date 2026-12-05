package ru.playsoftware.j2meloader.bubble;

import defpackage.Z4;

/* JADX INFO: compiled from: BubbleService.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class a implements BubbleService.a {
    public final /* synthetic */ BubbleService a;

    public a(BubbleService bubbleService) {
        this.a = bubbleService;
    }

    public final boolean a(int i, int i2) {
        BubbleService bubbleService = this.a;
        boolean z = false;
        if (bubbleService.i != null) {
            double dHypot = Math.hypot(i - bubbleService.k, i2 - bubbleService.l);
            Z4 z4 = bubbleService.c;
            double sizePx = z4 != null ? z4.getSizePx() : bubbleService.i.getSizePx();
            Double.isNaN(sizePx);
            double sizePx2 = bubbleService.i.getSizePx();
            Double.isNaN(sizePx2);
            z = dHypot < ((sizePx / 2.0d) * 0.6d) + (sizePx2 / 2.0d);
            bubbleService.i.setHighlighted(z);
        }
        return z;
    }
}
