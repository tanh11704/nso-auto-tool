package defpackage;

import androidx.fragment.app.m;
import com.android.dx.util.Hex;
import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class V0 implements InterfaceC0654qg {
    public final /* synthetic */ int b;

    public static /* synthetic */ int A(String str) {
        if (str == null) {
            throw new NullPointerException("Name is null");
        }
        if (str.equals("BUBBLE_LOGO")) {
            return 1;
        }
        if (str.equals("TEXT")) {
            return 2;
        }
        if (str.equals("APP")) {
            return 3;
        }
        if (str.equals("CUSTOM_PNG")) {
            return 4;
        }
        throw new IllegalArgumentException("No enum constant ru.playsoftware.j2meloader.bubble.BubbleIconSource.".concat(str));
    }

    public static boolean a(InterfaceC0771tq interfaceC0771tq, W9.a aVar) {
        return interfaceC0771tq.r().C(aVar);
    }

    public static void b(Ja ja) {
        Bi.e("config", ja);
    }

    public static void c(InterfaceC0771tq interfaceC0771tq, J1 j1) {
        interfaceC0771tq.r().G(j1);
    }

    public static Nc d(InterfaceC0527mx interfaceC0527mx) {
        Nc nc = (Nc) interfaceC0527mx.q(Fh.e, Nc.c);
        nc.getClass();
        return nc;
    }

    public static W9.b e(InterfaceC0771tq interfaceC0771tq, W9.a aVar) {
        return interfaceC0771tq.r().I(aVar);
    }

    public static Set f(InterfaceC0771tq interfaceC0771tq, W9.a aVar) {
        return interfaceC0771tq.r().e(aVar);
    }

    public static Set g(InterfaceC0771tq interfaceC0771tq) {
        return interfaceC0771tq.r().w();
    }

    public static Object h(InterfaceC0771tq interfaceC0771tq, W9.a aVar) {
        return interfaceC0771tq.r().j(aVar);
    }

    public static Object i(InterfaceC0771tq interfaceC0771tq, W9.a aVar, Object obj) {
        return interfaceC0771tq.r().q(aVar, obj);
    }

    public static Object j(InterfaceC0771tq interfaceC0771tq, W9.a aVar, W9.b bVar) {
        return interfaceC0771tq.r().a(aVar, bVar);
    }

    public static final boolean k(int i) {
        return i == 3 || i == 4;
    }

    public static float l(float f, float f2, float f3, float f4) {
        return ((f - f2) * f3) + f4;
    }

    public static int m(int i, int i2, int i3, int i4) {
        return (i * i2) + i3 + i4;
    }

    public static Object n(ArrayList arrayList, int i) {
        return arrayList.get(arrayList.size() - i);
    }

    public static String o(int i, StringBuilder sb) {
        sb.append(Hex.u2(i));
        return sb.toString();
    }

    public static String p(String str, int i, String str2) {
        return str + i + str2;
    }

    public static String q(String str, String str2) {
        return str + str2;
    }

    public static String r(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static /* synthetic */ void s(int i, String str) {
        if (i == 0) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            String name = Bi.class.getName();
            int i2 = 0;
            while (!stackTrace[i2].getClassName().equals(name)) {
                i2++;
            }
            while (stackTrace[i2].getClassName().equals(name)) {
                i2++;
            }
            StackTraceElement stackTraceElement = stackTrace[i2];
            NullPointerException nullPointerException = new NullPointerException("Parameter specified as non-null is null: method " + stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + ", parameter " + str);
            Bi.f(nullPointerException, Bi.class.getName());
            throw nullPointerException;
        }
    }

    public static /* synthetic */ void t(m.d dVar) {
        if (dVar != null) {
            dVar.toString();
        }
    }

    public static /* synthetic */ void u(Object obj) {
        if (obj != null) {
            obj.toString();
        }
    }

    public static Zn v(W9 w9, W9 w10) {
        if (w9 == null && w10 == null) {
            return Zn.G;
        }
        Hm hmM = w10 != null ? Hm.M(w10) : Hm.L();
        if (w9 != null) {
            for (W9.a<?> aVar : w9.w()) {
                S3 s3 = Lh.n;
                if (aVar == s3 || (aVar != null && aVar.equals(s3))) {
                    Uq uq = (Uq) w9.j(aVar);
                    Uq uq2 = (Uq) w10.j(aVar);
                    W9.b bVarI = w9.I(aVar);
                    if (uq == null) {
                        uq = uq2;
                    } else if (uq2 != null) {
                        C0548ni c0548ni = uq.a;
                        if (c0548ni == null) {
                            c0548ni = uq2.a;
                        }
                        C0437kf c0437kf = uq.b;
                        if (c0437kf == null) {
                            c0437kf = uq2.b;
                        }
                        int i = uq.c;
                        if (i == 0) {
                            i = uq2.c;
                        }
                        uq2 = new Uq(c0548ni, c0437kf, i);
                        uq = uq2;
                    }
                    hmM.N(aVar, bVarI, uq);
                } else {
                    hmM.N(aVar, w9.I(aVar), w9.j(aVar));
                }
            }
        }
        return Zn.K(hmM);
    }

    public static /* synthetic */ String w(int i) {
        switch (i) {
            case 1:
                return "INITIALIZED";
            case 2:
                return "PENDING_OPEN";
            case 3:
                return "OPENING";
            case 4:
                return "OPENED";
            case 5:
                return "CONFIGURED";
            case 6:
                return "CLOSING";
            case 7:
                return "REOPENING";
            case 8:
                return "RELEASING";
            case 9:
                return "RELEASED";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String x(int i) {
        switch (i) {
            case 1:
                return "INITIALIZED";
            case 2:
                return "PENDING_OPEN";
            case 3:
                return "OPENING";
            case 4:
                return "OPENED";
            case 5:
                return "CONFIGURED";
            case 6:
                return "CLOSING";
            case 7:
                return "REOPENING";
            case 8:
                return "RELEASING";
            case 9:
                return "RELEASED";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String y(int i) {
        switch (i) {
            case 1:
                return "UNINITIALIZED";
            case 2:
                return "INITIALIZED";
            case 3:
                return "GET_SURFACE";
            case 4:
                return "OPENING";
            case 5:
                return "OPENED";
            case 6:
                return "CLOSED";
            case 7:
                return "RELEASING";
            case 8:
                return "RELEASED";
            default:
                return "null";
        }
    }

    public static /* synthetic */ int z(String str) {
        if (str == null) {
            throw new NullPointerException("Name is null");
        }
        if (str.equals("OFF")) {
            return 1;
        }
        if (str.equals("FADE")) {
            return 2;
        }
        if (str.equals("HIDE")) {
            return 3;
        }
        throw new IllegalArgumentException("No enum constant ru.playsoftware.j2meloader.bubble.BubbleAutoHideMode.".concat(str));
    }

    @Override // defpackage.InterfaceC0654qg
    /* JADX INFO: renamed from: apply */
    public Object mo0apply(Object obj) {
        switch (this.b) {
            case 8:
                return Boolean.TRUE;
            default:
                C0690rh.c cVar = C0690rh.w;
                return null;
        }
    }
}
