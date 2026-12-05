package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import defpackage.C0227ej;
import defpackage.C0370ij;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: ReflectiveTypeAdapterFactory.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class a extends ReflectiveTypeAdapterFactory.a {
    public final /* synthetic */ Field d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ TypeAdapter f;
    public final /* synthetic */ Gson g;
    public final /* synthetic */ TypeToken h;
    public final /* synthetic */ boolean i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String str, boolean z, boolean z2, Field field, boolean z3, TypeAdapter typeAdapter, Gson gson, TypeToken typeToken, boolean z4) {
        super(str, z, z2);
        this.d = field;
        this.e = z3;
        this.f = typeAdapter;
        this.g = gson;
        this.h = typeToken;
        this.i = z4;
    }

    @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.a
    public final void a(C0227ej c0227ej, Object obj) throws IllegalAccessException {
        Object obj2 = this.f.read(c0227ej);
        if (obj2 == null && this.i) {
            return;
        }
        this.d.set(obj, obj2);
    }

    @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.a
    public final void b(C0370ij c0370ij, Object obj) throws IllegalAccessException {
        Object obj2 = this.d.get(obj);
        boolean z = this.e;
        TypeAdapter typeAdapterRuntimeTypeWrapper = this.f;
        if (!z) {
            typeAdapterRuntimeTypeWrapper = new TypeAdapterRuntimeTypeWrapper(this.g, typeAdapterRuntimeTypeWrapper, this.h.getType());
        }
        typeAdapterRuntimeTypeWrapper.write(c0370ij, obj2);
    }

    @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.a
    public final boolean c(Object obj) {
        return this.b && this.d.get(obj) != obj;
    }
}
