package androidx.media;

import defpackage.AbstractC0850vx;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(AbstractC0850vx abstractC0850vx) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.a = abstractC0850vx.j(audioAttributesImplBase.a, 1);
        audioAttributesImplBase.b = abstractC0850vx.j(audioAttributesImplBase.b, 2);
        audioAttributesImplBase.c = abstractC0850vx.j(audioAttributesImplBase.c, 3);
        audioAttributesImplBase.d = abstractC0850vx.j(audioAttributesImplBase.d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, AbstractC0850vx abstractC0850vx) {
        abstractC0850vx.getClass();
        abstractC0850vx.s(audioAttributesImplBase.a, 1);
        abstractC0850vx.s(audioAttributesImplBase.b, 2);
        abstractC0850vx.s(audioAttributesImplBase.c, 3);
        abstractC0850vx.s(audioAttributesImplBase.d, 4);
    }
}
