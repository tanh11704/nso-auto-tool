package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Looper;
import android.util.Log;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import ru.playsoftware.j2meloader.appsdb.AppDatabase;

/* JADX INFO: renamed from: lr, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RoomDatabase.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class AbstractC0485lr {
    public volatile InterfaceC0416ju a;
    public Executor b;
    public InterfaceC0452ku c;
    public boolean e;
    public List<? extends b> f;
    public final Map<String, Object> j;
    public final LinkedHashMap k;
    public final Di d = e();
    public final LinkedHashMap g = new LinkedHashMap();
    public final ReentrantReadWriteLock h = new ReentrantReadWriteLock();
    public final ThreadLocal<Integer> i = new ThreadLocal<>();

    /* JADX INFO: renamed from: lr$a */
    /* JADX INFO: compiled from: RoomDatabase.kt */
    public static class a<T extends AbstractC0485lr> {
        public final Context a;
        public final Class<T> b;
        public final String c;
        public final ArrayList d;
        public final ArrayList e;
        public final ArrayList f;
        public Executor g;
        public Executor h;
        public final int i;
        public final boolean j;
        public final long k;
        public final c l;
        public final LinkedHashSet m;

        public a(Context context, String str) {
            Bi.e("context", context);
            this.a = context;
            this.b = AppDatabase.class;
            this.c = str;
            this.d = new ArrayList();
            this.e = new ArrayList();
            this.f = new ArrayList();
            this.i = 1;
            this.j = true;
            this.k = -1L;
            this.l = new c();
            this.m = new LinkedHashSet();
        }

        /* JADX WARN: Code duplicated, block: B:39:0x0085  */
        public final T a() {
            int i;
            boolean zContainsKey;
            Executor executor = this.g;
            if (executor == null && this.h == null) {
                C0247f3.a aVar = C0247f3.e;
                this.h = aVar;
                this.g = aVar;
            } else if (executor != null && this.h == null) {
                this.h = executor;
            } else if (executor == null) {
                this.g = this.h;
            }
            C0509mf c0509mf = new C0509mf();
            if (this.k > 0) {
                if (this.c != null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                throw new IllegalArgumentException("Cannot create auto-closing database for an in-memory database.".toString());
            }
            ArrayList arrayList = this.d;
            int i2 = this.i;
            if (i2 == 0) {
                throw null;
            }
            Context context = this.a;
            Bi.e("context", context);
            if (i2 != 1) {
                i = i2;
            } else {
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 16) {
                    Object systemService = context.getSystemService("activity");
                    ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
                    if (activityManager == null) {
                        i = 2;
                    } else if (i3 >= 19 ? C0380iu.a(activityManager) : false) {
                        i = 2;
                    } else {
                        i = 3;
                    }
                } else {
                    i = 2;
                }
            }
            Executor executor2 = this.g;
            if (executor2 == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            Executor executor3 = this.h;
            if (executor3 == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            C0291gb c0291gb = new C0291gb(context, this.c, c0509mf, this.l, arrayList, i, executor2, executor3, this.j, this.m, this.e, this.f);
            Class<T> cls = this.b;
            Bi.e("klass", cls);
            Package r6 = cls.getPackage();
            Bi.b(r6);
            String name = r6.getName();
            String canonicalName = cls.getCanonicalName();
            Bi.b(canonicalName);
            Bi.d("fullPackage", name);
            if (name.length() != 0) {
                canonicalName = canonicalName.substring(name.length() + 1);
                Bi.d("this as java.lang.String).substring(startIndex)", canonicalName);
            }
            String strReplace = canonicalName.replace('.', '_');
            Bi.d("this as java.lang.String…replace(oldChar, newChar)", strReplace);
            String strConcat = strReplace.concat("_Impl");
            try {
                Class<?> cls2 = Class.forName(name.length() == 0 ? strConcat : name + '.' + strConcat, true, cls.getClassLoader());
                Bi.c("null cannot be cast to non-null type java.lang.Class<T of androidx.room.Room.getGeneratedImplementation>", cls2);
                T t = (T) cls2.newInstance();
                t.getClass();
                t.c = t.f(c0291gb);
                Set<Class<Object>> setI = t.i();
                BitSet bitSet = new BitSet();
                Iterator<Class<Object>> it = setI.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    LinkedHashMap linkedHashMap = t.g;
                    List<Object> list = c0291gb.l;
                    if (zHasNext) {
                        Class<Object> next = it.next();
                        int size = list.size() - 1;
                        if (size < 0) {
                            size = -1;
                            break;
                        }
                        while (true) {
                            int i4 = size - 1;
                            if (next.isAssignableFrom(list.get(size).getClass())) {
                                bitSet.set(size);
                                break;
                            }
                            if (i4 < 0) {
                                size = -1;
                                break;
                            }
                            size = i4;
                        }
                        if (size < 0) {
                            throw new IllegalArgumentException(("A required auto migration spec (" + next.getCanonicalName() + ") is missing in the database configuration.").toString());
                        }
                        linkedHashMap.put(next, list.get(size));
                    } else {
                        int size2 = list.size() - 1;
                        if (size2 >= 0) {
                            while (true) {
                                int i5 = size2 - 1;
                                if (!bitSet.get(size2)) {
                                    throw new IllegalArgumentException("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.".toString());
                                }
                                if (i5 < 0) {
                                    break;
                                }
                                size2 = i5;
                            }
                        }
                        for (AbstractC0444km abstractC0444km : t.g(linkedHashMap)) {
                            abstractC0444km.getClass();
                            c cVar = c0291gb.d;
                            LinkedHashMap linkedHashMap2 = cVar.a;
                            if (linkedHashMap2.containsKey(0)) {
                                Map map = (Map) linkedHashMap2.get(0);
                                if (map == null) {
                                    map = C0866wd.b;
                                }
                                zContainsKey = map.containsKey(0);
                            } else {
                                zContainsKey = false;
                            }
                            if (!zContainsKey) {
                                AbstractC0444km abstractC0444km2 = new AbstractC0444km[]{abstractC0444km}[0];
                                abstractC0444km2.getClass();
                                LinkedHashMap linkedHashMap3 = cVar.a;
                                Object treeMap = linkedHashMap3.get(0);
                                if (treeMap == null) {
                                    treeMap = new TreeMap();
                                    linkedHashMap3.put(0, treeMap);
                                }
                                TreeMap treeMap2 = (TreeMap) treeMap;
                                if (treeMap2.containsKey(0)) {
                                    Log.w("ROOM", "Overriding migration " + treeMap2.get(0) + " with " + abstractC0444km2);
                                }
                                treeMap2.put(0, abstractC0444km2);
                            }
                        }
                        Cr cr = (Cr) AbstractC0485lr.o(Cr.class, t.h());
                        if (cr != null) {
                            cr.getClass();
                        }
                        if (((B3) AbstractC0485lr.o(B3.class, t.h())) != null) {
                            throw null;
                        }
                        if (Build.VERSION.SDK_INT >= 16) {
                            t.h().setWriteAheadLoggingEnabled(c0291gb.f == 3);
                        }
                        t.f = c0291gb.e;
                        t.b = c0291gb.g;
                        new ExecutorC0741sw(c0291gb.h);
                        t.getClass();
                        t.e = false;
                        Map<Class<?>, List<Class<?>>> mapJ = t.j();
                        BitSet bitSet2 = new BitSet();
                        Iterator<Map.Entry<Class<?>, List<Class<?>>>> it2 = mapJ.entrySet().iterator();
                        while (true) {
                            boolean zHasNext2 = it2.hasNext();
                            List<Object> list2 = c0291gb.k;
                            if (!zHasNext2) {
                                int size3 = list2.size() - 1;
                                if (size3 >= 0) {
                                    while (true) {
                                        int i6 = size3 - 1;
                                        if (!bitSet2.get(size3)) {
                                            throw new IllegalArgumentException("Unexpected type converter " + list2.get(size3) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
                                        }
                                        if (i6 >= 0) {
                                            size3 = i6;
                                        }
                                    }
                                }
                                return t;
                            }
                            Map.Entry<Class<?>, List<Class<?>>> next2 = it2.next();
                            Class<?> key = next2.getKey();
                            for (Class<?> cls3 : next2.getValue()) {
                                int size4 = list2.size() - 1;
                                if (size4 < 0) {
                                    size4 = -1;
                                    break;
                                }
                                while (true) {
                                    int i7 = size4 - 1;
                                    if (cls3.isAssignableFrom(list2.get(size4).getClass())) {
                                        bitSet2.set(size4);
                                        break;
                                    }
                                    if (i7 < 0) {
                                        size4 = -1;
                                        break;
                                    }
                                    size4 = i7;
                                }
                                if (!(size4 >= 0)) {
                                    throw new IllegalArgumentException(("A required type converter (" + cls3 + ") for " + key.getCanonicalName() + " is missing in the database configuration.").toString());
                                }
                                t.k.put(cls3, list2.get(size4));
                            }
                        }
                    }
                }
            } catch (ClassNotFoundException unused) {
                throw new RuntimeException("Cannot find implementation for " + cls.getCanonicalName() + ". " + strConcat + " does not exist");
            } catch (IllegalAccessException unused2) {
                throw new RuntimeException("Cannot access the constructor " + cls + ".canonicalName");
            } catch (InstantiationException unused3) {
                throw new RuntimeException("Failed to create an instance of " + cls + ".canonicalName");
            }
        }
    }

    /* JADX INFO: renamed from: lr$b */
    /* JADX INFO: compiled from: RoomDatabase.kt */
    public static abstract class b {
    }

    /* JADX INFO: renamed from: lr$c */
    /* JADX INFO: compiled from: RoomDatabase.kt */
    public static class c {
        public final LinkedHashMap a = new LinkedHashMap();
    }

    public AbstractC0485lr() {
        Map<String, Object> mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        Bi.d("synchronizedMap(mutableMapOf())", mapSynchronizedMap);
        this.j = mapSynchronizedMap;
        this.k = new LinkedHashMap();
    }

    public static Object o(Class cls, InterfaceC0452ku interfaceC0452ku) {
        if (cls.isInstance(interfaceC0452ku)) {
            return interfaceC0452ku;
        }
        if (interfaceC0452ku instanceof Ob) {
            return o(cls, ((Ob) interfaceC0452ku).a());
        }
        return null;
    }

    public final void a() {
        if (this.e) {
            return;
        }
        if (!(!(Looper.getMainLooper().getThread() == Thread.currentThread()))) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.".toString());
        }
    }

    public final void b() {
        if (!h().H().r() && this.i.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.".toString());
        }
    }

    public final void c() {
        a();
        k();
    }

    public final void d() {
        InterfaceC0416ju interfaceC0416ju = this.a;
        if (Bi.a(interfaceC0416ju != null ? Boolean.valueOf(interfaceC0416ju.isOpen()) : null, Boolean.TRUE)) {
            ReentrantReadWriteLock.WriteLock writeLock = this.h.writeLock();
            Bi.d("readWriteLock.writeLock()", writeLock);
            writeLock.lock();
            try {
                this.d.e();
                h().close();
            } finally {
                writeLock.unlock();
            }
        }
    }

    public abstract Di e();

    public abstract InterfaceC0452ku f(C0291gb c0291gb);

    public List g(LinkedHashMap linkedHashMap) {
        Bi.e("autoMigrationSpecs", linkedHashMap);
        return C0830vd.b;
    }

    public final InterfaceC0452ku h() {
        InterfaceC0452ku interfaceC0452ku = this.c;
        if (interfaceC0452ku != null) {
            return interfaceC0452ku;
        }
        Bi.h("internalOpenHelper");
        throw null;
    }

    public Set<Class<Object>> i() {
        return C0938yd.b;
    }

    public Map<Class<?>, List<Class<?>>> j() {
        return C0866wd.b;
    }

    public final void k() {
        a();
        InterfaceC0416ju interfaceC0416juH = h().H();
        this.d.f(interfaceC0416juH);
        if (Build.VERSION.SDK_INT < 16 || !interfaceC0416juH.y()) {
            interfaceC0416juH.e();
        } else {
            interfaceC0416juH.C();
        }
    }

    public final void l() {
        h().H().d();
        if (h().H().r()) {
            return;
        }
        Di di = this.d;
        if (di.f.compareAndSet(false, true)) {
            Executor executor = di.a.b;
            if (executor != null) {
                executor.execute(di.m);
            } else {
                Bi.h("internalQueryExecutor");
                throw null;
            }
        }
    }

    public final Cursor m(InterfaceC0524mu interfaceC0524mu, CancellationSignal cancellationSignal) {
        a();
        b();
        return (cancellationSignal == null || Build.VERSION.SDK_INT < 16) ? h().H().g(interfaceC0524mu) : h().H().B(interfaceC0524mu, cancellationSignal);
    }

    public final void n() {
        h().H().A();
    }
}
