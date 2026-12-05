package defpackage;

import android.content.Context;
import android.content.Intent;
import android.hardware.camera2.CameraCaptureSession;
import android.os.Bundle;
import android.util.Size;
import android.view.Surface;
import androidx.appcompat.app.d;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import javax.microedition.media.CameraController;
import javax.microedition.shell.MicroActivity;
import javax.microedition.shell.ProxyDialog;
import org.acra.ReportField;
import org.acra.data.StringFormat;
import org.acra.scheduler.SenderSchedulerFactory;
import org.acra.sender.LegacySenderService;
import org.json.JSONException;
import org.microemu.cldc.socket.proxy.ProxyInfo;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class D6 implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ D6(Object obj, Object obj2, Object obj3, int i) {
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Yr c0936yb;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (this.b) {
            case 0:
                D1.a(((C0823v6.c) obj3).a, (CameraCaptureSession) obj2, (Surface) obj);
                return;
            case 1:
                ((CameraController) obj3).lambda$setUp$0((C0914xp) obj2, (MicroActivity) ((Context) obj));
                return;
            case 2:
                Wa wa = (Wa) obj3;
                Bi.e("this$0", wa);
                File file = wa.b;
                try {
                    C0101b c0101b = C0101b.a;
                    Ua ua = (Ua) wa.d.a();
                    ReportField reportField = ReportField.USER_COMMENT;
                    String str = (String) obj2;
                    if (str == null) {
                        str = "";
                    }
                    ua.i(reportField, str);
                    String str2 = (String) obj;
                    ua.i(ReportField.USER_EMAIL, str2 != null ? str2 : "");
                    Bi.e("file", file);
                    try {
                        C0505mb.P(file, StringFormat.JSON.toFormattedString(ua, C0830vd.b, "", "", false));
                        Context context = wa.a;
                        Bi.e("context", context);
                        Ja ja = wa.c;
                        Bi.e("config", ja);
                        ArrayList arrayListJ = ja.z.j(ja, SenderSchedulerFactory.class);
                        if (arrayListJ.isEmpty()) {
                            c0936yb = new C0936yb(context, ja);
                        } else {
                            Yr yrCreate = ((SenderSchedulerFactory) arrayListJ.get(0)).create(context, ja);
                            if (arrayListJ.size() > 1) {
                                C0101b.c.y(C0101b.b, "More than one SenderScheduler found. Will use only ".concat(yrCreate.getClass().getSimpleName()));
                            }
                            c0936yb = yrCreate;
                        }
                        if (file != null) {
                            File dir = context.getDir("ACRA-approved", 0);
                            Bi.d("context.getDir(APPROVED_…ME, Context.MODE_PRIVATE)", dir);
                            File file2 = new File(dir, file.getName());
                            if (!file.renameTo(file2)) {
                                C0101b.c.y(C0101b.b, "Could not rename approved report from " + file + " to " + file2);
                            }
                        }
                        c0936yb.a();
                        return;
                    } catch (JSONException e) {
                        throw e;
                    } catch (Exception e2) {
                        throw new JSONException(e2.getMessage());
                    }
                } catch (IOException e3) {
                    C0101b.c.z(C0101b.b, "User comment not added: ", e3);
                } catch (JSONException e4) {
                    C0101b.c.z(C0101b.b, "User comment not added: ", e4);
                }
                break;
            case 3:
                if (((Cb) obj3).j) {
                    ((Runnable) obj2).run();
                    return;
                } else {
                    ((Runnable) obj).run();
                    return;
                }
            case 4:
                int i = LegacySenderService.b;
                LegacySenderService legacySenderService = (LegacySenderService) obj3;
                Bi.e("this$0", legacySenderService);
                Intent intent = (Intent) obj;
                Bi.e("$intent", intent);
                C0698rp c0698rp = new C0698rp(legacySenderService, (Ja) obj2);
                Bundle extras = intent.getExtras();
                if (extras == null) {
                    extras = new Bundle();
                }
                c0698rp.c(false, extras);
                legacySenderService.stopSelf();
                return;
            case 5:
                ((ProxyDialog) obj3).lambda$testProxy$12((ProxyInfo) obj2, (d) obj);
                return;
            default:
                Ou.b bVar = ((Ou) obj3).f;
                bVar.a();
                Iu iu = (Iu) obj2;
                if (bVar.h) {
                    bVar.h = false;
                    iu.c();
                    iu.g.a(null);
                    return;
                }
                bVar.c = iu;
                bVar.e = (AbstractC0950yp.a) obj;
                Size size = iu.b;
                bVar.b = size;
                bVar.g = false;
                if (bVar.b()) {
                    return;
                }
                C0622pk.a("SurfaceViewImpl");
                Ou.this.e.getHolder().setFixedSize(size.getWidth(), size.getHeight());
                return;
        }
    }
}
