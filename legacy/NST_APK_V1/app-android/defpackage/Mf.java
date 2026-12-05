package defpackage;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import android.util.Pair;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: FrameworkSQLiteOpenHelper.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Mf implements InterfaceC0452ku {
    public final Context b;
    public final String c;
    public final InterfaceC0452ku.a d;
    public final C0168cv e;
    public boolean f;

    /* JADX INFO: compiled from: FrameworkSQLiteOpenHelper.kt */
    public static final class a {
        public Lf a = null;
    }

    /* JADX INFO: compiled from: FrameworkSQLiteOpenHelper.kt */
    public static final class b extends SQLiteOpenHelper {
        public static final /* synthetic */ int i = 0;
        public final Context b;
        public final a c;
        public final InterfaceC0452ku.a d;
        public final boolean e;
        public boolean f;
        public final Cp g;
        public boolean h;

        /* JADX INFO: compiled from: FrameworkSQLiteOpenHelper.kt */
        public static final class a extends RuntimeException {
            public final int b;
            public final Throwable c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i, Throwable th) {
                super(th);
                V0.s(i, "callbackName");
                this.b = i;
                this.c = th;
            }

            @Override // java.lang.Throwable
            public final Throwable getCause() {
                return this.c;
            }
        }

        /* JADX INFO: renamed from: Mf$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FrameworkSQLiteOpenHelper.kt */
        public static final class C0005b {
            public static Lf a(a aVar, SQLiteDatabase sQLiteDatabase) {
                Bi.e("refHolder", aVar);
                Bi.e("sqLiteDatabase", sQLiteDatabase);
                Lf lf = aVar.a;
                if (lf != null && Bi.a(lf.b, sQLiteDatabase)) {
                    return lf;
                }
                Lf lf2 = new Lf(sQLiteDatabase);
                aVar.a = lf2;
                return lf2;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, String str, final a aVar, final InterfaceC0452ku.a aVar2) {
            super(context, str, null, aVar2.a, new DatabaseErrorHandler() { // from class: Nf
                @Override // android.database.DatabaseErrorHandler
                public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                    Bi.e("$callback", aVar2);
                    Mf.a aVar3 = aVar;
                    Bi.e("$dbRef", aVar3);
                    int i2 = Mf.b.i;
                    Bi.d("dbObj", sQLiteDatabase);
                    Lf lfA = Mf.b.C0005b.a(aVar3, sQLiteDatabase);
                    Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + lfA + ".path");
                    SQLiteDatabase sQLiteDatabase2 = lfA.b;
                    if (!sQLiteDatabase2.isOpen()) {
                        String path = sQLiteDatabase2.getPath();
                        if (path != null) {
                            InterfaceC0452ku.a.a(path);
                            return;
                        }
                        return;
                    }
                    List<Pair<String, String>> attachedDbs = null;
                    try {
                        try {
                            attachedDbs = sQLiteDatabase2.getAttachedDbs();
                        } catch (SQLiteException unused) {
                        }
                        try {
                            lfA.close();
                        } catch (IOException unused2) {
                        }
                        if (attachedDbs != null) {
                            return;
                        }
                    } finally {
                        if (attachedDbs != null) {
                            Iterator<T> it = attachedDbs.iterator();
                            while (it.hasNext()) {
                                Object obj = ((Pair) it.next()).second;
                                Bi.d("p.second", obj);
                                InterfaceC0452ku.a.a((String) obj);
                            }
                        } else {
                            String path2 = sQLiteDatabase2.getPath();
                            if (path2 != null) {
                                InterfaceC0452ku.a.a(path2);
                            }
                        }
                    }
                }
            });
            Bi.e("context", context);
            Bi.e("callback", aVar2);
            this.b = context;
            this.c = aVar;
            this.d = aVar2;
            this.e = false;
            if (str == null) {
                str = UUID.randomUUID().toString();
                Bi.d("randomUUID().toString()", str);
            }
            this.g = new Cp(str, context.getCacheDir(), false);
        }

        public final InterfaceC0416ju a(boolean z) {
            Cp cp = this.g;
            try {
                cp.a((this.h || getDatabaseName() == null) ? false : true);
                this.f = false;
                SQLiteDatabase sQLiteDatabaseT = t(z);
                if (!this.f) {
                    return o(sQLiteDatabaseT);
                }
                close();
                return a(z);
            } finally {
                cp.b();
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
        public final void close() {
            Cp cp = this.g;
            try {
                cp.a(cp.a);
                super.close();
                this.c.a = null;
                this.h = false;
            } finally {
                cp.b();
            }
        }

        public final Lf o(SQLiteDatabase sQLiteDatabase) {
            Bi.e("sqLiteDatabase", sQLiteDatabase);
            return C0005b.a(this.c, sQLiteDatabase);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
            Bi.e("db", sQLiteDatabase);
            boolean z = this.f;
            InterfaceC0452ku.a aVar = this.d;
            if (!z && aVar.a != sQLiteDatabase.getVersion()) {
                sQLiteDatabase.setMaxSqlCacheSize(1);
            }
            try {
                aVar.b(o(sQLiteDatabase));
            } catch (Throwable th) {
                throw new a(1, th);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onCreate(SQLiteDatabase sQLiteDatabase) {
            Bi.e("sqLiteDatabase", sQLiteDatabase);
            try {
                this.d.c(o(sQLiteDatabase));
            } catch (Throwable th) {
                throw new a(2, th);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
            Bi.e("db", sQLiteDatabase);
            this.f = true;
            try {
                this.d.d(o(sQLiteDatabase), i2, i3);
            } catch (Throwable th) {
                throw new a(4, th);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onOpen(SQLiteDatabase sQLiteDatabase) {
            Bi.e("db", sQLiteDatabase);
            if (!this.f) {
                try {
                    this.d.e(o(sQLiteDatabase));
                } catch (Throwable th) {
                    throw new a(5, th);
                }
            }
            this.h = true;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
            Bi.e("sqLiteDatabase", sQLiteDatabase);
            this.f = true;
            try {
                this.d.f(o(sQLiteDatabase), i2, i3);
            } catch (Throwable th) {
                throw new a(3, th);
            }
        }

        public final SQLiteDatabase q(boolean z) {
            if (z) {
                SQLiteDatabase writableDatabase = getWritableDatabase();
                Bi.d("{\n                super.…eDatabase()\n            }", writableDatabase);
                return writableDatabase;
            }
            SQLiteDatabase readableDatabase = getReadableDatabase();
            Bi.d("{\n                super.…eDatabase()\n            }", readableDatabase);
            return readableDatabase;
        }

        public final SQLiteDatabase t(boolean z) throws Throwable {
            File parentFile;
            String databaseName = getDatabaseName();
            boolean z2 = this.h;
            Context context = this.b;
            if (databaseName != null && !z2 && (parentFile = context.getDatabasePath(databaseName).getParentFile()) != null) {
                parentFile.mkdirs();
                if (!parentFile.isDirectory()) {
                    Log.w("SupportSQLite", "Invalid database parent file, not a directory: " + parentFile);
                }
            }
            try {
                return q(z);
            } catch (Throwable unused) {
                super.close();
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException unused2) {
                }
                try {
                    return q(z);
                } catch (Throwable th) {
                    super.close();
                    if (th instanceof a) {
                        a aVar = th;
                        int iS = P5.s(aVar.b);
                        Throwable th2 = aVar.c;
                        if (iS == 0 || iS == 1 || iS == 2 || iS == 3 || !(th2 instanceof SQLiteException)) {
                            throw th2;
                        }
                    } else if (!(th instanceof SQLiteException) || databaseName == null || !this.e) {
                        throw th;
                    }
                    context.deleteDatabase(databaseName);
                    try {
                        return q(z);
                    } catch (a e) {
                        throw e.c;
                    }
                }
            }
        }
    }

    public Mf(Context context, String str, InterfaceC0452ku.a aVar) {
        Bi.e("context", context);
        Bi.e("callback", aVar);
        this.b = context;
        this.c = str;
        this.d = aVar;
        this.e = new C0168cv(new Of(this));
    }

    @Override // defpackage.InterfaceC0452ku
    public final InterfaceC0416ju H() {
        return ((b) this.e.a()).a(true);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.e.c != C0505mb.o) {
            ((b) this.e.a()).close();
        }
    }

    @Override // defpackage.InterfaceC0452ku
    public final String getDatabaseName() {
        return this.c;
    }

    @Override // defpackage.InterfaceC0452ku
    public final void setWriteAheadLoggingEnabled(boolean z) {
        if (this.e.c != C0505mb.o) {
            C0897x8.e((b) this.e.a(), z);
        }
        this.f = z;
    }
}
