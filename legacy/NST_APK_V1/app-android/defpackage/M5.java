package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class M5 implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ O5 c;
    public final /* synthetic */ String d;
    public final /* synthetic */ C0414js e;
    public final /* synthetic */ InterfaceC0527mx f;

    public /* synthetic */ M5(O5 o5, String str, C0414js c0414js, InterfaceC0527mx interfaceC0527mx, int i) {
        this.b = i;
        this.c = o5;
        this.d = str;
        this.e = c0414js;
        this.f = interfaceC0527mx;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                O5 o5 = this.c;
                String str = this.d;
                C0414js c0414js = this.e;
                InterfaceC0527mx<?> interfaceC0527mx = this.f;
                o5.getClass();
                o5.r("Use case " + str + " RESET");
                o5.a.e(str, c0414js, interfaceC0527mx);
                o5.o();
                o5.C();
                o5.J();
                if (o5.B == 4) {
                    o5.z();
                }
                break;
            default:
                O5 o6 = this.c;
                o6.getClass();
                StringBuilder sb = new StringBuilder("Use case ");
                String str2 = this.d;
                sb.append(str2);
                sb.append(" ACTIVE");
                o6.r(sb.toString());
                C0491lx c0491lx = o6.a;
                LinkedHashMap linkedHashMap = c0491lx.a;
                C0491lx.a aVar = (C0491lx.a) linkedHashMap.get(str2);
                C0414js c0414js2 = this.e;
                InterfaceC0527mx<?> interfaceC0527mx2 = this.f;
                if (aVar == null) {
                    aVar = new C0491lx.a(c0414js2, interfaceC0527mx2);
                    linkedHashMap.put(str2, aVar);
                }
                aVar.d = true;
                c0491lx.e(str2, c0414js2, interfaceC0527mx2);
                o6.J();
                break;
        }
    }
}
