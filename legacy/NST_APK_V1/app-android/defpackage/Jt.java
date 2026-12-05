package defpackage;

import java.util.UUID;

/* JADX INFO: compiled from: StreamSharingBuilder.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Jt implements InterfaceC0527mx.a<It, Kt, Jt> {
    public final Hm a;

    public Jt(Hm hm) {
        Object objJ;
        this.a = hm;
        Object objJ2 = null;
        try {
            objJ = hm.j(InterfaceC0561nv.r);
        } catch (IllegalArgumentException unused) {
            objJ = null;
        }
        Class cls = (Class) objJ;
        if (cls != null && !cls.equals(It.class)) {
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
        }
        S3 s3 = InterfaceC0561nv.r;
        Hm hm2 = this.a;
        hm2.O(s3, It.class);
        try {
            objJ2 = hm2.j(InterfaceC0561nv.q);
        } catch (IllegalArgumentException unused2) {
        }
        if (objJ2 == null) {
            hm2.O(InterfaceC0561nv.q, It.class.getCanonicalName() + "-" + UUID.randomUUID());
        }
    }

    @Override // defpackage.InterfaceC0073ae
    public final Cm a() {
        return this.a;
    }

    @Override // defpackage.InterfaceC0527mx.a
    public final InterfaceC0527mx b() {
        return new Kt(Zn.K(this.a));
    }
}
