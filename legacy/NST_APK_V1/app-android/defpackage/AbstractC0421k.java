package defpackage;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbsSavedState.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
@SuppressLint({"BanParcelableUsage"})
public abstract class AbstractC0421k implements Parcelable {
    public final Parcelable b;
    public static final a c = new a();
    public static final Parcelable.Creator<AbstractC0421k> CREATOR = new b();

    /* JADX INFO: renamed from: k$a */
    /* JADX INFO: compiled from: AbsSavedState.java */
    public class a extends AbstractC0421k {
    }

    public AbstractC0421k() {
        this.b = null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.b, i);
    }

    /* JADX INFO: renamed from: k$b */
    /* JADX INFO: compiled from: AbsSavedState.java */
    public class b implements Parcelable.ClassLoaderCreator<AbstractC0421k> {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            if (parcel.readParcelable(null) == null) {
                return AbstractC0421k.c;
            }
            throw new IllegalStateException("superState must be null");
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new AbstractC0421k[i];
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        public final AbstractC0421k createFromParcel(Parcel parcel, ClassLoader classLoader) {
            if (parcel.readParcelable(classLoader) == null) {
                return AbstractC0421k.c;
            }
            throw new IllegalStateException("superState must be null");
        }
    }

    public AbstractC0421k(Parcelable parcelable) {
        if (parcelable != null) {
            this.b = parcelable == c ? null : parcelable;
            return;
        }
        throw new IllegalArgumentException("superState must not be null");
    }

    public AbstractC0421k(Parcel parcel, ClassLoader classLoader) {
        Parcelable parcelable = parcel.readParcelable(classLoader);
        this.b = parcelable == null ? c : parcelable;
    }
}
