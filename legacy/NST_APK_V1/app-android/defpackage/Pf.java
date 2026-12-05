package defpackage;

import android.database.sqlite.SQLiteProgram;

/* JADX INFO: compiled from: FrameworkSQLiteProgram.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Pf implements InterfaceC0488lu {
    public final SQLiteProgram b;

    public Pf(SQLiteProgram sQLiteProgram) {
        Bi.e("delegate", sQLiteProgram);
        this.b = sQLiteProgram;
    }

    @Override // defpackage.InterfaceC0488lu
    public final void F(int i, byte[] bArr) {
        this.b.bindBlob(i, bArr);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.b.close();
    }

    @Override // defpackage.InterfaceC0488lu
    public final void j(int i, String str) {
        Bi.e("value", str);
        this.b.bindString(i, str);
    }

    @Override // defpackage.InterfaceC0488lu
    public final void l(double d, int i) {
        this.b.bindDouble(i, d);
    }

    @Override // defpackage.InterfaceC0488lu
    public final void p(int i) {
        this.b.bindNull(i);
    }

    @Override // defpackage.InterfaceC0488lu
    public final void z(int i, long j) {
        this.b.bindLong(i, j);
    }
}
