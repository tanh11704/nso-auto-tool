package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: bu, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SubscriptionHelper.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public enum EnumC0132bu implements InterfaceC0095au {
    CANCELLED;

    public static void a(AtomicReference atomicReference) {
        InterfaceC0095au interfaceC0095au;
        InterfaceC0095au interfaceC0095au2 = (InterfaceC0095au) atomicReference.get();
        EnumC0132bu enumC0132bu = CANCELLED;
        if (interfaceC0095au2 == enumC0132bu || (interfaceC0095au = (InterfaceC0095au) atomicReference.getAndSet(enumC0132bu)) == enumC0132bu || interfaceC0095au == null) {
            return;
        }
        interfaceC0095au.cancel();
    }

    public static boolean b(AtomicReference<InterfaceC0095au> atomicReference, InterfaceC0095au interfaceC0095au) {
        C0840vn.b("s is null", interfaceC0095au);
        while (!atomicReference.compareAndSet(null, interfaceC0095au)) {
            if (atomicReference.get() != null) {
                interfaceC0095au.cancel();
                if (atomicReference.get() == CANCELLED) {
                    return false;
                }
                C0916xr.b(new Op("Subscription already set!"));
                return false;
            }
        }
        return true;
    }

    public static boolean c(long j) {
        if (j > 0) {
            return true;
        }
        C0916xr.b(new IllegalArgumentException("n > 0 required but it was " + j));
        return false;
    }

    public static boolean e(InterfaceC0095au interfaceC0095au, InterfaceC0095au interfaceC0095au2) {
        if (interfaceC0095au2 == null) {
            C0916xr.b(new NullPointerException("next is null"));
            return false;
        }
        if (interfaceC0095au == null) {
            return true;
        }
        interfaceC0095au2.cancel();
        C0916xr.b(new Op("Subscription already set!"));
        return false;
    }

    @Override // defpackage.InterfaceC0095au
    public final void cancel() {
    }

    @Override // defpackage.InterfaceC0095au
    public final void d(long j) {
    }
}
