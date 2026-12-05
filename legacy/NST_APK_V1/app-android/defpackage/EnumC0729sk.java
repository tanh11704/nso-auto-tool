package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: sk, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LongSerializationPolicy.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class EnumC0729sk {
    public static final a b;
    public static final /* synthetic */ EnumC0729sk[] c;

    /* JADX INFO: renamed from: sk$a */
    /* JADX INFO: compiled from: LongSerializationPolicy.java */
    public final enum a extends EnumC0729sk {
        public a() {
            super("DEFAULT", 0);
        }
    }

    static {
        a aVar = new a();
        b = aVar;
        c = new EnumC0729sk[]{aVar, new EnumC0729sk() { // from class: sk.b
        }};
    }

    public EnumC0729sk() {
        throw null;
    }

    public EnumC0729sk(String str, int i) {
        super(str, i);
    }

    public static EnumC0729sk valueOf(String str) {
        return (EnumC0729sk) Enum.valueOf(EnumC0729sk.class, str);
    }

    public static EnumC0729sk[] values() {
        return (EnumC0729sk[]) c.clone();
    }
}
