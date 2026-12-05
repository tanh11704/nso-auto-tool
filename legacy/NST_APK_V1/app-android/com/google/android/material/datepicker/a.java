package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.C0660qm;
import defpackage.C0706rx;
import defpackage.C0876wn;
import java.util.Arrays;

/* JADX INFO: compiled from: CalendarConstraints.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C0042a();
    public final C0660qm b;
    public final C0660qm c;
    public final c d;
    public final C0660qm e;
    public final int f;
    public final int g;
    public final int h;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CalendarConstraints.java */
    public class C0042a implements Parcelable.Creator<a> {
        @Override // android.os.Parcelable.Creator
        public final a createFromParcel(Parcel parcel) {
            return new a((C0660qm) parcel.readParcelable(C0660qm.class.getClassLoader()), (C0660qm) parcel.readParcelable(C0660qm.class.getClassLoader()), (c) parcel.readParcelable(c.class.getClassLoader()), (C0660qm) parcel.readParcelable(C0660qm.class.getClassLoader()), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public final a[] newArray(int i) {
            return new a[i];
        }
    }

    /* JADX INFO: compiled from: CalendarConstraints.java */
    public static final class b {
        public static final long f = C0706rx.a(C0660qm.l(1900, 0).g);
        public static final long g = C0706rx.a(C0660qm.l(2100, 11).g);
        public final long a;
        public final long b;
        public Long c;
        public final int d;
        public final c e;

        public b(a aVar) {
            this.a = f;
            this.b = g;
            this.e = new com.google.android.material.datepicker.b(Long.MIN_VALUE);
            this.a = aVar.b.g;
            this.b = aVar.c.g;
            this.c = Long.valueOf(aVar.e.g);
            this.d = aVar.f;
            this.e = aVar.d;
        }
    }

    /* JADX INFO: compiled from: CalendarConstraints.java */
    public interface c extends Parcelable {
        boolean e(long j);
    }

    public a(C0660qm c0660qm, C0660qm c0660qm2, c cVar, C0660qm c0660qm3, int i) {
        if (c0660qm == null) {
            throw new NullPointerException("start cannot be null");
        }
        if (c0660qm2 == null) {
            throw new NullPointerException("end cannot be null");
        }
        if (cVar == null) {
            throw new NullPointerException("validator cannot be null");
        }
        this.b = c0660qm;
        this.c = c0660qm2;
        this.e = c0660qm3;
        this.f = i;
        this.d = cVar;
        if (c0660qm3 != null && c0660qm.b.compareTo(c0660qm3.b) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (c0660qm3 != null && c0660qm3.b.compareTo(c0660qm2.b) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        if (i < 0 || i > C0706rx.e(null).getMaximum(7)) {
            throw new IllegalArgumentException("firstDayOfWeek is not valid");
        }
        this.h = c0660qm.o(c0660qm2) + 1;
        this.g = (c0660qm2.d - c0660qm.d) + 1;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.b.equals(aVar.b) && this.c.equals(aVar.c) && C0876wn.a(this.e, aVar.e) && this.f == aVar.f && this.d.equals(aVar.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.b, this.c, this.e, Integer.valueOf(this.f), this.d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.b, 0);
        parcel.writeParcelable(this.c, 0);
        parcel.writeParcelable(this.e, 0);
        parcel.writeParcelable(this.d, 0);
        parcel.writeInt(this.f);
    }
}
