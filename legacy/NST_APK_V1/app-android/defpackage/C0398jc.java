package defpackage;

/* JADX INFO: renamed from: jc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DimensionDependency.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class C0398jc extends Sb {
    public int m;

    public C0398jc(Ky ky) {
        super(ky);
        if (ky instanceof Vg) {
            this.e = 2;
        } else {
            this.e = 3;
        }
    }

    @Override // defpackage.Sb
    public final void d(int i) {
        if (this.j) {
            return;
        }
        this.j = true;
        this.g = i;
        for (Qb qb : this.k) {
            qb.a(qb);
        }
    }
}
