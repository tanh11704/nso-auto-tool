package defpackage;

import com.google.android.material.textfield.TextInputLayout;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class Wn implements TextInputLayout.f {
    public static InterfaceC0563nx.b a(InterfaceC0527mx interfaceC0527mx) {
        return (InterfaceC0563nx.b) interfaceC0527mx.j(InterfaceC0527mx.C);
    }

    public static int b(InterfaceC0527mx interfaceC0527mx) {
        return ((Integer) interfaceC0527mx.j(InterfaceC0527mx.x)).intValue();
    }

    public static int c(InterfaceC0527mx interfaceC0527mx) {
        return ((Integer) interfaceC0527mx.q(InterfaceC0527mx.x, 0)).intValue();
    }

    public static String d(InterfaceC0561nv interfaceC0561nv, String str) {
        return (String) interfaceC0561nv.q(InterfaceC0561nv.q, str);
    }

    public static String e(InterfaceC0527mx interfaceC0527mx) {
        return (String) interfaceC0527mx.j(InterfaceC0561nv.q);
    }

    public static boolean f(InterfaceC0527mx interfaceC0527mx) {
        return ((Boolean) interfaceC0527mx.q(InterfaceC0527mx.B, Boolean.FALSE)).booleanValue();
    }

    public static boolean g(InterfaceC0527mx interfaceC0527mx) {
        return ((Boolean) interfaceC0527mx.q(InterfaceC0527mx.A, Boolean.FALSE)).booleanValue();
    }

    public static String h(XmlPullParser xmlPullParser, StringBuilder sb) {
        sb.append(xmlPullParser.getName());
        return sb.toString();
    }

    public static StringBuilder i(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        return sb;
    }

    public static void j(int i, int i2, C0775tu c0775tu, int i3, int i4) {
        c0775tu.a(AbstractC0811uu.a(i, i2));
        c0775tu.a(AbstractC0811uu.a(i3, i4));
    }

    public static /* synthetic */ String k(int i) {
        if (i == 1) {
            return "UNINITIALIZED";
        }
        if (i == 2) {
            return "SESSION_INITIALIZED";
        }
        if (i == 3) {
            return "ON_CAPTURE_SESSION_STARTED";
        }
        if (i != 4) {
            return i != 5 ? "null" : "DE_INITIALIZED";
        }
        return "ON_CAPTURE_SESSION_ENDED";
    }
}
