package defpackage;

import android.annotation.SuppressLint;
import android.database.sqlite.SQLiteException;
import android.os.Build;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: InvalidationTracker.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Di {
    public static final String[] n = {"UPDATE", "DELETE", "INSERT"};
    public final AbstractC0485lr a;
    public final Map<String, String> b;
    public final Map<String, Set<String>> c;
    public final LinkedHashMap d;
    public final String[] e;
    public final AtomicBoolean f;
    public volatile boolean g;
    public volatile InterfaceC0560nu h;
    public final b i;
    public final Er<c, d> j;
    public final Object k;
    public final Object l;
    public final Ei m;

    /* JADX INFO: compiled from: InvalidationTracker.kt */
    public static final class a {
        public static String a(String str, String str2) {
            Bi.e("tableName", str);
            Bi.e("triggerType", str2);
            return "`room_table_modification_trigger_" + str + '_' + str2 + '`';
        }
    }

    /* JADX INFO: compiled from: InvalidationTracker.kt */
    public static final class b {
        public final long[] a;
        public final boolean[] b;
        public final int[] c;
        public boolean d;

        public b(int i) {
            this.a = new long[i];
            this.b = new boolean[i];
            this.c = new int[i];
        }

        public final int[] a() {
            synchronized (this) {
                try {
                    if (!this.d) {
                        return null;
                    }
                    long[] jArr = this.a;
                    int length = jArr.length;
                    int i = 0;
                    int i2 = 0;
                    while (i < length) {
                        int i3 = i2 + 1;
                        int i4 = 1;
                        boolean z = jArr[i] > 0;
                        boolean[] zArr = this.b;
                        if (z != zArr[i2]) {
                            int[] iArr = this.c;
                            if (!z) {
                                i4 = 2;
                            }
                            iArr[i2] = i4;
                        } else {
                            this.c[i2] = 0;
                        }
                        zArr[i2] = z;
                        i++;
                        i2 = i3;
                    }
                    this.d = false;
                    return (int[]) this.c.clone();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final boolean b(int... iArr) {
            boolean z;
            Bi.e("tableIds", iArr);
            synchronized (this) {
                z = false;
                for (int i : iArr) {
                    long[] jArr = this.a;
                    long j = jArr[i];
                    jArr[i] = 1 + j;
                    if (j == 0) {
                        z = true;
                        this.d = true;
                    }
                }
            }
            return z;
        }

        public final boolean c(int... iArr) {
            boolean z;
            Bi.e("tableIds", iArr);
            synchronized (this) {
                z = false;
                for (int i : iArr) {
                    long[] jArr = this.a;
                    long j = jArr[i];
                    jArr[i] = j - 1;
                    if (j == 1) {
                        z = true;
                        this.d = true;
                    }
                }
            }
            return z;
        }
    }

    /* JADX INFO: compiled from: InvalidationTracker.kt */
    public static abstract class c {
        public final String[] a;

        public c(String[] strArr) {
            Bi.e("tables", strArr);
            this.a = strArr;
        }

        public abstract void a(Set<String> set);
    }

    /* JADX INFO: compiled from: InvalidationTracker.kt */
    public static final class d {
        public final c a;
        public final int[] b;
        public final String[] c;
        public final Set<String> d;

        public d(c cVar, int[] iArr, String[] strArr) {
            Set<String> setSingleton;
            this.a = cVar;
            this.b = iArr;
            this.c = strArr;
            if (!(strArr.length == 0)) {
                setSingleton = Collections.singleton(strArr[0]);
                Bi.d("singleton(element)", setSingleton);
            } else {
                setSingleton = C0938yd.b;
            }
            this.d = setSingleton;
            if (iArr.length != strArr.length) {
                throw new IllegalStateException("Check failed.".toString());
            }
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final void a(Set<Integer> set) {
            int[] iArr = this.b;
            int length = iArr.length;
            C0938yd c0938yd = C0938yd.b;
            Set<String> set2 = c0938yd;
            if (length != 0) {
                int i = 0;
                if (length != 1) {
                    C0558ns c0558ns = new C0558ns();
                    int length2 = iArr.length;
                    int i2 = 0;
                    while (i < length2) {
                        int i3 = i2 + 1;
                        if (set.contains(Integer.valueOf(iArr[i]))) {
                            c0558ns.add(this.c[i2]);
                        }
                        i++;
                        i2 = i3;
                    }
                    Vi.a(c0558ns);
                    set2 = c0558ns;
                } else if (set.contains(Integer.valueOf(iArr[0]))) {
                    set2 = c0938yd;
                    set2 = this.d;
                }
            }
            set2 = c0938yd;
            if (!set2.isEmpty()) {
                this.a.a(set2);
            }
        }
    }

    public Di(AbstractC0485lr abstractC0485lr, HashMap map, HashMap map2, String... strArr) {
        String lowerCase;
        Bi.e("database", abstractC0485lr);
        this.a = abstractC0485lr;
        this.b = map;
        this.c = map2;
        this.f = new AtomicBoolean(false);
        this.i = new b(strArr.length);
        Bi.d("newSetFromMap(IdentityHashMap())", Collections.newSetFromMap(new IdentityHashMap()));
        this.j = new Er<>();
        this.k = new Object();
        this.l = new Object();
        this.d = new LinkedHashMap();
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i = 0; i < length; i++) {
            String str = strArr[i];
            Locale locale = Locale.US;
            Bi.d("US", locale);
            String lowerCase2 = str.toLowerCase(locale);
            Bi.d("this as java.lang.String).toLowerCase(locale)", lowerCase2);
            this.d.put(lowerCase2, Integer.valueOf(i));
            String str2 = this.b.get(strArr[i]);
            if (str2 != null) {
                lowerCase = str2.toLowerCase(locale);
                Bi.d("this as java.lang.String).toLowerCase(locale)", lowerCase);
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                lowerCase2 = lowerCase;
            }
            strArr2[i] = lowerCase2;
        }
        this.e = strArr2;
        for (Map.Entry<String, String> entry : this.b.entrySet()) {
            String value = entry.getValue();
            Locale locale2 = Locale.US;
            Bi.d("US", locale2);
            String lowerCase3 = value.toLowerCase(locale2);
            Bi.d("this as java.lang.String).toLowerCase(locale)", lowerCase3);
            if (this.d.containsKey(lowerCase3)) {
                String lowerCase4 = entry.getKey().toLowerCase(locale2);
                Bi.d("this as java.lang.String).toLowerCase(locale)", lowerCase4);
                LinkedHashMap linkedHashMap = this.d;
                linkedHashMap.put(lowerCase4, Pk.w(linkedHashMap, lowerCase3));
            }
        }
        this.m = new Ei(this);
    }

    @SuppressLint({"RestrictedApi"})
    public final void a(c cVar) {
        d dVarC;
        AbstractC0485lr abstractC0485lr;
        InterfaceC0416ju interfaceC0416ju;
        String[] strArr = cVar.a;
        C0558ns c0558ns = new C0558ns();
        int i = 0;
        for (String str : strArr) {
            Locale locale = Locale.US;
            Bi.d("US", locale);
            String lowerCase = str.toLowerCase(locale);
            Bi.d("this as java.lang.String).toLowerCase(locale)", lowerCase);
            Map<String, Set<String>> map = this.c;
            if (map.containsKey(lowerCase)) {
                String lowerCase2 = str.toLowerCase(locale);
                Bi.d("this as java.lang.String).toLowerCase(locale)", lowerCase2);
                Set<String> set = map.get(lowerCase2);
                Bi.b(set);
                c0558ns.addAll(set);
            } else {
                c0558ns.add(str);
            }
        }
        Vi.a(c0558ns);
        Object[] array = c0558ns.toArray(new String[0]);
        Bi.c("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>", array);
        String[] strArr2 = (String[]) array;
        ArrayList arrayList = new ArrayList(strArr2.length);
        for (String str2 : strArr2) {
            LinkedHashMap linkedHashMap = this.d;
            Locale locale2 = Locale.US;
            Bi.d("US", locale2);
            String lowerCase3 = str2.toLowerCase(locale2);
            Bi.d("this as java.lang.String).toLowerCase(locale)", lowerCase3);
            Integer num = (Integer) linkedHashMap.get(lowerCase3);
            if (num == null) {
                throw new IllegalArgumentException("There is no table with name ".concat(str2));
            }
            arrayList.add(num);
        }
        int size = arrayList.size();
        int[] iArr = new int[size];
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            iArr[i] = ((Number) it.next()).intValue();
            i++;
        }
        d dVar = new d(cVar, iArr, strArr2);
        synchronized (this.j) {
            dVarC = this.j.c(cVar, dVar);
        }
        if (dVarC == null && this.i.b(Arrays.copyOf(iArr, size)) && (interfaceC0416ju = (abstractC0485lr = this.a).a) != null && interfaceC0416ju.isOpen()) {
            f(abstractC0485lr.h().H());
        }
    }

    public final boolean b() {
        InterfaceC0416ju interfaceC0416ju = this.a.a;
        if (!(interfaceC0416ju != null && interfaceC0416ju.isOpen())) {
            return false;
        }
        if (!this.g) {
            this.a.h().H();
        }
        if (this.g) {
            return true;
        }
        Log.e("ROOM", "database is not initialized even though it is open");
        return false;
    }

    @SuppressLint({"RestrictedApi"})
    public final void c(c cVar) {
        d dVarD;
        AbstractC0485lr abstractC0485lr;
        InterfaceC0416ju interfaceC0416ju;
        synchronized (this.j) {
            dVarD = this.j.d(cVar);
        }
        if (dVarD != null) {
            b bVar = this.i;
            int[] iArr = dVarD.b;
            if (bVar.c(Arrays.copyOf(iArr, iArr.length)) && (interfaceC0416ju = (abstractC0485lr = this.a).a) != null && interfaceC0416ju.isOpen()) {
                f(abstractC0485lr.h().H());
            }
        }
    }

    public final void d(InterfaceC0416ju interfaceC0416ju, int i) {
        interfaceC0416ju.h("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i + ", 0)");
        String str = this.e[i];
        String[] strArr = n;
        for (int i2 = 0; i2 < 3; i2++) {
            String str2 = strArr[i2];
            String str3 = "CREATE TEMP TRIGGER IF NOT EXISTS " + a.a(str, str2) + " AFTER " + str2 + " ON `" + str + "` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = " + i + " AND invalidated = 0; END";
            Bi.d("StringBuilder().apply(builderAction).toString()", str3);
            interfaceC0416ju.h(str3);
        }
    }

    public final void f(InterfaceC0416ju interfaceC0416ju) {
        Bi.e("database", interfaceC0416ju);
        if (interfaceC0416ju.r()) {
            return;
        }
        try {
            ReentrantReadWriteLock.ReadLock lock = this.a.h.readLock();
            Bi.d("readWriteLock.readLock()", lock);
            lock.lock();
            try {
                synchronized (this.k) {
                    int[] iArrA = this.i.a();
                    if (iArrA == null) {
                        lock.unlock();
                        return;
                    }
                    if (Build.VERSION.SDK_INT < 16 || !interfaceC0416ju.y()) {
                        interfaceC0416ju.e();
                    } else {
                        interfaceC0416ju.C();
                    }
                    try {
                        int length = iArrA.length;
                        int i = 0;
                        int i2 = 0;
                        while (i < length) {
                            int i3 = iArrA[i];
                            int i4 = i2 + 1;
                            if (i3 == 1) {
                                d(interfaceC0416ju, i2);
                            } else if (i3 == 2) {
                                String str = this.e[i2];
                                String[] strArr = n;
                                for (int i5 = 0; i5 < 3; i5++) {
                                    String str2 = "DROP TRIGGER IF EXISTS " + a.a(str, strArr[i5]);
                                    Bi.d("StringBuilder().apply(builderAction).toString()", str2);
                                    interfaceC0416ju.h(str2);
                                }
                            }
                            i++;
                            i2 = i4;
                        }
                        interfaceC0416ju.A();
                        interfaceC0416ju.d();
                        lock.unlock();
                    } catch (Throwable th) {
                        interfaceC0416ju.d();
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                lock.unlock();
                throw th2;
            }
        } catch (SQLiteException e) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e);
        } catch (IllegalStateException e2) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e2);
        }
    }

    public final void e() {
    }
}
