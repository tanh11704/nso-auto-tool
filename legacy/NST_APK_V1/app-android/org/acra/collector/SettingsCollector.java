package org.acra.collector;

import android.content.ContentResolver;
import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import defpackage.Bi;
import defpackage.C0059a0;
import defpackage.C0101b;
import defpackage.Eq;
import defpackage.Ja;
import defpackage.Ua;
import defpackage.V0;
import defpackage.Vt;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.regex.Pattern;
import org.acra.ReportField;
import org.json.JSONObject;

/* JADX INFO: compiled from: SettingsCollector.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class SettingsCollector extends BaseReportFieldCollector {
    public static final a Companion = new a();
    private static final String ERROR = "Error: ";

    /* JADX INFO: compiled from: SettingsCollector.kt */
    public static final class a {
    }

    /* JADX INFO: compiled from: SettingsCollector.kt */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ReportField.values().length];
            iArr[ReportField.SETTINGS_SYSTEM.ordinal()] = 1;
            iArr[ReportField.SETTINGS_SECURE.ordinal()] = 2;
            iArr[ReportField.SETTINGS_GLOBAL.ordinal()] = 3;
            a = iArr;
        }
    }

    public SettingsCollector() {
        super(ReportField.SETTINGS_SYSTEM, ReportField.SETTINGS_SECURE, ReportField.SETTINGS_GLOBAL);
    }

    private JSONObject collectSettings(Context context, Ja ja, Class<?> cls) throws NoSuchMethodException {
        JSONObject jSONObject = new JSONObject();
        Field[] fields = cls.getFields();
        Method method = cls.getMethod("getString", ContentResolver.class, String.class);
        Bi.d("keys", fields);
        for (Field field : fields) {
            if (!field.isAnnotationPresent(Deprecated.class) && Bi.a(field.getType(), String.class)) {
                if (isAuthorized(ja, field)) {
                    try {
                        Object objInvoke = method.invoke(null, context.getContentResolver(), field.get(null));
                        if (objInvoke != null) {
                            jSONObject.put(field.getName(), objInvoke);
                        }
                    } catch (Exception e) {
                        C0101b.c.z(C0101b.b, ERROR, e);
                    }
                }
            }
        }
        return jSONObject;
    }

    private boolean isAuthorized(Ja ja, Field field) {
        if (field != null) {
            String name = field.getName();
            Bi.d("key.name", name);
            if (!Vt.T(name, "WIFI_AP")) {
                for (String str : ja.o) {
                    String name2 = field.getName();
                    Bi.d("key.name", name2);
                    Bi.e("pattern", str);
                    Pattern patternCompile = Pattern.compile(str);
                    Bi.d("compile(pattern)", patternCompile);
                    if (patternCompile.matcher(name2).matches()) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // org.acra.collector.BaseReportFieldCollector
    public void collect(ReportField reportField, Context context, Ja ja, Eq eq, Ua ua) {
        Bi.e("reportField", reportField);
        Bi.e("context", context);
        Bi.e("config", ja);
        Bi.e("reportBuilder", eq);
        Bi.e("target", ua);
        int i = b.a[reportField.ordinal()];
        if (i == 1) {
            ua.j(ReportField.SETTINGS_SYSTEM, collectSettings(context, ja, Settings.System.class));
        } else if (i == 2) {
            ua.j(ReportField.SETTINGS_SECURE, collectSettings(context, ja, Settings.Secure.class));
        } else {
            if (i != 3) {
                throw new IllegalArgumentException();
            }
            ua.j(ReportField.SETTINGS_GLOBAL, Build.VERSION.SDK_INT >= 17 ? collectSettings(context, ja, C0059a0.m()) : null);
        }
    }

    @Override // org.acra.collector.BaseReportFieldCollector, org.acra.collector.Collector, defpackage.Eo
    public /* bridge */ /* synthetic */ boolean enabled(Ja ja) {
        V0.b(ja);
        return true;
    }
}
