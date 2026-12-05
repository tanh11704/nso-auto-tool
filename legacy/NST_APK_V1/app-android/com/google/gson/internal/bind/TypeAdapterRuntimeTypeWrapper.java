package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import defpackage.C0227ej;
import defpackage.C0370ij;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
final class TypeAdapterRuntimeTypeWrapper<T> extends TypeAdapter<T> {
    public final Gson a;
    public final TypeAdapter<T> b;
    public final Type c;

    public TypeAdapterRuntimeTypeWrapper(Gson gson, TypeAdapter<T> typeAdapter, Type type) {
        this.a = gson;
        this.b = typeAdapter;
        this.c = type;
    }

    @Override // com.google.gson.TypeAdapter
    public final T read(C0227ej c0227ej) {
        return this.b.read(c0227ej);
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(C0370ij c0370ij, T t) {
        Type type = this.c;
        Type type2 = (t == null || !(type == Object.class || (type instanceof TypeVariable) || (type instanceof Class))) ? type : t.getClass();
        TypeAdapter<T> typeAdapter = this.b;
        if (type2 != type) {
            TypeAdapter<T> typeAdapterD = this.a.d(TypeToken.get(type2));
            if (!(typeAdapterD instanceof ReflectiveTypeAdapterFactory.Adapter) || (typeAdapter instanceof ReflectiveTypeAdapterFactory.Adapter)) {
                typeAdapter = typeAdapterD;
            }
        }
        typeAdapter.write(c0370ij, t);
    }
}
