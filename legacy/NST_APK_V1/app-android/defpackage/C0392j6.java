package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.util.Size;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: j6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Camera2SessionOptionUnpacker.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0392j6 implements C0414js.d {
    public static final C0392j6 a = new C0392j6();

    @Override // defpackage.C0414js.d
    public final void a(Size size, InterfaceC0527mx<?> interfaceC0527mx, C0414js.b bVar) {
        C0414js c0414jsX = interfaceC0527mx.x();
        W9 w9 = Zn.G;
        int i = C0414js.a().f.c;
        ArrayList arrayList = bVar.d;
        ArrayList arrayList2 = bVar.c;
        W7.a aVar = bVar.b;
        if (c0414jsX != null) {
            W7 w7 = c0414jsX.f;
            i = w7.c;
            Iterator<CameraDevice.StateCallback> it = c0414jsX.b.iterator();
            while (it.hasNext()) {
                CameraDevice.StateCallback stateCallbackG = C0966z5.g(it.next());
                if (!arrayList2.contains(stateCallbackG)) {
                    arrayList2.add(stateCallbackG);
                }
            }
            Iterator<CameraCaptureSession.StateCallback> it2 = c0414jsX.c.iterator();
            while (it2.hasNext()) {
                CameraCaptureSession.StateCallback stateCallbackB = N5.b(it2.next());
                if (!arrayList.contains(stateCallbackB)) {
                    arrayList.add(stateCallbackB);
                }
            }
            aVar.a(w7.e);
            w9 = w7.b;
        }
        aVar.getClass();
        aVar.b = Hm.M(w9);
        if (interfaceC0527mx instanceof C0555np) {
            C0627pp.a(size, bVar);
        }
        aVar.c = ((Integer) interfaceC0527mx.q(C0322h6.F, Integer.valueOf(i))).intValue();
        CameraDevice.StateCallback stateCallbackG2 = C0966z5.g(interfaceC0527mx.q(C0322h6.H, new C0180d7()));
        if (!arrayList2.contains(stateCallbackG2)) {
            arrayList2.add(stateCallbackG2);
        }
        CameraCaptureSession.StateCallback stateCallbackB2 = N5.b(interfaceC0527mx.q(C0322h6.I, new H6()));
        if (!arrayList.contains(stateCallbackB2)) {
            arrayList.add(stateCallbackB2);
        }
        U7 u7 = new U7(C0966z5.d(interfaceC0527mx.q(C0322h6.J, new U5())));
        aVar.b(u7);
        ArrayList arrayList3 = bVar.f;
        if (!arrayList3.contains(u7)) {
            arrayList3.add(u7);
        }
        Hm hmL = Hm.L();
        S3 s3 = C0322h6.K;
        hmL.O(s3, (C0323h7) interfaceC0527mx.q(s3, new C0323h7(new AbstractC0287g7[0])));
        S3 s4 = C0322h6.M;
        hmL.O(s4, (String) interfaceC0527mx.q(s4, null));
        S3 s5 = C0322h6.G;
        Long l = (Long) interfaceC0527mx.q(s5, -1L);
        l.getClass();
        hmL.O(s5, l);
        aVar.c(hmL);
        aVar.c(C0145c8.a.d(interfaceC0527mx).c());
    }
}
