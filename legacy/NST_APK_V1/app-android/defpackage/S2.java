package defpackage;

import android.R;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.RectF;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.appcompat.app.d;
import androidx.camera.core.c;
import androidx.preference.Preference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.microedition.pim.RepeatRule;
import ru.playsoftware.j2meloader.BuildConfig;
import ru.playsoftware.j2meloader.MainActivity;
import ru.playsoftware.j2meloader.config.ProfilesActivity;
import ru.playsoftware.j2meloader.settings.SettingsFragment;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class S2 implements InterfaceC0827va, C0607p5.c, Sl.c, L6, InterfaceC0784u3, Nh.a, C0269fp.a, O, Xs, J0, InterfaceC0654qg, Preference.e, It.a, Iu.e, Fy.b {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ S2(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    private final Object h(C0607p5.a aVar) {
        Eb eb = (Eb) this.c;
        synchronized (eb.a) {
            eb.d = aVar;
        }
        return "DeferrableSurface-termination(" + eb + ")";
    }

    @Override // Iu.e
    public void a(Iu.d dVar) {
        for (Map.Entry entry : ((Map) this.c).entrySet()) {
            int iB = dVar.b() - ((Du.d) entry.getKey()).d();
            if (((Du.d) entry.getKey()).c()) {
                iB = -iB;
            }
            RectF rectF = C0777tw.a;
            ((C0955yu) entry.getValue()).e(((iB % BuildConfig.GAME_SCREEN_HEIGHT) + BuildConfig.GAME_SCREEN_HEIGHT) % BuildConfig.GAME_SCREEN_HEIGHT, -1);
        }
    }

    @Override // defpackage.InterfaceC0827va
    public void accept(Object obj) {
        C0071ac c0071ac;
        switch (this.b) {
            case 0:
                ((Em) this.c).k((Throwable) obj);
                return;
            default:
                C0763ti c0763ti = (C0763ti) this.c;
                Throwable th = (Throwable) obj;
                c0763ti.getClass();
                th.printStackTrace();
                Be.d(c0763ti.s0.d);
                c0763ti.s0.b();
                if (c0763ti.t == null || !c0763ti.l) {
                    return;
                }
                c0763ti.j0();
                Throwable cause = th;
                while (true) {
                    if (cause != null) {
                        if (cause instanceof C0071ac) {
                            c0071ac = (C0071ac) cause;
                        } else if (cause != cause.getCause()) {
                            cause = cause.getCause();
                        }
                    }
                    c0071ac = null;
                }
                if (c0071ac != null) {
                    throw null;
                }
                Toast.makeText(c0763ti.W(), c0763ti.n(2131820732) + ": " + th.getMessage(), 1).show();
                c0763ti.f0(true, false);
                return;
        }
    }

    @Override // defpackage.InterfaceC0784u3
    public Xj apply(Object obj) {
        Object obj2 = this.c;
        switch (this.b) {
            case 5:
                W5.c cVar = (W5.c) obj2;
                cVar.getClass();
                if (!Boolean.TRUE.equals((Boolean) obj)) {
                    return Th.c.c;
                }
                long j = cVar.f;
                P5 p5 = new P5(9);
                Set<EnumC0679r6> set = W5.h;
                W5.e eVar = new W5.e(j, p5);
                cVar.c.h(eVar);
                return eVar.b;
            default:
                return ((C0770tp) obj2).d.h();
        }
    }

    @Override // defpackage.J0
    public void b(Object obj) {
        Object obj2 = this.c;
        int i = 0;
        switch (this.b) {
            case 15:
                MainActivity mainActivity = (MainActivity) obj2;
                mainActivity.f = false;
                if (!((Map) obj).containsValue(Boolean.FALSE)) {
                    if (mainActivity.j()) {
                        Sn.c(mainActivity);
                    }
                } else if (!(((C0107b5.a() || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", "android.permission.WRITE_EXTERNAL_STORAGE")) && Build.VERSION.SDK_INT >= 23) ? A0.d.c(mainActivity, "android.permission.WRITE_EXTERNAL_STORAGE") : false)) {
                    Toast.makeText(mainActivity, 2131820932, 0).show();
                    mainActivity.finish();
                } else {
                    d.a aVar = new d.a(mainActivity);
                    aVar.h(R.string.dialog_alert_title);
                    aVar.a.n = false;
                    aVar.c(2131820932);
                    aVar.d(2131821007, new DialogInterfaceOnClickListenerC0945yk(mainActivity, i));
                    aVar.f(2131820739, new DialogInterfaceOnClickListenerC0981zk(mainActivity, i));
                    aVar.j();
                }
                break;
            default:
                String str = (String) obj;
                ProfilesActivity profilesActivity = (ProfilesActivity) obj2;
                if (str == null) {
                    int i2 = ProfilesActivity.e;
                    profilesActivity.getClass();
                } else {
                    Kp kp = profilesActivity.b;
                    Ip ip = new Ip(str);
                    ArrayList<Ip> arrayList = kp.b;
                    if (!arrayList.contains(ip)) {
                        arrayList.add(ip);
                        Collections.sort(arrayList);
                        kp.notifyDataSetChanged();
                    }
                }
                break;
        }
    }

    @Override // androidx.preference.Preference.e
    public void c(Preference preference) {
        SettingsFragment settingsFragment = (SettingsFragment) this.c;
        settingsFragment.getClass();
        if (Be.i()) {
            settingsFragment.g0.a(null);
            return;
        }
        try {
            try {
                settingsFragment.e0(settingsFragment.h0("android.intent.action.VIEW"));
            } catch (ActivityNotFoundException unused) {
                try {
                    try {
                        Intent intent = new Intent("android.intent.action.MAIN");
                        intent.setClassName("com.google.android.documentsui", "com.android.documentsui.files.FilesActivity");
                        intent.setFlags(RepeatRule.DECEMBER);
                        settingsFragment.e0(intent);
                    } catch (ActivityNotFoundException unused2) {
                    }
                } catch (ActivityNotFoundException unused3) {
                    Intent intent2 = new Intent("android.intent.action.MAIN");
                    intent2.setClassName("com.android.documentsui", "com.android.documentsui.files.FilesActivity");
                    intent2.setFlags(RepeatRule.DECEMBER);
                    settingsFragment.e0(intent2);
                }
            }
        } catch (ActivityNotFoundException unused4) {
            settingsFragment.e0(settingsFragment.h0("android.provider.action.BROWSE"));
        }
    }

    @Override // defpackage.L6
    public Object d(CameraCharacteristics.Key key) {
        return ((K6) this.c).a(key);
    }

    @Override // defpackage.C0607p5.c
    public Object e(C0607p5.a aVar) {
        String str;
        switch (this.b) {
            case 1:
                C0930y5 c0930y5 = (C0930y5) this.c;
                c0930y5.getClass();
                c0930y5.d.execute(new N2(c0930y5, 1, aVar));
                return "clearCaptureRequestOptions";
            case 2:
                F5 f5 = (F5) this.c;
                f5.getClass();
                f5.c.execute(new N2(f5, 2, aVar));
                return "updateSessionConfigAsync";
            case 6:
                ((W5.e) this.c).a = aVar;
                return "waitFor3AResult";
            case 7:
                ((W5.f) this.c).a.j.a(aVar, true);
                return "TorchOn";
            case 9:
                C0216e8 c0216e8 = (C0216e8) this.c;
                synchronized (c0216e8.a) {
                    C0509mf.i("Release completer expected to be null", c0216e8.n == null);
                    c0216e8.n = aVar;
                    str = "Release[session=" + c0216e8 + "]";
                    break;
                }
                return str;
            case 11:
                return h(aVar);
            case 20:
                ((Sq) this.c).e = aVar;
                return "CaptureCompleteFuture";
            case 23:
                C0955yu.a aVar2 = (C0955yu.a) this.c;
                aVar2.n = aVar;
                return "SettableFuture hashCode: " + aVar2.hashCode();
            case 24:
                ((Bu) this.c).l = aVar;
                return "SurfaceOutputImpl close future complete";
            default:
                ((Dv) this.c).k.set(aVar);
                return "textureViewImpl_waitForNextFrame";
        }
    }

    @Override // Nh.a
    public void f(Nh nh) {
        switch (this.b) {
            case 8:
                C0110b8 c0110b8 = (C0110b8) this.c;
                c0110b8.getClass();
                try {
                    c cVarE = nh.e();
                    if (cVarE != null) {
                        c0110b8.b(cVarE);
                    } else {
                        c0110b8.d(new C0798uh("Failed to acquire latest image", null));
                    }
                    return;
                } catch (IllegalStateException e) {
                    c0110b8.d(new C0798uh("Failed to acquire latest image", e));
                    return;
                }
            default:
                androidx.camera.core.d dVar = (androidx.camera.core.d) this.c;
                synchronized (dVar.a) {
                    dVar.c++;
                    break;
                }
                dVar.m(nh);
                return;
        }
    }

    @Override // defpackage.Xs
    public void g(Ss.a aVar) {
        ((F2) this.c).c(aVar);
    }

    @Override // defpackage.InterfaceC0654qg
    /* JADX INFO: renamed from: apply */
    public Object mo0apply(Object obj) {
        Ep ep = (Ep) this.c;
        C0216e8 c0216e8 = ep.d;
        int i = ep.h;
        C0509mf.c("Invalid state state:".concat(Wn.k(i)), i == 2);
        List<Eb> listB = ep.g.b();
        ArrayList arrayList = new ArrayList();
        for (Eb eb : listB) {
            C0509mf.c("Surface must be SessionProcessorSurface", eb instanceof C0522ms);
            arrayList.add((C0522ms) eb);
        }
        new C0358i6(c0216e8, arrayList);
        ep.getClass();
        ep.a.h();
        ep.h = 3;
        C0414js c0414js = ep.f;
        if (c0414js != null) {
            ep.h(c0414js);
        }
        if (ep.i != null) {
            ep.e(ep.i);
            ep.i = null;
        }
        return null;
    }
}
