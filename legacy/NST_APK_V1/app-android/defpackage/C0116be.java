package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: be, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExtendableSavedState.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0116be extends AbstractC0421k {
    public static final Parcelable.Creator<C0116be> CREATOR = new a();
    public final Ms<String, Bundle> d;

    /* JADX INFO: renamed from: be$a */
    /* JADX INFO: compiled from: ExtendableSavedState.java */
    public class a implements Parcelable.ClassLoaderCreator<C0116be> {
        @Override // android.os.Parcelable.ClassLoaderCreator
        public final C0116be createFromParcel(Parcel parcel, ClassLoader classLoader) {
            return new C0116be(parcel, classLoader);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new C0116be[i];
        }

        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            return new C0116be(parcel, null);
        }
    }

    public C0116be(Parcelable parcelable) {
        super(parcelable);
        this.d = new Ms<>();
    }

    public final String toString() {
        return "ExtendableSavedState{" + Integer.toHexString(System.identityHashCode(this)) + " states=" + this.d + "}";
    }

    @Override // defpackage.AbstractC0421k, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        Ms<String, Bundle> ms = this.d;
        int i2 = ms.d;
        parcel.writeInt(i2);
        String[] strArr = new String[i2];
        Bundle[] bundleArr = new Bundle[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            strArr[i3] = ms.j(i3);
            bundleArr[i3] = ms.l(i3);
        }
        parcel.writeStringArray(strArr);
        parcel.writeTypedArray(bundleArr, 0);
    }

    public C0116be(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        int i = parcel.readInt();
        String[] strArr = new String[i];
        parcel.readStringArray(strArr);
        Bundle[] bundleArr = new Bundle[i];
        parcel.readTypedArray(bundleArr, Bundle.CREATOR);
        this.d = new Ms<>(i);
        for (int i2 = 0; i2 < i; i2++) {
            this.d.put(strArr[i2], bundleArr[i2]);
        }
    }
}
