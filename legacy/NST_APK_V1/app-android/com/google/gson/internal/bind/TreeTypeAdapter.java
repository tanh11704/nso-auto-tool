package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import defpackage.C0078aj;
import defpackage.C0121bj;
import defpackage.C0227ej;
import defpackage.C0370ij;
import defpackage.C0548ni;
import defpackage.Fk;
import defpackage.InterfaceC0263fj;
import defpackage.Lw;
import defpackage.Yi;
import java.io.EOFException;
import java.io.IOException;
import ru.playsoftware.j2meloader.util.SparseIntArrayAdapter;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class TreeTypeAdapter<T> extends TypeAdapter<T> {
    public final InterfaceC0263fj<T> a;
    public final Yi<T> b;
    public final Gson c;
    public final TypeToken<T> d;
    public final Lw e;
    public volatile TypeAdapter<T> f;

    public static final class SingleTypeFactory implements Lw {
        public final TypeToken<?> b;
        public final boolean c;
        public final Class<?> d;
        public final InterfaceC0263fj<?> e;
        public final Yi<?> f;

        /* JADX WARN: Multi-variable type inference failed */
        public SingleTypeFactory(SparseIntArrayAdapter sparseIntArrayAdapter, TypeToken typeToken, boolean z) {
            InterfaceC0263fj<?> interfaceC0263fj = sparseIntArrayAdapter instanceof InterfaceC0263fj ? (InterfaceC0263fj) sparseIntArrayAdapter : null;
            this.e = interfaceC0263fj;
            Yi<?> yi = sparseIntArrayAdapter instanceof Yi ? (Yi) sparseIntArrayAdapter : null;
            this.f = yi;
            C0548ni.i((interfaceC0263fj == null && yi == null) ? false : true);
            this.b = typeToken;
            this.c = z;
            this.d = null;
        }

        @Override // defpackage.Lw
        public final <T> TypeAdapter<T> a(Gson gson, TypeToken<T> typeToken) {
            boolean zIsAssignableFrom;
            TypeToken<?> typeToken2 = this.b;
            if (typeToken2 != null) {
                zIsAssignableFrom = typeToken2.equals(typeToken) || (this.c && typeToken2.getType() == typeToken.getRawType());
            } else {
                zIsAssignableFrom = this.d.isAssignableFrom(typeToken.getRawType());
            }
            if (zIsAssignableFrom) {
                return new TreeTypeAdapter(this.e, this.f, gson, typeToken, this);
            }
            return null;
        }
    }

    public final class a {
    }

    public TreeTypeAdapter(InterfaceC0263fj<T> interfaceC0263fj, Yi<T> yi, Gson gson, TypeToken<T> typeToken, Lw lw) {
        this.a = interfaceC0263fj;
        this.b = yi;
        this.c = gson;
        this.d = typeToken;
        this.e = lw;
    }

    public static Lw a(TypeToken typeToken, SparseIntArrayAdapter sparseIntArrayAdapter) {
        return new SingleTypeFactory(sparseIntArrayAdapter, typeToken, typeToken.getType() == typeToken.getRawType());
    }

    @Override // com.google.gson.TypeAdapter
    public final T read(C0227ej c0227ej) {
        boolean z;
        Object objA;
        Yi<T> yi = this.b;
        if (yi == null) {
            TypeAdapter<T> typeAdapterE = this.f;
            if (typeAdapterE == null) {
                typeAdapterE = this.c.e(this.e, this.d);
                this.f = typeAdapterE;
            }
            return typeAdapterE.read(c0227ej);
        }
        try {
            try {
                c0227ej.W();
                z = false;
                try {
                    ((TypeAdapters.AnonymousClass28) TypeAdapters.z).getClass();
                    objA = TypeAdapters.AnonymousClass28.a(c0227ej);
                } catch (EOFException e) {
                    e = e;
                    if (!z) {
                        throw new C0078aj(e);
                    }
                    objA = C0121bj.b;
                }
            } catch (EOFException e2) {
                e = e2;
                z = true;
            }
            objA.getClass();
            if (objA instanceof C0121bj) {
                return null;
            }
            this.d.getType();
            return (T) yi.a();
        } catch (Fk e3) {
            throw new C0078aj(e3);
        } catch (IOException e4) {
            throw new C0078aj(e4);
        } catch (NumberFormatException e5) {
            throw new C0078aj(e5);
        }
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(C0370ij c0370ij, T t) throws IOException {
        InterfaceC0263fj<T> interfaceC0263fj = this.a;
        if (interfaceC0263fj == null) {
            TypeAdapter<T> typeAdapterE = this.f;
            if (typeAdapterE == null) {
                typeAdapterE = this.c.e(this.e, this.d);
                this.f = typeAdapterE;
            }
            typeAdapterE.write(c0370ij, t);
            return;
        }
        if (t == null) {
            c0370ij.E();
            return;
        }
        this.d.getType();
        TypeAdapters.z.write(c0370ij, interfaceC0263fj.a());
    }
}
