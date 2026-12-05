package defpackage;

import android.annotation.SuppressLint;
import android.os.Build;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: hv, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TableInfo.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0347hv {
    public final String a = "apps";
    public final Map<String, a> b;
    public final Set<b> c;
    public final Set<d> d;

    /* JADX INFO: renamed from: hv$a */
    /* JADX INFO: compiled from: TableInfo.kt */
    public static final class a {
        public final String a;
        public final String b;
        public final boolean c;
        public final int d;
        public final String e;
        public final int f;
        public final int g;

        /* JADX INFO: renamed from: hv$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TableInfo.kt */
        public static final class C0054a {
            @SuppressLint({"SyntheticAccessor"})
            public static boolean a(String str, String str2) {
                Bi.e("current", str);
                if (str.equals(str2)) {
                    return true;
                }
                if (str.length() != 0) {
                    int i = 0;
                    int i2 = 0;
                    int i3 = 0;
                    while (i < str.length()) {
                        char cCharAt = str.charAt(i);
                        int i4 = i3 + 1;
                        if (i3 != 0 || cCharAt == '(') {
                            if (cCharAt == '(') {
                                i2++;
                            } else if (cCharAt != ')' || (i2 = i2 - 1) != 0 || i3 == str.length() - 1) {
                            }
                            i++;
                            i3 = i4;
                        }
                    }
                    if (i2 == 0) {
                        String strSubstring = str.substring(1, str.length() - 1);
                        Bi.d("this as java.lang.String…ing(startIndex, endIndex)", strSubstring);
                        int length = strSubstring.length() - 1;
                        int i5 = 0;
                        boolean z = false;
                        while (i5 <= length) {
                            char cCharAt2 = strSubstring.charAt(!z ? i5 : length);
                            boolean z2 = Character.isWhitespace(cCharAt2) || Character.isSpaceChar(cCharAt2);
                            if (z) {
                                if (!z2) {
                                    break;
                                }
                                length--;
                            } else if (z2) {
                                i5++;
                            } else {
                                z = true;
                            }
                        }
                        return Bi.a(strSubstring.subSequence(i5, length + 1).toString(), str2);
                    }
                }
                return false;
            }
        }

        public a(String str, String str2, boolean z, int i, String str3, int i2) {
            this.a = str;
            this.b = str2;
            this.c = z;
            this.d = i;
            this.e = str3;
            this.f = i2;
            Locale locale = Locale.US;
            Bi.d("US", locale);
            String upperCase = str2.toUpperCase(locale);
            Bi.d("this as java.lang.String).toUpperCase(locale)", upperCase);
            this.g = Vt.K(upperCase, "INT") ? 3 : (Vt.K(upperCase, "CHAR") || Vt.K(upperCase, "CLOB") || Vt.K(upperCase, "TEXT")) ? 2 : Vt.K(upperCase, "BLOB") ? 5 : (Vt.K(upperCase, "REAL") || Vt.K(upperCase, "FLOA") || Vt.K(upperCase, "DOUB")) ? 4 : 1;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            int i = Build.VERSION.SDK_INT;
            int i2 = this.d;
            if (i < 20) {
                if ((i2 > 0) != (((a) obj).d > 0)) {
                    return false;
                }
            } else if (i2 != ((a) obj).d) {
                return false;
            }
            a aVar = (a) obj;
            if (!Bi.a(this.a, aVar.a) || this.c != aVar.c) {
                return false;
            }
            int i3 = aVar.f;
            String str = aVar.e;
            String str2 = this.e;
            int i4 = this.f;
            if (i4 == 1 && i3 == 2 && str2 != null && !C0054a.a(str2, str)) {
                return false;
            }
            if (i4 != 2 || i3 != 1 || str == null || C0054a.a(str, str2)) {
                return (i4 == 0 || i4 != i3 || (str2 == null ? str == null : C0054a.a(str2, str))) && this.g == aVar.g;
            }
            return false;
        }

        public final int hashCode() {
            return (((((this.a.hashCode() * 31) + this.g) * 31) + (this.c ? 1231 : 1237)) * 31) + this.d;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Column{name='");
            sb.append(this.a);
            sb.append("', type='");
            sb.append(this.b);
            sb.append("', affinity='");
            sb.append(this.g);
            sb.append("', notNull=");
            sb.append(this.c);
            sb.append(", primaryKeyPosition=");
            sb.append(this.d);
            sb.append(", defaultValue='");
            String str = this.e;
            if (str == null) {
                str = "undefined";
            }
            return Yt.d(sb, str, "'}");
        }
    }

    /* JADX INFO: renamed from: hv$b */
    /* JADX INFO: compiled from: TableInfo.kt */
    public static final class b {
        public final String a;
        public final String b;
        public final String c;
        public final List<String> d;
        public final List<String> e;

        public b(String str, String str2, String str3, ArrayList arrayList, ArrayList arrayList2) {
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = arrayList;
            this.e = arrayList2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Bi.a(this.a, bVar.a) && Bi.a(this.b, bVar.b) && Bi.a(this.c, bVar.c) && Bi.a(this.d, bVar.d)) {
                return Bi.a(this.e, bVar.e);
            }
            return false;
        }

        public final int hashCode() {
            return this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31);
        }

        public final String toString() {
            return "ForeignKey{referenceTable='" + this.a + "', onDelete='" + this.b + " +', onUpdate='" + this.c + "', columnNames=" + this.d + ", referenceColumnNames=" + this.e + '}';
        }
    }

    /* JADX INFO: renamed from: hv$c */
    /* JADX INFO: compiled from: TableInfo.kt */
    public static final class c implements Comparable<c> {
        public final int b;
        public final int c;
        public final String d;
        public final String e;

        public c(String str, int i, int i2, String str2) {
            this.b = i;
            this.c = i2;
            this.d = str;
            this.e = str2;
        }

        @Override // java.lang.Comparable
        public final int compareTo(c cVar) {
            c cVar2 = cVar;
            Bi.e("other", cVar2);
            int i = this.b - cVar2.b;
            return i == 0 ? this.c - cVar2.c : i;
        }
    }

    /* JADX INFO: renamed from: hv$d */
    /* JADX INFO: compiled from: TableInfo.kt */
    public static final class d {
        public final String a;
        public final boolean b;
        public final List<String> c;
        public final List<String> d;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, java.util.Collection, java.util.List<java.lang.String>] */
        /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List<java.lang.String>] */
        /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
        public d(String str, boolean z, List<String> list, List<String> list2) {
            Bi.e("columns", list);
            Bi.e("orders", list2);
            this.a = str;
            this.b = z;
            this.c = list;
            this.d = list2;
            if (list2.isEmpty()) {
                int size = list.size();
                list2 = new ArrayList<>(size);
                for (int i = 0; i < size; i++) {
                    list2.add("ASC");
                }
            }
            this.d = list2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            if (this.b != dVar.b || !Bi.a(this.c, dVar.c) || !Bi.a(this.d, dVar.d)) {
                return false;
            }
            String str = this.a;
            boolean zT = Vt.T(str, "index_");
            String str2 = dVar.a;
            return zT ? Vt.T(str2, "index_") : str.equals(str2);
        }

        public final int hashCode() {
            String str = this.a;
            return this.d.hashCode() + ((this.c.hashCode() + ((((Vt.T(str, "index_") ? -1184239155 : str.hashCode()) * 31) + (this.b ? 1 : 0)) * 31)) * 31);
        }

        public final String toString() {
            return "Index{name='" + this.a + "', unique=" + this.b + ", columns=" + this.c + ", orders=" + this.d + "'}";
        }
    }

    public C0347hv(Map map, AbstractSet abstractSet, AbstractSet abstractSet2) {
        this.b = map;
        this.c = abstractSet;
        this.d = abstractSet2;
    }

    public final boolean equals(Object obj) {
        Set<d> set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0347hv)) {
            return false;
        }
        C0347hv c0347hv = (C0347hv) obj;
        if (!Bi.a(this.a, c0347hv.a) || !Bi.a(this.b, c0347hv.b) || !Bi.a(this.c, c0347hv.c)) {
            return false;
        }
        Set<d> set2 = this.d;
        if (set2 == null || (set = c0347hv.d) == null) {
            return true;
        }
        return Bi.a(set2, set);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "TableInfo{name='" + this.a + "', columns=" + this.b + ", foreignKeys=" + this.c + ", indices=" + this.d + '}';
    }
}
