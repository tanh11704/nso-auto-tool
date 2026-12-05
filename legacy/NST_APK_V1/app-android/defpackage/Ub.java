package defpackage;

import android.text.SpannableStringBuilder;
import android.util.Log;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;
import ru.playsoftware.j2meloader.BuildConfig;

/* JADX INFO: compiled from: Descriptor.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Ub {
    public final boolean a;
    public final HashMap b;

    public Ub(String str) throws Vb {
        this.b = new HashMap();
        this.a = false;
        try {
            f(str);
            g();
        } catch (Exception e) {
            Log.e("Ub", str);
            throw new Vb("Bad descriptor", e);
        }
    }

    public final String a() {
        int i;
        int iIndexOf;
        HashMap map = this.b;
        String strSubstring = (String) map.get("MIDlet-Icon");
        if (strSubstring == null || strSubstring.trim().isEmpty()) {
            strSubstring = (String) map.get("MIDlet-1");
            if (strSubstring == null) {
                throw new Vb("Fail attribute 'MIDlet-1: not found'");
            }
            int iIndexOf2 = strSubstring.indexOf(44);
            if (iIndexOf2 != -1 && (iIndexOf = strSubstring.indexOf(44, (i = iIndexOf2 + 1))) != -1) {
                strSubstring = strSubstring.substring(i, iIndexOf);
            }
        }
        String strTrim = strSubstring.trim();
        if (strTrim.isEmpty()) {
            return null;
        }
        while (strTrim.charAt(0) == '/') {
            strTrim = strTrim.substring(1);
        }
        return strTrim;
    }

    public final SpannableStringBuilder b(ActivityC0868wf activityC0868wf) {
        String str;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        HashMap map = this.b;
        String str2 = (String) map.get("MIDlet-Description");
        if (str2 != null) {
            spannableStringBuilder.append((CharSequence) str2).append((CharSequence) "\n\n");
        }
        spannableStringBuilder.append(activityC0868wf.getText(2131820826)).append((CharSequence) c()).append('\n');
        spannableStringBuilder.append(activityC0868wf.getText(2131820829)).append((CharSequence) d()).append('\n');
        spannableStringBuilder.append(activityC0868wf.getText(2131820830)).append((CharSequence) e()).append('\n');
        String str3 = this.a ? (String) map.get("MIDlet-Jar-Size") : null;
        if (str3 != null) {
            SpannableStringBuilder spannableStringBuilderAppend = spannableStringBuilder.append(activityC0868wf.getText(2131820827));
            long j = Long.parseLong(str3.trim());
            DecimalFormat decimalFormat = new DecimalFormat("########.00");
            if (j >= 1024) {
                float f = j / 1024.0f;
                if (f >= 1024.0f) {
                    float f2 = f / 1024.0f;
                    if (f2 >= 1024.0f) {
                        str = decimalFormat.format(f2 / 1024.0f) + " GB";
                    } else {
                        str = decimalFormat.format(f2) + " MB";
                    }
                } else {
                    str = decimalFormat.format(f) + " KB";
                }
            } else {
                str = j + " B";
            }
            spannableStringBuilderAppend.append((CharSequence) str).append('\n');
        }
        spannableStringBuilder.append('\n');
        return spannableStringBuilder;
    }

    public final String c() {
        return (String) this.b.get("MIDlet-Name");
    }

    public final String d() {
        return (String) this.b.get("MIDlet-Vendor");
    }

    public final String e() {
        return (String) this.b.get("MIDlet-Version");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Ub)) {
            return false;
        }
        Ub ub = (Ub) obj;
        return c().equals(ub.c()) && d().equals(ub.d());
    }

    public final void f(String str) {
        String[] strArrSplit = str.split("[\\n\\r]+");
        if (strArrSplit.length == 0) {
            throw new IllegalArgumentException("Descriptor source is empty");
        }
        String str2 = strArrSplit[0];
        if (str2.charAt(0) == 65279) {
            strArrSplit[0] = str2.substring(1);
        }
        StringBuilder sb = new StringBuilder(BuildConfig.VERSION_NAME);
        int length = strArrSplit.length;
        String str3 = "Manifest-Version";
        int i = 0;
        while (true) {
            HashMap map = this.b;
            if (i >= length) {
                map.put(str3, sb.toString().trim());
                return;
            }
            String str4 = strArrSplit[i];
            if (!str4.trim().isEmpty()) {
                int iIndexOf = str4.indexOf(58);
                if (iIndexOf != -1) {
                    map.put(str3, sb.toString().trim());
                    sb.setLength(0);
                    int i2 = iIndexOf + 1;
                    String strTrim = str4.substring(0, iIndexOf).trim();
                    if (str4.charAt(i2) == ' ') {
                        i2 = iIndexOf + 2;
                    }
                    sb.append((CharSequence) str4, i2, str4.length());
                    str3 = strTrim;
                } else if (str4.charAt(0) == ' ') {
                    sb.append((CharSequence) str4, 1, str4.length());
                } else {
                    sb.append(str4);
                }
            }
            i++;
        }
    }

    public final void g() throws Vb {
        if (c() == null) {
            throw new Vb("Fail attribute 'MIDlet-Name: not found'");
        }
        if (d() == null) {
            throw new Vb("Fail attribute 'MIDlet-Vendor: not found'");
        }
        if (e() == null) {
            throw new Vb("Fail attribute 'MIDlet-Version: not found'");
        }
    }

    public final void h() throws Vb {
        boolean z = this.a;
        HashMap map = this.b;
        String str = z ? (String) map.get("MIDlet-Jar-Size") : null;
        if (str == null) {
            throw new Vb("Fail attribute 'MIDlet-Jar-Size: not found'");
        }
        String strTrim = str.trim();
        if (strTrim.isEmpty()) {
            throw new Vb("Fail attribute 'MIDlet-Jar-Size: empty value'");
        }
        try {
            Integer.parseInt(strTrim);
            map.put("MIDlet-Jar-Size", strTrim);
            String str2 = (String) map.get("MIDlet-Jar-URL");
            if (str2 == null) {
                throw new Vb("Fail attribute 'MIDlet-Jar-URL: not found'");
            }
            if (str2.trim().isEmpty()) {
                throw new Vb("Fail attribute 'MIDlet-Jar-URL: empty value'");
            }
            map.put("MIDlet-Jar-URL", str2.trim());
        } catch (NumberFormatException e) {
            throw new Vb(V0.r("Fail attribute 'MIDlet-Jar-Size: ", str, "'"), e);
        }
    }

    public final void i(File file) {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            j(fileOutputStream);
            fileOutputStream.close();
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
            } catch (Throwable th2) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                } catch (Exception unused) {
                }
            }
            throw th;
        }
    }

    public final void j(FileOutputStream fileOutputStream) throws IOException {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : this.b.entrySet()) {
            sb.append((String) entry.getKey());
            sb.append(": ");
            sb.append((String) entry.getValue());
            sb.append("\r\n");
        }
        fileOutputStream.write(sb.toString().getBytes());
    }

    public Ub(File file, boolean z) throws IOException {
        this.b = new HashMap();
        this.a = z;
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            int iAvailable = fileInputStream.available();
            byte[] bArr = new byte[iAvailable];
            int i = 0;
            while (i < iAvailable) {
                int i2 = fileInputStream.read(bArr, i, iAvailable - i);
                if (i2 < 0) {
                    throw new EOFException();
                }
                i += i2;
            }
            fileInputStream.close();
            String str = new String(bArr);
            try {
                f(str);
                if (z) {
                    h();
                }
                g();
            } catch (Exception e) {
                Log.e("Ub", str);
                throw new Vb("Bad descriptor", e);
            }
        } catch (Throwable th) {
            try {
                fileInputStream.close();
            } catch (Throwable th2) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                } catch (Exception unused) {
                }
            }
            throw th;
        }
    }
}
