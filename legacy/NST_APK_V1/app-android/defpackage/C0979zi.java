package defpackage;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: zi, reason: case insensitive filesystem */
/* JADX INFO: compiled from: IntentSenderRequest.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
@SuppressLint({"BanParcelableUsage"})
public final class C0979zi implements Parcelable {
    public static final Parcelable.Creator<C0979zi> CREATOR = new a();
    public final IntentSender b;
    public final Intent c;
    public final int d;
    public final int e;

    /* JADX INFO: renamed from: zi$a */
    /* JADX INFO: compiled from: IntentSenderRequest.java */
    public class a implements Parcelable.Creator<C0979zi> {
        @Override // android.os.Parcelable.Creator
        public final C0979zi createFromParcel(Parcel parcel) {
            return new C0979zi(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final C0979zi[] newArray(int i) {
            return new C0979zi[i];
        }
    }

    public C0979zi(IntentSender intentSender, Intent intent, int i, int i2) {
        this.b = intentSender;
        this.c = intent;
        this.d = i;
        this.e = i2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.b, i);
        parcel.writeParcelable(this.c, i);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e);
    }

    public C0979zi(Parcel parcel) {
        this.b = (IntentSender) parcel.readParcelable(IntentSender.class.getClassLoader());
        this.c = (Intent) parcel.readParcelable(Intent.class.getClassLoader());
        this.d = parcel.readInt();
        this.e = parcel.readInt();
    }
}
