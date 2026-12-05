package defpackage;

/* JADX INFO: renamed from: yi, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PrimitiveRanges.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0943yi extends C0871wi {
    public static final C0943yi e = new C0943yi(1, 0);

    public C0943yi(int i, int i2) {
        super(i, i2, 1);
    }

    @Override // defpackage.C0871wi
    public final boolean equals(Object obj) {
        if (obj instanceof C0943yi) {
            if (!isEmpty() || !((C0943yi) obj).isEmpty()) {
                C0943yi c0943yi = (C0943yi) obj;
                if (this.b == c0943yi.b) {
                    if (this.c == c0943yi.c) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.C0871wi
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.b * 31) + this.c;
    }

    @Override // defpackage.C0871wi
    public final boolean isEmpty() {
        return this.b > this.c;
    }

    @Override // defpackage.C0871wi
    public final String toString() {
        return this.b + ".." + this.c;
    }
}
