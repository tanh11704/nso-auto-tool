package defpackage;

import android.hardware.camera2.CaptureRequest;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: StillCaptureFlow.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Ct {
    public final boolean a;

    public Ct() {
        this.a = ((Bt) Zb.a.b(Bt.class)) != null;
    }

    public final boolean a(ArrayList arrayList, boolean z) {
        if (this.a && z) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) C0946yl.h(it.next()).get(CaptureRequest.CONTROL_AE_MODE)).intValue();
                if (iIntValue == 2 || iIntValue == 3) {
                    return true;
                }
            }
        }
        return false;
    }
}
