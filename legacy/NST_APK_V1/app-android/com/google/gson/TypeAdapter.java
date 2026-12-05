package com.google.gson;

import defpackage.C0078aj;
import defpackage.C0227ej;
import defpackage.C0299gj;
import defpackage.C0335hj;
import defpackage.C0370ij;
import defpackage.Zi;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class TypeAdapter<T> {
    public final T fromJson(Reader reader) {
        return read(new C0227ej(reader));
    }

    public final T fromJsonTree(Zi zi) {
        try {
            return read(new C0299gj(zi));
        } catch (IOException e) {
            throw new C0078aj(e);
        }
    }

    public final TypeAdapter<T> nullSafe() {
        return new TypeAdapter<T>() { // from class: com.google.gson.TypeAdapter.1
            @Override // com.google.gson.TypeAdapter
            public final T read(C0227ej c0227ej) {
                if (c0227ej.W() != 9) {
                    return (T) TypeAdapter.this.read(c0227ej);
                }
                c0227ej.S();
                return null;
            }

            @Override // com.google.gson.TypeAdapter
            public final void write(C0370ij c0370ij, T t) throws IOException {
                if (t == null) {
                    c0370ij.E();
                } else {
                    TypeAdapter.this.write(c0370ij, t);
                }
            }
        };
    }

    public abstract T read(C0227ej c0227ej);

    public final void toJson(Writer writer, T t) {
        write(new C0370ij(writer), t);
    }

    public final Zi toJsonTree(T t) {
        try {
            C0335hj c0335hj = new C0335hj();
            write(c0335hj, t);
            return c0335hj.Q();
        } catch (IOException e) {
            throw new C0078aj(e);
        }
    }

    public abstract void write(C0370ij c0370ij, T t);

    public final T fromJson(String str) {
        return fromJson(new StringReader(str));
    }

    public final String toJson(T t) {
        StringWriter stringWriter = new StringWriter();
        try {
            toJson(stringWriter, t);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}
