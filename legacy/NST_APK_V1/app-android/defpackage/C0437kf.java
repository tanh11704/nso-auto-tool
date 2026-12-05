package defpackage;

import android.util.Size;

/* JADX INFO: renamed from: kf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FontsContractCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0437kf {
    public static final C0437kf c = new C0437kf(1);
    public int a;
    public final Object b;

    public C0437kf(int i) {
        switch (i) {
            case 2:
                this.b = new Object[256];
                break;
            default:
                this.b = null;
                this.a = 0;
                break;
        }
    }

    public void a(Object obj) {
        int i = this.a;
        Object[] objArr = (Object[]) this.b;
        if (i < objArr.length) {
            objArr[i] = obj;
            this.a = i + 1;
        }
    }

    public C0437kf(Size size, int i) {
        this.b = size;
        this.a = i;
    }

    @Deprecated
    public C0437kf(int i, C0473lf[] c0473lfArr) {
        this.a = i;
        this.b = c0473lfArr;
    }
}
