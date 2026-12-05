package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcelable;
import defpackage.AbstractC0850vx;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(AbstractC0850vx abstractC0850vx) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.a = abstractC0850vx.j(iconCompat.a, 1);
        byte[] bArrF = iconCompat.c;
        if (abstractC0850vx.h(2)) {
            bArrF = abstractC0850vx.f();
        }
        iconCompat.c = bArrF;
        Parcelable parcelableK = iconCompat.d;
        if (abstractC0850vx.h(3)) {
            parcelableK = abstractC0850vx.k();
        }
        iconCompat.d = parcelableK;
        iconCompat.e = abstractC0850vx.j(iconCompat.e, 4);
        iconCompat.f = abstractC0850vx.j(iconCompat.f, 5);
        Parcelable parcelableK2 = iconCompat.g;
        if (abstractC0850vx.h(6)) {
            parcelableK2 = abstractC0850vx.k();
        }
        iconCompat.g = (ColorStateList) parcelableK2;
        String strL = iconCompat.i;
        if (abstractC0850vx.h(7)) {
            strL = abstractC0850vx.l();
        }
        iconCompat.i = strL;
        String strL2 = iconCompat.j;
        if (abstractC0850vx.h(8)) {
            strL2 = abstractC0850vx.l();
        }
        iconCompat.j = strL2;
        iconCompat.h = PorterDuff.Mode.valueOf(iconCompat.i);
        switch (iconCompat.a) {
            case -1:
                Parcelable parcelable = iconCompat.d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                iconCompat.b = parcelable;
                return iconCompat;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.d;
                if (parcelable2 != null) {
                    iconCompat.b = parcelable2;
                } else {
                    byte[] bArr = iconCompat.c;
                    iconCompat.b = bArr;
                    iconCompat.a = 3;
                    iconCompat.e = 0;
                    iconCompat.f = bArr.length;
                }
                return iconCompat;
            case 2:
            case 4:
            case 6:
                String str = new String(iconCompat.c, Charset.forName("UTF-16"));
                iconCompat.b = str;
                if (iconCompat.a == 2 && iconCompat.j == null) {
                    iconCompat.j = str.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.b = iconCompat.c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, AbstractC0850vx abstractC0850vx) {
        abstractC0850vx.getClass();
        iconCompat.i = iconCompat.h.name();
        switch (iconCompat.a) {
            case -1:
                iconCompat.d = (Parcelable) iconCompat.b;
                break;
            case 1:
            case 5:
                iconCompat.d = (Parcelable) iconCompat.b;
                break;
            case 2:
                iconCompat.c = ((String) iconCompat.b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.c = (byte[]) iconCompat.b;
                break;
            case 4:
            case 6:
                iconCompat.c = iconCompat.b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i = iconCompat.a;
        if (-1 != i) {
            abstractC0850vx.s(i, 1);
        }
        byte[] bArr = iconCompat.c;
        if (bArr != null) {
            abstractC0850vx.n(2);
            abstractC0850vx.p(bArr);
        }
        Parcelable parcelable = iconCompat.d;
        if (parcelable != null) {
            abstractC0850vx.n(3);
            abstractC0850vx.t(parcelable);
        }
        int i2 = iconCompat.e;
        if (i2 != 0) {
            abstractC0850vx.s(i2, 4);
        }
        int i3 = iconCompat.f;
        if (i3 != 0) {
            abstractC0850vx.s(i3, 5);
        }
        ColorStateList colorStateList = iconCompat.g;
        if (colorStateList != null) {
            abstractC0850vx.n(6);
            abstractC0850vx.t(colorStateList);
        }
        String str = iconCompat.i;
        if (str != null) {
            abstractC0850vx.n(7);
            abstractC0850vx.u(str);
        }
        String str2 = iconCompat.j;
        if (str2 != null) {
            abstractC0850vx.n(8);
            abstractC0850vx.u(str2);
        }
    }
}
