package com.google.gson.internal;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import defpackage.C0227ej;
import defpackage.C0370ij;
import defpackage.Id;
import defpackage.InterfaceC0419jx;
import defpackage.Lw;
import defpackage.Os;
import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Excluder implements Lw, Cloneable {
    public static final Excluder g = new Excluder();
    public final double b = -1.0d;
    public final int c = 136;
    public final boolean d = true;
    public final List<Id> e = Collections.emptyList();
    public final List<Id> f = Collections.emptyList();

    public static boolean d(Class cls) {
        return !Enum.class.isAssignableFrom(cls) && (cls.getModifiers() & 8) == 0 && (cls.isAnonymousClass() || cls.isLocalClass());
    }

    @Override // defpackage.Lw
    public final <T> TypeAdapter<T> a(final Gson gson, final TypeToken<T> typeToken) {
        Class<? super T> rawType = typeToken.getRawType();
        boolean zB = b(rawType);
        final boolean z = zB || c(rawType, true);
        final boolean z2 = zB || c(rawType, false);
        if (z || z2) {
            return new TypeAdapter<T>() { // from class: com.google.gson.internal.Excluder.1
                public TypeAdapter<T> a;

                @Override // com.google.gson.TypeAdapter
                public final T read(C0227ej c0227ej) throws IOException {
                    if (z2) {
                        c0227ej.b0();
                        return null;
                    }
                    TypeAdapter<T> typeAdapterE = this.a;
                    if (typeAdapterE == null) {
                        typeAdapterE = gson.e(Excluder.this, typeToken);
                        this.a = typeAdapterE;
                    }
                    return typeAdapterE.read(c0227ej);
                }

                @Override // com.google.gson.TypeAdapter
                public final void write(C0370ij c0370ij, T t) throws IOException {
                    if (z) {
                        c0370ij.E();
                        return;
                    }
                    TypeAdapter<T> typeAdapterE = this.a;
                    if (typeAdapterE == null) {
                        typeAdapterE = gson.e(Excluder.this, typeToken);
                        this.a = typeAdapterE;
                    }
                    typeAdapterE.write(c0370ij, t);
                }
            };
        }
        return null;
    }

    public final boolean b(Class<?> cls) {
        if (this.b != -1.0d) {
            Os os = (Os) cls.getAnnotation(Os.class);
            InterfaceC0419jx interfaceC0419jx = (InterfaceC0419jx) cls.getAnnotation(InterfaceC0419jx.class);
            double d = this.b;
            if ((os != null && os.value() > d) || (interfaceC0419jx != null && interfaceC0419jx.value() <= d)) {
                return true;
            }
        }
        return (!this.d && cls.isMemberClass() && (cls.getModifiers() & 8) == 0) || d(cls);
    }

    public final boolean c(Class<?> cls, boolean z) {
        Iterator<Id> it = (z ? this.e : this.f).iterator();
        while (it.hasNext()) {
            if (it.next().a()) {
                return true;
            }
        }
        return false;
    }

    public final Object clone() {
        try {
            return (Excluder) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }
}
