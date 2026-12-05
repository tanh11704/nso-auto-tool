package org.acra.collector;

import android.content.Context;
import android.content.res.Configuration;
import android.util.SparseArray;
import defpackage.AbstractC0657qj;
import defpackage.Bi;
import defpackage.C0101b;
import defpackage.C0590oo;
import defpackage.Eq;
import defpackage.Ja;
import defpackage.Pk;
import defpackage.Ua;
import defpackage.Uf;
import defpackage.V0;
import defpackage.Vi;
import defpackage.Vt;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.acra.ReportField;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ConfigurationCollector.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class ConfigurationCollector extends BaseReportFieldCollector implements ApplicationStartupCollector {
    public static final a Companion = new a();
    private static final String FIELD_MCC = "mcc";
    private static final String FIELD_MNC = "mnc";
    private static final String FIELD_SCREENLAYOUT = "screenLayout";
    private static final String FIELD_UIMODE = "uiMode";
    private static final String SUFFIX_MASK = "_MASK";
    private JSONObject initialConfiguration;

    /* JADX INFO: compiled from: ConfigurationCollector.kt */
    public enum Prefix {
        UI_MODE("UI_MODE_"),
        TOUCHSCREEN("TOUCHSCREEN_"),
        SCREENLAYOUT("SCREENLAYOUT_"),
        ORIENTATION("ORIENTATION_"),
        NAVIGATIONHIDDEN("NAVIGATIONHIDDEN_"),
        NAVIGATION("NAVIGATION_"),
        KEYBOARDHIDDEN("KEYBOARDHIDDEN_"),
        KEYBOARD("KEYBOARD_"),
        HARDKEYBOARDHIDDEN("HARDKEYBOARDHIDDEN_");

        private final String text;

        Prefix(String str) {
            this.text = str;
        }

        public final String getText() {
            return this.text;
        }
    }

    /* JADX INFO: compiled from: ConfigurationCollector.kt */
    public static final class a {
    }

    /* JADX INFO: compiled from: ConfigurationCollector.kt */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ReportField.values().length];
            iArr[ReportField.INITIAL_CONFIGURATION.ordinal()] = 1;
            iArr[ReportField.CRASH_CONFIGURATION.ordinal()] = 2;
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: ConfigurationCollector.kt */
    public static final class c extends AbstractC0657qj implements Uf<Prefix, SparseArray<String>> {
        public static final c b = new c();

        public c() {
            super(1);
        }

        @Override // defpackage.Uf
        public final SparseArray<String> d(Prefix prefix) {
            return new SparseArray<>();
        }
    }

    public ConfigurationCollector() {
        super(ReportField.INITIAL_CONFIGURATION, ReportField.CRASH_CONFIGURATION);
    }

    private String activeFlags(SparseArray<String> sparseArray, int i) {
        int i2;
        StringBuilder sb = new StringBuilder();
        int size = sparseArray.size();
        for (int i3 = 0; i3 < size; i3++) {
            int iKeyAt = sparseArray.keyAt(i3);
            String str = sparseArray.get(iKeyAt);
            Bi.d("valueNames[maskValue]", str);
            if (str.endsWith(SUFFIX_MASK) && (i2 = iKeyAt & i) > 0) {
                if (sb.length() > 0) {
                    sb.append('+');
                }
                sb.append(sparseArray.get(i2));
            }
        }
        String string = sb.toString();
        Bi.d("result.toString()", string);
        return string;
    }

    private JSONObject collectConfiguration(Context context) {
        try {
            Configuration configuration = context.getResources().getConfiguration();
            Bi.d("context.resources.configuration", configuration);
            return configToJson(configuration);
        } catch (RuntimeException e) {
            C0101b.c.z(C0101b.b, "Couldn't retrieve CrashConfiguration for : " + context.getPackageName(), e);
            return null;
        }
    }

    private JSONObject configToJson(Configuration configuration) {
        JSONObject jSONObject = new JSONObject();
        Map<Prefix, SparseArray<String>> valueArrays = getValueArrays();
        Field[] fields = configuration.getClass().getFields();
        Bi.d("conf.javaClass.fields", fields);
        for (Field field : fields) {
            try {
                if (!Modifier.isStatic(field.getModifiers())) {
                    String name = field.getName();
                    try {
                        if (Bi.a(field.getType(), Integer.TYPE)) {
                            jSONObject.put(name, getFieldValueName(valueArrays, configuration, field));
                        } else if (field.get(configuration) != null) {
                            jSONObject.put(name, field.get(configuration));
                        }
                    } catch (JSONException e) {
                        C0101b.c.z(C0101b.b, "Could not collect configuration field " + name, e);
                    }
                }
            } catch (IllegalAccessException e2) {
                C0101b.c.n(C0101b.b, "Error while inspecting device configuration: ", e2);
            } catch (IllegalArgumentException e3) {
                C0101b.c.n(C0101b.b, "Error while inspecting device configuration: ", e3);
            }
        }
        return jSONObject;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        if (r0.equals(org.acra.collector.ConfigurationCollector.FIELD_MCC) != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:?, code lost:
    
        return java.lang.Integer.valueOf(r11.getInt(r10));
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0014, code lost:
    
        if (r0.equals(org.acra.collector.ConfigurationCollector.FIELD_MNC) == false) goto L21;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Object getFieldValueName(Map<Prefix, ? extends SparseArray<String>> map, Configuration configuration, Field field) {
        Prefix prefix;
        SparseArray sparseArray;
        String name = field.getName();
        if (name != null) {
            switch (name.hashCode()) {
                case -1896438090:
                    if (name.equals(FIELD_SCREENLAYOUT)) {
                        return activeFlags((SparseArray) Pk.w(map, Prefix.SCREENLAYOUT), field.getInt(configuration));
                    }
                    break;
                case -845983145:
                    if (name.equals(FIELD_UIMODE)) {
                        return activeFlags((SparseArray) Pk.w(map, Prefix.UI_MODE), field.getInt(configuration));
                    }
                    break;
                case 107917:
                    break;
                case 108258:
                    break;
            }
        }
        Prefix[] prefixArrValues = Prefix.values();
        int length = prefixArrValues.length;
        int i = 0;
        while (true) {
            if (i < length) {
                prefix = prefixArrValues[i];
                String text = prefix.getText();
                Bi.d("fieldName", name);
                String upperCase = name.toUpperCase(Locale.ROOT);
                Bi.d("this as java.lang.String).toUpperCase(Locale.ROOT)", upperCase);
                if (!Bi.a(text, upperCase.concat("_"))) {
                    i++;
                }
            } else {
                prefix = null;
            }
        }
        if (prefix == null || (sparseArray = (SparseArray) Pk.w(map, prefix)) == null) {
            return Integer.valueOf(field.getInt(configuration));
        }
        String str = (String) sparseArray.get(field.getInt(configuration));
        return str == null ? Integer.valueOf(field.getInt(configuration)) : str;
    }

    private Map<Prefix, SparseArray<String>> getValueArrays() {
        C0590oo c0590oo;
        Field[] fields = Configuration.class.getFields();
        Bi.d("Configuration::class.java.fields", fields);
        ArrayList arrayList = new ArrayList();
        for (Field field : fields) {
            if (Modifier.isStatic(field.getModifiers()) && Modifier.isFinal(field.getModifiers())) {
                arrayList.add(field);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = arrayList.iterator();
        while (true) {
            Prefix prefix = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            Field field2 = (Field) next;
            for (Prefix prefix2 : Prefix.values()) {
                String name = field2.getName();
                Bi.d("field.name", name);
                if (Vt.T(name, prefix2.getText())) {
                    prefix = prefix2;
                    break;
                }
            }
            Object arrayList2 = linkedHashMap.get(prefix);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(prefix, arrayList2);
            }
            ((List) arrayList2).add(next);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (((Prefix) entry.getKey()) != null) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList3 = new ArrayList(linkedHashMap2.size());
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            Prefix prefix3 = (Prefix) entry2.getKey();
            List<Field> list = (List) entry2.getValue();
            Bi.b(prefix3);
            SparseArray sparseArray = new SparseArray();
            for (Field field3 : list) {
                try {
                    c0590oo = new C0590oo(Integer.valueOf(field3.getInt(null)), field3.getName());
                } catch (IllegalAccessException e) {
                    C0101b.c.z(C0101b.b, "Error while inspecting device configuration: ", e);
                    c0590oo = null;
                } catch (IllegalArgumentException e2) {
                    C0101b.c.z(C0101b.b, "Error while inspecting device configuration: ", e2);
                    c0590oo = null;
                }
                if (c0590oo != null) {
                    sparseArray.put(((Number) c0590oo.b).intValue(), c0590oo.c);
                }
            }
            arrayList3.add(new C0590oo(prefix3, sparseArray));
        }
        EnumMap enumMap = new EnumMap(Prefix.class);
        Pk.z(arrayList3, enumMap);
        return Vi.u(enumMap);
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
            ua.j(ReportField.INITIAL_CONFIGURATION, this.initialConfiguration);
        } else {
            if (i != 2) {
                throw new IllegalArgumentException();
            }
            ua.j(ReportField.CRASH_CONFIGURATION, collectConfiguration(context));
        }
    }

    @Override // org.acra.collector.ApplicationStartupCollector
    public void collectApplicationStartUp(Context context, Ja ja) {
        Bi.e("context", context);
        Bi.e("config", ja);
        if (ja.g.contains(ReportField.INITIAL_CONFIGURATION)) {
            this.initialConfiguration = collectConfiguration(context);
        }
    }

    @Override // org.acra.collector.BaseReportFieldCollector, org.acra.collector.Collector, defpackage.Eo
    public /* bridge */ /* synthetic */ boolean enabled(Ja ja) {
        V0.b(ja);
        return true;
    }
}
