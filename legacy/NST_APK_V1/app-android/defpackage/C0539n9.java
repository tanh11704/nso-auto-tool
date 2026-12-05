package defpackage;

import java.util.Collection;

/* JADX INFO: renamed from: n9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Iterables.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class C0539n9 extends C0503m9 {
    public static int S(Iterable iterable) {
        Bi.e("<this>", iterable);
        if (iterable instanceof Collection) {
            return ((Collection) iterable).size();
        }
        return 10;
    }
}
