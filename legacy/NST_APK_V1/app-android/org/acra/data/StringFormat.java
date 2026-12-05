package org.acra.data;

import defpackage.Bi;
import defpackage.C0130bs;
import defpackage.C0467l9;
import defpackage.C0505mb;
import defpackage.C0539n9;
import defpackage.C0684rb;
import defpackage.C0866wd;
import defpackage.Pk;
import defpackage.Ua;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.acra.ReportField;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* JADX INFO: compiled from: StringFormat.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public enum StringFormat {
    JSON { // from class: org.acra.data.StringFormat.a
        @Override // org.acra.data.StringFormat
        public final String toFormattedString(Ua ua, List<? extends ReportField> list, String str, String str2, boolean z) throws JSONException {
            Bi.e("data", ua);
            Bi.e("order", list);
            Bi.e("mainJoiner", str);
            Bi.e("subJoiner", str2);
            LinkedHashMap linkedHashMap = new LinkedHashMap(ua.k());
            JSONStringer jSONStringerObject = new JSONStringer().object();
            for (ReportField reportField : list) {
                jSONStringerObject.key(reportField.toString()).value(linkedHashMap.remove(reportField.toString()));
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                String str3 = (String) entry.getKey();
                jSONStringerObject.key(str3).value(entry.getValue());
            }
            String string = jSONStringerObject.endObject().toString();
            Bi.d("stringer.endObject().toString()", string);
            return string;
        }
    },
    KEY_VALUE_LIST { // from class: org.acra.data.StringFormat.b
        public static void a(StringBuilder sb, String str, String str2, String str3, boolean z) {
            if (sb.length() > 0) {
                sb.append(str3);
            }
            if (z) {
                str = str != null ? URLEncoder.encode(str, "UTF-8") : null;
                str2 = str2 != null ? URLEncoder.encode(str2, "UTF-8") : null;
            }
            sb.append(str);
            sb.append('=');
            sb.append(str2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r4v3, types: [java.util.Collection] */
        /* JADX WARN: Type inference failed for: r4v4, types: [java.util.ArrayList] */
        public static ArrayList b(JSONObject jSONObject) {
            Object obj;
            ?? D;
            Iterator<String> itKeys = jSONObject.keys();
            Bi.d("json.keys()", itKeys);
            List<String> listL = C0130bs.L(C0130bs.K(itKeys));
            ArrayList arrayList = new ArrayList();
            for (String str : listL) {
                try {
                    obj = jSONObject.get(str);
                } catch (JSONException unused) {
                    obj = null;
                }
                if (obj instanceof JSONObject) {
                    ArrayList arrayListB = b((JSONObject) obj);
                    D = new ArrayList(C0539n9.S(arrayListB));
                    Iterator it = arrayListB.iterator();
                    while (it.hasNext()) {
                        D.add(str + '.' + ((String) it.next()));
                    }
                } else {
                    D = C0505mb.D(str + '=' + obj);
                }
                arrayList.addAll(D);
            }
            return arrayList;
        }

        @Override // org.acra.data.StringFormat
        public final String toFormattedString(Ua ua, List<? extends ReportField> list, String str, String str2, boolean z) {
            Bi.e("data", ua);
            Bi.e("order", list);
            Bi.e("mainJoiner", str);
            Bi.e("subJoiner", str2);
            Map<String, Object> mapK = ua.k();
            LinkedHashMap linkedHashMap = new LinkedHashMap(Pk.x(mapK.size()));
            Iterator<T> it = mapK.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                Object value = entry.getValue();
                linkedHashMap.put(key, value instanceof JSONObject ? C0467l9.T(b((JSONObject) value), str2, null, 62) : String.valueOf(value));
            }
            int size = linkedHashMap.size();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(size != 0 ? size != 1 ? new LinkedHashMap(linkedHashMap) : Pk.A(linkedHashMap) : C0866wd.b);
            StringBuilder sb = new StringBuilder();
            for (ReportField reportField : list) {
                a(sb, reportField.toString(), (String) linkedHashMap2.remove(reportField.toString()), str, z);
            }
            for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                a(sb, (String) entry2.getKey(), (String) entry2.getValue(), str, z);
            }
            String string = sb.toString();
            Bi.d("builder.toString()", string);
            return string;
        }
    };

    private final String matchingHttpContentType;

    /* synthetic */ StringFormat(String str, C0684rb c0684rb) {
        this(str);
    }

    public final String getMatchingHttpContentType() {
        return this.matchingHttpContentType;
    }

    public abstract String toFormattedString(Ua ua, List<? extends ReportField> list, String str, String str2, boolean z);

    StringFormat(String str) {
        this.matchingHttpContentType = str;
    }
}
