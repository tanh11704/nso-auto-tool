package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: ma, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SequencesJVM.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0504ma<T> implements InterfaceC0093as<T> {
    public final AtomicReference<InterfaceC0093as<T>> a;

    public C0504ma(C0200ds c0200ds) {
        this.a = new AtomicReference<>(c0200ds);
    }

    @Override // defpackage.InterfaceC0093as
    public final Iterator<T> iterator() {
        InterfaceC0093as<T> andSet = this.a.getAndSet(null);
        if (andSet != null) {
            return andSet.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
