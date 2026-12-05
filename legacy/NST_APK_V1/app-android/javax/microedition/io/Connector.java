package javax.microedition.io;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import org.microemu.microedition.ImplFactory;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Connector {
    public static final int READ = 1;
    public static final int READ_WRITE = 3;
    public static final int WRITE = 2;

    private Connector() {
    }

    public static Connection open(String str) {
        return ImplFactory.getCGFImplementation(str).open(str);
    }

    public static DataInputStream openDataInputStream(String str) {
        return ImplFactory.getCGFImplementation(str).openDataInputStream(str);
    }

    public static DataOutputStream openDataOutputStream(String str) {
        return ImplFactory.getCGFImplementation(str).openDataOutputStream(str);
    }

    public static InputStream openInputStream(String str) {
        return ImplFactory.getCGFImplementation(str).openInputStream(str);
    }

    public static OutputStream openOutputStream(String str) {
        return ImplFactory.getCGFImplementation(str).openOutputStream(str);
    }

    public static Connection open(String str, int i) {
        return ImplFactory.getCGFImplementation(str).open(str, i);
    }

    public static Connection open(String str, int i, boolean z) {
        return ImplFactory.getCGFImplementation(str).open(str, i, z);
    }
}
