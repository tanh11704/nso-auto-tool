package defpackage;

/* JADX INFO: compiled from: AppendOnlyLinkedArrayList.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class X2 {
    public int a;
    public final Object b;
    public Object c;

    public X2() {
        Object[] objArr = new Object[5];
        this.b = objArr;
        this.c = objArr;
    }

    public void a(Object obj) {
        int i = this.a;
        if (i == 4) {
            Object[] objArr = new Object[5];
            ((Object[]) this.c)[4] = objArr;
            this.c = objArr;
            i = 0;
        }
        ((Object[]) this.c)[i] = obj;
        this.a = i + 1;
    }

    public X2(int i, C0621pj c0621pj, X2 x2) {
        this.a = i;
        this.b = c0621pj;
        this.c = x2;
    }
}
