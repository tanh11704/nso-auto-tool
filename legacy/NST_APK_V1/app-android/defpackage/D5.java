package defpackage;

import android.util.ArrayMap;
import java.util.HashSet;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class D5 implements Runnable {
    public final /* synthetic */ F5 b;
    public final /* synthetic */ Executor c;
    public final /* synthetic */ AbstractC0572o6 d;

    public /* synthetic */ D5(F5 f5, Executor executor, AbstractC0572o6 abstractC0572o6) {
        this.b = f5;
        this.c = executor;
        this.d = abstractC0572o6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        F5.a aVar = this.b.x;
        HashSet hashSet = aVar.a;
        AbstractC0572o6 abstractC0572o6 = this.d;
        hashSet.add(abstractC0572o6);
        ((ArrayMap) aVar.b).put(abstractC0572o6, this.c);
    }
}
