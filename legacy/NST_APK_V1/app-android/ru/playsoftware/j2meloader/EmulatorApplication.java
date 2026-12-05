package ru.playsoftware.j2meloader;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.os.Handler;
import android.preference.PreferenceManager;
import androidx.preference.e;
import defpackage.Bi;
import defpackage.Bl;
import defpackage.C0101b;
import defpackage.C0185dc;
import defpackage.C0220ec;
import defpackage.C0548ni;
import defpackage.C0641q3;
import defpackage.C0684rb;
import defpackage.C0814ux;
import defpackage.Cd;
import defpackage.I3;
import defpackage.InterfaceC0254fa;
import defpackage.InterfaceC0513mj;
import defpackage.Ja;
import defpackage.Ka;
import defpackage.T1;
import defpackage.Wt;
import defpackage.Xt;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Proxy;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.microedition.pim.RepeatRule;
import javax.microedition.shell.SlotRegistry;
import javax.microedition.util.ContextHolder;
import org.acra.ErrorReporter;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class EmulatorApplication extends Application {
    public static final String[] b = {"78EF7758720A9902F731ED706F72C669C39B765C", "289F84A32207DF89BE749481ED4BD07E15FC268F", "FA8AA497194847D5715BAA62C6344D75A936EBA6"};

    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        boolean z;
        SharedPreferences defaultSharedPreferences;
        boolean z2;
        boolean z3;
        super.attachBaseContext(context);
        ContextHolder.setApplication(this);
        Ka ka = new Ka();
        InterfaceC0513mj<Object>[] interfaceC0513mjArr = Ka.D;
        ka.p.c(interfaceC0513mjArr[14], BuildConfig.class);
        Boolean bool = Boolean.FALSE;
        ka.A.c(interfaceC0513mjArr[25], bool);
        ka.m.c(interfaceC0513mjArr[11], bool);
        C0220ec c0220ec = new C0220ec();
        String string = getString(2131820723);
        InterfaceC0513mj<Object>[] interfaceC0513mjArr2 = C0220ec.l;
        InterfaceC0513mj<Object> interfaceC0513mj = interfaceC0513mjArr2[8];
        C0220ec.j jVar = c0220ec.j;
        jVar.c(interfaceC0513mj, string);
        String string2 = getString(2131820722);
        InterfaceC0513mj<Object> interfaceC0513mj2 = interfaceC0513mjArr2[7];
        C0220ec.i iVar = c0220ec.i;
        iVar.c(interfaceC0513mj2, string2);
        String string3 = getString(2131821004);
        InterfaceC0513mj<Object> interfaceC0513mj3 = interfaceC0513mjArr2[2];
        C0220ec.d dVar = c0220ec.d;
        dVar.c(interfaceC0513mj3, string3);
        InterfaceC0513mj<Object> interfaceC0513mj4 = interfaceC0513mjArr2[9];
        C0220ec.a aVar = c0220ec.k;
        aVar.c(interfaceC0513mj4, 2131886650);
        Boolean bool2 = Boolean.TRUE;
        InterfaceC0513mj<Object> interfaceC0513mj5 = interfaceC0513mjArr2[0];
        C0220ec.b bVar = c0220ec.b;
        bVar.c(interfaceC0513mj5, bool2);
        InterfaceC0513mj<Object> interfaceC0513mj6 = interfaceC0513mjArr2[1];
        C0220ec.c cVar = c0220ec.c;
        if (((Class) cVar.b(interfaceC0513mj6)) == null && ((String) iVar.b(interfaceC0513mjArr2[7])) == null) {
            throw new IllegalStateException("One of reportDialogClass, text must be assigned.".toString());
        }
        Class cls = Integer.TYPE;
        Constructor constructor = C0185dc.class.getConstructor(Boolean.TYPE, Class.class, String.class, String.class, String.class, String.class, cls, String.class, String.class, Integer.class, cls, C0684rb.class);
        Boolean bool3 = (Boolean) bVar.b(interfaceC0513mjArr2[0]);
        Boolean boolValueOf = Boolean.valueOf(bool3 != null ? bool3.booleanValue() : false);
        Class cls2 = (Class) cVar.b(interfaceC0513mjArr2[1]);
        String str = (String) dVar.b(interfaceC0513mjArr2[2]);
        String str2 = (String) c0220ec.e.b(interfaceC0513mjArr2[3]);
        String str3 = (String) c0220ec.f.b(interfaceC0513mjArr2[4]);
        String str4 = (String) c0220ec.g.b(interfaceC0513mjArr2[5]);
        Integer num = (Integer) c0220ec.h.b(interfaceC0513mjArr2[6]);
        Object objNewInstance = constructor.newInstance(boolValueOf, cls2, str, str2, str3, str4, Integer.valueOf(num != null ? num.intValue() : 0), (String) iVar.b(interfaceC0513mjArr2[7]), (String) jVar.b(interfaceC0513mjArr2[8]), (Integer) aVar.b(interfaceC0513mjArr2[9]), Integer.valueOf(c0220ec.a), null);
        Bi.d("DialogConfiguration::cla… _defaultsBitFlags, null)", objNewInstance);
        ka.C.c(interfaceC0513mjArr[27], C0641q3.E(new InterfaceC0254fa[]{(C0185dc) objNewInstance}));
        C0101b c0101b = C0101b.a;
        Ja jaA = ka.a();
        Bi.e("app", this);
        boolean zA = C0101b.a();
        C0101b.a.getClass();
        boolean z4 = C0101b.d instanceof Cd;
        C0548ni c0548ni = C0101b.c;
        String str5 = C0101b.b;
        if (z4) {
            c0548ni.y(str5, "ACRA#init called more than once. This might have unexpected side effects. Doing this outside of tests is discouraged.");
            Thread.setDefaultUncaughtExceptionHandler(((Cd) C0101b.d).f);
            Xt.a.getClass();
            C0101b.d = (ErrorReporter) Proxy.newProxyInstance(Xt.class.getClassLoader(), new Class[]{ErrorReporter.class}, new Wt());
        }
        String str6 = jaA.b;
        if ("".equals(str6)) {
            z = false;
            defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this);
            Bi.d("{\n            @Suppress(…rences(context)\n        }", defaultSharedPreferences);
        } else {
            z = false;
            defaultSharedPreferences = getSharedPreferences(str6, 0);
            Bi.d("{\n            context.ge…t.MODE_PRIVATE)\n        }", defaultSharedPreferences);
        }
        if (!zA) {
            try {
                z3 = defaultSharedPreferences.getBoolean("acra.enable", !defaultSharedPreferences.getBoolean("acra.disable", z));
            } catch (Exception unused) {
                z3 = true;
            }
            StringBuilder sb = new StringBuilder("ACRA is ");
            sb.append(z3 ? "enabled" : "disabled");
            sb.append(" for ");
            sb.append(getPackageName());
            sb.append(", initializing...");
            c0548ni.u(str5, sb.toString());
            Cd cd = new Cd(this, jaA, z3, true);
            C0101b.d = cd;
            defaultSharedPreferences.registerOnSharedPreferenceChangeListener(cd);
        }
        try {
            Signature[] apkContentsSigners = Build.VERSION.SDK_INT >= 28 ? getPackageManager().getPackageInfo(getPackageName(), RepeatRule.NOVEMBER).signingInfo.getApkContentsSigners() : getPackageManager().getPackageInfo(getPackageName(), 64).signatures;
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            for (Signature signature : apkContentsSigners) {
                messageDigest.update(signature.toByteArray());
                Object[] objArr = new Object[1];
                try {
                    objArr[0] = new BigInteger(1, messageDigest.digest());
                    if (Arrays.asList(b).contains(String.format("%032X", objArr))) {
                        z2 = true;
                        C0101b.d.setEnabled(z2);
                        T1.A(1);
                        C0814ux.c = true;
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    e = e;
                    e.printStackTrace();
                    z2 = false;
                } catch (NoSuchAlgorithmException e2) {
                    e = e2;
                    e.printStackTrace();
                    z2 = false;
                }
            }
        } catch (PackageManager.NameNotFoundException e3) {
            e = e3;
        } catch (NoSuchAlgorithmException e4) {
            e = e4;
        }
        z2 = false;
        C0101b.d.setEnabled(z2);
        T1.A(1);
        C0814ux.c = true;
    }

    @Override // android.app.Application
    public final void onCreate() {
        super.onCreate();
        try {
            Handler handler = I3.a;
            e.a(getApplicationContext()).edit().putBoolean("pref_auto_stop_enabled", false).apply();
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Application, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Handler handler = Bl.a;
        if (i >= 10 && SlotRegistry.count() != 0) {
            Bl.a("trim" + i, false);
        }
    }
}
