package androidx.media;

import android.media.AudioAttributes;
import android.os.Parcelable;
import defpackage.AbstractC0850vx;
import defpackage.U;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(AbstractC0850vx abstractC0850vx) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        Parcelable parcelableK = audioAttributesImplApi21.a;
        if (abstractC0850vx.h(1)) {
            parcelableK = abstractC0850vx.k();
        }
        audioAttributesImplApi21.a = U.i(parcelableK);
        audioAttributesImplApi21.b = abstractC0850vx.j(audioAttributesImplApi21.b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, AbstractC0850vx abstractC0850vx) {
        abstractC0850vx.getClass();
        AudioAttributes audioAttributes = audioAttributesImplApi21.a;
        abstractC0850vx.n(1);
        abstractC0850vx.t(audioAttributes);
        abstractC0850vx.s(audioAttributesImplApi21.b, 2);
    }
}
