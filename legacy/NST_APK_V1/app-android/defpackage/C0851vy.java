package defpackage;

import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: renamed from: vy, reason: case insensitive filesystem */
/* JADX INFO: compiled from: VirtualCameraControl.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0851vy extends C0688rf {
    public final It.a c;

    public C0851vy(R6 r6, S2 s2) {
        super(r6);
        this.c = s2;
    }

    @Override // defpackage.C0688rf, defpackage.R6
    public final Xj g(ArrayList arrayList, int i, int i2) {
        C0509mf.c("Only support one capture config.", arrayList.size() == 1);
        Integer num = (Integer) ((W7) arrayList.get(0)).b.q(W7.j, 100);
        num.getClass();
        int iIntValue = num.intValue();
        Integer num2 = (Integer) ((W7) arrayList.get(0)).b.q(W7.i, 0);
        num2.getClass();
        int iIntValue2 = num2.intValue();
        Du du = ((It) ((S2) this.c).c).p;
        return new Qj(new ArrayList(Collections.singletonList(du != null ? du.a.b(iIntValue, iIntValue2) : new Th.a(new Exception("Failed to take picture: pipeline is not ready.")))), true, C0505mb.p());
    }
}
