package defpackage;

import android.hardware.camera2.CameraDevice;
import java.util.List;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class Wu implements C0607p5.c, InterfaceC0784u3 {
    public final /* synthetic */ C0450ks b;
    public final /* synthetic */ List c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ Wu(S2 s2, CameraDevice cameraDevice, C0450ks c0450ks, List list) {
        this.d = s2;
        this.e = cameraDevice;
        this.b = c0450ks;
        this.c = list;
    }

    @Override // defpackage.InterfaceC0784u3
    public Xj apply(Object obj) {
        return super/*Xu*/.d((CameraDevice) this.e, this.b, this.c);
    }

    @Override // defpackage.C0607p5.c
    public Object e(C0607p5.a aVar) {
        String str;
        Xu xu = (Xu) this.d;
        List<Eb> list = this.c;
        U6 u6 = (U6) this.e;
        C0450ks c0450ks = this.b;
        synchronized (xu.a) {
            xu.t(list);
            C0509mf.i("The openCaptureSessionCompleter can only set once!", xu.i == null);
            xu.i = aVar;
            u6.a.a(c0450ks);
            str = "openCaptureSession[session=" + xu + "]";
        }
        return str;
    }

    public /* synthetic */ Wu(Xu xu, List list, U6 u6, C0450ks c0450ks) {
        this.d = xu;
        this.c = list;
        this.e = u6;
        this.b = c0450ks;
    }
}
