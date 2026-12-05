package defpackage;

/* JADX INFO: compiled from: DeflatedChunkReader.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class Kb extends K8 {
    public final Lb h;
    public final boolean i;
    public final byte[] j;
    public final int k;

    public Kb(int i, String str, long j, Lb lb) {
        super(i, str, j, 2);
        this.i = false;
        this.k = -1;
        this.h = lb;
        if (str.equals("fdAT")) {
            this.i = true;
            this.j = new byte[4];
        }
        lb.getClass();
        String str2 = this.c.c;
        String str3 = lb.l;
        if (str3.equals(str2)) {
            lb.h = this;
            return;
        }
        throw new C0090ap("Bad chunk inside IdatSet, id:" + this.c.c + ", expected:" + str3);
    }

    @Override // defpackage.K8
    public final void c(int i, int i2, int i3, byte[] bArr) {
        if (this.i && i < 4) {
            while (i < 4 && i3 > 0) {
                this.j[i] = bArr[i2];
                i++;
                i2++;
                i3--;
            }
        }
        if (i3 > 0) {
            Lb lb = this.h;
            lb.j += (long) i3;
            if (i3 < 1 || V0.k(lb.e)) {
                return;
            }
            if (lb.e == 2) {
                throw new C0090ap("this should only be called if waitingForMoreInput");
            }
            if (lb.f.needsDictionary() || !lb.f.needsInput()) {
                throw new RuntimeException("should not happen");
            }
            lb.f.setInput(bArr, i2, i3);
            if (!lb.i) {
                lb.b();
            } else {
                while (lb.b()) {
                    lb.e(((C0439kh) lb).f());
                }
            }
        }
    }
}
