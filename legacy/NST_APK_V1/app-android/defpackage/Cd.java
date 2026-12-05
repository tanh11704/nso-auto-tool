package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import java.io.File;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import org.acra.ErrorReporter;
import org.acra.collector.ApplicationStartupCollector;
import org.acra.collector.Collector;
import org.acra.startup.StartupProcessor;

/* JADX INFO: compiled from: ErrorReporterImpl.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Cd implements Thread.UncaughtExceptionHandler, SharedPreferences.OnSharedPreferenceChangeListener, ErrorReporter {
    public final Application b;
    public final boolean c;
    public final Gq d;
    public final HashMap e;
    public final Thread.UncaughtExceptionHandler f;

    public Cd(Application application, Ja ja, final boolean z, boolean z2) {
        Bi.e("context", application);
        this.b = application;
        this.c = true;
        this.e = new HashMap();
        Va va = new Va(application, ja, 0);
        for (Collector collector : va.c) {
            if (collector instanceof ApplicationStartupCollector) {
                try {
                    ((ApplicationStartupCollector) collector).collectApplicationStartUp(va.a, va.b);
                } catch (Throwable th) {
                    C0101b.c.z(C0101b.b, collector.getClass().getSimpleName().concat(" failed to collect its startup data"), th);
                }
            }
        }
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        this.f = defaultUncaughtExceptionHandler;
        Thread.setDefaultUncaughtExceptionHandler(this);
        C0764tj c0764tj = new C0764tj(this.b);
        C0391j5 c0391j5 = new C0391j5(this.b, ja, c0764tj);
        Vr vr = new Vr(this.b, ja);
        Gq gq = new Gq(this.b, ja, va, defaultUncaughtExceptionHandler, c0391j5, vr, c0764tj);
        this.d = gq;
        gq.i = z;
        if (z2) {
            Application application2 = this.b;
            final C0364ic c0364ic = new C0364ic(application2, ja, vr);
            final Calendar calendar = Calendar.getInstance();
            new Handler(application2.getMainLooper()).post(new Runnable() { // from class: wt
                @Override // java.lang.Runnable
                public final void run() {
                    final C0364ic c0364ic2 = c0364ic;
                    Bi.e("this$0", c0364ic2);
                    final Calendar calendar2 = calendar;
                    final boolean z3 = z;
                    new Thread(new Runnable() { // from class: xt
                        @Override // java.lang.Runnable
                        public final void run() {
                            Context context;
                            boolean z4;
                            C0364ic c0364ic3 = c0364ic2;
                            Bi.e("this$0", c0364ic3);
                            C0646q8 c0646q8 = (C0646q8) c0364ic3.e;
                            boolean z5 = false;
                            File dir = ((Context) c0646q8.c).getDir("ACRA-unapproved", 0);
                            Bi.d("context.getDir(UNAPPROVE…ME, Context.MODE_PRIVATE)", dir);
                            File[] fileArrListFiles = dir.listFiles();
                            if (fileArrListFiles == null) {
                                fileArrListFiles = new File[0];
                            }
                            ArrayList arrayList = new ArrayList(fileArrListFiles.length);
                            for (File file : fileArrListFiles) {
                                arrayList.add(new Dq(file, false));
                            }
                            File[] fileArrF = c0646q8.f();
                            ArrayList arrayList2 = new ArrayList(fileArrF.length);
                            for (File file2 : fileArrF) {
                                arrayList2.add(new Dq(file2, true));
                            }
                            ArrayList arrayList3 = new ArrayList(arrayList2.size() + arrayList.size());
                            arrayList3.addAll(arrayList);
                            arrayList3.addAll(arrayList2);
                            Ja ja2 = (Ja) c0364ic3.c;
                            Iterator it = ja2.z.j(ja2, StartupProcessor.class).iterator();
                            while (true) {
                                boolean zHasNext = it.hasNext();
                                context = (Context) c0364ic3.b;
                                if (!zHasNext) {
                                    break;
                                } else {
                                    ((StartupProcessor) it.next()).processReports(context, ja2, arrayList3);
                                }
                            }
                            Iterator it2 = arrayList3.iterator();
                            while (true) {
                                boolean zHasNext2 = it2.hasNext();
                                z4 = z3;
                                if (!zHasNext2) {
                                    break;
                                }
                                Dq dq = (Dq) it2.next();
                                String name = dq.a.getName();
                                Bi.d("report.file.name", name);
                                ((C0548ni) c0364ic3.f).getClass();
                                String strR = Vt.R(Vt.R(name, ".stacktrace"), C0136c.a);
                                Calendar calendar3 = Calendar.getInstance();
                                try {
                                    Date date = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZZZZZ", Locale.ENGLISH).parse(strR);
                                    Bi.b(date);
                                    calendar3.setTime(date);
                                } catch (ParseException unused) {
                                }
                                Bi.d("calendar", calendar3);
                                if (calendar3.before(calendar2)) {
                                    boolean z6 = dq.c;
                                    File file3 = dq.a;
                                    if (z6) {
                                        if (!file3.delete()) {
                                            C0101b.c.y(C0101b.b, "Could not delete report " + file3);
                                        }
                                    } else if (dq.b) {
                                        z5 = true;
                                    } else if (dq.d && z4) {
                                        new Va(context, ja2, 1).a(file3);
                                    }
                                }
                            }
                            if (z5 && z4) {
                                ((Vr) c0364ic3.d).b(null);
                            }
                        }
                    }).start();
                }
            });
        }
    }

    @Override // org.acra.ErrorReporter
    public final String a(String str) {
        Bi.e("value", str);
        return (String) this.e.put("key_appcenter_attachment", str);
    }

    @Override // org.acra.ErrorReporter
    public final String b() {
        return (String) this.e.get("key_appcenter_attachment");
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        Bi.e("sharedPreferences", sharedPreferences);
        if ("acra.disable".equals(str) || "acra.enable".equals(str)) {
            boolean z = true;
            try {
                z = sharedPreferences.getBoolean("acra.enable", !sharedPreferences.getBoolean("acra.disable", false));
            } catch (Exception unused) {
            }
            setEnabled(z);
        }
    }

    @Override // org.acra.ErrorReporter
    public final void setEnabled(boolean z) {
        if (!this.c) {
            C0101b.c.y(C0101b.b, "ACRA requires ICS or greater. ACRA is disabled and will NOT catch crashes or send messages.");
            return;
        }
        C0548ni c0548ni = C0101b.c;
        String str = C0101b.b;
        StringBuilder sb = new StringBuilder("ACRA is ");
        sb.append(z ? "enabled" : "disabled");
        sb.append(" for ");
        sb.append(this.b.getPackageName());
        c0548ni.u(str, sb.toString());
        this.d.i = z;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        Bi.e("t", thread);
        Bi.e("e", th);
        Gq gq = this.d;
        if (!gq.i) {
            gq.a(thread, th);
            return;
        }
        try {
            C0101b.c.n(C0101b.b, "ACRA caught a " + th.getClass().getSimpleName() + " for " + this.b.getPackageName(), th);
            Eq eq = new Eq();
            eq.b = thread;
            eq.c = th;
            HashMap map = this.e;
            Bi.e("customData", map);
            eq.d.putAll(map);
            eq.e = true;
            eq.a(gq);
        } catch (Exception e) {
            C0101b.c.n(C0101b.b, "ACRA failed to capture the error - handing off to native error reporter", e);
            gq.a(thread, th);
        }
    }
}
