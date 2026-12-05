package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import java.io.Closeable;
import java.io.File;

/* JADX INFO: renamed from: ku, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SupportSQLiteOpenHelper.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface InterfaceC0452ku extends Closeable {

    /* JADX INFO: renamed from: ku$a */
    /* JADX INFO: compiled from: SupportSQLiteOpenHelper.kt */
    public static abstract class a {
        public final int a;

        public a(int i) {
            this.a = i;
        }

        public static void a(String str) {
            if (str.equalsIgnoreCase(":memory:")) {
                return;
            }
            int length = str.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                char cCharAt = str.charAt(!z ? i : length);
                boolean z2 = cCharAt < ' ' || cCharAt == ' ';
                if (z) {
                    if (!z2) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            if (str.subSequence(i, length + 1).toString().length() == 0) {
                return;
            }
            Log.w("SupportSQLite", "deleting the database file: ".concat(str));
            try {
                if (Build.VERSION.SDK_INT >= 16) {
                    C0897x8.a(new File(str));
                } else {
                    try {
                        if (!new File(str).delete()) {
                            Log.e("SupportSQLite", "Could not delete the database file " + str);
                        }
                    } catch (Exception e) {
                        Log.e("SupportSQLite", "error while deleting corrupted database file", e);
                    }
                }
            } catch (Exception e2) {
                Log.w("SupportSQLite", "delete failed: ", e2);
            }
        }

        public abstract void b(Lf lf);

        public abstract void c(Lf lf);

        public abstract void d(Lf lf, int i, int i2);

        public abstract void e(Lf lf);

        public abstract void f(Lf lf, int i, int i2);
    }

    /* JADX INFO: renamed from: ku$b */
    /* JADX INFO: compiled from: SupportSQLiteOpenHelper.kt */
    public static final class b {
        public final Context a;
        public final String b;
        public final a c;

        public b(Context context, String str, a aVar) {
            Bi.e("context", context);
            Bi.e("callback", aVar);
            this.a = context;
            this.b = str;
            this.c = aVar;
        }
    }

    /* JADX INFO: renamed from: ku$c */
    /* JADX INFO: compiled from: SupportSQLiteOpenHelper.kt */
    public interface c {
        InterfaceC0452ku a(b bVar);
    }

    InterfaceC0416ju H();

    String getDatabaseName();

    void setWriteAheadLoggingEnabled(boolean z);
}
