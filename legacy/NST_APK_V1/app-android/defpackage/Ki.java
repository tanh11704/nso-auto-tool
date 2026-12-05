package defpackage;

/* JADX INFO: compiled from: JDK8PlatformImplementations.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Ki extends Ji {

    /* JADX INFO: compiled from: JDK8PlatformImplementations.kt */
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
    public final AbstractC0735sq b() {
        Integer num = a.a;
        return (num == null || num.intValue() >= 34) ? new Do() : new C0400je();
    }
}
