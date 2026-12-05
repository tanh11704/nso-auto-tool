package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import defpackage.C0058a;
import defpackage.C0227ej;
import defpackage.C0370ij;
import defpackage.Lw;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class ArrayTypeAdapter<E> extends TypeAdapter<Object> {
    public static final Lw c = new Lw() { // from class: com.google.gson.internal.bind.ArrayTypeAdapter.1
        @Override // defpackage.Lw
        public final <T> TypeAdapter<T> a(Gson gson, TypeToken<T> typeToken) {
            Type type = typeToken.getType();
            boolean z = type instanceof GenericArrayType;
            if (!z && (!(type instanceof Class) || !((Class) type).isArray())) {
                return null;
            }
            Type genericComponentType = z ? ((GenericArrayType) type).getGenericComponentType() : ((Class) type).getComponentType();
            return new ArrayTypeAdapter(gson, gson.d(TypeToken.get(genericComponentType)), C0058a.f(genericComponentType));
        }
    };
    public final Class<E> a;
    public final TypeAdapter<E> b;

    public ArrayTypeAdapter(Gson gson, TypeAdapter<E> typeAdapter, Class<E> cls) {
        this.b = new TypeAdapterRuntimeTypeWrapper(gson, typeAdapter, cls);
        this.a = cls;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.gson.TypeAdapter
    public final Object read(C0227ej c0227ej) {
        if (c0227ej.W() == 9) {
            c0227ej.S();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        c0227ej.a();
        while (c0227ej.J()) {
            arrayList.add(((TypeAdapterRuntimeTypeWrapper) this.b).b.read(c0227ej));
        }
        c0227ej.u();
        int size = arrayList.size();
        Object objNewInstance = Array.newInstance((Class<?>) this.a, size);
        for (int i = 0; i < size; i++) {
            Array.set(objNewInstance, i, arrayList.get(i));
        }
        return objNewInstance;
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(C0370ij c0370ij, Object obj) throws IOException {
        if (obj == null) {
            c0370ij.E();
            return;
        }
        c0370ij.o();
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            this.b.write(c0370ij, (E) Array.get(obj, i));
        }
        c0370ij.u();
    }
}
