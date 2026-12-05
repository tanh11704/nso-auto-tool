package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import defpackage.AbstractC0713s4;
import defpackage.C0058a;
import defpackage.C0078aj;
import defpackage.C0121bj;
import defpackage.C0156cj;
import defpackage.C0192dj;
import defpackage.C0227ej;
import defpackage.C0370ij;
import defpackage.C0548ni;
import defpackage.C0791ua;
import defpackage.InterfaceC0804un;
import defpackage.Lw;
import defpackage.Xi;
import defpackage.Zi;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class MapTypeAdapterFactory implements Lw {
    public final C0791ua b;
    public final boolean c = false;

    public final class Adapter<K, V> extends TypeAdapter<Map<K, V>> {
        public final TypeAdapter<K> a;
        public final TypeAdapter<V> b;
        public final InterfaceC0804un<? extends Map<K, V>> c;

        public Adapter(Gson gson, Type type, TypeAdapter<K> typeAdapter, Type type2, TypeAdapter<V> typeAdapter2, InterfaceC0804un<? extends Map<K, V>> interfaceC0804un) {
            this.a = new TypeAdapterRuntimeTypeWrapper(gson, typeAdapter, type);
            this.b = new TypeAdapterRuntimeTypeWrapper(gson, typeAdapter2, type2);
            this.c = interfaceC0804un;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.gson.TypeAdapter
        public final Object read(C0227ej c0227ej) throws IOException {
            int iW = c0227ej.W();
            if (iW == 9) {
                c0227ej.S();
                return null;
            }
            Map<K, V> mapK = this.c.k();
            TypeAdapter<V> typeAdapter = this.b;
            TypeAdapter<K> typeAdapter2 = this.a;
            if (iW == 1) {
                c0227ej.a();
                while (c0227ej.J()) {
                    c0227ej.a();
                    Object obj = ((TypeAdapterRuntimeTypeWrapper) typeAdapter2).b.read(c0227ej);
                    if (mapK.put(obj, ((TypeAdapterRuntimeTypeWrapper) typeAdapter).b.read(c0227ej)) != null) {
                        throw new C0078aj("duplicate key: " + obj);
                    }
                    c0227ej.u();
                }
                c0227ej.u();
            } else {
                c0227ej.o();
                while (c0227ej.J()) {
                    AbstractC0713s4.b.o(c0227ej);
                    Object obj2 = ((TypeAdapterRuntimeTypeWrapper) typeAdapter2).b.read(c0227ej);
                    if (mapK.put(obj2, ((TypeAdapterRuntimeTypeWrapper) typeAdapter).b.read(c0227ej)) != null) {
                        throw new C0078aj("duplicate key: " + obj2);
                    }
                }
                c0227ej.v();
            }
            return mapK;
        }

        @Override // com.google.gson.TypeAdapter
        public final void write(C0370ij c0370ij, Object obj) throws IOException {
            String strD;
            Map map = (Map) obj;
            if (map == null) {
                c0370ij.E();
                return;
            }
            boolean z = MapTypeAdapterFactory.this.c;
            TypeAdapter<V> typeAdapter = this.b;
            if (!z) {
                c0370ij.q();
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    c0370ij.x(String.valueOf(entry.getKey()));
                    typeAdapter.write(c0370ij, entry.getValue());
                }
                c0370ij.v();
                return;
            }
            ArrayList arrayList = new ArrayList(map.size());
            ArrayList arrayList2 = new ArrayList(map.size());
            int i = 0;
            boolean z2 = false;
            for (Map.Entry<K, V> entry2 : map.entrySet()) {
                Zi jsonTree = this.a.toJsonTree(entry2.getKey());
                arrayList.add(jsonTree);
                arrayList2.add(entry2.getValue());
                jsonTree.getClass();
                z2 |= (jsonTree instanceof Xi) || (jsonTree instanceof C0156cj);
            }
            if (z2) {
                c0370ij.o();
                int size = arrayList.size();
                while (i < size) {
                    c0370ij.o();
                    TypeAdapters.z.write(c0370ij, (Zi) arrayList.get(i));
                    typeAdapter.write(c0370ij, (V) arrayList2.get(i));
                    c0370ij.u();
                    i++;
                }
                c0370ij.u();
                return;
            }
            c0370ij.q();
            int size2 = arrayList.size();
            while (i < size2) {
                Zi zi = (Zi) arrayList.get(i);
                zi.getClass();
                boolean z3 = zi instanceof C0192dj;
                if (z3) {
                    if (!z3) {
                        throw new IllegalStateException("Not a JSON Primitive: " + zi);
                    }
                    C0192dj c0192dj = (C0192dj) zi;
                    Serializable serializable = c0192dj.b;
                    if (serializable instanceof Number) {
                        strD = String.valueOf(c0192dj.c());
                    } else if (serializable instanceof Boolean) {
                        strD = Boolean.toString(c0192dj.b());
                    } else {
                        if (!(serializable instanceof String)) {
                            throw new AssertionError();
                        }
                        strD = c0192dj.d();
                    }
                } else {
                    if (!(zi instanceof C0121bj)) {
                        throw new AssertionError();
                    }
                    strD = "null";
                }
                c0370ij.x(strD);
                typeAdapter.write(c0370ij, (V) arrayList2.get(i));
                i++;
            }
            c0370ij.v();
        }
    }

    public MapTypeAdapterFactory(C0791ua c0791ua) {
        this.b = c0791ua;
    }

    @Override // defpackage.Lw
    public final <T> TypeAdapter<T> a(Gson gson, TypeToken<T> typeToken) {
        Type[] actualTypeArguments;
        Type type = typeToken.getType();
        if (!Map.class.isAssignableFrom(typeToken.getRawType())) {
            return null;
        }
        Class<?> clsF = C0058a.f(type);
        if (type == Properties.class) {
            actualTypeArguments = new Type[]{String.class, String.class};
        } else {
            if (type instanceof WildcardType) {
                type = ((WildcardType) type).getUpperBounds()[0];
            }
            C0548ni.i(Map.class.isAssignableFrom(clsF));
            Type typeG = C0058a.g(type, clsF, C0058a.e(type, clsF, Map.class), new HashMap());
            actualTypeArguments = typeG instanceof ParameterizedType ? ((ParameterizedType) typeG).getActualTypeArguments() : new Type[]{Object.class, Object.class};
        }
        Type type2 = actualTypeArguments[0];
        return new Adapter(gson, actualTypeArguments[0], (type2 == Boolean.TYPE || type2 == Boolean.class) ? TypeAdapters.c : gson.d(TypeToken.get(type2)), actualTypeArguments[1], gson.d(TypeToken.get(actualTypeArguments[1])), this.b.a(typeToken));
    }
}
