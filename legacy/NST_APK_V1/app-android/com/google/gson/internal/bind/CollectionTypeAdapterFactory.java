package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import defpackage.C0058a;
import defpackage.C0227ej;
import defpackage.C0370ij;
import defpackage.C0548ni;
import defpackage.C0791ua;
import defpackage.InterfaceC0804un;
import defpackage.Lw;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class CollectionTypeAdapterFactory implements Lw {
    public final C0791ua b;

    public static final class Adapter<E> extends TypeAdapter<Collection<E>> {
        public final TypeAdapter<E> a;
        public final InterfaceC0804un<? extends Collection<E>> b;

        public Adapter(Gson gson, Type type, TypeAdapter<E> typeAdapter, InterfaceC0804un<? extends Collection<E>> interfaceC0804un) {
            this.a = new TypeAdapterRuntimeTypeWrapper(gson, typeAdapter, type);
            this.b = interfaceC0804un;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.gson.TypeAdapter
        public final Object read(C0227ej c0227ej) {
            if (c0227ej.W() == 9) {
                c0227ej.S();
                return null;
            }
            Collection<E> collectionK = this.b.k();
            c0227ej.a();
            while (c0227ej.J()) {
                collectionK.add(((TypeAdapterRuntimeTypeWrapper) this.a).b.read(c0227ej));
            }
            c0227ej.u();
            return collectionK;
        }

        @Override // com.google.gson.TypeAdapter
        public final void write(C0370ij c0370ij, Object obj) throws IOException {
            Collection collection = (Collection) obj;
            if (collection == null) {
                c0370ij.E();
                return;
            }
            c0370ij.o();
            Iterator<E> it = collection.iterator();
            while (it.hasNext()) {
                this.a.write(c0370ij, it.next());
            }
            c0370ij.u();
        }
    }

    public CollectionTypeAdapterFactory(C0791ua c0791ua) {
        this.b = c0791ua;
    }

    @Override // defpackage.Lw
    public final <T> TypeAdapter<T> a(Gson gson, TypeToken<T> typeToken) {
        Type type = typeToken.getType();
        Class<? super T> rawType = typeToken.getRawType();
        if (!Collection.class.isAssignableFrom(rawType)) {
            return null;
        }
        if (type instanceof WildcardType) {
            type = ((WildcardType) type).getUpperBounds()[0];
        }
        C0548ni.i(Collection.class.isAssignableFrom(rawType));
        Type typeG = C0058a.g(type, rawType, C0058a.e(type, rawType, Collection.class), new HashMap());
        if (typeG instanceof WildcardType) {
            typeG = ((WildcardType) typeG).getUpperBounds()[0];
        }
        Type type2 = typeG instanceof ParameterizedType ? ((ParameterizedType) typeG).getActualTypeArguments()[0] : Object.class;
        return new Adapter(gson, type2, gson.d(TypeToken.get(type2)), this.b.a(typeToken));
    }
}
