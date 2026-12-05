package defpackage;

import android.database.sqlite.SQLiteStatement;

/* JADX INFO: compiled from: FrameworkSQLiteStatement.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Qf extends Pf implements InterfaceC0560nu {
    public final SQLiteStatement c;

    public Qf(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        this.c = sQLiteStatement;
    }

    @Override // defpackage.InterfaceC0560nu
    public final long I() {
        return this.c.executeInsert();
    }

    @Override // defpackage.InterfaceC0560nu
    public final int m() {
        return this.c.executeUpdateDelete();
    }
}
