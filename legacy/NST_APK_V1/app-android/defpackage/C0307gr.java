package defpackage;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: gr, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ResultReceiver.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
@SuppressLint({"BanParcelableUsage"})
public class C0307gr implements Parcelable {
    public static final Parcelable.Creator<C0307gr> CREATOR = new a();
    public InterfaceC0333hh b;

    /* JADX INFO: renamed from: gr$a */
    /* JADX INFO: compiled from: ResultReceiver.java */
    public class a implements Parcelable.Creator<C0307gr> {
        @Override // android.os.Parcelable.Creator
        public final C0307gr createFromParcel(Parcel parcel) {
            return new C0307gr(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final C0307gr[] newArray(int i) {
            return new C0307gr[i];
        }
    }

    /* JADX INFO: renamed from: gr$b */
    /* JADX INFO: compiled from: ResultReceiver.java */
    public class b extends InterfaceC0333hh.a {
        public b() {
        }
    }

    public C0307gr(Parcel parcel) {
        InterfaceC0333hh c0053a;
        IBinder strongBinder = parcel.readStrongBinder();
        int i = InterfaceC0333hh.a.a;
        if (strongBinder == null) {
            c0053a = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("android.support.v4.os.IResultReceiver");
            c0053a = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC0333hh)) ? new InterfaceC0333hh.a.C0053a(strongBinder) : (InterfaceC0333hh) iInterfaceQueryLocalInterface;
        }
        this.b = c0053a;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            try {
                if (this.b == null) {
                    this.b = new b();
                }
                parcel.writeStrongBinder(this.b.asBinder());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void l(int i, Bundle bundle) {
    }
}
