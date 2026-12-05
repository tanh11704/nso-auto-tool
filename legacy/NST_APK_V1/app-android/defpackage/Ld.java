package defpackage;

import android.content.Context;
import android.os.Handler;
import android.util.Log;
import android.widget.Toast;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.Executor;
import org.acra.ReportField;
import org.json.JSONObject;

/* JADX INFO: compiled from: ExecutorDelivery.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Ld implements InterfaceC0164cr {
    public final a a;

    /* JADX INFO: compiled from: ExecutorDelivery.java */
    public class a implements Executor {
        public final /* synthetic */ Handler b;

        public a(Handler handler) {
            this.b = handler;
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            this.b.post(runnable);
        }
    }

    /* JADX INFO: compiled from: ExecutorDelivery.java */
    public static class b implements Runnable {
        public final Oq b;
        public final C0129br c;
        public final Runnable d;

        public b(Oq oq, C0129br c0129br, RunnableC0427k5 runnableC0427k5) {
            this.b = oq;
            this.c = c0129br;
            this.d = runnableC0427k5;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C0129br.a aVar;
            Object objOpt;
            this.b.h();
            C0129br c0129br = this.c;
            Dy dy = c0129br.c;
            if (dy == null) {
                this.b.b(c0129br.a);
            } else {
                Oq oq = this.b;
                synchronized (oq.f) {
                    aVar = oq.g;
                }
                if (aVar != null) {
                    J1 j1 = (J1) aVar;
                    Ua ua = (Ua) j1.c;
                    Context context = (Context) j1.d;
                    Log.e("K1", "Response error", dy);
                    String strD = Yt.d(new StringBuilder(), X9.b, "/crash.txt");
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(strD);
                        try {
                            String strA = ua.a(ReportField.LOGCAT);
                            if (strA != null) {
                                fileOutputStream.write(strA.getBytes());
                            }
                            String strA2 = ua.a(ReportField.STACK_TRACE);
                            if (strA2 != null) {
                                fileOutputStream.write("\n====================Error==================\n".getBytes());
                                fileOutputStream.write(strA2.getBytes());
                            }
                            String strName = ReportField.CUSTOM_DATA.name();
                            Bi.e("key", strName);
                            JSONObject jSONObject = (JSONObject) ua.a.opt(strName);
                            if (jSONObject != null && (objOpt = jSONObject.opt("key_appcenter_attachment")) != null) {
                                fileOutputStream.write("\n==========application=info=============\n".getBytes());
                                fileOutputStream.write(((String) objOpt).getBytes());
                            }
                            fileOutputStream.close();
                            Toast.makeText(context, "Can't send report! Saved to file:\n" + strD, 1).show();
                            fileOutputStream.close();
                        } catch (Throwable th) {
                            try {
                                fileOutputStream.close();
                            } catch (Throwable th2) {
                                try {
                                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                                } catch (Exception unused) {
                                }
                            }
                            throw th;
                        }
                    } catch (IOException e) {
                        e.printStackTrace();
                        Toast.makeText(context, "Can't send report!", 1).show();
                    }
                }
            }
            if (this.c.d) {
                this.b.a("intermediate-response");
            } else {
                this.b.c("done");
            }
            Runnable runnable = this.d;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public Ld(Handler handler) {
        this.a = new a(handler);
    }

    public final void a(Oq oq, C0129br c0129br, RunnableC0427k5 runnableC0427k5) {
        synchronized (oq.f) {
            oq.k = true;
        }
        oq.a("post-response");
        this.a.execute(new b(oq, c0129br, runnableC0427k5));
    }
}
