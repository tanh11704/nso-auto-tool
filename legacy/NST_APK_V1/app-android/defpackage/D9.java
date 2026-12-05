package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: CompletableSubscribeOn.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class D9 extends AbstractC0713s4 {
    public final AbstractC0713s4 c;
    public final Sr d;

    /* JADX INFO: compiled from: CompletableSubscribeOn.java */
    public static final class a extends AtomicReference<InterfaceC0865wc> implements C9, InterfaceC0865wc, Runnable {
        public final C9 b;
        public final C0686rd c = new C0686rd(1);
        public final AbstractC0713s4 d;

        public a(C9 c9, AbstractC0713s4 abstractC0713s4) {
            this.b = c9;
            this.d = abstractC0713s4;
        }

        @Override // defpackage.C9
        public final void a() {
            this.b.a();
        }

        @Override // defpackage.InterfaceC0865wc
        public final void c() {
            EnumC0973zc.a(this);
            C0686rd c0686rd = this.c;
            c0686rd.getClass();
            EnumC0973zc.a(c0686rd);
        }

        @Override // defpackage.C9
        public final void onError(Throwable th) {
            this.b.onError(th);
        }

        @Override // defpackage.C9
        public final void onSubscribe(InterfaceC0865wc interfaceC0865wc) {
            EnumC0973zc.e(this, interfaceC0865wc);
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.d.j(this);
        }
    }

    public D9(AbstractC0713s4 abstractC0713s4, Sr sr) {
        this.c = abstractC0713s4;
        this.d = sr;
    }

    @Override // defpackage.AbstractC0713s4
    public final void l(C9 c9) {
        a aVar = new a(c9, this.c);
        c9.onSubscribe(aVar);
        InterfaceC0865wc interfaceC0865wcB = this.d.b(aVar);
        C0686rd c0686rd = aVar.c;
        c0686rd.getClass();
        EnumC0973zc.d(c0686rd, interfaceC0865wcB);
    }
}
