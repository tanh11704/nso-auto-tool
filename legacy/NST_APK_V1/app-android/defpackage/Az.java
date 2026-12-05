package defpackage;

import androidx.camera.core.c;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: ZslRingBuffer.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Az {
    public final Yt c;
    public final Object b = new Object();
    public final ArrayDeque<c> a = new ArrayDeque<>(3);

    public Az(Yt yt) {
        this.c = yt;
    }

    public final c a() {
        c cVarRemoveLast;
        synchronized (this.b) {
            cVarRemoveLast = this.a.removeLast();
        }
        return cVarRemoveLast;
    }

    public final void b(c cVar) {
        Eh ehI = cVar.i();
        InterfaceC0751t6 interfaceC0751t6 = ehI instanceof C0787u6 ? ((C0787u6) ehI).a : null;
        if ((interfaceC0751t6.g() == EnumC0679r6.LOCKED_FOCUSED || interfaceC0751t6.g() == EnumC0679r6.PASSIVE_FOCUSED) && interfaceC0751t6.c() == EnumC0644q6.CONVERGED && interfaceC0751t6.d() == EnumC0715s6.CONVERGED) {
            c(cVar);
        } else {
            this.c.getClass();
            cVar.close();
        }
    }

    public final void c(c cVar) throws Exception {
        Object objA;
        synchronized (this.b) {
            try {
                objA = this.a.size() >= 3 ? a() : null;
                this.a.addFirst(cVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.c == null || objA == null) {
            return;
        }
        ((c) objA).close();
    }
}
