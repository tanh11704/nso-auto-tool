package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcelable;
import androidx.core.graphics.drawable.IconCompat;
import defpackage.AbstractC0850vx;
import defpackage.InterfaceC0922xx;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(AbstractC0850vx abstractC0850vx) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        InterfaceC0922xx interfaceC0922xxM = remoteActionCompat.a;
        if (abstractC0850vx.h(1)) {
            interfaceC0922xxM = abstractC0850vx.m();
        }
        remoteActionCompat.a = (IconCompat) interfaceC0922xxM;
        CharSequence charSequenceG = remoteActionCompat.b;
        if (abstractC0850vx.h(2)) {
            charSequenceG = abstractC0850vx.g();
        }
        remoteActionCompat.b = charSequenceG;
        CharSequence charSequenceG2 = remoteActionCompat.c;
        if (abstractC0850vx.h(3)) {
            charSequenceG2 = abstractC0850vx.g();
        }
        remoteActionCompat.c = charSequenceG2;
        Parcelable parcelableK = remoteActionCompat.d;
        if (abstractC0850vx.h(4)) {
            parcelableK = abstractC0850vx.k();
        }
        remoteActionCompat.d = (PendingIntent) parcelableK;
        boolean zE = remoteActionCompat.e;
        if (abstractC0850vx.h(5)) {
            zE = abstractC0850vx.e();
        }
        remoteActionCompat.e = zE;
        boolean zE2 = remoteActionCompat.f;
        if (abstractC0850vx.h(6)) {
            zE2 = abstractC0850vx.e();
        }
        remoteActionCompat.f = zE2;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, AbstractC0850vx abstractC0850vx) {
        abstractC0850vx.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        abstractC0850vx.n(1);
        abstractC0850vx.v(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        abstractC0850vx.n(2);
        abstractC0850vx.q(charSequence);
        CharSequence charSequence2 = remoteActionCompat.c;
        abstractC0850vx.n(3);
        abstractC0850vx.q(charSequence2);
        PendingIntent pendingIntent = remoteActionCompat.d;
        abstractC0850vx.n(4);
        abstractC0850vx.t(pendingIntent);
        boolean z = remoteActionCompat.e;
        abstractC0850vx.n(5);
        abstractC0850vx.o(z);
        boolean z2 = remoteActionCompat.f;
        abstractC0850vx.n(6);
        abstractC0850vx.o(z2);
    }
}
