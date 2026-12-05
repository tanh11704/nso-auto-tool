package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class T2 implements InterfaceC0673r0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ W2 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ T2(W2 w2, Object obj, int i) {
        this.a = i;
        this.b = w2;
        this.c = obj;
    }

    @Override // defpackage.InterfaceC0673r0
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.i.c((ArrayList) ((List) this.c));
                break;
            case 1:
                this.b.i.a((ArrayList) ((List) this.c));
                break;
            default:
                this.b.i.d((G2) this.c);
                break;
        }
    }
}
