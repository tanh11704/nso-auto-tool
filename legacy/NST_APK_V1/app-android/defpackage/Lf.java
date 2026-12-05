package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.database.sqlite.SQLiteStatement;
import android.os.CancellationSignal;

/* JADX INFO: compiled from: FrameworkSQLiteDatabase.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Lf implements InterfaceC0416ju {
    public static final String[] c = new String[0];
    public final SQLiteDatabase b;

    /* JADX INFO: compiled from: FrameworkSQLiteDatabase.kt */
    public static final class a extends AbstractC0657qj implements InterfaceC0438kg<SQLiteDatabase, SQLiteCursorDriver, String, SQLiteQuery, SQLiteCursor> {
        public final /* synthetic */ InterfaceC0524mu b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0524mu interfaceC0524mu) {
            super(4);
            this.b = interfaceC0524mu;
        }

        @Override // defpackage.InterfaceC0438kg
        public final SQLiteCursor e(Object obj, Object obj2, Object obj3, Object obj4) {
            SQLiteQuery sQLiteQuery = (SQLiteQuery) obj4;
            Bi.b(sQLiteQuery);
            this.b.o(new Pf(sQLiteQuery));
            return new SQLiteCursor((SQLiteCursorDriver) obj2, (String) obj3, sQLiteQuery);
        }
    }

    public Lf(SQLiteDatabase sQLiteDatabase) {
        Bi.e("delegate", sQLiteDatabase);
        this.b = sQLiteDatabase;
    }

    @Override // defpackage.InterfaceC0416ju
    public final void A() {
        this.b.setTransactionSuccessful();
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [Jf] */
    @Override // defpackage.InterfaceC0416ju
    public final Cursor B(final InterfaceC0524mu interfaceC0524mu, CancellationSignal cancellationSignal) {
        String strA = interfaceC0524mu.a();
        String[] strArr = c;
        Bi.b(cancellationSignal);
        return C0897x8.d(this.b, strA, strArr, cancellationSignal, new SQLiteDatabase.CursorFactory() { // from class: Jf
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                InterfaceC0524mu interfaceC0524mu2 = interfaceC0524mu;
                Bi.e("$query", interfaceC0524mu2);
                Bi.b(sQLiteQuery);
                interfaceC0524mu2.o(new Pf(sQLiteQuery));
                return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
            }
        });
    }

    @Override // defpackage.InterfaceC0416ju
    public final void C() {
        this.b.beginTransactionNonExclusive();
    }

    public final Cursor a(String str) {
        Bi.e("query", str);
        return g(new Tc(str, 2));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.b.close();
    }

    @Override // defpackage.InterfaceC0416ju
    public final void d() {
        this.b.endTransaction();
    }

    @Override // defpackage.InterfaceC0416ju
    public final void e() {
        this.b.beginTransaction();
    }

    @Override // defpackage.InterfaceC0416ju
    public final Cursor g(InterfaceC0524mu interfaceC0524mu) {
        final a aVar = new a(interfaceC0524mu);
        Cursor cursorRawQueryWithFactory = this.b.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: Kf
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                InterfaceC0438kg interfaceC0438kg = aVar;
                Bi.e("$tmp0", interfaceC0438kg);
                return interfaceC0438kg.e(sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
            }
        }, interfaceC0524mu.a(), c, null);
        Bi.d("delegate.rawQueryWithFac…EMPTY_STRING_ARRAY, null)", cursorRawQueryWithFactory);
        return cursorRawQueryWithFactory;
    }

    @Override // defpackage.InterfaceC0416ju
    public final void h(String str) {
        Bi.e("sql", str);
        this.b.execSQL(str);
    }

    @Override // defpackage.InterfaceC0416ju
    public final boolean isOpen() {
        return this.b.isOpen();
    }

    @Override // defpackage.InterfaceC0416ju
    public final InterfaceC0560nu n(String str) {
        Bi.e("sql", str);
        SQLiteStatement sQLiteStatementCompileStatement = this.b.compileStatement(str);
        Bi.d("delegate.compileStatement(sql)", sQLiteStatementCompileStatement);
        return new Qf(sQLiteStatementCompileStatement);
    }

    @Override // defpackage.InterfaceC0416ju
    public final boolean r() {
        return this.b.inTransaction();
    }

    @Override // defpackage.InterfaceC0416ju
    public final boolean y() {
        return C0897x8.c(this.b);
    }
}
