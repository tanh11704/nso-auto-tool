package defpackage;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.os.Debug;
import android.os.Process;
import android.os.StrictMode;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import javax.microedition.amms.control.audioeffect.ReverbSourceControl;
import org.acra.ReportField;
import org.acra.collector.Collector;
import org.acra.config.ReportingAdministrator;
import org.acra.data.StringFormat;
import org.acra.sender.JobSenderService;
import org.acra.sender.LegacySenderService;
import org.json.JSONException;

/* JADX INFO: compiled from: ReportBuilder.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Eq {
    public String a;
    public Thread b;
    public Throwable c;
    public final HashMap d = new HashMap();
    public boolean e;

    /* JADX WARN: Code duplicated, block: B:105:0x0278  */
    public final void a(Gq gq) {
        Ja ja;
        Context context;
        C0391j5 c0391j5;
        List<ReportingAdministrator> list;
        boolean z;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        Collector.Order order;
        Bi.e("reportExecutor", gq);
        if (this.a == null && this.c == null) {
            this.a = "Report requested by developer";
        }
        if (!gq.i) {
            C0101b.c.y(C0101b.b, "ACRA is disabled. Report not sent.");
            return;
        }
        List<ReportingAdministrator> list2 = gq.h;
        Iterator<ReportingAdministrator> it = list2.iterator();
        Ua ua = null;
        ReportingAdministrator reportingAdministrator = null;
        while (true) {
            boolean zHasNext = it.hasNext();
            ja = gq.b;
            context = gq.a;
            if (!zHasNext) {
                break;
            }
            ReportingAdministrator next = it.next();
            try {
                if (!next.shouldStartCollecting(context, ja, this)) {
                    reportingAdministrator = next;
                }
            } catch (Exception e) {
                C0101b.c.z(C0101b.b, "ReportingAdministrator " + next.getClass().getName() + " threw exception", e);
            }
        }
        if (reportingAdministrator == null) {
            Va va = gq.c;
            va.getClass();
            ExecutorService executorServiceNewCachedThreadPool = va.b.y ? Executors.newCachedThreadPool() : Executors.newSingleThreadExecutor();
            Ua ua2 = new Ua();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : va.c) {
                try {
                    order = ((Collector) obj).getOrder();
                } catch (Exception unused) {
                    order = Collector.Order.NORMAL;
                }
                Object obj2 = linkedHashMap.get(order);
                if (obj2 == null) {
                    ArrayList arrayList = new ArrayList();
                    linkedHashMap.put(order, arrayList);
                    obj2 = arrayList;
                }
                ((List) obj2).add(obj);
            }
            for (Map.Entry entry : new TreeMap(linkedHashMap).entrySet()) {
                List list3 = (List) entry.getValue();
                C0101b c0101b = C0101b.a;
                Bi.d("collectors", list3);
                Bi.d("executorService", executorServiceNewCachedThreadPool);
                ArrayList<Future> arrayList2 = new ArrayList(C0539n9.S(list3));
                Iterator it2 = list3.iterator();
                while (it2.hasNext()) {
                    Va va2 = va;
                    ArrayList arrayList3 = arrayList2;
                    Va va3 = va;
                    ExecutorService executorService = executorServiceNewCachedThreadPool;
                    arrayList3.add(executorService.submit(new RunnableC0785u4((Collector) it2.next(), va2, this, ua2, 3)));
                    executorServiceNewCachedThreadPool = executorService;
                    arrayList2 = arrayList3;
                    va = va3;
                }
                Va va4 = va;
                Ua ua3 = ua2;
                ExecutorService executorService2 = executorServiceNewCachedThreadPool;
                for (Future future : arrayList2) {
                    while (!future.isDone()) {
                        try {
                            future.get();
                        } catch (InterruptedException unused2) {
                        } catch (ExecutionException unused3) {
                        }
                    }
                }
                C0101b c0101b2 = C0101b.a;
                executorServiceNewCachedThreadPool = executorService2;
                ua2 = ua3;
                va = va4;
            }
            Ua ua4 = ua2;
            for (ReportingAdministrator reportingAdministrator2 : list2) {
                Ua ua5 = ua4;
                try {
                    if (!reportingAdministrator2.shouldSendReport(context, ja, ua5)) {
                        reportingAdministrator = reportingAdministrator2;
                    }
                } catch (Exception e2) {
                    C0101b.c.z(C0101b.b, "ReportingAdministrator " + reportingAdministrator2.getClass().getName() + " threw exception", e2);
                }
                ua4 = ua5;
            }
            ua = ua4;
        } else {
            C0101b c0101b3 = C0101b.a;
        }
        boolean z2 = this.e;
        C0391j5 c0391j6 = gq.e;
        if (z2) {
            Iterator<ReportingAdministrator> it3 = list2.iterator();
            boolean z3 = true;
            while (it3.hasNext()) {
                ReportingAdministrator next2 = it3.next();
                try {
                    if (next2.shouldFinishActivity(context, ja, gq.g)) {
                        it3 = it3;
                    } else {
                        z3 = false;
                    }
                } catch (Exception e3) {
                    C0101b.c.z(C0101b.b, "ReportingAdministrator " + next2.getClass().getName() + " threw exception", e3);
                }
            }
            if (z3) {
                Thread thread = this.b;
                c0391j6.getClass();
                C0101b c0101b4 = C0101b.a;
                C0764tj c0764tj = (C0764tj) c0391j6.c;
                c0764tj.getClass();
                Hy<Activity> hy = c0764tj.a;
                Iterator it4 = new ArrayList(hy).iterator();
                boolean z4 = false;
                while (it4.hasNext()) {
                    Activity activity = (Activity) it4.next();
                    it4 = it4;
                    c0391j6 = c0391j6;
                    RunnableC0961z0 runnableC0961z0 = new RunnableC0961z0(activity, 1);
                    if (thread == activity.getMainLooper().getThread()) {
                        runnableC0961z0.run();
                    } else {
                        activity.runOnUiThread(runnableC0961z0);
                        z4 = true;
                    }
                }
                c0391j5 = c0391j6;
                if (z4) {
                    ReentrantLock reentrantLock = c0764tj.b;
                    reentrantLock.lock();
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long jCurrentTimeMillis2 = jCurrentTimeMillis;
                        while (true) {
                            if (hy.isEmpty()) {
                                list = list2;
                                break;
                            }
                            list = list2;
                            long j = 100;
                            if (jCurrentTimeMillis + j <= jCurrentTimeMillis2) {
                                break;
                            }
                            c0764tj.c.await((jCurrentTimeMillis - jCurrentTimeMillis2) + j, TimeUnit.MILLISECONDS);
                            jCurrentTimeMillis2 = System.currentTimeMillis();
                            list2 = list;
                        }
                        reentrantLock.unlock();
                    } catch (Throwable th) {
                        reentrantLock.unlock();
                        throw th;
                    }
                } else {
                    list = list2;
                }
                hy.clear();
            } else {
                c0391j5 = c0391j6;
                list = list2;
            }
        } else {
            c0391j5 = c0391j6;
            list = list2;
        }
        if (reportingAdministrator == null) {
            StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
            Bi.b(ua);
            String strA = ua.a(ReportField.USER_CRASH_DATE);
            String strA2 = ua.a(ReportField.IS_SILENT);
            StringBuilder sb = new StringBuilder();
            sb.append(strA);
            sb.append((strA2 == null || !Boolean.parseBoolean(strA2)) ? "" : C0136c.a);
            sb.append(".stacktrace");
            String string = sb.toString();
            Bi.e("context", context);
            File dir = context.getDir("ACRA-unapproved", 0);
            Bi.d("context.getDir(UNAPPROVE…ME, Context.MODE_PRIVATE)", dir);
            File file = new File(dir, string);
            try {
                C0101b c0101b5 = C0101b.a;
                try {
                    try {
                        C0505mb.P(file, StringFormat.JSON.toFormattedString(ua, C0830vd.b, "", "", false));
                        z = true;
                        if (new Va(context, ja, 1).a(file)) {
                            if (gq.i) {
                                gq.f.b(file);
                            } else {
                                C0101b.c.y(C0101b.b, "Would be sending reports, but ACRA is disabled");
                            }
                        }
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    } catch (JSONException e4) {
                        throw e4;
                    }
                } catch (Exception e5) {
                    throw new JSONException(e5.getMessage());
                }
            } catch (Exception e6) {
                C0101b.c.n(C0101b.b, "An error occurred while writing the report file...", e6);
            }
        } else {
            z = true;
            C0101b c0101b6 = C0101b.a;
            try {
                reportingAdministrator.notifyReportDropped(context, ja);
            } catch (Exception e7) {
                C0101b.c.z(C0101b.b, "ReportingAdministrator " + reportingAdministrator.getClass().getName() + " threw exeption", e7);
            }
        }
        if (this.e) {
            for (ReportingAdministrator reportingAdministrator3 : list) {
                try {
                    if (!reportingAdministrator3.shouldKillApplication(context, ja, this, ua)) {
                        z = false;
                    }
                } catch (Exception e8) {
                    C0101b.c.z(C0101b.b, "ReportingAdministrator " + reportingAdministrator3.getClass().getName() + " threw exception", e8);
                }
            }
            if (z) {
                if (Debug.isDebuggerConnected()) {
                    new Thread(new I(24, gq)).start();
                    C0101b.c.y(C0101b.b, "Warning: Acra may behave differently with a debugger attached");
                    return;
                }
                Thread thread2 = this.b;
                Throwable runtimeException = this.c;
                if (runtimeException == null) {
                    runtimeException = new RuntimeException();
                }
                boolean z5 = ja.i;
                if (thread2 != null && z5 && (uncaughtExceptionHandler = gq.d) != null) {
                    C0101b c0101b7 = C0101b.a;
                    uncaughtExceptionHandler.uncaughtException(thread2, runtimeException);
                    return;
                }
                C0391j5 c0391j7 = c0391j5;
                Context context2 = (Context) c0391j7.a;
                if (((Ja) c0391j7.b).u) {
                    try {
                        Bi.e("context", context2);
                        Object systemService = context2.getSystemService("activity");
                        if (systemService == null) {
                            throw new C0239ev("Unable to load SystemService activity");
                        }
                        List<ActivityManager.RunningServiceInfo> runningServices = ((ActivityManager) systemService).getRunningServices(ReverbSourceControl.DISCONNECT);
                        int iMyPid = Process.myPid();
                        for (ActivityManager.RunningServiceInfo runningServiceInfo : runningServices) {
                            if (runningServiceInfo.pid == iMyPid && !LegacySenderService.class.getName().equals(runningServiceInfo.service.getClassName()) && !JobSenderService.class.getName().equals(runningServiceInfo.service.getClassName())) {
                                try {
                                    Intent intent = new Intent();
                                    intent.setComponent(runningServiceInfo.service);
                                    context2.stopService(intent);
                                } catch (SecurityException unused4) {
                                    C0101b c0101b8 = C0101b.a;
                                }
                            }
                        }
                    } catch (C0239ev e9) {
                        C0101b.c.n(C0101b.b, "Unable to stop services", e9);
                    }
                }
                Process.killProcess(Process.myPid());
                System.exit(10);
                throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
            }
        }
    }
}
