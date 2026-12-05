package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: renamed from: h7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraEventCallbacks.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0323h7 extends AbstractC0983zm<AbstractC0287g7> {
    public C0323h7(AbstractC0287g7... abstractC0287g7Arr) {
        this.a.addAll(Arrays.asList(abstractC0287g7Arr));
    }

    @Override // defpackage.AbstractC0983zm
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0323h7 clone() {
        C0323h7 c0323h7 = new C0323h7(new AbstractC0287g7[0]);
        c0323h7.a.addAll(Collections.unmodifiableList(new ArrayList(this.a)));
        return c0323h7;
    }
}
