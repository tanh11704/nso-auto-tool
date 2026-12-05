package defpackage;

import android.hardware.camera2.CaptureRequest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: renamed from: nw, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TorchStateReset.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0562nw {
    public final boolean a;

    public C0562nw() {
        this.a = Zb.a.b(C0526mw.class) != null;
    }

    public static W7 a(W7 w7) {
        W7.a aVar = new W7.a();
        aVar.c = w7.c;
        Iterator it = Collections.unmodifiableList(w7.a).iterator();
        while (it.hasNext()) {
            aVar.a.add((Eb) it.next());
        }
        aVar.c(w7.b);
        Hm hmL = Hm.L();
        hmL.O(C0322h6.K(CaptureRequest.FLASH_MODE), 0);
        aVar.c(new C0322h6(Zn.K(hmL)));
        return aVar.d();
    }

    public final boolean b(ArrayList arrayList, boolean z) {
        if (!this.a || !z) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) C0946yl.h(it.next()).get(CaptureRequest.FLASH_MODE);
            if (num != null && num.intValue() == 2) {
                return true;
            }
        }
        return false;
    }
}
