package defpackage;

import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.format.DateUtils;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;

/* JADX INFO: renamed from: qm, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Month.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0660qm implements Comparable<C0660qm>, Parcelable {
    public static final Parcelable.Creator<C0660qm> CREATOR = new a();
    public final Calendar b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final long g;
    public String h;

    /* JADX INFO: renamed from: qm$a */
    /* JADX INFO: compiled from: Month.java */
    public class a implements Parcelable.Creator<C0660qm> {
        @Override // android.os.Parcelable.Creator
        public final C0660qm createFromParcel(Parcel parcel) {
            return C0660qm.l(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public final C0660qm[] newArray(int i) {
            return new C0660qm[i];
        }
    }

    public C0660qm(Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarC = C0706rx.c(calendar);
        this.b = calendarC;
        this.c = calendarC.get(2);
        this.d = calendarC.get(1);
        this.e = calendarC.getMaximum(7);
        this.f = calendarC.getActualMaximum(5);
        this.g = calendarC.getTimeInMillis();
    }

    public static C0660qm l(int i, int i2) {
        Calendar calendarE = C0706rx.e(null);
        calendarE.set(1, i);
        calendarE.set(2, i2);
        return new C0660qm(calendarE);
    }

    public static C0660qm m(long j) {
        Calendar calendarE = C0706rx.e(null);
        calendarE.setTimeInMillis(j);
        return new C0660qm(calendarE);
    }

    @Override // java.lang.Comparable
    public final int compareTo(C0660qm c0660qm) {
        return this.b.compareTo(c0660qm.b);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0660qm)) {
            return false;
        }
        C0660qm c0660qm = (C0660qm) obj;
        return this.c == c0660qm.c && this.d == c0660qm.d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.c), Integer.valueOf(this.d)});
    }

    public final String n() {
        if (this.h == null) {
            long timeInMillis = this.b.getTimeInMillis();
            this.h = Build.VERSION.SDK_INT >= 24 ? C0706rx.b("yMMMM", Locale.getDefault()).format(new Date(timeInMillis)) : DateUtils.formatDateTime(null, timeInMillis, 8228);
        }
        return this.h;
    }

    public final int o(C0660qm c0660qm) {
        if (!(this.b instanceof GregorianCalendar)) {
            throw new IllegalArgumentException("Only Gregorian calendars are supported.");
        }
        return (c0660qm.c - this.c) + ((c0660qm.d - this.d) * 12);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.d);
        parcel.writeInt(this.c);
    }
}
