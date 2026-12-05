package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.view.Surface;
import android.widget.Toast;
import com.android.dx.cf.direct.ClassPathOpener;
import com.android.dx.command.dexer.Main;
import com.android.dx.util.AnnotatedOutput;
import com.android.dx.util.Hex;
import java.util.ArrayList;
import java.util.List;
import javax.microedition.shell.MicroActivity;
import javax.microedition.shell.MicroLoader;
import javax.microedition.util.ContextHolder;
import ru.playsoftware.j2meloader.bubble.BubbleService;
import ru.playsoftware.j2meloader.keepalive.TreoOnlineService;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class P5 implements C0129br.b, InterfaceC0224eg, W5.e.a, InterfaceC0654qg, C0519mp.c, ClassPathOpener.FileNameFilter {
    public static final /* synthetic */ int[] c = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12};
    public final /* synthetic */ int b;

    public /* synthetic */ P5(int i) {
        this.b = i;
    }

    public static CaptureResult c() {
        return c();
    }

    public static void d(InterfaceC0751t6 interfaceC0751t6, Pd.a aVar) {
        int i;
        String str;
        int iE = interfaceC0751t6.e();
        if (iE == 1) {
            return;
        }
        int iS = s(iE);
        if (iS == 1) {
            i = 32;
        } else if (iS == 2) {
            i = 0;
        } else {
            if (iS != 3) {
                if (iE == 1) {
                    str = "UNKNOWN";
                } else if (iE == 2) {
                    str = "NONE";
                } else if (iE != 3) {
                    str = iE != 4 ? "null" : "FIRED";
                } else {
                    str = "READY";
                }
                C0622pk.g("ExifData", "Unknown flash state: ".concat(str));
                return;
            }
            i = 1;
        }
        int i2 = i & 1;
        ArrayList arrayList = aVar.a;
        if (i2 == 1) {
            aVar.c("LightSource", String.valueOf(4), arrayList);
        }
        aVar.c("Flash", String.valueOf(i), arrayList);
    }

    public static final void e(Context context, int i) {
        Context applicationContext = context.getApplicationContext();
        int iS = s(i);
        try {
            if (iS == 0) {
                MicroActivity activity = ContextHolder.getActivity();
                if (activity == null || !activity.isVisible()) {
                    Intent intentA = C0800uj.a(applicationContext);
                    if (intentA == null) {
                        Toast.makeText(applicationContext.getApplicationContext(), 2131820678, 0).show();
                        return;
                    }
                    try {
                        applicationContext.getApplicationContext().startActivity(intentA);
                        return;
                    } catch (Exception unused) {
                        Toast.makeText(applicationContext.getApplicationContext(), 2131820679, 0).show();
                        return;
                    }
                }
                activity.moveTaskToBack(true);
            } else if (iS != 1) {
                if (iS == 2) {
                    Fw fwB = Fw.b();
                    fwB.getClass();
                    Fw.e(applicationContext, false);
                    fwB.g(applicationContext);
                    Toast.makeText(applicationContext, 2131821073, 0).show();
                    return;
                }
                if (iS != 3) {
                    if (iS != 4) {
                        return;
                    }
                    boolean z = !C0509mf.a;
                    C0509mf.a = z;
                    Toast.makeText(applicationContext, z ? 2131820710 : 2131820709, 0).show();
                    return;
                }
                applicationContext.startService(new Intent(applicationContext, (Class<?>) BubbleService.class).setAction("ru.playsoftware.j2meloader.bubble.HIDE"));
            } else {
                if (!Fw.b().c()) {
                    Toast.makeText(applicationContext, 2131820711, 0).show();
                    return;
                }
                Intent action = new Intent(applicationContext, (Class<?>) TreoOnlineService.class).setAction("ru.playsoftware.j2meloader.treo.CYCLE_MODE");
                if (Build.VERSION.SDK_INT >= 26) {
                    applicationContext.startForegroundService(action);
                } else {
                    applicationContext.startService(action);
                }
            }
        } catch (Exception unused2) {
        }
    }

    public static int f(int i) throws oz {
        int i2;
        for (int i3 : w(3)) {
            if (i3 == 1) {
                i2 = 0;
            } else if (i3 == 2) {
                i2 = 8;
            } else {
                if (i3 != 3) {
                    throw null;
                }
                i2 = 99;
            }
            if (i2 == i) {
                return i3;
            }
        }
        throw new oz("Unknown compression method", 0);
    }

    public static /* synthetic */ boolean g(int i, int i2) {
        if (i != 0) {
            return i == i2;
        }
        throw null;
    }

    public static /* synthetic */ int h(int i) {
        if (i == 1) {
            return 16;
        }
        if (i == 2) {
            return 24;
        }
        if (i == 3) {
            return 32;
        }
        throw null;
    }

    public static /* synthetic */ int i(int i) {
        if (i == 1) {
            return 8;
        }
        if (i == 2) {
            return 12;
        }
        if (i == 3) {
            return 16;
        }
        throw null;
    }

    public static String k(String str, ComponentCallbacksC0760tf componentCallbacksC0760tf, String str2) {
        return str + componentCallbacksC0760tf + str2;
    }

    public static String l(String str, String str2) {
        return str + str2;
    }

    public static String m(StringBuilder sb, int i, String str) {
        sb.append(i);
        sb.append(str);
        return sb.toString();
    }

    public static StringBuilder n(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        return sb;
    }

    public static void o(int i, StringBuilder sb, AnnotatedOutput annotatedOutput, int i2) {
        sb.append(Hex.u4(i));
        annotatedOutput.annotate(i2, sb.toString());
    }

    public static /* synthetic */ String q(int i) {
        switch (i) {
            case 1:
                return "OPEN_GAME";
            case 2:
                return "CYCLE_MODE";
            case 3:
                return "STOP_TREO";
            case 4:
                return "HIDE";
            case 5:
                return "TOGGLE_HEADLESS";
            case 6:
                return "NONE";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String r(int i) {
        switch (i) {
            case 1:
                return "NONE";
            case 2:
                return "LEFT";
            case 3:
                return "TOP";
            case 4:
                return "RIGHT";
            case 5:
                return "BOTTOM";
            case 6:
                return "BASELINE";
            case 7:
                return "CENTER";
            case 8:
                return "CENTER_X";
            case 9:
                return "CENTER_Y";
            default:
                throw null;
        }
    }

    public static /* synthetic */ int s(int i) {
        if (i != 0) {
            return i - 1;
        }
        throw null;
    }

    public static /* synthetic */ String t(int i) {
        switch (i) {
            case 1:
                return "BEGIN_ARRAY";
            case 2:
                return "END_ARRAY";
            case 3:
                return "BEGIN_OBJECT";
            case 4:
                return "END_OBJECT";
            case 5:
                return "NAME";
            case 6:
                return "STRING";
            case 7:
                return "NUMBER";
            case 8:
                return "BOOLEAN";
            case 9:
                return "NULL";
            case 10:
                return "END_DOCUMENT";
            default:
                return "null";
        }
    }

    public static /* synthetic */ int u(String str) {
        if (str == null) {
            throw new NullPointerException("Name is null");
        }
        if (str.equals("OPEN_GAME")) {
            return 1;
        }
        if (str.equals("CYCLE_MODE")) {
            return 2;
        }
        if (str.equals("STOP_TREO")) {
            return 3;
        }
        if (str.equals("HIDE")) {
            return 4;
        }
        if (str.equals("TOGGLE_HEADLESS")) {
            return 5;
        }
        if (str.equals("NONE")) {
            return 6;
        }
        throw new IllegalArgumentException("No enum constant ru.playsoftware.j2meloader.bubble.BubbleAction.".concat(str));
    }

    public static /* synthetic */ int v(String str) {
        if (str == null) {
            throw new NullPointerException("Name is null");
        }
        if (str.equals("CLASSIC")) {
            return 1;
        }
        if (str.equals("ROUND")) {
            return 2;
        }
        if (str.equals("NEON")) {
            return 3;
        }
        throw new IllegalArgumentException("No enum constant ru.playsoftware.j2meloader.bubble.BubbleStyle.".concat(str));
    }

    public static /* synthetic */ int[] w(int i) {
        int[] iArr = new int[i];
        System.arraycopy(c, 0, iArr, 0, i);
        return iArr;
    }

    @Override // W5.e.a
    public boolean a(TotalCaptureResult totalCaptureResult) {
        switch (this.b) {
            case 9:
                return W5.a(totalCaptureResult, false);
            default:
                return W5.a(totalCaptureResult, true);
        }
    }

    @Override // com.android.dx.cf.direct.ClassPathOpener.FileNameFilter
    public boolean accept(String str) {
        return Main.lambda$processAllFiles$0(str);
    }

    @Override // defpackage.InterfaceC0224eg, defpackage.InterfaceC0654qg
    /* JADX INFO: renamed from: apply */
    public Object mo0apply(Object obj) {
        switch (this.b) {
            case 5:
                return ((String) obj).toLowerCase();
            case 10:
                return Boolean.valueOf(((List) obj).contains(Boolean.TRUE));
            default:
                return MicroLoader.lambda$takeScreenshot$0((Bitmap) obj);
        }
    }

    @Override // defpackage.C0519mp.c
    public void b(Iu iu) {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(iu.b.getWidth(), iu.b.getHeight());
        surfaceTexture.detachFromGLContext();
        Surface surface = new Surface(surfaceTexture);
        iu.a(surface, C0505mb.p(), new E7(surface, 0, surfaceTexture));
    }
}
