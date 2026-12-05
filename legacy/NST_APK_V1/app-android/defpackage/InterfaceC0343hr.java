package defpackage;

import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: hr, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RetryPolicy.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface InterfaceC0343hr {

    /* JADX INFO: renamed from: hr$a */
    /* JADX INFO: compiled from: RetryPolicy.kt */
    public static final class a {
        public final Kq a;
        public final Lq b;

        public a(Kq kq, Lq lq) {
            Bi.e("sender", kq);
            this.a = kq;
            this.b = lq;
        }
    }

    boolean a(List list, LinkedList linkedList);
}
