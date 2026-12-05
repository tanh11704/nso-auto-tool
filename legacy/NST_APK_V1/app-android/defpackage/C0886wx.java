package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: wx, reason: case insensitive filesystem */
/* JADX INFO: compiled from: VersionedParcelParcel.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0886wx extends AbstractC0850vx {
    public final SparseIntArray d;
    public final Parcel e;
    public final int f;
    public final int g;
    public final String h;
    public int i;
    public int j;
    public int k;

    public C0886wx(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new C0497m3(), new C0497m3(), new C0497m3());
    }

    @Override // defpackage.AbstractC0850vx
    public final C0886wx a() {
        Parcel parcel = this.e;
        int iDataPosition = parcel.dataPosition();
        int i = this.j;
        if (i == this.f) {
            i = this.g;
        }
        return new C0886wx(parcel, iDataPosition, i, Yt.d(new StringBuilder(), this.h, "  "), this.a, this.b, this.c);
    }

    @Override // defpackage.AbstractC0850vx
    public final boolean e() {
        return this.e.readInt() != 0;
    }

    @Override // defpackage.AbstractC0850vx
    public final byte[] f() {
        Parcel parcel = this.e;
        int i = parcel.readInt();
        if (i < 0) {
            return null;
        }
        byte[] bArr = new byte[i];
        parcel.readByteArray(bArr);
        return bArr;
    }

    @Override // defpackage.AbstractC0850vx
    public final CharSequence g() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.e);
    }

    @Override // defpackage.AbstractC0850vx
    public final boolean h(int i) {
        while (this.j < this.g) {
            int i2 = this.k;
            if (i2 == i) {
                return true;
            }
            if (String.valueOf(i2).compareTo(String.valueOf(i)) > 0) {
                return false;
            }
            int i3 = this.j;
            Parcel parcel = this.e;
            parcel.setDataPosition(i3);
            int i4 = parcel.readInt();
            this.k = parcel.readInt();
            this.j += i4;
        }
        return this.k == i;
    }

    @Override // defpackage.AbstractC0850vx
    public final int i() {
        return this.e.readInt();
    }

    @Override // defpackage.AbstractC0850vx
    public final <T extends Parcelable> T k() {
        return (T) this.e.readParcelable(C0886wx.class.getClassLoader());
    }

    @Override // defpackage.AbstractC0850vx
    public final String l() {
        return this.e.readString();
    }

    @Override // defpackage.AbstractC0850vx
    public final void n(int i) {
        w();
        this.i = i;
        this.d.put(i, this.e.dataPosition());
        r(0);
        r(i);
    }

    @Override // defpackage.AbstractC0850vx
    public final void o(boolean z) {
        this.e.writeInt(z ? 1 : 0);
    }

    @Override // defpackage.AbstractC0850vx
    public final void p(byte[] bArr) {
        Parcel parcel = this.e;
        if (bArr == null) {
            parcel.writeInt(-1);
        } else {
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
        }
    }

    @Override // defpackage.AbstractC0850vx
    public final void q(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.e, 0);
    }

    @Override // defpackage.AbstractC0850vx
    public final void r(int i) {
        this.e.writeInt(i);
    }

    @Override // defpackage.AbstractC0850vx
    public final void t(Parcelable parcelable) {
        this.e.writeParcelable(parcelable, 0);
    }

    @Override // defpackage.AbstractC0850vx
    public final void u(String str) {
        this.e.writeString(str);
    }

    public final void w() {
        int i = this.i;
        if (i >= 0) {
            int i2 = this.d.get(i);
            Parcel parcel = this.e;
            int iDataPosition = parcel.dataPosition();
            parcel.setDataPosition(i2);
            parcel.writeInt(iDataPosition - i2);
            parcel.setDataPosition(iDataPosition);
        }
    }

    public C0886wx(Parcel parcel, int i, int i2, String str, C0497m3<String, Method> c0497m3, C0497m3<String, Method> c0497m4, C0497m3<String, Class> c0497m5) {
        super(c0497m3, c0497m4, c0497m5);
        this.d = new SparseIntArray();
        this.i = -1;
        this.k = -1;
        this.e = parcel;
        this.f = i;
        this.g = i2;
        this.j = i;
        this.h = str;
    }
}
