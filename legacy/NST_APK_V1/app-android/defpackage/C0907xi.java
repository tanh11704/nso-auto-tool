package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: xi, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ProgressionIterators.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0907xi extends AbstractC0835vi {
    public final int b;
    public final int c;
    public boolean d;
    public int e;

    public C0907xi(int i, int i2, int i3) {
        this.b = i3;
        this.c = i2;
        boolean z = false;
        if (i3 <= 0 ? i >= i2 : i <= i2) {
            z = true;
        }
        this.d = z;
        this.e = z ? i : i2;
    }

    @Override // defpackage.AbstractC0835vi
    public final int a() {
        int i = this.e;
        if (i != this.c) {
            this.e = this.b + i;
        } else {
            if (!this.d) {
                throw new NoSuchElementException();
            }
            this.d = false;
        }
        return i;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.d;
    }
}
