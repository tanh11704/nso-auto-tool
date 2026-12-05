package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: zc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DisposableHelper.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public enum EnumC0973zc implements InterfaceC0865wc {
    DISPOSED;

    public static void a(AtomicReference atomicReference) {
        InterfaceC0865wc interfaceC0865wc;
        InterfaceC0865wc interfaceC0865wc2 = (InterfaceC0865wc) atomicReference.get();
        EnumC0973zc enumC0973zc = DISPOSED;
        if (interfaceC0865wc2 == enumC0973zc || (interfaceC0865wc = (InterfaceC0865wc) atomicReference.getAndSet(enumC0973zc)) == enumC0973zc || interfaceC0865wc == null) {
            return;
        }
        interfaceC0865wc.c();
    }

    public static boolean b(InterfaceC0865wc interfaceC0865wc) {
        return interfaceC0865wc == DISPOSED;
    }

    public static boolean d(AtomicReference<InterfaceC0865wc> atomicReference, InterfaceC0865wc interfaceC0865wc) {
        while (true) {
            InterfaceC0865wc interfaceC0865wc2 = atomicReference.get();
            if (interfaceC0865wc2 != DISPOSED) {
                while (!atomicReference.compareAndSet(interfaceC0865wc2, interfaceC0865wc)) {
                    if (atomicReference.get() != interfaceC0865wc2) {
                    }
                }
                return true;
            }
            if (interfaceC0865wc == null) {
                return false;
            }
            interfaceC0865wc.c();
            return false;
        }
    }

    public static boolean e(AtomicReference<InterfaceC0865wc> atomicReference, InterfaceC0865wc interfaceC0865wc) {
        C0840vn.b("d is null", interfaceC0865wc);
        while (!atomicReference.compareAndSet(null, interfaceC0865wc)) {
            if (atomicReference.get() != null) {
                interfaceC0865wc.c();
                if (atomicReference.get() == DISPOSED) {
                    return false;
                }
                C0916xr.b(new Op("Disposable already set!"));
                return false;
            }
        }
        return true;
    }

    public static boolean f(InterfaceC0865wc interfaceC0865wc, InterfaceC0865wc interfaceC0865wc2) {
        if (interfaceC0865wc2 == null) {
            C0916xr.b(new NullPointerException("next is null"));
            return false;
        }
        if (interfaceC0865wc == null) {
            return true;
        }
        interfaceC0865wc2.c();
        C0916xr.b(new Op("Disposable already set!"));
        return false;
    }

    @Override // defpackage.InterfaceC0865wc
    public final void c() {
    }
}
