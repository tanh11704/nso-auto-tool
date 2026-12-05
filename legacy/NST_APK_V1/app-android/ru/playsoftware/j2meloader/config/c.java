package ru.playsoftware.j2meloader.config;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.InterfaceC0308gs;
import javax.microedition.media.control.MetaDataControl;
import javax.microedition.pki.CertificateException;

/* JADX INFO: compiled from: ShaderInfo.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class c implements Comparable<c>, Parcelable {
    public static final Parcelable.Creator<c> CREATOR = new a();
    public transient String b;

    @InterfaceC0308gs("fragment")
    public String c;

    @InterfaceC0308gs("vertex")
    public String d;

    @InterfaceC0308gs("name")
    String e;

    @InterfaceC0308gs(MetaDataControl.AUTHOR_KEY)
    String f;
    public transient boolean g;
    public transient boolean h;
    public final transient b[] i;

    @InterfaceC0308gs("Settings")
    public float[] j;

    /* JADX INFO: compiled from: ShaderInfo.java */
    public class a implements Parcelable.Creator<c> {
        @Override // android.os.Parcelable.Creator
        public final c createFromParcel(Parcel parcel) {
            return new c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final c[] newArray(int i) {
            return new c[i];
        }
    }

    public c() {
        this.i = new b[4];
    }

    public static boolean l(String str, String str2) {
        return str == str2 || (str != null && str.equals(str2));
    }

    @Override // java.lang.Comparable
    public final int compareTo(c cVar) {
        String str = cVar.e;
        String str2 = this.e;
        if (str2 == null) {
            return str == null ? 0 : 1;
        }
        if (str == null) {
            return -1;
        }
        return str2.toLowerCase().compareTo(str.toLowerCase());
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        return l(this.e, cVar.e) && l(this.f, cVar.f) && l(this.c, cVar.c) && l(this.d, cVar.d);
    }

    public final int hashCode() {
        String str = this.e;
        int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
        String str2 = this.f;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.d;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:10:0x0034  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void m(String str) {
        int iIndexOf = str.indexOf(61);
        byte b2 = 4;
        if (iIndexOf < 4) {
        }
        int i = iIndexOf + 1;
        String strTrim = str.substring(0, iIndexOf).trim();
        if (i > str.length()) {
            return;
        }
        String strTrim2 = str.substring(i).trim();
        strTrim.getClass();
        b[] bVarArr = this.i;
        switch (strTrim.hashCode()) {
            case -1736073788:
                if (!strTrim.equals("Vertex")) {
                    b2 = -1;
                } else {
                    b2 = 0;
                }
                break;
            case -1585625488:
                if (!strTrim.equals("Fragment")) {
                    b2 = -1;
                } else {
                    b2 = 1;
                }
                break;
            case -964295916:
                if (!strTrim.equals("SettingMaxValue1")) {
                    b2 = -1;
                } else {
                    b2 = 2;
                }
                break;
            case -964295915:
                if (!strTrim.equals("SettingMaxValue2")) {
                    b2 = -1;
                } else {
                    b2 = 3;
                }
                break;
            case -964295914:
                if (!strTrim.equals("SettingMaxValue3")) {
                    b2 = -1;
                }
                break;
            case -964295913:
                if (!strTrim.equals("SettingMaxValue4")) {
                    b2 = -1;
                } else {
                    b2 = 5;
                }
                break;
            case -191817342:
                if (!strTrim.equals("SettingMinValue1")) {
                    b2 = -1;
                } else {
                    b2 = 6;
                }
                break;
            case -191817341:
                if (!strTrim.equals("SettingMinValue2")) {
                    b2 = -1;
                } else {
                    b2 = 7;
                }
                break;
            case -191817340:
                if (!strTrim.equals("SettingMinValue3")) {
                    b2 = -1;
                } else {
                    b2 = 8;
                }
                break;
            case -191817339:
                if (!strTrim.equals("SettingMinValue4")) {
                    b2 = -1;
                } else {
                    b2 = 9;
                }
                break;
            case 2420395:
                if (!strTrim.equals("Name")) {
                    b2 = -1;
                } else {
                    b2 = 10;
                }
                break;
            case 522352748:
                if (!strTrim.equals("Upscaling")) {
                    b2 = -1;
                } else {
                    b2 = CertificateException.BROKEN_CHAIN;
                }
                break;
            case 664903350:
                if (!strTrim.equals("SettingName1")) {
                    b2 = -1;
                } else {
                    b2 = CertificateException.ROOT_CA_EXPIRED;
                }
                break;
            case 664903351:
                if (!strTrim.equals("SettingName2")) {
                    b2 = -1;
                } else {
                    b2 = CertificateException.UNSUPPORTED_PUBLIC_KEY_TYPE;
                }
                break;
            case 664903352:
                if (!strTrim.equals("SettingName3")) {
                    b2 = -1;
                } else {
                    b2 = CertificateException.VERIFICATION_FAILED;
                }
                break;
            case 664903353:
                if (!strTrim.equals("SettingName4")) {
                    b2 = -1;
                } else {
                    b2 = 15;
                }
                break;
            case 670079637:
                if (!strTrim.equals("SettingStep1")) {
                    b2 = -1;
                } else {
                    b2 = 16;
                }
                break;
            case 670079638:
                if (!strTrim.equals("SettingStep2")) {
                    b2 = -1;
                } else {
                    b2 = 17;
                }
                break;
            case 670079639:
                if (!strTrim.equals("SettingStep3")) {
                    b2 = -1;
                } else {
                    b2 = 18;
                }
                break;
            case 670079640:
                if (!strTrim.equals("SettingStep4")) {
                    b2 = -1;
                } else {
                    b2 = 19;
                }
                break;
            case 1272316465:
                if (!strTrim.equals("SettingDefaultValue1")) {
                    b2 = -1;
                } else {
                    b2 = 20;
                }
                break;
            case 1272316466:
                if (!strTrim.equals("SettingDefaultValue2")) {
                    b2 = -1;
                } else {
                    b2 = 21;
                }
                break;
            case 1272316467:
                if (!strTrim.equals("SettingDefaultValue3")) {
                    b2 = -1;
                } else {
                    b2 = 22;
                }
                break;
            case 1272316468:
                if (!strTrim.equals("SettingDefaultValue4")) {
                    b2 = -1;
                } else {
                    b2 = 23;
                }
                break;
            case 1919034541:
                if (!strTrim.equals("OutputResolution")) {
                    b2 = -1;
                } else {
                    b2 = 24;
                }
                break;
            case 1972506027:
                if (!strTrim.equals("Author")) {
                    b2 = -1;
                } else {
                    b2 = 25;
                }
                break;
            default:
                b2 = -1;
                break;
        }
        switch (b2) {
            case 0:
                this.d = strTrim2;
                break;
            case 1:
                this.c = strTrim2;
                break;
            case 2:
                if (bVarArr[0] == null) {
                    bVarArr[0] = new b();
                }
                bVarArr[0].e = Float.parseFloat(strTrim2);
                break;
            case 3:
                if (bVarArr[1] == null) {
                    bVarArr[1] = new b();
                }
                bVarArr[1].e = Float.parseFloat(strTrim2);
                break;
            case 4:
                if (bVarArr[2] == null) {
                    bVarArr[2] = new b();
                }
                bVarArr[2].e = Float.parseFloat(strTrim2);
                break;
            case 5:
                if (bVarArr[3] == null) {
                    bVarArr[3] = new b();
                }
                bVarArr[3].e = Float.parseFloat(strTrim2);
                break;
            case 6:
                if (bVarArr[0] == null) {
                    bVarArr[0] = new b();
                }
                bVarArr[0].d = Float.parseFloat(strTrim2);
                break;
            case 7:
                if (bVarArr[1] == null) {
                    bVarArr[1] = new b();
                }
                bVarArr[1].d = Float.parseFloat(strTrim2);
                break;
            case 8:
                if (bVarArr[2] == null) {
                    bVarArr[2] = new b();
                }
                bVarArr[2].d = Float.parseFloat(strTrim2);
                break;
            case 9:
                if (bVarArr[3] == null) {
                    bVarArr[3] = new b();
                }
                bVarArr[3].d = Float.parseFloat(strTrim2);
                break;
            case 10:
                this.e = strTrim2;
                break;
            case 11:
                this.h = Boolean.parseBoolean(strTrim2);
                break;
            case 12:
                if (bVarArr[0] == null) {
                    bVarArr[0] = new b();
                }
                bVarArr[0].b = strTrim2;
                break;
            case 13:
                if (bVarArr[1] == null) {
                    bVarArr[1] = new b();
                }
                bVarArr[1].b = strTrim2;
                break;
            case 14:
                if (bVarArr[2] == null) {
                    bVarArr[2] = new b();
                }
                bVarArr[2].b = strTrim2;
                break;
            case 15:
                if (bVarArr[3] == null) {
                    bVarArr[3] = new b();
                }
                bVarArr[3].b = strTrim2;
                break;
            case 16:
                if (bVarArr[0] == null) {
                    bVarArr[0] = new b();
                }
                bVarArr[0].f = Float.parseFloat(strTrim2);
                break;
            case 17:
                if (bVarArr[1] == null) {
                    bVarArr[1] = new b();
                }
                bVarArr[1].f = Float.parseFloat(strTrim2);
                break;
            case 18:
                if (bVarArr[2] == null) {
                    bVarArr[2] = new b();
                }
                bVarArr[2].f = Float.parseFloat(strTrim2);
                break;
            case 19:
                if (bVarArr[3] == null) {
                    bVarArr[3] = new b();
                }
                bVarArr[3].f = Float.parseFloat(strTrim2);
                break;
            case 20:
                if (bVarArr[0] == null) {
                    bVarArr[0] = new b();
                }
                bVarArr[0].c = Float.parseFloat(strTrim2);
                break;
            case 21:
                if (bVarArr[1] == null) {
                    bVarArr[1] = new b();
                }
                bVarArr[1].c = Float.parseFloat(strTrim2);
                break;
            case 22:
                if (bVarArr[2] == null) {
                    bVarArr[2] = new b();
                }
                bVarArr[2].c = Float.parseFloat(strTrim2);
                break;
            case 23:
                if (bVarArr[3] == null) {
                    bVarArr[3] = new b();
                }
                bVarArr[3].c = Float.parseFloat(strTrim2);
                break;
            case 24:
                this.g = Boolean.parseBoolean(strTrim2);
                break;
            case 25:
                this.f = strTrim2;
                break;
        }
    }

    public final String toString() {
        String str = this.e;
        return str == null ? "unnamed" : str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.e);
        parcel.writeString(this.f);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeByte(this.g ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.h ? (byte) 1 : (byte) 0);
        parcel.writeArray(this.i);
    }

    public c(String str, String str2) {
        this.i = new b[4];
        this.e = str;
        this.f = str2;
    }

    /* JADX INFO: compiled from: ShaderInfo.java */
    public static class b implements Parcelable {
        public static final Parcelable.Creator<b> CREATOR = new a();
        public String b;
        public float c;
        public float d;
        public float e;
        public float f;

        /* JADX INFO: compiled from: ShaderInfo.java */
        public class a implements Parcelable.Creator<b> {
            @Override // android.os.Parcelable.Creator
            public final b createFromParcel(Parcel parcel) {
                return new b(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final b[] newArray(int i) {
                return new b[i];
            }
        }

        public b(Parcel parcel) {
            this.b = parcel.readString();
            this.c = parcel.readFloat();
            this.d = parcel.readFloat();
            this.e = parcel.readFloat();
            this.f = parcel.readFloat();
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.b);
            parcel.writeFloat(this.c);
            parcel.writeFloat(this.d);
            parcel.writeFloat(this.e);
            parcel.writeFloat(this.f);
        }

        public b() {
        }
    }

    public c(Parcel parcel) {
        this.i = new b[4];
        this.e = parcel.readString();
        this.f = parcel.readString();
        this.c = parcel.readString();
        this.d = parcel.readString();
        this.g = parcel.readByte() != 0;
        this.h = parcel.readByte() != 0;
        this.i = (b[]) parcel.readParcelableArray(c.class.getClassLoader());
    }
}
