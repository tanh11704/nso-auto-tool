package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: HandlerDispatcher.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Gg extends Hg {
    private volatile Gg _immediate;
    public final Handler c;
    public final String d;
    public final boolean e;
    public final Gg f;

    public Gg(Handler handler, String str, boolean z) {
        this.c = handler;
        this.d = str;
        this.e = z;
        this._immediate = z ? this : null;
        Gg gg = this._immediate;
        if (gg == null) {
            gg = new Gg(handler, str, true);
            this._immediate = gg;
        }
        this.f = gg;
    }

    @Override // defpackage.Na
    public final void J(Ma ma, Runnable runnable) {
        if (this.c.post(runnable)) {
            return;
        }
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        Mi mi = (Mi) ma.get(Mi.b.b);
        if (mi != null) {
            mi.D(cancellationException);
        }
        C0721sc.a.J(ma, runnable);
    }

    @Override // defpackage.Na
    public final boolean K() {
        return (this.e && Bi.a(Looper.myLooper(), this.c.getLooper())) ? false : true;
    }

    @Override // defpackage.Ak
    public final Ak L() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof Gg) && ((Gg) obj).c == this.c;
    }

    public final int hashCode() {
        return System.identityHashCode(this.c);
    }

    @Override // defpackage.Ak, defpackage.Na
    public final String toString() {
        Ak akL;
        String str;
        ExecutorC0792ub executorC0792ub = C0721sc.a;
        Ak ak = Ck.a;
        if (this == ak) {
            str = "Dispatchers.Main";
        } else {
            try {
                akL = ak.L();
            } catch (UnsupportedOperationException unused) {
                akL = null;
            }
            str = this == akL ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.d;
        if (string == null) {
            string = this.c.toString();
        }
        return this.e ? Bi.g(string, ".immediate") : string;
    }

    public Gg(Handler handler) {
        this(handler, null, false);
    }
}
