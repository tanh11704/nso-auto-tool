package defpackage;

import java.lang.reflect.Field;
import java.util.Locale;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ne, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FieldNamingPolicy.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class EnumC0544ne implements InterfaceC0580oe {
    public static final a b;
    public static final /* synthetic */ EnumC0544ne[] c;

    /* JADX INFO: renamed from: ne$a */
    /* JADX INFO: compiled from: FieldNamingPolicy.java */
    public final enum a extends EnumC0544ne {
        public a() {
            super("IDENTITY", 0);
        }

        @Override // defpackage.InterfaceC0580oe
        public final String a(Field field) {
            return field.getName();
        }
    }

    static {
        a aVar = new a();
        b = aVar;
        c = new EnumC0544ne[]{aVar, new EnumC0544ne() { // from class: ne.b
            @Override // defpackage.InterfaceC0580oe
            public final String a(Field field) {
                return EnumC0544ne.c(field.getName());
            }
        }, new EnumC0544ne() { // from class: ne.c
            @Override // defpackage.InterfaceC0580oe
            public final String a(Field field) {
                return EnumC0544ne.c(EnumC0544ne.b(field.getName(), ' '));
            }
        }, new EnumC0544ne() { // from class: ne.d
            @Override // defpackage.InterfaceC0580oe
            public final String a(Field field) {
                return EnumC0544ne.b(field.getName(), '_').toUpperCase(Locale.ENGLISH);
            }
        }, new EnumC0544ne() { // from class: ne.e
            @Override // defpackage.InterfaceC0580oe
            public final String a(Field field) {
                return EnumC0544ne.b(field.getName(), '_').toLowerCase(Locale.ENGLISH);
            }
        }, new EnumC0544ne() { // from class: ne.f
            @Override // defpackage.InterfaceC0580oe
            public final String a(Field field) {
                return EnumC0544ne.b(field.getName(), '-').toLowerCase(Locale.ENGLISH);
            }
        }, new EnumC0544ne() { // from class: ne.g
            @Override // defpackage.InterfaceC0580oe
            public final String a(Field field) {
                return EnumC0544ne.b(field.getName(), '.').toLowerCase(Locale.ENGLISH);
            }
        }};
    }

    public EnumC0544ne() {
        throw null;
    }

    public EnumC0544ne(String str, int i) {
        super(str, i);
    }

    public static String b(String str, char c2) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isUpperCase(cCharAt) && sb.length() != 0) {
                sb.append(c2);
            }
            sb.append(cCharAt);
        }
        return sb.toString();
    }

    public static String c(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isLetter(cCharAt)) {
                if (Character.isUpperCase(cCharAt)) {
                    return str;
                }
                char upperCase = Character.toUpperCase(cCharAt);
                if (i == 0) {
                    return upperCase + str.substring(1);
                }
                return str.substring(0, i) + upperCase + str.substring(i + 1);
            }
        }
        return str;
    }

    public static EnumC0544ne valueOf(String str) {
        return (EnumC0544ne) Enum.valueOf(EnumC0544ne.class, str);
    }

    public static EnumC0544ne[] values() {
        return (EnumC0544ne[]) c.clone();
    }
}
