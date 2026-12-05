package ru.playsoftware.j2meloader.appsdb;

import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import defpackage.AbstractC0444km;
import defpackage.Bi;
import defpackage.C0291gb;
import defpackage.C0347hv;
import defpackage.C0521mr;
import defpackage.C0548ni;
import defpackage.C0558ns;
import defpackage.C0866wd;
import defpackage.Di;
import defpackage.Gk;
import defpackage.H2;
import defpackage.I2;
import defpackage.InterfaceC0452ku;
import defpackage.Lf;
import defpackage.Vi;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.microedition.media.control.MetaDataControl;
import javax.microedition.sensor.SensorInfo;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class AppDatabase_Impl extends AppDatabase {
    public volatile I2 l;

    public class a extends C0521mr.a {
        public a() {
        }

        @Override // defpackage.C0521mr.a
        public final C0521mr.b a(Lf lf) {
            C0558ns c0558ns;
            C0347hv c0347hv;
            Map map;
            C0558ns c0558ns2;
            C0558ns c0558ns3;
            HashMap map2 = new HashMap(6);
            map2.put("id", new C0347hv.a("id", "INTEGER", true, 1, null, 1));
            map2.put("imagePath", new C0347hv.a("imagePath", "TEXT", false, 0, null, 1));
            map2.put(MetaDataControl.TITLE_KEY, new C0347hv.a(MetaDataControl.TITLE_KEY, "TEXT", false, 0, null, 1));
            map2.put(MetaDataControl.AUTHOR_KEY, new C0347hv.a(MetaDataControl.AUTHOR_KEY, "TEXT", false, 0, null, 1));
            map2.put(SensorInfo.PROP_VERSION, new C0347hv.a(SensorInfo.PROP_VERSION, "TEXT", false, 0, null, 1));
            map2.put("path", new C0347hv.a("path", "TEXT", false, 0, null, 1));
            HashSet hashSet = new HashSet(0);
            HashSet hashSet2 = new HashSet(1);
            hashSet2.add(new C0347hv.d("index_apps_path", true, Arrays.asList("path"), Arrays.asList("ASC")));
            C0347hv c0347hv2 = new C0347hv(map2, hashSet, hashSet2);
            Cursor cursorA = lf.a("PRAGMA table_info(`apps`)");
            int i = Build.VERSION.SDK_INT;
            Map map3 = C0866wd.b;
            if (i > 15) {
                try {
                    if (cursorA.getColumnCount() <= 0) {
                        C0548ni.l(cursorA, null);
                    } else {
                        int columnIndex = cursorA.getColumnIndex("name");
                        int columnIndex2 = cursorA.getColumnIndex("type");
                        int columnIndex3 = cursorA.getColumnIndex("notnull");
                        int columnIndex4 = cursorA.getColumnIndex("pk");
                        int columnIndex5 = cursorA.getColumnIndex("dflt_value");
                        Gk gk = new Gk();
                        while (cursorA.moveToNext()) {
                            String string = cursorA.getString(columnIndex);
                            String string2 = cursorA.getString(columnIndex2);
                            boolean z = cursorA.getInt(columnIndex3) != 0;
                            int i2 = cursorA.getInt(columnIndex4);
                            String string3 = cursorA.getString(columnIndex5);
                            Bi.d("name", string);
                            Bi.d("type", string2);
                            gk.put(string, new C0347hv.a(string, string2, z, i2, string3, 2));
                        }
                        gk.d();
                        gk.m = true;
                        C0548ni.l(cursorA, null);
                        map3 = gk;
                    }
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
                    if (cursorA.getColumnCount() <= 0) {
                        cursorA.close();
                    } else {
                        int columnIndex6 = cursorA.getColumnIndex("name");
                        int columnIndex7 = cursorA.getColumnIndex("type");
                        int columnIndex8 = cursorA.getColumnIndex("notnull");
                        int columnIndex9 = cursorA.getColumnIndex("pk");
                        int columnIndex10 = cursorA.getColumnIndex("dflt_value");
                        Gk gk2 = new Gk();
                        while (cursorA.moveToNext()) {
                            String string4 = cursorA.getString(columnIndex6);
                            String string5 = cursorA.getString(columnIndex7);
                            boolean z2 = cursorA.getInt(columnIndex8) != 0;
                            int i3 = cursorA.getInt(columnIndex9);
                            String string6 = cursorA.getString(columnIndex10);
                            Bi.d("name", string4);
                            Bi.d("type", string5);
                            gk2.put(string4, new C0347hv.a(string4, string5, z2, i3, string6, 2));
                        }
                        gk2.d();
                        gk2.m = true;
                        cursorA.close();
                        map3 = gk2;
                    }
                } catch (Throwable th3) {
                    cursorA.close();
                    throw th3;
                }
            }
            Cursor cursorA2 = lf.a("PRAGMA foreign_key_list(`apps`)");
            if (Build.VERSION.SDK_INT > 15) {
                try {
                    int columnIndex11 = cursorA2.getColumnIndex("id");
                    int columnIndex12 = cursorA2.getColumnIndex("seq");
                    int columnIndex13 = cursorA2.getColumnIndex("table");
                    int columnIndex14 = cursorA2.getColumnIndex("on_delete");
                    int columnIndex15 = cursorA2.getColumnIndex("on_update");
                    List listN = Vi.n(cursorA2);
                    cursorA2.moveToPosition(-1);
                    c0558ns = new C0558ns();
                    while (cursorA2.moveToNext()) {
                        if (cursorA2.getInt(columnIndex12) == 0) {
                            int i4 = cursorA2.getInt(columnIndex11);
                            int i5 = columnIndex11;
                            ArrayList arrayList = new ArrayList();
                            int i6 = columnIndex12;
                            ArrayList arrayList2 = new ArrayList();
                            C0347hv c0347hv3 = c0347hv2;
                            ArrayList<C0347hv.c> arrayList3 = new ArrayList();
                            for (Object obj : listN) {
                                List list = listN;
                                Map map4 = map3;
                                if (((C0347hv.c) obj).b == i4) {
                                    arrayList3.add(obj);
                                }
                                listN = list;
                                map3 = map4;
                            }
                            Map map5 = map3;
                            List list2 = listN;
                            for (C0347hv.c cVar : arrayList3) {
                                arrayList.add(cVar.d);
                                arrayList2.add(cVar.e);
                            }
                            String string7 = cursorA2.getString(columnIndex13);
                            Bi.d("cursor.getString(tableColumnIndex)", string7);
                            String string8 = cursorA2.getString(columnIndex14);
                            Bi.d("cursor.getString(onDeleteColumnIndex)", string8);
                            String string9 = cursorA2.getString(columnIndex15);
                            Bi.d("cursor.getString(onUpdateColumnIndex)", string9);
                            c0558ns.add(new C0347hv.b(string7, string8, string9, arrayList, arrayList2));
                            columnIndex11 = i5;
                            columnIndex12 = i6;
                            c0347hv2 = c0347hv3;
                            listN = list2;
                            map3 = map5;
                        }
                    }
                    c0347hv = c0347hv2;
                    map = map3;
                    Vi.a(c0558ns);
                    C0548ni.l(cursorA2, null);
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        C0548ni.l(cursorA2, th4);
                        throw th5;
                    }
                }
            } else {
                c0347hv = c0347hv2;
                map = map3;
                try {
                    int columnIndex16 = cursorA2.getColumnIndex("id");
                    int columnIndex17 = cursorA2.getColumnIndex("seq");
                    int columnIndex18 = cursorA2.getColumnIndex("table");
                    int columnIndex19 = cursorA2.getColumnIndex("on_delete");
                    int columnIndex20 = cursorA2.getColumnIndex("on_update");
                    List listN2 = Vi.n(cursorA2);
                    cursorA2.moveToPosition(-1);
                    c0558ns = new C0558ns();
                    while (cursorA2.moveToNext()) {
                        if (cursorA2.getInt(columnIndex17) == 0) {
                            int i7 = cursorA2.getInt(columnIndex16);
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = new ArrayList();
                            int i8 = columnIndex16;
                            ArrayList<C0347hv.c> arrayList6 = new ArrayList();
                            for (Object obj2 : listN2) {
                                int i9 = columnIndex17;
                                List list3 = listN2;
                                if (((C0347hv.c) obj2).b == i7) {
                                    arrayList6.add(obj2);
                                }
                                columnIndex17 = i9;
                                listN2 = list3;
                            }
                            int i10 = columnIndex17;
                            List list4 = listN2;
                            for (C0347hv.c cVar2 : arrayList6) {
                                arrayList4.add(cVar2.d);
                                arrayList5.add(cVar2.e);
                            }
                            String string10 = cursorA2.getString(columnIndex18);
                            Bi.d("cursor.getString(tableColumnIndex)", string10);
                            String string11 = cursorA2.getString(columnIndex19);
                            Bi.d("cursor.getString(onDeleteColumnIndex)", string11);
                            String string12 = cursorA2.getString(columnIndex20);
                            Bi.d("cursor.getString(onUpdateColumnIndex)", string12);
                            c0558ns.add(new C0347hv.b(string10, string11, string12, arrayList4, arrayList5));
                            columnIndex16 = i8;
                            columnIndex17 = i10;
                            listN2 = list4;
                        }
                    }
                    Vi.a(c0558ns);
                    cursorA2.close();
                } catch (Throwable th6) {
                    cursorA2.close();
                    throw th6;
                }
            }
            Cursor cursorA3 = lf.a("PRAGMA index_list(`apps`)");
            if (Build.VERSION.SDK_INT > 15) {
                try {
                    int columnIndex21 = cursorA3.getColumnIndex("name");
                    int columnIndex22 = cursorA3.getColumnIndex("origin");
                    int columnIndex23 = cursorA3.getColumnIndex("unique");
                    if (columnIndex21 == -1 || columnIndex22 == -1 || columnIndex23 == -1) {
                        C0548ni.l(cursorA3, null);
                    } else {
                        c0558ns2 = new C0558ns();
                        while (true) {
                            if (!cursorA3.moveToNext()) {
                                Vi.a(c0558ns2);
                                C0548ni.l(cursorA3, null);
                                c0558ns3 = c0558ns2;
                            } else if ("c".equals(cursorA3.getString(columnIndex22))) {
                                String string13 = cursorA3.getString(columnIndex21);
                                boolean z3 = cursorA3.getInt(columnIndex23) == 1;
                                Bi.d("name", string13);
                                C0347hv.d dVarQ = Vi.q(lf, string13, z3);
                                if (dVarQ == null) {
                                    C0548ni.l(cursorA3, null);
                                } else {
                                    c0558ns2.add(dVarQ);
                                }
                            }
                        }
                    }
                    c0558ns3 = null;
                } catch (Throwable th7) {
                    try {
                        throw th7;
                    } catch (Throwable th8) {
                        C0548ni.l(cursorA3, th7);
                        throw th8;
                    }
                }
            } else {
                try {
                    int columnIndex24 = cursorA3.getColumnIndex("name");
                    int columnIndex25 = cursorA3.getColumnIndex("origin");
                    int columnIndex26 = cursorA3.getColumnIndex("unique");
                    if (columnIndex24 != -1 && columnIndex25 != -1 && columnIndex26 != -1) {
                        c0558ns2 = new C0558ns();
                        while (true) {
                            if (!cursorA3.moveToNext()) {
                                Vi.a(c0558ns2);
                                cursorA3.close();
                                c0558ns3 = c0558ns2;
                            } else if ("c".equals(cursorA3.getString(columnIndex25))) {
                                String string14 = cursorA3.getString(columnIndex24);
                                boolean z4 = cursorA3.getInt(columnIndex26) == 1;
                                Bi.d("name", string14);
                                C0347hv.d dVarQ2 = Vi.q(lf, string14, z4);
                                if (dVarQ2 != null) {
                                    c0558ns2.add(dVarQ2);
                                }
                            }
                        }
                    }
                    cursorA3.close();
                    c0558ns3 = null;
                } catch (Throwable th9) {
                    cursorA3.close();
                    throw th9;
                }
            }
            C0347hv c0347hv4 = new C0347hv(map, c0558ns, c0558ns3);
            C0347hv c0347hv5 = c0347hv;
            if (c0347hv5.equals(c0347hv4)) {
                return new C0521mr.b(null, true);
            }
            return new C0521mr.b("apps(ru.playsoftware.j2meloader.applist.AppItem).\n Expected:\n" + c0347hv5 + "\n Found:\n" + c0347hv4, false);
        }
    }

    @Override // defpackage.AbstractC0485lr
    public final Di e() {
        return new Di(this, new HashMap(0), new HashMap(0), "apps");
    }

    @Override // defpackage.AbstractC0485lr
    public final InterfaceC0452ku f(C0291gb c0291gb) {
        C0521mr c0521mr = new C0521mr(c0291gb, new a());
        Context context = c0291gb.a;
        Bi.e("context", context);
        return c0291gb.c.a(new InterfaceC0452ku.b(context, c0291gb.b, c0521mr));
    }

    @Override // defpackage.AbstractC0485lr
    public final List g(LinkedHashMap linkedHashMap) {
        return Arrays.asList(new AbstractC0444km[0]);
    }

    @Override // defpackage.AbstractC0485lr
    public final Set<Class<Object>> i() {
        return new HashSet();
    }

    @Override // defpackage.AbstractC0485lr
    public final Map<Class<?>, List<Class<?>>> j() {
        HashMap map = new HashMap();
        map.put(H2.class, Collections.emptyList());
        return map;
    }

    @Override // ru.playsoftware.j2meloader.appsdb.AppDatabase
    public final H2 p() {
        I2 i2;
        if (this.l != null) {
            return this.l;
        }
        synchronized (this) {
            try {
                if (this.l == null) {
                    this.l = new I2(this);
                }
                i2 = this.l;
            } catch (Throwable th) {
                throw th;
            }
        }
        return i2;
    }
}
