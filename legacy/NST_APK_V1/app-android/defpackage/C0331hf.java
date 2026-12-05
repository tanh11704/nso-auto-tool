package defpackage;

import java.util.ArrayList;

/* JADX INFO: renamed from: hf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FontRequestWorker.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0331hf implements InterfaceC0863wa<Cif.a> {
    public final /* synthetic */ String a;

    public C0331hf(String str) {
        this.a = str;
    }

    @Override // defpackage.InterfaceC0863wa
    public final void accept(Cif.a aVar) {
        Cif.a aVar2 = aVar;
        synchronized (Cif.c) {
            try {
                Ms<String, ArrayList<InterfaceC0863wa<Cif.a>>> ms = Cif.d;
                ArrayList<InterfaceC0863wa<Cif.a>> orDefault = ms.getOrDefault(this.a, null);
                if (orDefault == null) {
                    return;
                }
                ms.remove(this.a);
                for (int i = 0; i < orDefault.size(); i++) {
                    orDefault.get(i).accept(aVar2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
