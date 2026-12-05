package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: Job.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface Mi extends Ma.b {

    /* JADX INFO: compiled from: Job.kt */
    public static final class a {
        public static /* synthetic */ InterfaceC0937yc a(Mi mi, boolean z, Pi pi, int i) {
            if ((i & 1) != 0) {
                z = false;
            }
            return mi.q(z, (i & 2) != 0, pi);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    public static final class b implements Ma.c<Mi> {
        public static final /* synthetic */ b b = new b();
    }

    void D(CancellationException cancellationException);

    boolean a();

    InterfaceC0937yc q(boolean z, boolean z2, Pi pi);

    CancellationException x();
}
