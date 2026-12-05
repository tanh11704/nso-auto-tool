package org.acra.collector;

import android.content.Context;
import android.os.Build;
import defpackage.Bi;
import defpackage.C0101b;
import defpackage.C0505mb;
import defpackage.C0548ni;
import defpackage.Eq;
import defpackage.Ja;
import defpackage.Ua;
import defpackage.V0;
import java.io.File;
import java.io.IOException;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;
import java.util.UUID;
import org.acra.ReportField;

/* JADX INFO: compiled from: SimpleValuesCollector.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class SimpleValuesCollector extends BaseReportFieldCollector {
    public static final a Companion = new a();

    /* JADX INFO: compiled from: SimpleValuesCollector.kt */
    public static final class a {
    }

    /* JADX INFO: compiled from: SimpleValuesCollector.kt */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ReportField.values().length];
            iArr[ReportField.IS_SILENT.ordinal()] = 1;
            iArr[ReportField.REPORT_ID.ordinal()] = 2;
            iArr[ReportField.INSTALLATION_ID.ordinal()] = 3;
            iArr[ReportField.PACKAGE_NAME.ordinal()] = 4;
            iArr[ReportField.PHONE_MODEL.ordinal()] = 5;
            iArr[ReportField.ANDROID_VERSION.ordinal()] = 6;
            iArr[ReportField.BRAND.ordinal()] = 7;
            iArr[ReportField.PRODUCT.ordinal()] = 8;
            iArr[ReportField.FILE_PATH.ordinal()] = 9;
            iArr[ReportField.USER_IP.ordinal()] = 10;
            a = iArr;
        }
    }

    public SimpleValuesCollector() {
        super(ReportField.IS_SILENT, ReportField.REPORT_ID, ReportField.INSTALLATION_ID, ReportField.PACKAGE_NAME, ReportField.PHONE_MODEL, ReportField.ANDROID_VERSION, ReportField.BRAND, ReportField.PRODUCT, ReportField.FILE_PATH, ReportField.USER_IP);
    }

    private String getApplicationFilePath(Context context) {
        String absolutePath = context.getFilesDir().getAbsolutePath();
        Bi.d("context.filesDir.absolutePath", absolutePath);
        return absolutePath;
    }

    @Override // org.acra.collector.BaseReportFieldCollector
    public void collect(ReportField reportField, Context context, Ja ja, Eq eq, Ua ua) throws SocketException {
        String strI;
        Bi.e("reportField", reportField);
        Bi.e("context", context);
        Bi.e("config", ja);
        Bi.e("reportBuilder", eq);
        Bi.e("target", ua);
        switch (b.a[reportField.ordinal()]) {
            case 1:
                ua.g(ReportField.IS_SILENT);
                return;
            case 2:
                ua.i(ReportField.REPORT_ID, UUID.randomUUID().toString());
                return;
            case 3:
                ReportField reportField2 = ReportField.INSTALLATION_ID;
                synchronized (C0548ni.class) {
                    try {
                        File file = new File(context.getFilesDir(), "ACRA-INSTALLATION");
                        try {
                            try {
                                if (!file.exists()) {
                                    String string = UUID.randomUUID().toString();
                                    Bi.d("randomUUID().toString()", string);
                                    C0505mb.P(file, string);
                                }
                                strI = C0505mb.I(file);
                            } catch (RuntimeException e) {
                                C0101b.c.z(C0101b.b, "Couldn't retrieve InstallationId for " + context.getPackageName(), e);
                                strI = "Couldn't retrieve InstallationId";
                            }
                        } catch (IOException e2) {
                            C0101b.c.z(C0101b.b, "Couldn't retrieve InstallationId for " + context.getPackageName(), e2);
                            strI = "Couldn't retrieve InstallationId";
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                ua.i(reportField2, strI);
                return;
            case 4:
                ua.i(ReportField.PACKAGE_NAME, context.getPackageName());
                return;
            case 5:
                ua.i(ReportField.PHONE_MODEL, Build.MODEL);
                return;
            case 6:
                ua.i(ReportField.ANDROID_VERSION, Build.VERSION.RELEASE);
                return;
            case 7:
                ua.i(ReportField.BRAND, Build.BRAND);
                return;
            case 8:
                ua.i(ReportField.PRODUCT, Build.PRODUCT);
                return;
            case 9:
                ua.i(ReportField.FILE_PATH, getApplicationFilePath(context));
                return;
            case 10:
                ReportField reportField3 = ReportField.USER_IP;
                Companion.getClass();
                StringBuilder sb = new StringBuilder();
                Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
                boolean z = true;
                while (networkInterfaces.hasMoreElements()) {
                    Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                    while (inetAddresses.hasMoreElements()) {
                        InetAddress inetAddressNextElement = inetAddresses.nextElement();
                        if (!inetAddressNextElement.isLoopbackAddress()) {
                            if (!z) {
                                sb.append('\n');
                            }
                            sb.append(inetAddressNextElement.getHostAddress());
                            z = false;
                        }
                    }
                }
                String string2 = sb.toString();
                Bi.d("result.toString()", string2);
                ua.i(reportField3, string2);
                return;
            default:
                throw new IllegalArgumentException();
        }
    }

    @Override // org.acra.collector.BaseReportFieldCollector, org.acra.collector.Collector, defpackage.Eo
    public /* bridge */ /* synthetic */ boolean enabled(Ja ja) {
        V0.b(ja);
        return true;
    }

    @Override // org.acra.collector.BaseReportFieldCollector
    public boolean shouldCollect(Context context, Ja ja, ReportField reportField, Eq eq) {
        Bi.e("context", context);
        Bi.e("config", ja);
        Bi.e("collect", reportField);
        Bi.e("reportBuilder", eq);
        return reportField == ReportField.IS_SILENT || reportField == ReportField.REPORT_ID || super.shouldCollect(context, ja, reportField, eq);
    }
}
