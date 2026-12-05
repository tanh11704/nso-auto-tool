package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.acra.ReportField;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: CrashReportData.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Ua {
    public final JSONObject a;

    public Ua() {
        this.a = new JSONObject();
    }

    public final String a(ReportField reportField) {
        Bi.e("key", reportField);
        return this.a.optString(reportField.toString());
    }

    public final synchronized void b(int i, String str) {
        Bi.e("key", str);
        try {
            this.a.put(str, i);
        } catch (JSONException unused) {
            C0101b.c.y(C0101b.b, "Failed to put value into CrashReportData: " + i);
        }
    }

    public final synchronized void c(String str) {
        try {
            Bi.e("key", str);
            try {
                this.a.put(str, false);
            } catch (JSONException unused) {
                C0101b.c.y(C0101b.b, "Failed to put value into CrashReportData: false");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void d(String str, long j) {
        Bi.e("key", str);
        try {
            this.a.put(str, j);
        } catch (JSONException unused) {
            C0101b.c.y(C0101b.b, "Failed to put value into CrashReportData: " + j);
        }
    }

    public final synchronized void e(String str, String str2) {
        try {
            Bi.e("key", str);
            if (str2 == null) {
                try {
                    this.a.put(str, "N/A");
                } catch (JSONException unused) {
                }
            } else {
                try {
                    this.a.put(str, str2);
                } catch (JSONException unused2) {
                    C0101b.c.y(C0101b.b, "Failed to put value into CrashReportData: ".concat(str2));
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void f(String str, JSONObject jSONObject) {
        try {
            Bi.e("key", str);
            if (jSONObject == null) {
                try {
                    this.a.put(str, "N/A");
                } catch (JSONException unused) {
                }
                return;
            }
            try {
                this.a.put(str, jSONObject);
            } catch (JSONException unused2) {
                C0101b.c.y(C0101b.b, "Failed to put value into CrashReportData: " + jSONObject);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void g(ReportField reportField) {
        Bi.e("key", reportField);
        c(reportField.toString());
    }

    public final synchronized void h(ReportField reportField, long j) {
        Bi.e("key", reportField);
        d(reportField.toString(), j);
    }

    public final synchronized void i(ReportField reportField, String str) {
        Bi.e("key", reportField);
        e(reportField.toString(), str);
    }

    public final synchronized void j(ReportField reportField, JSONObject jSONObject) {
        Bi.e("key", reportField);
        f(reportField.toString(), jSONObject);
    }

    public final Map<String, Object> k() {
        JSONObject jSONObject = this.a;
        Iterator<String> itKeys = jSONObject.keys();
        Bi.d("content.keys()", itKeys);
        InterfaceC0093as<String> interfaceC0093asK = C0130bs.K(itKeys);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : interfaceC0093asK) {
            Bi.d("it", str);
            C0590oo c0590oo = new C0590oo(str, jSONObject.opt(str));
            linkedHashMap.put(c0590oo.b, c0590oo.c);
        }
        int size = linkedHashMap.size();
        if (size != 0) {
            return size != 1 ? linkedHashMap : Pk.A(linkedHashMap);
        }
        return C0866wd.b;
    }

    public Ua(String str) {
        this.a = new JSONObject(str);
    }
}
