package defpackage;

import java.io.Serializable;

/* JADX INFO: renamed from: sd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CoroutineContextImpl.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0722sd implements Ma, Serializable {
    public static final C0722sd b = new C0722sd();

    @Override // defpackage.Ma
    public final <E extends Ma.b> E get(Ma.c<E> cVar) {
        Bi.e("key", cVar);
        return null;
    }

    public final int hashCode() {
        return 0;
    }

    @Override // defpackage.Ma
    public final Ma minusKey(Ma.c<?> cVar) {
        Bi.e("key", cVar);
        return this;
    }

    public final String toString() {
        return "EmptyCoroutineContext";
    }

    @Override // defpackage.Ma
    public final <R> R fold(R r, InterfaceC0367ig<? super R, ? super Ma.b, ? extends R> interfaceC0367ig) {
        return r;
    }
}
