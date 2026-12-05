package defpackage;

import androidx.activity.result.a;
import java.util.HashMap;

/* JADX INFO: compiled from: ActivityResultRegistry.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class P0 extends N0<Object> {
    public final /* synthetic */ String a;
    public final /* synthetic */ K0 b;
    public final /* synthetic */ a c;

    public P0(a aVar, String str, K0 k0) {
        this.c = aVar;
        this.a = str;
        this.b = k0;
    }

    @Override // defpackage.N0
    public final void a(Object obj) {
        a aVar = this.c;
        HashMap map = aVar.c;
        String str = this.a;
        Integer num = (Integer) map.get(str);
        K0 k0 = this.b;
        if (num != null) {
            aVar.e.add(str);
            try {
                aVar.b(num.intValue(), k0, obj);
                return;
            } catch (Exception e) {
                aVar.e.remove(str);
                throw e;
            }
        }
        throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + k0 + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
    }

    public final void b() {
        this.c.f(this.a);
    }
}
