package defpackage;

/* JADX INFO: compiled from: RxRoom.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Ar implements Te<Object> {
    public final /* synthetic */ String[] a;
    public final /* synthetic */ AbstractC0485lr b;

    public Ar(String[] strArr, AbstractC0485lr abstractC0485lr) {
        this.a = strArr;
        this.b = abstractC0485lr;
    }

    public final void a(Ne.a aVar) {
        C0952yr c0952yr = new C0952yr(this.a, aVar);
        C0686rd c0686rd = aVar.c;
        if (!c0686rd.b()) {
            this.b.d.a(c0952yr);
            C0817v0 c0817v0 = new C0817v0(new C0988zr(this, c0952yr));
            loop0: while (true) {
                InterfaceC0865wc interfaceC0865wc = (InterfaceC0865wc) c0686rd.get();
                if (interfaceC0865wc == EnumC0973zc.DISPOSED) {
                    c0817v0.c();
                    break;
                }
                do {
                    if (c0686rd.compareAndSet(interfaceC0865wc, c0817v0)) {
                        if (interfaceC0865wc == null) {
                            break loop0;
                        }
                        interfaceC0865wc.c();
                        break loop0;
                    }
                } while (c0686rd.get() == interfaceC0865wc);
            }
        }
        if (c0686rd.b()) {
            return;
        }
        aVar.b(C0505mb.c);
    }
}
