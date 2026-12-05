package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: SharedSQLiteStatement.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class Cs {
    public final AbstractC0485lr a;
    public final AtomicBoolean b;
    public final C0168cv c;

    /* JADX INFO: compiled from: SharedSQLiteStatement.kt */
    public static final class a extends AbstractC0657qj implements Sf<InterfaceC0560nu> {
        public a() {
            super(0);
        }

        @Override // defpackage.Sf
        public final InterfaceC0560nu c() {
            return Cs.this.b();
        }
    }

    public Cs(AbstractC0485lr abstractC0485lr) {
        Bi.e("database", abstractC0485lr);
        this.a = abstractC0485lr;
        this.b = new AtomicBoolean(false);
        this.c = new C0168cv(new a());
    }

    public final InterfaceC0560nu a() {
        this.a.a();
        return this.b.compareAndSet(false, true) ? (InterfaceC0560nu) this.c.a() : b();
    }

    public final InterfaceC0560nu b() {
        String strC = c();
        AbstractC0485lr abstractC0485lr = this.a;
        abstractC0485lr.getClass();
        abstractC0485lr.a();
        abstractC0485lr.b();
        return abstractC0485lr.h().H().n(strC);
    }

    public abstract String c();

    public final void d(InterfaceC0560nu interfaceC0560nu) {
        Bi.e("statement", interfaceC0560nu);
        if (interfaceC0560nu == ((InterfaceC0560nu) this.c.a())) {
            this.b.set(false);
        }
    }
}
