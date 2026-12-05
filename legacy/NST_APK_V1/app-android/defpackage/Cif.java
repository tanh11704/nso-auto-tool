package defpackage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import java.util.ArrayList;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.microemu.cldc.socket.proxy.ProxyDialer;

/* JADX INFO: renamed from: if, reason: invalid class name */
/* JADX INFO: compiled from: FontRequestWorker.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Cif {
    public static final C0873wk<String, Typeface> a = new C0873wk<>(16);
    public static final ThreadPoolExecutor b;
    public static final Object c;
    public static final Ms<String, ArrayList<InterfaceC0863wa<a>>> d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, ProxyDialer.DNS_RESOLVE_TIMEOUT_MS, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new Pq());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        b = threadPoolExecutor;
        c = new Object();
        d = new Ms<>();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0020 A[EDGE_INSN: B:10:0x0020->B:24:0x003d BREAK  A[LOOP:0: B:17:0x002d->B:23:0x003a]] */
    public static a a(String str, Context context, C0364ic c0364ic, int i) throws Throwable {
        C0873wk<String, Typeface> c0873wk = a;
        Typeface typefaceA = c0873wk.a(str);
        if (typefaceA != null) {
            return new a(typefaceA);
        }
        try {
            C0437kf c0437kfA = C0188df.a(context, c0364ic);
            int i2 = 1;
            C0473lf[] c0473lfArr = (C0473lf[]) c0437kfA.b;
            int i3 = c0437kfA.a;
            if (i3 != 0) {
                if (i3 != 1) {
                    i2 = -3;
                    break;
                }
                i2 = -2;
            } else if (c0473lfArr != null && c0473lfArr.length != 0) {
                i2 = 0;
                for (C0473lf c0473lf : c0473lfArr) {
                    int i4 = c0473lf.e;
                    if (i4 != 0) {
                        if (i4 >= 0) {
                            i2 = i4;
                            break;
                        }
                        i2 = -3;
                        break;
                    }
                }
            }
            if (i2 != 0) {
                return new a(i2);
            }
            Typeface typefaceB = Ow.a.b(context, c0473lfArr, i);
            if (typefaceB == null) {
                return new a(-3);
            }
            c0873wk.b(str, typefaceB);
            return new a(typefaceB);
        } catch (PackageManager.NameNotFoundException unused) {
            return new a(-1);
        }
    }

    /* JADX INFO: renamed from: if$a */
    /* JADX INFO: compiled from: FontRequestWorker.java */
    public static final class a {
        public final Typeface a;
        public final int b;

        public a(int i) {
            this.a = null;
            this.b = i;
        }

        @SuppressLint({"WrongConstant"})
        public a(Typeface typeface) {
            this.a = typeface;
            this.b = 0;
        }
    }
}
