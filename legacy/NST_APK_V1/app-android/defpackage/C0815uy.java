package defpackage;

import android.hardware.camera2.CaptureResult;

/* JADX INFO: renamed from: uy, reason: case insensitive filesystem */
/* JADX INFO: compiled from: VirtualCameraCaptureResult.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0815uy implements InterfaceC0751t6 {
    public final InterfaceC0751t6 a;
    public final C0381iv b;
    public final long c;

    public C0815uy(InterfaceC0751t6 interfaceC0751t6, C0381iv c0381iv, long j) {
        this.a = interfaceC0751t6;
        this.b = c0381iv;
        this.c = j;
    }

    @Override // defpackage.InterfaceC0751t6
    public final /* synthetic */ void a(Pd.a aVar) {
        P5.d(this, aVar);
    }

    @Override // defpackage.InterfaceC0751t6
    public final C0381iv b() {
        return this.b;
    }

    @Override // defpackage.InterfaceC0751t6
    public final EnumC0644q6 c() {
        InterfaceC0751t6 interfaceC0751t6 = this.a;
        return interfaceC0751t6 != null ? interfaceC0751t6.c() : EnumC0644q6.UNKNOWN;
    }

    @Override // defpackage.InterfaceC0751t6
    public final EnumC0715s6 d() {
        InterfaceC0751t6 interfaceC0751t6 = this.a;
        return interfaceC0751t6 != null ? interfaceC0751t6.d() : EnumC0715s6.UNKNOWN;
    }

    @Override // defpackage.InterfaceC0751t6
    public final int e() {
        InterfaceC0751t6 interfaceC0751t6 = this.a;
        if (interfaceC0751t6 != null) {
            return interfaceC0751t6.e();
        }
        return 1;
    }

    @Override // defpackage.InterfaceC0751t6
    public final CaptureResult f() {
        return P5.c();
    }

    @Override // defpackage.InterfaceC0751t6
    public final EnumC0679r6 g() {
        InterfaceC0751t6 interfaceC0751t6 = this.a;
        return interfaceC0751t6 != null ? interfaceC0751t6.g() : EnumC0679r6.UNKNOWN;
    }

    @Override // defpackage.InterfaceC0751t6
    public final long getTimestamp() {
        InterfaceC0751t6 interfaceC0751t6 = this.a;
        if (interfaceC0751t6 != null) {
            return interfaceC0751t6.getTimestamp();
        }
        long j = this.c;
        if (j != -1) {
            return j;
        }
        throw new IllegalStateException("No timestamp is available.");
    }
}
