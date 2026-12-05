package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: renamed from: ht, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SnackbarManager.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0345ht {
    public static C0345ht b;
    public final Object a = new Object();

    /* JADX INFO: renamed from: ht$a */
    /* JADX INFO: compiled from: SnackbarManager.java */
    public class a implements Handler.Callback {
        public a() {
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            C0345ht c0345ht = C0345ht.this;
            b bVar = (b) message.obj;
            synchronized (c0345ht.a) {
                try {
                    if (bVar == null || bVar == null) {
                        bVar.getClass();
                        throw null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: ht$b */
    /* JADX INFO: compiled from: SnackbarManager.java */
    public static class b {
    }

    public C0345ht() {
        new Handler(Looper.getMainLooper(), new a());
    }

    public static C0345ht a() {
        if (b == null) {
            b = new C0345ht();
        }
        return b;
    }

    public final void b() {
        synchronized (this.a) {
        }
    }
}
