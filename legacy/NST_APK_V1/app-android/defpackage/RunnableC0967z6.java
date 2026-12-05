package defpackage;

import android.app.Application;
import android.content.Context;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: z6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class RunnableC0967z6 implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ RunnableC0967z6(Object obj, Object obj2, Object obj3, Object obj4, long j, int i) {
        this.b = i;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.g = obj4;
        this.c = j;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:34:0x0104  */
    /* JADX WARN: Code duplicated, block: B:35:0x0108  */
    /* JADX WARN: Code duplicated, block: B:36:0x0114  */
    /* JADX WARN: Code duplicated, block: B:38:0x0117  */
    /* JADX WARN: Code duplicated, block: B:43:0x011f  */
    /* JADX WARN: Code duplicated, block: B:44:0x012a  */
    /* JADX WARN: Code duplicated, block: B:46:0x012e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0132  */
    /* JADX WARN: Instruction removed from duplicated block: B:32:0x00d5, please report this as an issue */
    /* JADX WARN: Type inference failed for: r7v4, types: [H7, java.lang.Runnable] */
    @Override // java.lang.Runnable
    public final void run() {
        Handler handler;
        ?? r7;
        switch (this.b) {
            case 0:
                E1.a(((C0823v6.b) this.d).a, (CameraCaptureSession) this.e, (CaptureRequest) this.f, (Surface) this.g, this.c);
                return;
            default:
                final I7 i7 = (I7) this.d;
                Context context = (Context) this.e;
                final Executor executor = (Executor) this.f;
                final C0607p5.a aVar = (C0607p5.a) this.g;
                final long j = this.c;
                i7.getClass();
                try {
                    Application applicationB = Fa.b(context);
                    i7.i = applicationB;
                    if (applicationB == null) {
                        i7.i = Fa.a(context);
                    }
                    InterfaceC0429k7.a aVarL = i7.c.L();
                    if (aVarL == null) {
                        throw new C0226ei(new IllegalArgumentException("Invalid app configuration provided. Missing CameraFactory."));
                    }
                    P3 p3 = new P3(i7.d, i7.e);
                    C0932y7 c0932y7K = i7.c.K();
                    i7.f = aVarL.a(i7.i, p3, c0932y7K);
                    InterfaceC0215e7.a aVarM = i7.c.M();
                    if (aVarM == null) {
                        throw new C0226ei(new IllegalArgumentException("Invalid app configuration provided. Missing CameraDeviceSurfaceManager."));
                    }
                    i7.g = aVarM.a(i7.i, i7.f.a(), i7.f.c());
                    InterfaceC0563nx.c cVarN = i7.c.N();
                    if (cVarN == null) {
                        throw new C0226ei(new IllegalArgumentException("Invalid app configuration provided. Missing UseCaseConfigFactory."));
                    }
                    i7.h = cVarN.a(i7.i);
                    if (executor instanceof ExecutorC0393j7) {
                        ((ExecutorC0393j7) executor).a(i7.f);
                    }
                    i7.a.b(i7.f);
                    G7.a(i7.i, i7.a, c0932y7K);
                    i7.b();
                    aVar.a(null);
                    return;
                } catch (G7.a e) {
                    e = e;
                    if (SystemClock.elapsedRealtime() - j >= 2500) {
                        synchronized (i7.b) {
                            i7.k = 3;
                            break;
                        }
                        if (e instanceof G7.a) {
                            C0622pk.b("CameraX", "The device might underreport the amount of the cameras. Finish the initialize task since we are already reaching the maximum number of retries.");
                            aVar.a(null);
                            return;
                        } else if (e instanceof C0226ei) {
                            aVar.b(e);
                            return;
                        } else {
                            aVar.b(new C0226ei(e));
                            return;
                        }
                    }
                    C0622pk.h("CameraX", "Retry init. Start time " + j + " current time " + SystemClock.elapsedRealtime(), e);
                    handler = i7.e;
                    r7 = new Runnable() { // from class: H7
                        @Override // java.lang.Runnable
                        public final void run() {
                            I7 i8 = i7;
                            Context context2 = i8.i;
                            Executor executor2 = executor;
                            executor2.execute(new RunnableC0967z6(i8, context2, executor2, aVar, j, 1));
                        }
                    };
                    if (Build.VERSION.SDK_INT >= 28) {
                        Fg.a.b(handler, r7);
                        return;
                    }
                    Message messageObtain = Message.obtain(handler, (Runnable) r7);
                    messageObtain.obj = "retry_token";
                    handler.sendMessageDelayed(messageObtain, 500L);
                    return;
                } catch (C0226ei e2) {
                    e = e2;
                    if (SystemClock.elapsedRealtime() - j >= 2500) {
                        synchronized (i7.b) {
                            i7.k = 3;
                            if (e instanceof G7.a) {
                                C0622pk.b("CameraX", "The device might underreport the amount of the cameras. Finish the initialize task since we are already reaching the maximum number of retries.");
                                aVar.a(null);
                                return;
                            } else if (e instanceof C0226ei) {
                                aVar.b(e);
                                return;
                            } else {
                                aVar.b(new C0226ei(e));
                                return;
                            }
                        }
                    }
                    C0622pk.h("CameraX", "Retry init. Start time " + j + " current time " + SystemClock.elapsedRealtime(), e);
                    handler = i7.e;
                    r7 = new Runnable() { // from class: H7
                        @Override // java.lang.Runnable
                        public final void run() {
                            I7 i8 = i7;
                            Context context2 = i8.i;
                            Executor executor2 = executor;
                            executor2.execute(new RunnableC0967z6(i8, context2, executor2, aVar, j, 1));
                        }
                    };
                    if (Build.VERSION.SDK_INT >= 28) {
                        Fg.a.b(handler, r7);
                        return;
                    }
                    Message messageObtain2 = Message.obtain(handler, (Runnable) r7);
                    messageObtain2.obj = "retry_token";
                    handler.sendMessageDelayed(messageObtain2, 500L);
                    return;
                } catch (RuntimeException e3) {
                    e = e3;
                    if (SystemClock.elapsedRealtime() - j >= 2500) {
                        synchronized (i7.b) {
                            i7.k = 3;
                            if (e instanceof G7.a) {
                                C0622pk.b("CameraX", "The device might underreport the amount of the cameras. Finish the initialize task since we are already reaching the maximum number of retries.");
                                aVar.a(null);
                                return;
                            } else if (e instanceof C0226ei) {
                                aVar.b(e);
                                return;
                            } else {
                                aVar.b(new C0226ei(e));
                                return;
                            }
                        }
                    }
                    C0622pk.h("CameraX", "Retry init. Start time " + j + " current time " + SystemClock.elapsedRealtime(), e);
                    handler = i7.e;
                    r7 = new Runnable() { // from class: H7
                        @Override // java.lang.Runnable
                        public final void run() {
                            I7 i8 = i7;
                            Context context2 = i8.i;
                            Executor executor2 = executor;
                            executor2.execute(new RunnableC0967z6(i8, context2, executor2, aVar, j, 1));
                        }
                    };
                    if (Build.VERSION.SDK_INT >= 28) {
                        Fg.a.b(handler, r7);
                        return;
                    }
                    Message messageObtain3 = Message.obtain(handler, (Runnable) r7);
                    messageObtain3.obj = "retry_token";
                    handler.sendMessageDelayed(messageObtain3, 500L);
                    return;
                }
        }
    }
}
