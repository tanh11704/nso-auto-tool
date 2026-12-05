package defpackage;

import android.app.job.JobParameters;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.os.PersistableBundle;
import android.view.Surface;
import androidx.appcompat.app.d;
import java.util.ArrayList;
import java.util.Arrays;
import javax.microedition.media.BasePlayer;
import javax.microedition.media.PlayerListener;
import javax.microedition.shell.ProxyDialog;
import org.acra.collector.Collector;
import org.acra.sender.JobSenderService;
import org.microemu.cldc.socket.proxy.ProxyInfo;

/* JADX INFO: renamed from: u4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class RunnableC0785u4 implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ RunnableC0785u4(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (this.b) {
            case 0:
                ((BasePlayer) obj4).lambda$postEvent$0((PlayerListener) obj3, (String) obj2, obj);
                break;
            case 1:
                O5 o5 = (O5) obj4;
                C0216e8 c0216e8 = (C0216e8) obj3;
                o5.q.remove(c0216e8);
                Xj xjA = o5.A(c0216e8);
                Eb eb = (Eb) obj2;
                eb.a();
                new Qj(new ArrayList(Arrays.asList(xjA, C0797ug.d(eb.e))), false, C0505mb.p()).a((Runnable) obj, C0505mb.p());
                break;
            case 2:
                ((C0823v6.b) obj4).a.onCaptureCompleted((CameraCaptureSession) obj3, (CaptureRequest) obj2, (TotalCaptureResult) obj);
                break;
            case 3:
                Collector collector = (Collector) obj4;
                Bi.e("$collector", collector);
                Va va = (Va) obj3;
                Bi.e("this$0", va);
                Eq eq = (Eq) obj2;
                Bi.e("$builder", eq);
                Ua ua = (Ua) obj;
                Bi.e("$crashReportData", ua);
                try {
                    C0101b c0101b = C0101b.a;
                    collector.collect(va.a, va.b, eq, ua);
                } catch (C0754t9 e) {
                    C0101b.c.z(C0101b.b, "", e);
                    return;
                } catch (Throwable th) {
                    C0101b.c.z(C0101b.b, "Error in collector ".concat(collector.getClass().getSimpleName()), th);
                    return;
                }
                break;
            case 4:
                JobSenderService.a((JobSenderService) obj4, (Ja) obj3, (PersistableBundle) obj2, (JobParameters) obj);
                break;
            case 5:
                ((ProxyDialog) obj4).lambda$testProxy$11((d) obj3, (String) obj2, (ProxyInfo) obj);
                break;
            default:
                Dv dv = (Dv) obj4;
                dv.getClass();
                C0622pk.a("TextureViewImpl");
                AbstractC0950yp.a aVar = dv.l;
                if (aVar != null) {
                    ((C0181d8) aVar).a();
                    dv.l = null;
                }
                ((Surface) obj3).release();
                if (dv.g == ((Xj) obj2)) {
                    dv.g = null;
                }
                if (dv.h == ((Iu) obj)) {
                    dv.h = null;
                }
                break;
        }
    }
}
