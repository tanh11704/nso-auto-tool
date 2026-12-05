package defpackage;

import android.content.Context;
import android.location.LocationManager;

/* JADX INFO: compiled from: TwilightManager.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Jw {
    public static Jw d;
    public final Context a;
    public final LocationManager b;
    public final a c = new a();

    /* JADX INFO: compiled from: TwilightManager.java */
    public static class a {
        public boolean a;
        public long b;
    }

    public Jw(Context context, LocationManager locationManager) {
        this.a = context;
        this.b = locationManager;
    }
}
