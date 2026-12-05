package androidx.media;

import defpackage.AbstractC0850vx;
import defpackage.InterfaceC0922xx;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(AbstractC0850vx abstractC0850vx) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        InterfaceC0922xx interfaceC0922xxM = audioAttributesCompat.a;
        if (abstractC0850vx.h(1)) {
            interfaceC0922xxM = abstractC0850vx.m();
        }
        audioAttributesCompat.a = (AudioAttributesImpl) interfaceC0922xxM;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, AbstractC0850vx abstractC0850vx) {
        abstractC0850vx.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.a;
        abstractC0850vx.n(1);
        abstractC0850vx.v(audioAttributesImpl);
    }
}
