package defpackage;

import com.google.gson.internal.bind.TypeAdapters;
import java.io.IOException;
import java.io.StringWriter;

/* JADX INFO: compiled from: JsonElement.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class Zi {
    public final String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            C0370ij c0370ij = new C0370ij(stringWriter);
            c0370ij.g = true;
            TypeAdapters.z.write(c0370ij, this);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}
