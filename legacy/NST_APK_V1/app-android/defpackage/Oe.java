package defpackage;

import javax.microedition.media.control.StopTimeControl;

/* JADX INFO: compiled from: FlowableElementAtMaybe.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Oe<T> extends AbstractC0730sl<T> {
    public final Me<T> b;
    public final long c = 0;

    /* JADX INFO: compiled from: FlowableElementAtMaybe.java */
    public static final class a<T> implements We<T>, InterfaceC0865wc {
        public final InterfaceC0838vl<? super T> b;
        public final long c;
        public InterfaceC0095au d;
        public long e;
        public boolean f;

        public a(InterfaceC0838vl<? super T> interfaceC0838vl, long j) {
            this.b = interfaceC0838vl;
            this.c = j;
        }

        @Override // defpackage.We
        public final void a() {
            this.d = EnumC0132bu.CANCELLED;
            if (this.f) {
                return;
            }
            this.f = true;
            this.b.a();
        }

        @Override // defpackage.We
        public final void b(T t) {
            if (this.f) {
                return;
            }
            long j = this.e;
            if (j != this.c) {
                this.e = j + 1;
                return;
            }
            this.f = true;
            this.d.cancel();
            this.d = EnumC0132bu.CANCELLED;
            this.b.onSuccess(t);
        }

        @Override // defpackage.InterfaceC0865wc
        public final void c() {
            this.d.cancel();
            this.d = EnumC0132bu.CANCELLED;
        }

        @Override // defpackage.We
        public final void i(InterfaceC0095au interfaceC0095au) {
            if (EnumC0132bu.e(this.d, interfaceC0095au)) {
                this.d = interfaceC0095au;
                this.b.onSubscribe(this);
                interfaceC0095au.d(StopTimeControl.RESET);
            }
        }

        @Override // defpackage.We
        public final void onError(Throwable th) {
            if (this.f) {
                C0916xr.b(th);
                return;
            }
            this.f = true;
            this.d = EnumC0132bu.CANCELLED;
            this.b.onError(th);
        }
    }

    public Oe(Ue ue) {
        this.b = ue;
    }

    @Override // defpackage.AbstractC0730sl
    public final void b(InterfaceC0838vl<? super T> interfaceC0838vl) {
        this.b.b(new a(interfaceC0838vl, this.c));
    }
}
