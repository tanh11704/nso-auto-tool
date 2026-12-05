package defpackage;

import java.util.Arrays;

/* JADX INFO: renamed from: lt, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SolverVariable.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0487lt implements Comparable<C0487lt> {
    public boolean b;
    public float f;
    public int m;
    public int c = -1;
    public int d = -1;
    public int e = 0;
    public boolean g = false;
    public final float[] h = new float[9];
    public final float[] i = new float[9];
    public C0569o3[] j = new C0569o3[16];
    public int k = 0;
    public int l = 0;

    public C0487lt(int i) {
        this.m = i;
    }

    public final void a(C0569o3 c0569o3) {
        int i = 0;
        while (true) {
            int i2 = this.k;
            if (i >= i2) {
                C0569o3[] c0569o3Arr = this.j;
                if (i2 >= c0569o3Arr.length) {
                    this.j = (C0569o3[]) Arrays.copyOf(c0569o3Arr, c0569o3Arr.length * 2);
                }
                C0569o3[] c0569o3Arr2 = this.j;
                int i3 = this.k;
                c0569o3Arr2[i3] = c0569o3;
                this.k = i3 + 1;
                return;
            }
            if (this.j[i] == c0569o3) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void b(C0569o3 c0569o3) {
        int i = this.k;
        int i2 = 0;
        while (i2 < i) {
            if (this.j[i2] == c0569o3) {
                while (i2 < i - 1) {
                    C0569o3[] c0569o3Arr = this.j;
                    int i3 = i2 + 1;
                    c0569o3Arr[i2] = c0569o3Arr[i3];
                    i2 = i3;
                }
                this.k--;
                return;
            }
            i2++;
        }
    }

    public final void c() {
        this.m = 5;
        this.e = 0;
        this.c = -1;
        this.d = -1;
        this.f = 0.0f;
        this.g = false;
        int i = this.k;
        for (int i2 = 0; i2 < i; i2++) {
            this.j[i2] = null;
        }
        this.k = 0;
        this.l = 0;
        this.b = false;
        Arrays.fill(this.i, 0.0f);
    }

    @Override // java.lang.Comparable
    public final int compareTo(C0487lt c0487lt) {
        return this.c - c0487lt.c;
    }

    public final void d(Gj gj, float f) {
        this.f = f;
        this.g = true;
        int i = this.k;
        this.d = -1;
        for (int i2 = 0; i2 < i; i2++) {
            this.j[i2].h(gj, this, false);
        }
        this.k = 0;
    }

    public final void e(Gj gj, C0569o3 c0569o3) {
        int i = this.k;
        for (int i2 = 0; i2 < i; i2++) {
            this.j[i2].i(gj, c0569o3, false);
        }
        this.k = 0;
    }

    public final String toString() {
        return "" + this.c;
    }
}
