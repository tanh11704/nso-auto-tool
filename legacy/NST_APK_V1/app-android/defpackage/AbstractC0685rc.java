package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: rc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DispatchedTask.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class AbstractC0685rc<T> extends AbstractRunnableC0597ov {
    public int d = -1;

    public abstract Ga<T> e();

    public Throwable f(Object obj) {
        F9 f9 = obj instanceof F9 ? (F9) obj : null;
        if (f9 == null) {
            return null;
        }
        return f9.a;
    }

    public final void h(Throwable th, Throwable th2) {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            C0548ni.b(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        Bi.b(th);
        C0505mb.w(((C0614pc) e()).f.c(), new Ta("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        Object objN = C0505mb.p;
        C0633pv c0633pv = this.c;
        try {
            C0614pc c0614pc = (C0614pc) e();
            Ga<T> ga = c0614pc.f;
            Object obj = c0614pc.h;
            Ma maC = ga.c();
            Object objB = Kv.b(maC, obj);
            C0135bx c0135bxO = objB != Kv.a ? C0505mb.O(ga, maC) : null;
            try {
                Ma maC2 = ga.c();
                Object objI = i();
                Throwable thF = f(objI);
                Mi mi = (thF == null && ((i = this.d) == 1 || i == 2)) ? (Mi) maC2.get(Mi.b.b) : null;
                if (mi != null && !mi.a()) {
                    CancellationException cancellationExceptionX = mi.x();
                    a(objI, cancellationExceptionX);
                    ga.d(C0509mf.n(cancellationExceptionX));
                } else if (thF != null) {
                    ga.d(C0509mf.n(thF));
                } else {
                    ga.d(g(objI));
                }
                if (c0135bxO != null) {
                    throw null;
                }
                Kv.a(maC, objB);
                try {
                    c0633pv.getClass();
                } catch (Throwable th) {
                    objN = C0509mf.n(th);
                }
                h(null, C0271fr.a(objN));
            } catch (Throwable th2) {
                if (c0135bxO != null) {
                    throw null;
                }
                Kv.a(maC, objB);
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                c0633pv.getClass();
            } catch (Throwable th4) {
                objN = C0509mf.n(th4);
            }
            h(th3, C0271fr.a(objN));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T g(Object obj) {
        return obj;
    }

    public void a(Object obj, CancellationException cancellationException) {
    }
}
