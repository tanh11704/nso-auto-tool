package defpackage;

import java.util.List;

/* JADX INFO: compiled from: ListFuture.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Nj implements C0607p5.c<List<Object>> {
    public final /* synthetic */ Qj b;

    public Nj(Qj qj) {
        this.b = qj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.C0607p5.c
    public final Object e(C0607p5.a<List<Object>> aVar) {
        Qj qj = this.b;
        C0509mf.i("The result can only set once!", qj.g == null);
        qj.g = aVar;
        return "ListFuture[" + this + "]";
    }
}
