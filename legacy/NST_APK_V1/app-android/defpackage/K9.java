package defpackage;

import android.os.Bundle;
import androidx.activity.ComponentActivity;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class K9 implements Lr.b {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ K9(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // Lr.b
    public final Bundle a() {
        switch (this.a) {
            case 0:
                return ((ComponentActivity) this.b).lambda$new$0();
            default:
                return Gr.a((Gr) this.b);
        }
    }
}
