package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.drawable.Drawable;
import android.os.CancellationSignal;
import android.widget.CheckedTextView;
import java.io.File;

/* JADX INFO: renamed from: x8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CheckedTextViewCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0897x8 {
    public static final void a(File file) {
        SQLiteDatabase.deleteDatabase(file);
    }

    public static Drawable b(CheckedTextView checkedTextView) {
        return checkedTextView.getCheckMarkDrawable();
    }

    public static final boolean c(SQLiteDatabase sQLiteDatabase) {
        Bi.e("sQLiteDatabase", sQLiteDatabase);
        return sQLiteDatabase.isWriteAheadLoggingEnabled();
    }

    public static final Cursor d(SQLiteDatabase sQLiteDatabase, String str, String[] strArr, CancellationSignal cancellationSignal, Jf jf) {
        Bi.e("sQLiteDatabase", sQLiteDatabase);
        Bi.e("sql", str);
        Bi.e("cancellationSignal", cancellationSignal);
        Cursor cursorRawQueryWithFactory = sQLiteDatabase.rawQueryWithFactory(jf, str, strArr, null, cancellationSignal);
        Bi.d("sQLiteDatabase.rawQueryW…ationSignal\n            )", cursorRawQueryWithFactory);
        return cursorRawQueryWithFactory;
    }

    public static final void e(Mf.b bVar, boolean z) {
        Bi.e("sQLiteOpenHelper", bVar);
        bVar.setWriteAheadLoggingEnabled(z);
    }
}
