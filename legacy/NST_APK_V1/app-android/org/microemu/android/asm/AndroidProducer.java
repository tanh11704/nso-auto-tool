package org.microemu.android.asm;

import defpackage.C0068a9;
import defpackage.C0964z3;
import defpackage.W8;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class AndroidProducer {
    public static byte[] instrument(byte[] bArr, String str) {
        int length = bArr.length;
        W8 w8 = new W8(bArr, true);
        if (!w8.o(w8.a + 2, new char[w8.g]).equals(str.substring(0, str.length() - 6))) {
            throw new IllegalArgumentException("Class name does not match path");
        }
        C0068a9 c0068a9 = new C0068a9();
        w8.a(new AndroidClassVisitor(c0068a9), new C0964z3[0], 2);
        return c0068a9.b();
    }
}
