package ru.playsoftware.j2meloader.crashes;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.util.Base64;
import com.google.gson.Gson;
import com.google.gson.internal.Excluder;
import defpackage.Bi;
import defpackage.EnumC0169cw;
import defpackage.EnumC0544ne;
import defpackage.EnumC0729sk;
import defpackage.Eq;
import defpackage.Ja;
import defpackage.Ua;
import defpackage.V0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import javax.microedition.util.ContextHolder;
import org.acra.ReportField;
import org.acra.collector.Collector;
import org.json.JSONObject;
import ru.playsoftware.j2meloader.crashes.models.Attachment;
import ru.playsoftware.j2meloader.crashes.models.Device;
import ru.playsoftware.j2meloader.crashes.models.ErrorLog;
import ru.playsoftware.j2meloader.crashes.models.ExceptionModel;
import ru.playsoftware.j2meloader.crashes.models.RequestBody;
import ru.playsoftware.j2meloader.crashes.models.StackFrame;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class AppCenterCollector implements Collector {
    public static final String APPCENTER_LOG = "APPCENTER_LOG";

    private String createCrashLog(Ua ua, Eq eq) {
        Object objOpt;
        int iIndexOf;
        ArrayList arrayList = new ArrayList();
        ReportField reportField = ReportField.REPORT_ID;
        ErrorLog errorLog = new ErrorLog(ua.a(reportField));
        errorLog.appLaunchTimestamp = ua.a(ReportField.USER_APP_START_DATE);
        ReportField reportField2 = ReportField.USER_CRASH_DATE;
        errorLog.timestamp = ua.a(reportField2);
        errorLog.userId = ua.a(ReportField.INSTALLATION_ID);
        Thread thread = eq.b;
        if (thread != null) {
            errorLog.errorThreadId = thread.getId();
            errorLog.errorThreadName = thread.getName();
        }
        String strA = ua.a(ReportField.APP_VERSION_NAME);
        if (strA != null && (iIndexOf = strA.indexOf(45)) > 0) {
            strA = strA.substring(0, iIndexOf);
        }
        errorLog.processId = Process.myPid();
        errorLog.processName = getProcessName();
        Device device = new Device();
        device.appBuild = ua.a(ReportField.APP_VERSION_CODE);
        device.appNamespace = ua.a(ReportField.PACKAGE_NAME);
        device.appVersion = strA;
        device.model = ua.a(ReportField.PHONE_MODEL);
        device.osVersion = ua.a(ReportField.ANDROID_VERSION);
        device.osApiLevel = Build.VERSION.SDK_INT;
        device.oemName = ua.a(ReportField.BRAND);
        device.locale = Locale.getDefault().toString();
        device.timeZoneOffset = (TimeZone.getDefault().getOffset(System.currentTimeMillis()) / 60) / 1000;
        device.screenSize = ContextHolder.getDisplayWidth() + "x" + ContextHolder.getDisplayHeight();
        errorLog.device = device;
        errorLog.exception = getModelExceptionFromThrowable(eq.c);
        arrayList.add(errorLog);
        String strName = ReportField.CUSTOM_DATA.name();
        Bi.e("key", strName);
        JSONObject jSONObject = (JSONObject) ua.a.opt(strName);
        if (jSONObject != null && (objOpt = jSONObject.opt("key_appcenter_attachment")) != null) {
            Attachment attachment = new Attachment("attachment.txt");
            attachment.data = Base64.encodeToString(((String) objOpt).getBytes(), 0);
            attachment.errorId = ua.a(reportField);
            attachment.device = device;
            attachment.timestamp = ua.a(reportField2);
            arrayList.add(attachment);
        }
        String strA2 = ua.a(ReportField.LOGCAT);
        if (strA2 != null) {
            Attachment attachment2 = new Attachment("logcat.txt");
            attachment2.data = Base64.encodeToString(strA2.getBytes(), 0);
            attachment2.errorId = ua.a(reportField);
            attachment2.device = device;
            attachment2.timestamp = ua.a(reportField2);
            arrayList.add(attachment2);
        }
        RequestBody requestBody = new RequestBody(arrayList);
        Excluder excluder = Excluder.g;
        EnumC0544ne.a aVar = EnumC0544ne.b;
        Map mapEmptyMap = Collections.emptyMap();
        EnumC0729sk.a aVar2 = EnumC0729sk.b;
        Collections.emptyList();
        Collections.emptyList();
        return new Gson(excluder, aVar, mapEmptyMap, true, false, true, aVar2, Collections.emptyList(), EnumC0169cw.b, EnumC0169cw.c).g(requestBody);
    }

    private static ExceptionModel getModelException(Throwable th) {
        ExceptionModel exceptionModel = new ExceptionModel();
        exceptionModel.type = th.getClass().getName();
        exceptionModel.message = th.getMessage();
        exceptionModel.frames = getModelFramesFromStackTrace(th.getStackTrace());
        return exceptionModel;
    }

    private ExceptionModel getModelExceptionFromThrowable(Throwable th) {
        ExceptionModel modelException = getModelException(th);
        Throwable cause = th.getCause();
        ExceptionModel exceptionModel = modelException;
        while (cause != null) {
            ExceptionModel modelException2 = getModelException(cause);
            exceptionModel.innerExceptions = Collections.singletonList(modelException2);
            cause = cause.getCause();
            exceptionModel = modelException2;
        }
        return modelException;
    }

    private static List<StackFrame> getModelFramesFromStackTrace(StackTraceElement[] stackTraceElementArr) {
        int iMin = Math.min(stackTraceElementArr.length, 256);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(new StackFrame(stackTraceElementArr[i]));
        }
        return arrayList;
    }

    private static String getProcessName() {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        if (Build.VERSION.SDK_INT >= 28) {
            return Application.getProcessName();
        }
        ActivityManager activityManager = (ActivityManager) ContextHolder.getAppContext().getSystemService("activity");
        if (activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.pid == Process.myPid()) {
                    return runningAppProcessInfo.processName;
                }
            }
        }
        return "unknown";
    }

    @Override // org.acra.collector.Collector
    public void collect(Context context, Ja ja, Eq eq, Ua ua) {
        ua.e(APPCENTER_LOG, createCrashLog(ua, eq));
    }

    @Override // org.acra.collector.Collector, defpackage.Eo
    public /* bridge */ /* synthetic */ boolean enabled(Ja ja) {
        V0.b(ja);
        return true;
    }

    @Override // org.acra.collector.Collector
    public Collector.Order getOrder() {
        return Collector.Order.LAST;
    }
}
