package defpackage;

import java.util.ArrayList;

/* JADX INFO: renamed from: o7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraInternal.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface InterfaceC0573o7 extends InterfaceC0464l6, AbstractC0455kx.b {

    /* JADX INFO: renamed from: o7$a */
    /* JADX INFO: compiled from: CameraInternal.java */
    public enum a {
        c(false),
        d(true),
        e(true),
        f(true),
        g(true),
        h(false),
        i(true),
        j(false);

        public final boolean b;

        a(boolean z) {
            this.b = z;
        }
    }

    @Override // defpackage.InterfaceC0464l6
    InterfaceC0501m7 a();

    void b(boolean z);

    void c(M6 m6);

    boolean e();

    void f(ArrayList arrayList);

    void g(ArrayList arrayList);

    boolean h();

    InterfaceC0537n7 i();

    InterfaceC0912xn<a> k();

    R6 l();

    M6 n();
}
