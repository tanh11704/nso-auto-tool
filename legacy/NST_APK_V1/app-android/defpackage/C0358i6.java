package defpackage;

import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: renamed from: i6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Camera2RequestProcessor.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0358i6 {
    public C0358i6(C0216e8 c0216e8, ArrayList arrayList) {
        int i = c0216e8.l;
        C0509mf.c("CaptureSession state must be OPENED. Current state:".concat(V0.y(i)), i == 5);
        Collections.unmodifiableList(new ArrayList(arrayList));
    }
}
