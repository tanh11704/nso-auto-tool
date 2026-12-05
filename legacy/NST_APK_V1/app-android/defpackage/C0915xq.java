package defpackage;

/* JADX INFO: renamed from: xq, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Reflection.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0915xq {
    public static final C0951yq a;
    public static final InterfaceC0441kj[] b;

    static {
        C0951yq c0951yq = null;
        try {
            c0951yq = (C0951yq) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (c0951yq == null) {
            c0951yq = new C0951yq();
        }
        a = c0951yq;
        b = new InterfaceC0441kj[0];
    }
}
