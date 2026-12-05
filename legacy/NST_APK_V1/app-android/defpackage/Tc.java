package defpackage;

/* JADX INFO: compiled from: Easing.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Tc implements InterfaceC0804un, InterfaceC0524mu {
    public static final String[] d = {"standard", "accelerate", "decelerate", "linear"};
    public final /* synthetic */ int b;
    public final String c;

    public Tc() {
        this.b = 0;
        this.c = "identity";
    }

    @Override // defpackage.InterfaceC0524mu
    public String a() {
        return this.c;
    }

    @Override // defpackage.InterfaceC0804un
    public Object k() {
        throw new C0078aj(this.c);
    }

    public String toString() {
        switch (this.b) {
            case 0:
                return this.c;
            default:
                return super.toString();
        }
    }

    public Tc(String str, int i) {
        this.b = i;
        switch (i) {
            case 2:
                Bi.e("query", str);
                this.c = str;
                break;
            default:
                this.c = str;
                break;
        }
    }

    @Override // defpackage.InterfaceC0524mu
    public void o(InterfaceC0488lu interfaceC0488lu) {
    }
}
