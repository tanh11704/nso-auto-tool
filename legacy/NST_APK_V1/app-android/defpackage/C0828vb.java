package defpackage;

import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: vb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DefaultRetryPolicy.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0828vb implements InterfaceC0343hr {
    @Override // defpackage.InterfaceC0343hr
    public final boolean a(List list, LinkedList linkedList) {
        Bi.e("senders", list);
        return list.size() == linkedList.size() && (list.isEmpty() ^ true);
    }
}
