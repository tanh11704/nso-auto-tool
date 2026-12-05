package com.google.gson;

import com.google.gson.internal.Excluder;
import com.google.gson.internal.bind.ArrayTypeAdapter;
import com.google.gson.internal.bind.CollectionTypeAdapterFactory;
import com.google.gson.internal.bind.DateTypeAdapter;
import com.google.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory;
import com.google.gson.internal.bind.MapTypeAdapterFactory;
import com.google.gson.internal.bind.NumberTypeAdapter;
import com.google.gson.internal.bind.ObjectTypeAdapter;
import com.google.gson.internal.bind.ReflectiveTypeAdapterFactory;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.internal.sql.a;
import com.google.gson.reflect.TypeToken;
import defpackage.C0078aj;
import defpackage.C0121bj;
import defpackage.C0227ej;
import defpackage.C0370ij;
import defpackage.C0791ua;
import defpackage.C0872wj;
import defpackage.EnumC0169cw;
import defpackage.EnumC0729sk;
import defpackage.Fk;
import defpackage.InterfaceC0204dw;
import defpackage.InterfaceC0580oe;
import defpackage.InterfaceC0799ui;
import defpackage.Lw;
import defpackage.Zi;
import java.io.EOFException;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Gson {
    public static final TypeToken<?> l = TypeToken.get(Object.class);
    public final ThreadLocal<Map<TypeToken<?>, FutureTypeAdapter<?>>> a = new ThreadLocal<>();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final C0791ua c;
    public final JsonAdapterAnnotationTypeAdapterFactory d;
    public final List<Lw> e;
    public final Map<Type, InterfaceC0799ui<?>> f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final boolean k;

    public static class FutureTypeAdapter<T> extends TypeAdapter<T> {
        public TypeAdapter<T> a;

        @Override // com.google.gson.TypeAdapter
        public final T read(C0227ej c0227ej) {
            TypeAdapter<T> typeAdapter = this.a;
            if (typeAdapter != null) {
                return typeAdapter.read(c0227ej);
            }
            throw new IllegalStateException();
        }

        @Override // com.google.gson.TypeAdapter
        public final void write(C0370ij c0370ij, T t) {
            TypeAdapter<T> typeAdapter = this.a;
            if (typeAdapter == null) {
                throw new IllegalStateException();
            }
            typeAdapter.write(c0370ij, t);
        }
    }

    public Gson(Excluder excluder, InterfaceC0580oe interfaceC0580oe, Map map, boolean z, boolean z2, boolean z3, EnumC0729sk enumC0729sk, List list, InterfaceC0204dw interfaceC0204dw, InterfaceC0204dw interfaceC0204dw2) {
        this.f = map;
        C0791ua c0791ua = new C0791ua(map, z3);
        this.c = c0791ua;
        this.g = false;
        this.h = false;
        this.i = z;
        this.j = z2;
        this.k = false;
        ArrayList arrayList = new ArrayList();
        arrayList.add(TypeAdapters.A);
        arrayList.add(ObjectTypeAdapter.a(interfaceC0204dw));
        arrayList.add(excluder);
        arrayList.addAll(list);
        arrayList.add(TypeAdapters.p);
        arrayList.add(TypeAdapters.g);
        arrayList.add(TypeAdapters.d);
        arrayList.add(TypeAdapters.e);
        arrayList.add(TypeAdapters.f);
        final TypeAdapter<Number> typeAdapter = enumC0729sk == EnumC0729sk.b ? TypeAdapters.k : new TypeAdapter<Number>() { // from class: com.google.gson.Gson.3
            @Override // com.google.gson.TypeAdapter
            public final Number read(C0227ej c0227ej) {
                if (c0227ej.W() != 9) {
                    return Long.valueOf(c0227ej.P());
                }
                c0227ej.S();
                return null;
            }

            @Override // com.google.gson.TypeAdapter
            public final void write(C0370ij c0370ij, Number number) throws IOException {
                Number number2 = number;
                if (number2 == null) {
                    c0370ij.E();
                } else {
                    c0370ij.N(number2.toString());
                }
            }
        };
        arrayList.add(TypeAdapters.c(Long.TYPE, Long.class, typeAdapter));
        arrayList.add(TypeAdapters.c(Double.TYPE, Double.class, new TypeAdapter<Number>() { // from class: com.google.gson.Gson.1
            @Override // com.google.gson.TypeAdapter
            public final Number read(C0227ej c0227ej) {
                if (c0227ej.W() != 9) {
                    return Double.valueOf(c0227ej.N());
                }
                c0227ej.S();
                return null;
            }

            @Override // com.google.gson.TypeAdapter
            public final void write(C0370ij c0370ij, Number number) throws IOException {
                Number number2 = number;
                if (number2 == null) {
                    c0370ij.E();
                } else {
                    Gson.b(number2.doubleValue());
                    c0370ij.M(number2);
                }
            }
        }));
        arrayList.add(TypeAdapters.c(Float.TYPE, Float.class, new TypeAdapter<Number>() { // from class: com.google.gson.Gson.2
            @Override // com.google.gson.TypeAdapter
            public final Number read(C0227ej c0227ej) {
                if (c0227ej.W() != 9) {
                    return Float.valueOf((float) c0227ej.N());
                }
                c0227ej.S();
                return null;
            }

            @Override // com.google.gson.TypeAdapter
            public final void write(C0370ij c0370ij, Number number) throws IOException {
                Number number2 = number;
                if (number2 == null) {
                    c0370ij.E();
                } else {
                    Gson.b(number2.floatValue());
                    c0370ij.M(number2);
                }
            }
        }));
        arrayList.add(interfaceC0204dw2 == EnumC0169cw.c ? NumberTypeAdapter.b : NumberTypeAdapter.a(interfaceC0204dw2));
        arrayList.add(TypeAdapters.h);
        arrayList.add(TypeAdapters.i);
        arrayList.add(TypeAdapters.b(AtomicLong.class, new TypeAdapter<AtomicLong>() { // from class: com.google.gson.Gson.4
            @Override // com.google.gson.TypeAdapter
            public final AtomicLong read(C0227ej c0227ej) {
                return new AtomicLong(((Number) typeAdapter.read(c0227ej)).longValue());
            }

            @Override // com.google.gson.TypeAdapter
            public final void write(C0370ij c0370ij, AtomicLong atomicLong) {
                typeAdapter.write(c0370ij, Long.valueOf(atomicLong.get()));
            }
        }.nullSafe()));
        arrayList.add(TypeAdapters.b(AtomicLongArray.class, new TypeAdapter<AtomicLongArray>() { // from class: com.google.gson.Gson.5
            @Override // com.google.gson.TypeAdapter
            public final AtomicLongArray read(C0227ej c0227ej) {
                ArrayList arrayList2 = new ArrayList();
                c0227ej.a();
                while (c0227ej.J()) {
                    arrayList2.add(Long.valueOf(((Number) typeAdapter.read(c0227ej)).longValue()));
                }
                c0227ej.u();
                int size = arrayList2.size();
                AtomicLongArray atomicLongArray = new AtomicLongArray(size);
                for (int i = 0; i < size; i++) {
                    atomicLongArray.set(i, ((Long) arrayList2.get(i)).longValue());
                }
                return atomicLongArray;
            }

            @Override // com.google.gson.TypeAdapter
            public final void write(C0370ij c0370ij, AtomicLongArray atomicLongArray) throws IOException {
                AtomicLongArray atomicLongArray2 = atomicLongArray;
                c0370ij.o();
                int length = atomicLongArray2.length();
                for (int i = 0; i < length; i++) {
                    typeAdapter.write(c0370ij, Long.valueOf(atomicLongArray2.get(i)));
                }
                c0370ij.u();
            }
        }.nullSafe()));
        arrayList.add(TypeAdapters.j);
        arrayList.add(TypeAdapters.l);
        arrayList.add(TypeAdapters.q);
        arrayList.add(TypeAdapters.r);
        arrayList.add(TypeAdapters.b(BigDecimal.class, TypeAdapters.m));
        arrayList.add(TypeAdapters.b(BigInteger.class, TypeAdapters.n));
        arrayList.add(TypeAdapters.b(C0872wj.class, TypeAdapters.o));
        arrayList.add(TypeAdapters.s);
        arrayList.add(TypeAdapters.t);
        arrayList.add(TypeAdapters.v);
        arrayList.add(TypeAdapters.w);
        arrayList.add(TypeAdapters.y);
        arrayList.add(TypeAdapters.u);
        arrayList.add(TypeAdapters.b);
        arrayList.add(DateTypeAdapter.b);
        arrayList.add(TypeAdapters.x);
        if (a.a) {
            arrayList.add(a.e);
            arrayList.add(a.d);
            arrayList.add(a.f);
        }
        arrayList.add(ArrayTypeAdapter.c);
        arrayList.add(TypeAdapters.a);
        arrayList.add(new CollectionTypeAdapterFactory(c0791ua));
        arrayList.add(new MapTypeAdapterFactory(c0791ua));
        JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory = new JsonAdapterAnnotationTypeAdapterFactory(c0791ua);
        this.d = jsonAdapterAnnotationTypeAdapterFactory;
        arrayList.add(jsonAdapterAnnotationTypeAdapterFactory);
        arrayList.add(TypeAdapters.B);
        arrayList.add(new ReflectiveTypeAdapterFactory(c0791ua, interfaceC0580oe, excluder, jsonAdapterAnnotationTypeAdapterFactory));
        this.e = Collections.unmodifiableList(arrayList);
    }

    public static void a(C0227ej c0227ej, Object obj) {
        if (obj != null) {
            try {
                if (c0227ej.W() == 10) {
                } else {
                    throw new C0078aj("JSON document was not fully consumed.");
                }
            } catch (Fk e) {
                throw new C0078aj(e);
            } catch (IOException e2) {
                throw new C0078aj(e2);
            }
        }
    }

    public static void b(double d) {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            throw new IllegalArgumentException(d + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    public final Object c(C0227ej c0227ej, Class cls) {
        boolean z = c0227ej.c;
        boolean z2 = true;
        c0227ej.c = true;
        try {
            try {
                try {
                    c0227ej.W();
                    z2 = false;
                    Object obj = d(TypeToken.get((Type) cls)).read(c0227ej);
                    c0227ej.c = z;
                    return obj;
                } catch (EOFException e) {
                    if (!z2) {
                        throw new C0078aj(e);
                    }
                    c0227ej.c = z;
                    return null;
                } catch (IllegalStateException e2) {
                    throw new C0078aj(e2);
                }
            } catch (IOException e3) {
                throw new C0078aj(e3);
            } catch (AssertionError e4) {
                AssertionError assertionError = new AssertionError("AssertionError (GSON 2.9.0): " + e4.getMessage());
                assertionError.initCause(e4);
                throw assertionError;
            }
        } catch (Throwable th) {
            c0227ej.c = z;
            throw th;
        }
    }

    public final <T> TypeAdapter<T> d(TypeToken<T> typeToken) {
        boolean z;
        ConcurrentHashMap concurrentHashMap = this.b;
        TypeAdapter<T> typeAdapter = (TypeAdapter) concurrentHashMap.get(typeToken == null ? l : typeToken);
        if (typeAdapter != null) {
            return typeAdapter;
        }
        ThreadLocal<Map<TypeToken<?>, FutureTypeAdapter<?>>> threadLocal = this.a;
        Map<TypeToken<?>, FutureTypeAdapter<?>> map = threadLocal.get();
        if (map == null) {
            map = new HashMap<>();
            threadLocal.set(map);
            z = true;
        } else {
            z = false;
        }
        FutureTypeAdapter<?> futureTypeAdapter = map.get(typeToken);
        if (futureTypeAdapter != null) {
            return futureTypeAdapter;
        }
        try {
            FutureTypeAdapter<?> futureTypeAdapter2 = new FutureTypeAdapter<>();
            map.put(typeToken, futureTypeAdapter2);
            Iterator<Lw> it = this.e.iterator();
            while (it.hasNext()) {
                TypeAdapter<T> typeAdapterA = it.next().a(this, typeToken);
                if (typeAdapterA != null) {
                    if (futureTypeAdapter2.a != null) {
                        throw new AssertionError();
                    }
                    futureTypeAdapter2.a = typeAdapterA;
                    concurrentHashMap.put(typeToken, typeAdapterA);
                    map.remove(typeToken);
                    if (z) {
                        threadLocal.remove();
                    }
                    return typeAdapterA;
                }
            }
            throw new IllegalArgumentException("GSON (2.9.0) cannot handle " + typeToken);
        } catch (Throwable th) {
            map.remove(typeToken);
            if (z) {
                threadLocal.remove();
            }
            throw th;
        }
    }

    public final <T> TypeAdapter<T> e(Lw lw, TypeToken<T> typeToken) {
        List<Lw> list = this.e;
        if (!list.contains(lw)) {
            lw = this.d;
        }
        boolean z = false;
        for (Lw lw2 : list) {
            if (z) {
                TypeAdapter<T> typeAdapterA = lw2.a(this, typeToken);
                if (typeAdapterA != null) {
                    return typeAdapterA;
                }
            } else if (lw2 == lw) {
                z = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + typeToken);
    }

    public final C0370ij f(Writer writer) throws IOException {
        if (this.h) {
            writer.write(")]}'\n");
        }
        C0370ij c0370ij = new C0370ij(writer);
        if (this.j) {
            c0370ij.e = "  ";
            c0370ij.f = ": ";
        }
        c0370ij.h = this.i;
        c0370ij.g = this.k;
        c0370ij.j = this.g;
        return c0370ij;
    }

    public final String g(Object obj) {
        if (obj == null) {
            Zi zi = C0121bj.b;
            StringWriter stringWriter = new StringWriter();
            try {
                h(zi, f(stringWriter));
                return stringWriter.toString();
            } catch (IOException e) {
                throw new C0078aj(e);
            }
        }
        Class cls = obj.getClass();
        StringWriter stringWriter2 = new StringWriter();
        try {
            i(obj, cls, f(stringWriter2));
            return stringWriter2.toString();
        } catch (IOException e2) {
            throw new C0078aj(e2);
        }
    }

    public final void h(Zi zi, C0370ij c0370ij) {
        boolean z = c0370ij.g;
        c0370ij.g = true;
        boolean z2 = c0370ij.h;
        c0370ij.h = this.i;
        boolean z3 = c0370ij.j;
        c0370ij.j = this.g;
        try {
            try {
                TypeAdapters.z.write(c0370ij, zi);
                c0370ij.g = z;
                c0370ij.h = z2;
                c0370ij.j = z3;
            } catch (IOException e) {
                throw new C0078aj(e);
            } catch (AssertionError e2) {
                AssertionError assertionError = new AssertionError("AssertionError (GSON 2.9.0): " + e2.getMessage());
                assertionError.initCause(e2);
                throw assertionError;
            }
        } catch (Throwable th) {
            c0370ij.g = z;
            c0370ij.h = z2;
            c0370ij.j = z3;
            throw th;
        }
    }

    public final void i(Object obj, Class cls, C0370ij c0370ij) {
        TypeAdapter typeAdapterD = d(TypeToken.get((Type) cls));
        boolean z = c0370ij.g;
        c0370ij.g = true;
        boolean z2 = c0370ij.h;
        c0370ij.h = this.i;
        boolean z3 = c0370ij.j;
        c0370ij.j = this.g;
        try {
            try {
                try {
                    typeAdapterD.write(c0370ij, obj);
                    c0370ij.g = z;
                    c0370ij.h = z2;
                    c0370ij.j = z3;
                } catch (IOException e) {
                    throw new C0078aj(e);
                }
            } catch (AssertionError e2) {
                AssertionError assertionError = new AssertionError("AssertionError (GSON 2.9.0): " + e2.getMessage());
                assertionError.initCause(e2);
                throw assertionError;
            }
        } catch (Throwable th) {
            c0370ij.g = z;
            c0370ij.h = z2;
            c0370ij.j = z3;
            throw th;
        }
    }

    public final String toString() {
        return "{serializeNulls:" + this.g + ",factories:" + this.e + ",instanceCreators:" + this.c + "}";
    }
}
