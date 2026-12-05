package defpackage;

/* JADX INFO: renamed from: vn, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObjectHelper.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0840vn {
    public static final a a = new a();

    /* JADX INFO: renamed from: vn$a */
    /* JADX INFO: compiled from: ObjectHelper.java */
    public static final class a implements C4<Object, Object> {
    }

    public static boolean a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static void b(String str, Object obj) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static void c(int i, String str) {
        if (i > 0) {
            return;
        }
        throw new IllegalArgumentException(str + " > 0 required but it was " + i);
    }
}
