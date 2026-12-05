package defpackage;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: FragmentState.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
@SuppressLint({"BanParcelableUsage"})
public final class Gf implements Parcelable {
    public static final Parcelable.Creator<Gf> CREATOR = new a();
    public final String b;
    public final String c;
    public final boolean d;
    public final int e;
    public final int f;
    public final String g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final Bundle k;
    public final boolean l;
    public final int m;
    public Bundle n;

    /* JADX INFO: compiled from: FragmentState.java */
    public class a implements Parcelable.Creator<Gf> {
        @Override // android.os.Parcelable.Creator
        public final Gf createFromParcel(Parcel parcel) {
            return new Gf(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final Gf[] newArray(int i) {
            return new Gf[i];
        }
    }

    public Gf(ComponentCallbacksC0760tf componentCallbacksC0760tf) {
        this.b = componentCallbacksC0760tf.getClass().getName();
        this.c = componentCallbacksC0760tf.f;
        this.d = componentCallbacksC0760tf.n;
        this.e = componentCallbacksC0760tf.w;
        this.f = componentCallbacksC0760tf.x;
        this.g = componentCallbacksC0760tf.y;
        this.h = componentCallbacksC0760tf.B;
        this.i = componentCallbacksC0760tf.m;
        this.j = componentCallbacksC0760tf.A;
        this.k = componentCallbacksC0760tf.g;
        this.l = componentCallbacksC0760tf.z;
        this.m = componentCallbacksC0760tf.O.ordinal();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.b);
        sb.append(" (");
        sb.append(this.c);
        sb.append(")}:");
        if (this.d) {
            sb.append(" fromLayout");
        }
        int i = this.f;
        if (i != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(i));
        }
        String str = this.g;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(str);
        }
        if (this.h) {
            sb.append(" retainInstance");
        }
        if (this.i) {
            sb.append(" removing");
        }
        if (this.j) {
            sb.append(" detached");
        }
        if (this.l) {
            sb.append(" hidden");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeInt(this.d ? 1 : 0);
        parcel.writeInt(this.e);
        parcel.writeInt(this.f);
        parcel.writeString(this.g);
        parcel.writeInt(this.h ? 1 : 0);
        parcel.writeInt(this.i ? 1 : 0);
        parcel.writeInt(this.j ? 1 : 0);
        parcel.writeBundle(this.k);
        parcel.writeInt(this.l ? 1 : 0);
        parcel.writeBundle(this.n);
        parcel.writeInt(this.m);
    }

    public Gf(Parcel parcel) {
        this.b = parcel.readString();
        this.c = parcel.readString();
        this.d = parcel.readInt() != 0;
        this.e = parcel.readInt();
        this.f = parcel.readInt();
        this.g = parcel.readString();
        this.h = parcel.readInt() != 0;
        this.i = parcel.readInt() != 0;
        this.j = parcel.readInt() != 0;
        this.k = parcel.readBundle();
        this.l = parcel.readInt() != 0;
        this.n = parcel.readBundle();
        this.m = parcel.readInt();
    }
}
