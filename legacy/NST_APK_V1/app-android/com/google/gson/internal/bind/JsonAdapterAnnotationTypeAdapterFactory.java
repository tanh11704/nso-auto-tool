package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import defpackage.C0791ua;
import defpackage.InterfaceC0263fj;
import defpackage.Lw;
import defpackage.Wi;
import defpackage.Yi;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class JsonAdapterAnnotationTypeAdapterFactory implements Lw {
    public final C0791ua b;

    public JsonAdapterAnnotationTypeAdapterFactory(C0791ua c0791ua) {
        this.b = c0791ua;
    }

    public static TypeAdapter b(C0791ua c0791ua, Gson gson, TypeToken typeToken, Wi wi) {
        TypeAdapter treeTypeAdapter;
        Object objK = c0791ua.a(TypeToken.get((Class) wi.value())).k();
        if (objK instanceof TypeAdapter) {
            treeTypeAdapter = (TypeAdapter) objK;
        } else if (objK instanceof Lw) {
            treeTypeAdapter = ((Lw) objK).a(gson, typeToken);
        } else {
            boolean z = objK instanceof InterfaceC0263fj;
            if (!z && !(objK instanceof Yi)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + objK.getClass().getName() + " as a @JsonAdapter for " + typeToken.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            treeTypeAdapter = new TreeTypeAdapter(z ? (InterfaceC0263fj) objK : null, objK instanceof Yi ? (Yi) objK : null, gson, typeToken, null);
        }
        return (treeTypeAdapter == null || !wi.nullSafe()) ? treeTypeAdapter : treeTypeAdapter.nullSafe();
    }

    @Override // defpackage.Lw
    public final <T> TypeAdapter<T> a(Gson gson, TypeToken<T> typeToken) {
        Wi wi = (Wi) typeToken.getRawType().getAnnotation(Wi.class);
        if (wi == null) {
            return null;
        }
        return b(this.b, gson, typeToken, wi);
    }
}
