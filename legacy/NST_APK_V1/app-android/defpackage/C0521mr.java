package defpackage;

import android.database.Cursor;
import android.os.Build;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import ru.playsoftware.j2meloader.appsdb.AppDatabase_Impl;

/* JADX INFO: renamed from: mr, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RoomOpenHelper.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0521mr extends InterfaceC0452ku.a {
    public C0291gb b;
    public final a c;

    /* JADX INFO: renamed from: mr$a */
    /* JADX INFO: compiled from: RoomOpenHelper.kt */
    public static abstract class a {
        public final int a = 1;

        public abstract b a(Lf lf);
    }

    /* JADX INFO: renamed from: mr$b */
    /* JADX INFO: compiled from: RoomOpenHelper.kt */
    public static class b {
        public final boolean a;
        public final String b;

        public b(String str, boolean z) {
            this.a = z;
            this.b = str;
        }
    }

    public C0521mr(C0291gb c0291gb, AppDatabase_Impl.a aVar) {
        super(aVar.a);
        this.b = c0291gb;
        this.c = aVar;
    }

    @Override // defpackage.InterfaceC0452ku.a
    public final void c(Lf lf) {
        boolean z;
        Cursor cursorA = lf.a("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        if (Build.VERSION.SDK_INT > 15) {
            try {
                z = cursorA.moveToFirst() && cursorA.getInt(0) == 0;
                C0548ni.l(cursorA, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    C0548ni.l(cursorA, th);
                    throw th2;
                }
            }
        } else {
            try {
                z = cursorA.moveToFirst() && cursorA.getInt(0) == 0;
                cursorA.close();
            } catch (Throwable th3) {
                cursorA.close();
                throw th3;
            }
        }
        a aVar = this.c;
        ((AppDatabase_Impl.a) aVar).getClass();
        lf.h("CREATE TABLE IF NOT EXISTS `apps` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `imagePath` TEXT, `title` TEXT, `author` TEXT, `version` TEXT, `path` TEXT)");
        lf.h("CREATE UNIQUE INDEX IF NOT EXISTS `index_apps_path` ON `apps` (`path`)");
        lf.h("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        lf.h("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'a8ae21ac54c47886e159cdbcf68507fd')");
        if (!z) {
            b bVarA = aVar.a(lf);
            if (!bVarA.a) {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + bVarA.b);
            }
        }
        g(lf);
        AppDatabase_Impl appDatabase_Impl = AppDatabase_Impl.this;
        List<? extends AbstractC0485lr.b> list = appDatabase_Impl.f;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                appDatabase_Impl.f.get(i).getClass();
            }
        }
    }

    @Override // defpackage.InterfaceC0452ku.a
    public final void d(Lf lf, int i, int i2) {
        f(lf, i, i2);
    }

    @Override // defpackage.InterfaceC0452ku.a
    public final void e(Lf lf) {
        boolean z;
        String string;
        Cursor cursorA = lf.a("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
        int i = Build.VERSION.SDK_INT;
        if (i > 15) {
            try {
                z = cursorA.moveToFirst() && cursorA.getInt(0) != 0;
                C0548ni.l(cursorA, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    C0548ni.l(cursorA, th);
                    throw th2;
                }
            }
        } else {
            try {
                z = cursorA.moveToFirst() && cursorA.getInt(0) != 0;
                cursorA.close();
            } catch (Throwable th3) {
                cursorA.close();
                throw th3;
            }
        }
        if (z) {
            Cursor cursorG = lf.g(new Tc("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1", 2));
            if (i > 15) {
                try {
                    string = cursorG.moveToFirst() ? cursorG.getString(0) : null;
                    C0548ni.l(cursorG, null);
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        C0548ni.l(cursorG, th4);
                        throw th5;
                    }
                }
            } else {
                try {
                    string = cursorG.moveToFirst() ? cursorG.getString(0) : null;
                    cursorG.close();
                } catch (Throwable th6) {
                    cursorG.close();
                    throw th6;
                }
            }
            if (!"a8ae21ac54c47886e159cdbcf68507fd".equals(string) && !"9ee0fe3e7b92c1a5cba2ea69ac1d5aff".equals(string)) {
                throw new IllegalStateException(P5.l("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: a8ae21ac54c47886e159cdbcf68507fd, found: ", string));
            }
        } else {
            b bVarA = this.c.a(lf);
            if (!bVarA.a) {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + bVarA.b);
            }
            g(lf);
        }
        AppDatabase_Impl.a aVar = (AppDatabase_Impl.a) this.c;
        AppDatabase_Impl.this.a = lf;
        AppDatabase_Impl appDatabase_Impl = AppDatabase_Impl.this;
        appDatabase_Impl.getClass();
        Di di = appDatabase_Impl.d;
        di.getClass();
        synchronized (di.l) {
            if (di.g) {
                Log.e("ROOM", "Invalidation tracker is initialized twice :/.");
            } else {
                lf.h("PRAGMA temp_store = MEMORY;");
                lf.h("PRAGMA recursive_triggers='ON';");
                lf.h("CREATE TEMP TABLE room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
                di.f(lf);
                di.h = lf.n("UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1");
                di.g = true;
            }
        }
        List<? extends AbstractC0485lr.b> list = AppDatabase_Impl.this.f;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                AppDatabase_Impl.this.f.get(i2).getClass();
            }
        }
        this.b = null;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x003b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x003b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:? A[LOOP:4: B:11:0x0026->B:116:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x0085 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x006a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x005c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:15:0x002d  */
    /* JADX WARN: Code duplicated, block: B:18:0x003d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x003f  */
    /* JADX WARN: Code duplicated, block: B:20:0x0044  */
    /* JADX WARN: Code duplicated, block: B:24:0x0052  */
    @Override // defpackage.InterfaceC0452ku.a
    public final void f(Lf lf, int i, int i2) {
        Iterable iterable;
        TreeMap treeMap;
        Set setKeySet;
        Iterator it;
        boolean z;
        Integer num;
        int i3;
        int iIntValue;
        int iIntValue2;
        C0291gb c0291gb = this.b;
        a aVar = this.c;
        if (c0291gb != null) {
            AbstractC0485lr.c cVar = c0291gb.d;
            cVar.getClass();
            if (i == i2) {
                iterable = C0830vd.b;
            } else {
                boolean z2 = i2 > i;
                ArrayList arrayList = new ArrayList();
                int iIntValue3 = i;
                while (true) {
                    if (z2) {
                        if (iIntValue3 < i2) {
                            treeMap = (TreeMap) cVar.a.get(Integer.valueOf(iIntValue3));
                            if (treeMap != null) {
                                if (z2) {
                                    setKeySet = treeMap.descendingKeySet();
                                } else {
                                    setKeySet = treeMap.keySet();
                                }
                                it = setKeySet.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        z = false;
                                        break;
                                    }
                                    num = (Integer) it.next();
                                    if (z2) {
                                        i3 = iIntValue3 + 1;
                                        Bi.d("targetVersion", num);
                                        iIntValue = num.intValue();
                                        if (i3 <= iIntValue && iIntValue <= i2) {
                                            Object obj = treeMap.get(num);
                                            Bi.b(obj);
                                            arrayList.add(obj);
                                            iIntValue3 = num.intValue();
                                            z = true;
                                            break;
                                        }
                                    } else {
                                        Bi.d("targetVersion", num);
                                        iIntValue2 = num.intValue();
                                        if (i2 <= iIntValue2 && iIntValue2 < iIntValue3) {
                                            Object obj2 = treeMap.get(num);
                                            Bi.b(obj2);
                                            arrayList.add(obj2);
                                            iIntValue3 = num.intValue();
                                            z = true;
                                            break;
                                            break;
                                        }
                                    }
                                }
                                if (!z) {
                                }
                            }
                            iterable = null;
                        } else {
                            iterable = arrayList;
                        }
                    } else if (iIntValue3 > i2) {
                        treeMap = (TreeMap) cVar.a.get(Integer.valueOf(iIntValue3));
                        if (treeMap != null) {
                            if (z2) {
                                setKeySet = treeMap.descendingKeySet();
                            } else {
                                setKeySet = treeMap.keySet();
                            }
                            it = setKeySet.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    z = false;
                                    break;
                                    break;
                                }
                                num = (Integer) it.next();
                                if (z2) {
                                    i3 = iIntValue3 + 1;
                                    Bi.d("targetVersion", num);
                                    iIntValue = num.intValue();
                                    if (i3 <= iIntValue) {
                                        continue;
                                    }
                                } else {
                                    Bi.d("targetVersion", num);
                                    iIntValue2 = num.intValue();
                                    if (i2 <= iIntValue2) {
                                        continue;
                                    }
                                }
                            }
                            if (!z) {
                            }
                        }
                        iterable = null;
                    } else {
                        iterable = arrayList;
                    }
                }
            }
            if (iterable != null) {
                ((AppDatabase_Impl.a) aVar).getClass();
                Lj lj = new Lj();
                Cursor cursorA = lf.a("SELECT name FROM sqlite_master WHERE type = 'trigger'");
                if (Build.VERSION.SDK_INT > 15) {
                    while (cursorA.moveToNext()) {
                        try {
                            lj.add(cursorA.getString(0));
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                C0548ni.l(cursorA, th);
                                throw th2;
                            }
                        }
                    }
                    C0548ni.l(cursorA, null);
                } else {
                    while (cursorA.moveToNext()) {
                        try {
                            lj.add(cursorA.getString(0));
                        } catch (Throwable th3) {
                            cursorA.close();
                            throw th3;
                        }
                    }
                    cursorA.close();
                }
                if (lj.f != null) {
                    throw new IllegalStateException();
                }
                lj.d();
                lj.e = true;
                Iterator it2 = lj.iterator();
                while (true) {
                    Lj.a aVar2 = (Lj.a) it2;
                    if (!aVar2.hasNext()) {
                        break;
                    }
                    String str = (String) aVar2.next();
                    Bi.d("triggerName", str);
                    if (Vt.T(str, "room_fts_content_sync_")) {
                        lf.h("DROP TRIGGER IF EXISTS ".concat(str));
                    }
                }
                Iterator it3 = iterable.iterator();
                while (it3.hasNext()) {
                    ((AbstractC0444km) it3.next()).a();
                }
                b bVarA = aVar.a(lf);
                if (!bVarA.a) {
                    throw new IllegalStateException("Migration didn't properly handle: " + bVarA.b);
                }
                g(lf);
                return;
            }
        }
        C0291gb c0291gb2 = this.b;
        if (c0291gb2 == null || c0291gb2.a(i, i2)) {
            throw new IllegalStateException("A migration from " + i + " to " + i2 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
        }
        AppDatabase_Impl.a aVar3 = (AppDatabase_Impl.a) aVar;
        aVar3.getClass();
        lf.h("DROP TABLE IF EXISTS `apps`");
        AppDatabase_Impl appDatabase_Impl = AppDatabase_Impl.this;
        List<? extends AbstractC0485lr.b> list = appDatabase_Impl.f;
        if (list != null) {
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                appDatabase_Impl.f.get(i4).getClass();
            }
        }
        aVar3.getClass();
        lf.h("CREATE TABLE IF NOT EXISTS `apps` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `imagePath` TEXT, `title` TEXT, `author` TEXT, `version` TEXT, `path` TEXT)");
        lf.h("CREATE UNIQUE INDEX IF NOT EXISTS `index_apps_path` ON `apps` (`path`)");
        lf.h("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        lf.h("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'a8ae21ac54c47886e159cdbcf68507fd')");
    }

    public final void g(Lf lf) {
        lf.h("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        lf.h("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'a8ae21ac54c47886e159cdbcf68507fd')");
    }

    @Override // defpackage.InterfaceC0452ku.a
    public final void b(Lf lf) {
    }
}
