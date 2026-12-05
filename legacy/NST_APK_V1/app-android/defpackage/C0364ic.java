package defpackage;

import android.content.Context;
import android.util.Base64;
import android.widget.Button;
import android.widget.LinearLayout;
import java.util.List;

/* JADX INFO: renamed from: ic, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogShaderTuneBinding.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0364ic {
    public final /* synthetic */ int a = 2;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public C0364ic(Context context, Ja ja, Vr vr) {
        Bi.e("context", context);
        this.b = context;
        this.c = ja;
        this.d = vr;
        this.e = new C0646q8(context);
        this.f = new C0548ni(27);
    }

    public String toString() {
        switch (this.a) {
            case 1:
                StringBuilder sb = new StringBuilder();
                sb.append("FontRequest {mProviderAuthority: " + ((String) this.b) + ", mProviderPackage: " + ((String) this.c) + ", mQuery: " + ((String) this.d) + ", mCertificates:");
                int i = 0;
                while (true) {
                    List list = (List) this.e;
                    if (i >= list.size()) {
                        sb.append("}mCertificatesArray: 0");
                        return sb.toString();
                    }
                    sb.append(" [");
                    List list2 = (List) list.get(i);
                    for (int i2 = 0; i2 < list2.size(); i2++) {
                        sb.append(" \"");
                        sb.append(Base64.encodeToString((byte[]) list2.get(i2), 0));
                        sb.append("\"");
                    }
                    sb.append(" ]");
                    i++;
                }
                break;
            default:
                return super.toString();
        }
    }

    public C0364ic(LinearLayout linearLayout, LinearLayout linearLayout2, Button button, Button button2, Button button3) {
        this.b = linearLayout;
        this.c = linearLayout2;
        this.d = button;
        this.e = button2;
        this.f = button3;
    }

    public C0364ic(String str, String str2, String str3, List list) {
        str.getClass();
        this.b = str;
        str2.getClass();
        this.c = str2;
        this.d = str3;
        list.getClass();
        this.e = list;
        this.f = str + "-" + str2 + "-" + str3;
    }
}
