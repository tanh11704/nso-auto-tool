package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import defpackage.C0227ej;
import defpackage.C0370ij;
import defpackage.EnumC0169cw;
import defpackage.Hj;
import defpackage.InterfaceC0204dw;
import defpackage.Lw;
import defpackage.P5;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class ObjectTypeAdapter extends TypeAdapter<Object> {
    public static final Lw c = new AnonymousClass1(EnumC0169cw.b);
    public final Gson a;
    public final InterfaceC0204dw b;

    /* JADX INFO: renamed from: com.google.gson.internal.bind.ObjectTypeAdapter$1, reason: invalid class name */
    class AnonymousClass1 implements Lw {
        public final /* synthetic */ InterfaceC0204dw b;

        public AnonymousClass1(InterfaceC0204dw interfaceC0204dw) {
            this.b = interfaceC0204dw;
        }

        @Override // defpackage.Lw
        public final <T> TypeAdapter<T> a(Gson gson, TypeToken<T> typeToken) {
            if (typeToken.getRawType() == Object.class) {
                return new ObjectTypeAdapter(gson, this.b);
            }
            return null;
        }
    }

    public ObjectTypeAdapter(Gson gson, InterfaceC0204dw interfaceC0204dw) {
        this.a = gson;
        this.b = interfaceC0204dw;
    }

    public static Lw a(InterfaceC0204dw interfaceC0204dw) {
        return interfaceC0204dw == EnumC0169cw.b ? c : new AnonymousClass1(interfaceC0204dw);
    }

    @Override // com.google.gson.TypeAdapter
    public final Object read(C0227ej c0227ej) {
        int iS = P5.s(c0227ej.W());
        if (iS == 0) {
            ArrayList arrayList = new ArrayList();
            c0227ej.a();
            while (c0227ej.J()) {
                arrayList.add(read(c0227ej));
            }
            c0227ej.u();
            return arrayList;
        }
        if (iS == 2) {
            Hj hj = new Hj();
            c0227ej.o();
            while (c0227ej.J()) {
                hj.put(c0227ej.Q(), read(c0227ej));
            }
            c0227ej.v();
            return hj;
        }
        if (iS == 5) {
            return c0227ej.U();
        }
        if (iS == 6) {
            return this.b.a(c0227ej);
        }
        if (iS == 7) {
            return Boolean.valueOf(c0227ej.M());
        }
        if (iS != 8) {
            throw new IllegalStateException();
        }
        c0227ej.S();
        return null;
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(C0370ij c0370ij, Object obj) throws IOException {
        if (obj == null) {
            c0370ij.E();
            return;
        }
        Class<?> cls = obj.getClass();
        Gson gson = this.a;
        gson.getClass();
        TypeAdapter typeAdapterD = gson.d(TypeToken.get((Class) cls));
        if (!(typeAdapterD instanceof ObjectTypeAdapter)) {
            typeAdapterD.write(c0370ij, obj);
        } else {
            c0370ij.q();
            c0370ij.v();
        }
    }
}
