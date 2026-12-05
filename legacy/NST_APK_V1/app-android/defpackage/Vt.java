package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Strings.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Vt extends Tt {
    public static boolean K(CharSequence charSequence, CharSequence charSequence2) {
        Bi.e("<this>", charSequence);
        Bi.e("other", charSequence2);
        if (charSequence2 instanceof String) {
            if (O(charSequence, (String) charSequence2, 0, false, 2) < 0) {
                return false;
            }
        } else if (N(charSequence, charSequence2, 0, charSequence.length(), false, false) < 0) {
            return false;
        }
        return true;
    }

    public static final int L(CharSequence charSequence) {
        Bi.e("<this>", charSequence);
        return charSequence.length() - 1;
    }

    public static final int M(CharSequence charSequence, String str, int i, boolean z) {
        Bi.e("<this>", charSequence);
        Bi.e("string", str);
        return (z || !(charSequence instanceof String)) ? N(charSequence, str, i, charSequence.length(), z, false) : ((String) charSequence).indexOf(str, i);
    }

    public static final int N(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        C0871wi c0871wi;
        if (z2) {
            int iL = L(charSequence);
            if (i > iL) {
                i = iL;
            }
            if (i2 < 0) {
                i2 = 0;
            }
            c0871wi = new C0871wi(i, i2, -1);
        } else {
            if (i < 0) {
                i = 0;
            }
            int length = charSequence.length();
            if (i2 > length) {
                i2 = length;
            }
            c0871wi = new C0943yi(i, i2);
        }
        boolean z3 = charSequence instanceof String;
        int i3 = c0871wi.d;
        int i4 = c0871wi.c;
        int i5 = c0871wi.b;
        if (z3 && (charSequence2 instanceof String)) {
            if ((i3 > 0 && i5 <= i4) || (i3 < 0 && i4 <= i5)) {
                while (!P(0, i, ((String) charSequence2).length(), (String) charSequence2, (String) charSequence, z)) {
                    if (i5 != i4) {
                        i5 += i3;
                    }
                }
                return i5;
            }
        } else if ((i3 > 0 && i5 <= i4) || (i3 < 0 && i4 <= i5)) {
            while (!Q(charSequence2, charSequence, i5, charSequence2.length(), z)) {
                if (i5 != i4) {
                    i5 += i3;
                }
            }
            return i5;
        }
        return -1;
    }

    public static /* synthetic */ int O(CharSequence charSequence, String str, int i, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return M(charSequence, str, i, z);
    }

    public static final boolean P(int i, int i2, int i3, String str, String str2, boolean z) {
        Bi.e("<this>", str);
        Bi.e("other", str2);
        return !z ? str.regionMatches(i, str2, i2, i3) : str.regionMatches(z, i, str2, i2, i3);
    }

    public static final boolean Q(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z) {
        char upperCase;
        char upperCase2;
        Bi.e("<this>", charSequence);
        Bi.e("other", charSequence2);
        if (i < 0 || charSequence.length() - i2 < 0 || i > charSequence2.length() - i2) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            char cCharAt = charSequence.charAt(i3);
            char cCharAt2 = charSequence2.charAt(i + i3);
            if (cCharAt != cCharAt2 && (!z || ((upperCase = Character.toUpperCase(cCharAt)) != (upperCase2 = Character.toUpperCase(cCharAt2)) && Character.toLowerCase(upperCase) != Character.toLowerCase(upperCase2)))) {
                return false;
            }
        }
        return true;
    }

    public static String R(String str, String str2) {
        Bi.e("oldValue", str2);
        int iM = M(str, str2, 0, false);
        if (iM < 0) {
            return str;
        }
        int length = str2.length();
        int i = length >= 1 ? length : 1;
        int length2 = str.length() - length;
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        int i2 = 0;
        do {
            sb.append((CharSequence) str, i2, iM);
            sb.append("");
            i2 = iM + length;
            if (iM >= str.length()) {
                break;
            }
            iM = M(str, str2, iM + i, false);
        } while (iM > 0);
        sb.append((CharSequence) str, i2, str.length());
        String string = sb.toString();
        Bi.d("stringBuilder.append(this, i, length).toString()", string);
        return string;
    }

    public static List S(CharSequence charSequence, String[] strArr, int i, int i2) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        Bi.e("<this>", charSequence);
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                if (i < 0) {
                    throw new IllegalArgumentException(Yt.c(i, "Limit must be non-negative, but was ").toString());
                }
                int iM = M(charSequence, str, 0, false);
                if (iM == -1 || i == 1) {
                    return C0505mb.D(charSequence.toString());
                }
                boolean z = i > 0;
                int i3 = 10;
                if (z && i <= 10) {
                    i3 = i;
                }
                ArrayList arrayList = new ArrayList(i3);
                int length = 0;
                do {
                    arrayList.add(charSequence.subSequence(length, iM).toString());
                    length = str.length() + iM;
                    if (z && arrayList.size() == i - 1) {
                        break;
                    }
                    iM = M(charSequence, str, length, false);
                } while (iM != -1);
                arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
                return arrayList;
            }
        }
        if (i < 0) {
            throw new IllegalArgumentException(Yt.c(i, "Limit must be non-negative, but was ").toString());
        }
        Pb pb = new Pb(charSequence, 0, i, new Ut(C0641q3.A(strArr), false));
        ArrayList arrayList2 = new ArrayList(C0539n9.S(new C0236es(pb)));
        for (C0943yi c0943yi : pb) {
            Bi.e("range", c0943yi);
            arrayList2.add(charSequence.subSequence(c0943yi.b, c0943yi.c + 1).toString());
        }
        return arrayList2;
    }

    public static boolean T(String str, String str2) {
        Bi.e("<this>", str);
        Bi.e("prefix", str2);
        return str.startsWith(str2);
    }

    public static String U(String str) {
        Bi.e("<this>", str);
        Bi.e("missingDelimiterValue", str);
        int iLastIndexOf = str.lastIndexOf(46, L(str));
        if (iLastIndexOf == -1) {
            return str;
        }
        String strSubstring = str.substring(iLastIndexOf + 1, str.length());
        Bi.d("this as java.lang.String…ing(startIndex, endIndex)", strSubstring);
        return strSubstring;
    }
}
