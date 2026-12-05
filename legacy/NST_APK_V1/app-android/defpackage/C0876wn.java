package defpackage;

import android.os.Build;
import java.util.Arrays;

/* JADX INFO: renamed from: wn, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObjectsCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0876wn {

    /* JADX INFO: renamed from: wn$a */
    /* JADX INFO: compiled from: ObjectsCompat.java */
    public static class a {
        public static boolean a(Object obj, Object obj2) {
            return obj == obj2 || (obj != null && obj.equals(obj2));
        }

        public static int b(Object... objArr) {
            return Arrays.hashCode(objArr);
        }
    }

    public static boolean a(Object obj, Object obj2) {
        if (Build.VERSION.SDK_INT >= 19) {
            return a.a(obj, obj2);
        }
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static int b(Object... objArr) {
        return Build.VERSION.SDK_INT >= 19 ? a.b(objArr) : Arrays.hashCode(objArr);
    }
}
