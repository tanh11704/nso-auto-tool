package defpackage;

import java.math.BigDecimal;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: cw, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ToNumberPolicy.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class EnumC0169cw implements InterfaceC0204dw {
    public static final a b;
    public static final b c;
    public static final /* synthetic */ EnumC0169cw[] d;

    /* JADX INFO: renamed from: cw$a */
    /* JADX INFO: compiled from: ToNumberPolicy.java */
    public final enum a extends EnumC0169cw {
        public a() {
            super("DOUBLE", 0);
        }

        @Override // defpackage.InterfaceC0204dw
        public final Number a(C0227ej c0227ej) {
            return Double.valueOf(c0227ej.N());
        }
    }

    /* JADX INFO: renamed from: cw$b */
    /* JADX INFO: compiled from: ToNumberPolicy.java */
    public final enum b extends EnumC0169cw {
        public b() {
            super("LAZILY_PARSED_NUMBER", 1);
        }

        @Override // defpackage.InterfaceC0204dw
        public final Number a(C0227ej c0227ej) {
            return new C0872wj(c0227ej.U());
        }
    }

    static {
        a aVar = new a();
        b = aVar;
        b bVar = new b();
        c = bVar;
        d = new EnumC0169cw[]{aVar, bVar, new EnumC0169cw() { // from class: cw.c
            @Override // defpackage.InterfaceC0204dw
            public final Number a(C0227ej c0227ej) throws Fk {
                String strU = c0227ej.U();
                try {
                    try {
                        return Long.valueOf(Long.parseLong(strU));
                    } catch (NumberFormatException unused) {
                        Double dValueOf = Double.valueOf(strU);
                        if (dValueOf.isInfinite() || dValueOf.isNaN()) {
                            if (!c0227ej.c) {
                                throw new Fk("JSON forbids NaN and infinities: " + dValueOf + "; at path " + c0227ej.G());
                            }
                        }
                        return dValueOf;
                    }
                } catch (NumberFormatException e) {
                    StringBuilder sbN = P5.n("Cannot parse ", strU, "; at path ");
                    sbN.append(c0227ej.G());
                    throw new I9(sbN.toString(), e);
                }
            }
        }, new EnumC0169cw() { // from class: cw.d
            @Override // defpackage.InterfaceC0204dw
            public final Number a(C0227ej c0227ej) {
                String strU = c0227ej.U();
                try {
                    return new BigDecimal(strU);
                } catch (NumberFormatException e) {
                    StringBuilder sbN = P5.n("Cannot parse ", strU, "; at path ");
                    sbN.append(c0227ej.G());
                    throw new I9(sbN.toString(), e);
                }
            }
        }};
    }

    public EnumC0169cw() {
        throw null;
    }

    public EnumC0169cw(String str, int i) {
        super(str, i);
    }

    public static EnumC0169cw valueOf(String str) {
        return (EnumC0169cw) Enum.valueOf(EnumC0169cw.class, str);
    }

    public static EnumC0169cw[] values() {
        return (EnumC0169cw[]) d.clone();
    }
}
