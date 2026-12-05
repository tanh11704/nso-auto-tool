package defpackage;

import androidx.lifecycle.LiveData;

/* JADX INFO: compiled from: MutableLiveData.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Em<T> extends LiveData<T> {
    public Em(T t) {
        super(t);
    }

    @Override // androidx.lifecycle.LiveData
    public void j(T t) {
        LiveData.a("setValue");
        this.g++;
        this.e = t;
        c(null);
    }

    public final void k(T t) {
        boolean z;
        synchronized (this.a) {
            z = this.f == LiveData.k;
            this.f = t;
        }
        if (z) {
            C0247f3.o().p(this.j);
        }
    }

    public Em() {
    }
}
