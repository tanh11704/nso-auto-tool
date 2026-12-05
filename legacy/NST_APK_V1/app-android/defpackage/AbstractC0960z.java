package defpackage;

import java.util.AbstractList;
import java.util.List;

/* JADX INFO: renamed from: z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractMutableList.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class AbstractC0960z<E> extends AbstractList<E> implements List<E> {
    @Override // java.util.AbstractList, java.util.List
    public final E remove(int i) {
        Lj lj = (Lj) this;
        lj.d();
        int i2 = lj.d;
        if (i >= 0 && i < i2) {
            return (E) lj.f(lj.c + i);
        }
        throw new IndexOutOfBoundsException("index: " + i + ", size: " + i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return ((Lj) this).d;
    }
}
