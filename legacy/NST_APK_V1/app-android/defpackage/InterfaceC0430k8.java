package defpackage;

import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: renamed from: k8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CaptureStage.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface InterfaceC0430k8 {

    /* JADX INFO: renamed from: k8$a */
    /* JADX INFO: compiled from: CaptureStage.java */
    public static final class a implements InterfaceC0430k8 {
        public final W7 a;

        public a() {
            HashSet hashSet = new HashSet();
            Hm hmL = Hm.L();
            this.a = new W7(new ArrayList(hashSet), Zn.K(hmL), -1, Lt.a, new ArrayList(new ArrayList()), false, C0381iv.a(Km.b()), null);
        }

        @Override // defpackage.InterfaceC0430k8
        public final W7 a() {
            return this.a;
        }
    }

    W7 a();
}
