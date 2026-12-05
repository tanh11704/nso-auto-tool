package defpackage;

import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.util.logging.Logger;
import javax.microedition.amms.control.audioeffect.ReverbSourceControl;

/* JADX INFO: compiled from: PngReader.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Wo implements Closeable {
    public static final Logger j = Logger.getLogger(Wo.class.getName());
    public final Dh b;
    public final boolean c;
    public final N8 d;
    public final C0064a5 e;
    public final C0646q8 f;
    public int g;
    public Ih h;
    public final V1 i;

    public Wo(ByteArrayInputStream byteArrayInputStream) {
        int iA;
        this.g = -1;
        C0064a5 c0064a5 = new C0064a5(byteArrayInputStream);
        this.e = c0064a5;
        boolean z = true;
        c0064a5.g = true;
        N8 n8 = new N8();
        this.d = n8;
        int i = 36;
        while (true) {
            if (i <= 0) {
                iA = 36;
                break;
            }
            try {
                iA = c0064a5.a(n8, i);
                if (iA <= 0) {
                    break;
                } else {
                    i -= iA;
                }
            } catch (RuntimeException e) {
                this.e.close();
                this.d.close();
                throw e;
            }
        }
        if (iA != 36) {
            throw new C0090ap("Could not read first 36 bytes (PNG signature+IHDR chunk)");
        }
        N8 n9 = this.d;
        this.b = n9.n;
        if (n9.p == null) {
            z = false;
        }
        this.c = z;
        n9.y = 5024024L;
        n9.w = 901001001L;
        n9.x = 2024024L;
        n9.v.add("fdAT");
        this.d.v.add("fcTL");
        this.f = new C0646q8(7, this.d.r);
        this.i = new V1(7, new C0509mf());
        this.g = -1;
    }

    public final void a() {
        N8 n8;
        do {
            n8 = this.d;
            if (n8.q >= 4) {
                return;
            }
        } while (this.e.a(n8, ReverbSourceControl.DISCONNECT) > 0);
        throw new C0090ap("Premature ending reading first chunks");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            N8 n8 = this.d;
            if (n8 != null) {
                n8.close();
            }
        } catch (Exception e) {
            j.warning("error closing chunk sequence:" + e.getMessage());
        }
        C0064a5 c0064a5 = this.e;
        if (c0064a5 != null) {
            c0064a5.close();
        }
    }

    public final String toString() {
        return this.b.toString() + " interlaced=" + this.c;
    }
}
