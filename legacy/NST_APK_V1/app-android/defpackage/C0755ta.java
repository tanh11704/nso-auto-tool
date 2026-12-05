package defpackage;

/* JADX INFO: renamed from: ta, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConstructorConstructor.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0755ta implements InterfaceC0804un {
    public final /* synthetic */ int b;
    public final String c;

    public /* synthetic */ C0755ta(String str, int i) {
        this.b = i;
        this.c = str;
    }

    @Override // defpackage.InterfaceC0804un
    public Object k() {
        throw new C0078aj(this.c);
    }

    public String toString() {
        switch (this.b) {
            case 2:
                return "<" + this.c + '>';
            default:
                return super.toString();
        }
    }
}
