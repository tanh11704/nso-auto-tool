package defpackage;

import java.util.Random;

/* JADX INFO: renamed from: je, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlatformRandom.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0400je extends C {
    public final a d = new a();

    /* JADX INFO: renamed from: je$a */
    /* JADX INFO: compiled from: PlatformRandom.kt */
    public static final class a extends ThreadLocal<Random> {
        @Override // java.lang.ThreadLocal
        public final Random initialValue() {
            return new Random();
        }
    }

    @Override // defpackage.C
    public final Random b() {
        Random random = this.d.get();
        Bi.d("implStorage.get()", random);
        return random;
    }
}
