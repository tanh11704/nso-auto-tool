package defpackage;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import androidx.activity.OnBackPressedDispatcher;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.io.IOException;
import java.util.LinkedHashSet;
import javax.microedition.lcdui.Alert;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Display;
import javax.microedition.location.LocationProviderImpl;
import javax.microedition.shell.MicroActivity;
import ru.playsoftware.j2meloader.GameBootActivity;
import ru.playsoftware.j2meloader.LauncherRouterActivity;
import ru.playsoftware.j2meloader.bubble.BubbleService;
import ru.playsoftware.j2meloader.bubble.a;
import ru.playsoftware.j2meloader.bubble.c;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class V4 implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ V4(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        int iU = 1;
        switch (this.b) {
            case 0:
                Q4.b((Activity) this.c);
                break;
            case 1:
                c cVar = (c) this.c;
                Context context = cVar.b;
                try {
                    iU = P5.u(R4.c(context).getString("pref_bubble_single_tap_action", P5.q(1)));
                    break;
                } catch (Exception unused) {
                }
                P5.e(context, iU);
                a aVar = (a) cVar.f;
                aVar.getClass();
                int i = BubbleService.m;
                aVar.a.d();
                break;
            case 2:
                F5 f5 = (F5) this.c;
                f5.h(f5.m.h);
                break;
            case 3:
                O5.b bVar = (O5.b) ((B7.c) this.c);
                if (O5.this.B == 2) {
                    O5.this.I(false);
                }
                break;
            case 4:
                ((Canvas) this.c).runTrailingFrame();
                break;
            case 5:
                for (Uu uu : (LinkedHashSet) this.c) {
                    uu.a().m(uu);
                }
                break;
            case 6:
                ((C0182d9) this.c).t(true);
                break;
            case 7:
                ((C0607p5.a) this.c).b(new Exception("Failed to snapshot: OpenGLRenderer not ready."));
                break;
            case 8:
                ((Au) this.c).close();
                break;
            case 9:
                ((Iu) this.c).c();
                break;
            case 10:
                Display.lambda$showAlert$0((Alert) this.c);
                break;
            case 11:
                Mc mc = (Mc) this.c;
                boolean zIsPopupShowing = mc.h.isPopupShowing();
                mc.t(zIsPopupShowing);
                mc.m = zIsPopupShowing;
                break;
            case 12:
                ((GameBootActivity) this.c).b.setText("Đang load game, không tải lung tung tránh keylog");
                break;
            case 13:
                LauncherRouterActivity launcherRouterActivity = (LauncherRouterActivity) this.c;
                if (!launcherRouterActivity.c) {
                    Log.w("NSTROUTER", ":midlet không trả lời trong 800ms, chưa kết luận");
                    if (launcherRouterActivity.isTaskRoot()) {
                        launcherRouterActivity.b();
                    } else {
                        launcherRouterActivity.a();
                    }
                    break;
                }
                break;
            case 14:
                ((LocationProviderImpl) this.c).lambda$new$0();
                break;
            case 15:
                ((MicroActivity) this.c).autoStartStickyTreo();
                break;
            case 16:
                ((OnBackPressedDispatcher) this.c).b();
                break;
            case 17:
                Jb.a(((Ep) this.c).e);
                break;
            case 18:
                SideSheetBehavior.c cVar2 = (SideSheetBehavior.c) this.c;
                cVar2.b = false;
                SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
                Ix ix = sideSheetBehavior.i;
                if (ix != null && ix.f()) {
                    cVar2.a(cVar2.a);
                } else if (sideSheetBehavior.h == 2) {
                    sideSheetBehavior.s(cVar2.a);
                }
                break;
            case 19:
                C0955yu c0955yu = (C0955yu) this.c;
                if (!c0955yu.n) {
                    c0955yu.c();
                }
                break;
            case 20:
                ((C0955yu.a) this.c).b();
                break;
            case 21:
                Du.c cVar3 = ((Du) this.c).c;
                if (cVar3 != null) {
                    for (C0955yu c0955yu2 : cVar3.values()) {
                        c0955yu2.getClass();
                        Pv.a();
                        c0955yu2.l.a();
                        Bu bu = c0955yu2.i;
                        if (bu != null) {
                            bu.a();
                            c0955yu2.i = null;
                        }
                        c0955yu2.n = true;
                    }
                }
                break;
            case 22:
                Zu.w((Zu) this.c);
                break;
            case 23:
                ((Toolbar) this.c).l();
                break;
            case 24:
                ((ViewOnLongClickListenerC0418jw) this.c).a();
                break;
            default:
                ((Fw) this.c).a(false);
                break;
        }
    }
}
