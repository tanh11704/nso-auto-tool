package defpackage;

import android.hardware.camera2.params.InputConfiguration;
import android.os.Build;

/* JADX INFO: renamed from: gi, reason: case insensitive filesystem */
/* JADX INFO: compiled from: InputConfigurationCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0298gi {
    public final c a;

    /* JADX INFO: renamed from: gi$a */
    /* JADX INFO: compiled from: InputConfigurationCompat.java */
    public static class a implements c {
        public final InputConfiguration a;

        public a(Object obj) {
            this.a = (InputConfiguration) obj;
        }

        @Override // defpackage.C0298gi.c
        public final Object b() {
            return this.a;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            InputConfiguration inputConfiguration = this.a;
            Object objB = ((c) obj).b();
            return inputConfiguration == objB || (inputConfiguration != null && inputConfiguration.equals(objB));
        }

        public final int hashCode() {
            return this.a.hashCode();
        }

        public final String toString() {
            return this.a.toString();
        }
    }

    /* JADX INFO: renamed from: gi$b */
    /* JADX INFO: compiled from: InputConfigurationCompat.java */
    public static final class b extends a {
        public b(Object obj) {
            super(obj);
        }
    }

    /* JADX INFO: renamed from: gi$c */
    /* JADX INFO: compiled from: InputConfigurationCompat.java */
    public interface c {
        Object b();
    }

    public C0298gi(a aVar) {
        this.a = aVar;
    }

    public static C0298gi a(Object obj) {
        int i;
        if (obj != null && (i = Build.VERSION.SDK_INT) >= 23) {
            return i >= 31 ? new C0298gi(new b(obj)) : new C0298gi(new a(obj));
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0298gi)) {
            return false;
        }
        return this.a.equals(((C0298gi) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
