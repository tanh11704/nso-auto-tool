package org.acra.collector;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import defpackage.Bi;
import defpackage.C0503m9;
import defpackage.C0505mb;
import defpackage.C0830vd;
import defpackage.Eq;
import defpackage.Ja;
import defpackage.Ua;
import defpackage.V0;
import defpackage.Vt;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import org.acra.ReportField;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ReflectionCollector.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class ReflectionCollector extends BaseReportFieldCollector {
    public static final a Companion = new a();

    /* JADX INFO: compiled from: ReflectionCollector.kt */
    public static final class a {
        public static void a(Class cls, JSONObject jSONObject, Collection collection) {
            Field[] fields = cls.getFields();
            Bi.d("fields", fields);
            for (Field field : fields) {
                if (!collection.contains(field.getName())) {
                    try {
                        Object obj = field.get(null);
                        if (obj != null) {
                            if (field.getType().isArray()) {
                                Object[] objArr = (Object[]) obj;
                                jSONObject.put(field.getName(), new JSONArray((Collection) C0503m9.R(Arrays.copyOf(objArr, objArr.length))));
                            } else {
                                jSONObject.put(field.getName(), obj);
                            }
                        }
                    } catch (IllegalAccessException | IllegalArgumentException unused) {
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: ReflectionCollector.kt */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ReportField.values().length];
            iArr[ReportField.BUILD.ordinal()] = 1;
            iArr[ReportField.BUILD_CONFIG.ordinal()] = 2;
            iArr[ReportField.ENVIRONMENT.ordinal()] = 3;
            a = iArr;
        }
    }

    public ReflectionCollector() {
        super(ReportField.BUILD, ReportField.BUILD_CONFIG, ReportField.ENVIRONMENT);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003b  */
    /* JADX WARN: Code duplicated, block: B:16:0x0047 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0053 A[SYNTHETIC] */
    private void collectStaticGettersResults(Class<?> cls, JSONObject jSONObject) {
        Method[] methods = cls.getMethods();
        Bi.d("methods", methods);
        for (Method method : methods) {
            Class<?>[] parameterTypes = method.getParameterTypes();
            Bi.d("method.parameterTypes", parameterTypes);
            if (parameterTypes.length == 0) {
                String name = method.getName();
                Bi.d("method.name", name);
                if (!Vt.T(name, "get")) {
                    String name2 = method.getName();
                    Bi.d("method.name", name2);
                    if (Vt.T(name2, "is")) {
                        if (!"getClass".equals(method.getName())) {
                            try {
                                jSONObject.put(method.getName(), method.invoke(null, null));
                            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
                            }
                        }
                    }
                } else if (!"getClass".equals(method.getName())) {
                    jSONObject.put(method.getName(), method.invoke(null, null));
                }
            }
        }
    }

    private Class<?> getBuildConfigClass(Context context, Ja ja) {
        Class<?> cls = ja.p;
        if (cls != null) {
            return cls;
        }
        return Class.forName(context.getPackageName() + ".BuildConfig");
    }

    @Override // org.acra.collector.BaseReportFieldCollector
    public void collect(ReportField reportField, Context context, Ja ja, Eq eq, Ua ua) throws JSONException {
        Bi.e("reportField", reportField);
        Bi.e("context", context);
        Bi.e("config", ja);
        Bi.e("reportBuilder", eq);
        Bi.e("target", ua);
        JSONObject jSONObject = new JSONObject();
        int i = b.a[reportField.ordinal()];
        C0830vd c0830vd = C0830vd.b;
        if (i == 1) {
            a aVar = Companion;
            List listD = C0505mb.D("SERIAL");
            aVar.getClass();
            a.a(Build.class, jSONObject, listD);
            JSONObject jSONObject2 = new JSONObject();
            a.a(Build.VERSION.class, jSONObject2, c0830vd);
            jSONObject.put("VERSION", jSONObject2);
        } else if (i == 2) {
            a aVar2 = Companion;
            Class<?> buildConfigClass = getBuildConfigClass(context, ja);
            aVar2.getClass();
            a.a(buildConfigClass, jSONObject, c0830vd);
        } else {
            if (i != 3) {
                throw new IllegalArgumentException();
            }
            collectStaticGettersResults(Environment.class, jSONObject);
        }
        ua.j(reportField, jSONObject);
    }

    @Override // org.acra.collector.BaseReportFieldCollector, org.acra.collector.Collector, defpackage.Eo
    public /* bridge */ /* synthetic */ boolean enabled(Ja ja) {
        V0.b(ja);
        return true;
    }
}
