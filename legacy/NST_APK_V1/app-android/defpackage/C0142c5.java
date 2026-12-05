package defpackage;

import java.io.File;
import java.util.Comparator;

/* JADX INFO: renamed from: c5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Comparisons.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0142c5<T> implements Comparator {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        return C0548ni.m(Long.valueOf(((File) t).lastModified()), Long.valueOf(((File) t2).lastModified()));
    }
}
