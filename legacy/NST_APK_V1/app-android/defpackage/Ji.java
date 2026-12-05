package defpackage;

/* JADX INFO: compiled from: JDK7PlatformImplementations.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Ji extends Bo {

    /* JADX INFO: compiled from: JDK7PlatformImplementations.kt */
    public static final class a {
        public static final Integer a;

        static {
            Integer num;
            Integer num2 = null;
            try {
                Object obj = Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
                num = obj instanceof Integer ? (Integer) obj : null;
            } catch (Throwable unused) {
            }
            if (num != null && num.intValue() > 0) {
                num2 = num;
            }
            a = num2;
        }
    }

    @Override // defpackage.Bo
    public final void a(Throwable th, Throwable th2) {
        Bi.e("cause", th);
        Bi.e("exception", th2);
        Integer num = a.a;
        if (num != null && num.intValue() < 19) {
            super.a(th, th2);
        } else {
            try {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
            } catch (Exception unused) {
            }
        }
    }
}
