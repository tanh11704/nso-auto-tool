package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import defpackage.C0078aj;
import defpackage.C0227ej;
import defpackage.C0370ij;
import defpackage.EnumC0169cw;
import defpackage.InterfaceC0204dw;
import defpackage.Lw;
import defpackage.P5;
import java.io.IOException;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class NumberTypeAdapter extends TypeAdapter<Number> {
    public static final Lw b = a(EnumC0169cw.c);
    public final InterfaceC0204dw a;

    public NumberTypeAdapter(InterfaceC0204dw interfaceC0204dw) {
        this.a = interfaceC0204dw;
    }

    public static Lw a(InterfaceC0204dw interfaceC0204dw) {
        return new Lw() { // from class: com.google.gson.internal.bind.NumberTypeAdapter.1
            @Override // defpackage.Lw
            public final <T> TypeAdapter<T> a(Gson gson, TypeToken<T> typeToken) {
                if (typeToken.getRawType() == Number.class) {
                    return NumberTypeAdapter.this;
                }
                return null;
            }
        };
    }

    @Override // com.google.gson.TypeAdapter
    public final Number read(C0227ej c0227ej) {
        int iW = c0227ej.W();
        int iS = P5.s(iW);
        if (iS == 5 || iS == 6) {
            return this.a.a(c0227ej);
        }
        if (iS == 8) {
            c0227ej.S();
            return null;
        }
        throw new C0078aj("Expecting number, got: " + P5.t(iW) + "; at path " + c0227ej.D());
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(C0370ij c0370ij, Number number) throws IOException {
        c0370ij.M(number);
    }
}
