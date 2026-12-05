package defpackage;

import android.app.Notification;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: gh, reason: case insensitive filesystem */
/* JADX INFO: compiled from: INotificationSideChannel.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface InterfaceC0297gh extends IInterface {

    /* JADX INFO: renamed from: gh$a */
    /* JADX INFO: compiled from: INotificationSideChannel.java */
    public static abstract class a extends Binder implements InterfaceC0297gh {
        public static final /* synthetic */ int a = 0;

        /* JADX INFO: renamed from: gh$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: INotificationSideChannel.java */
        public static class C0052a implements InterfaceC0297gh {
            public final IBinder a;

            public C0052a(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // defpackage.InterfaceC0297gh
            public final void a(String str, int i, String str2) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.app.INotificationSideChannel");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str2);
                    this.a.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.a;
            }

            @Override // defpackage.InterfaceC0297gh
            public final void d(String str, int i, String str2, Notification notification) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.app.INotificationSideChannel");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str2);
                    if (notification != null) {
                        parcelObtain.writeInt(1);
                        notification.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.a.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }
    }

    void a(String str, int i, String str2);

    void d(String str, int i, String str2, Notification notification);
}
