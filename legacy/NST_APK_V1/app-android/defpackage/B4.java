package defpackage;

/* JADX INFO: compiled from: BatchingListUpdateCallback.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class B4 implements Uj {
    public final Uj a;
    public int b = 0;
    public int c = -1;
    public int d = -1;
    public Object e = null;

    public B4(Uj uj) {
        this.a = uj;
    }

    @Override // defpackage.Uj
    public final void a(int i, int i2) {
        int i3;
        if (this.b == 2 && (i3 = this.c) >= i && i3 <= i + i2) {
            this.d += i2;
            this.c = i;
        } else {
            d();
            this.c = i;
            this.d = i2;
            this.b = 2;
        }
    }

    @Override // defpackage.Uj
    public final void b(int i, int i2) {
        int i3;
        if (this.b == 1 && i >= (i3 = this.c)) {
            int i4 = this.d;
            if (i <= i3 + i4) {
                this.d = i4 + i2;
                this.c = Math.min(i, i3);
                return;
            }
        }
        d();
        this.c = i;
        this.d = i2;
        this.b = 1;
    }

    @Override // defpackage.Uj
    public final void c(int i, int i2, Object obj) {
        int i3;
        if (this.b == 3) {
            int i4 = this.c;
            int i5 = this.d;
            if (i <= i4 + i5 && (i3 = i + i2) >= i4 && this.e == obj) {
                this.c = Math.min(i, i4);
                this.d = Math.max(i5 + i4, i3) - this.c;
                return;
            }
        }
        d();
        this.c = i;
        this.d = i2;
        this.e = obj;
        this.b = 3;
    }

    public final void d() {
        int i = this.b;
        if (i == 0) {
            return;
        }
        Uj uj = this.a;
        if (i == 1) {
            uj.b(this.c, this.d);
        } else if (i == 2) {
            uj.a(this.c, this.d);
        } else if (i == 3) {
            uj.c(this.c, this.d, this.e);
        }
        this.e = null;
        this.b = 0;
    }
}
