package com.mascotcapsule.micro3d.v3;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Util3D {
    static final String TAG = "micro3d";

    public static int cos(int i) {
        return sin(i + 1024);
    }

    public static int sin(int i) {
        double d = i;
        Double.isNaN(d);
        return (int) Math.round(Math.sin((d * 3.141592653589793d) / 2048.0d) * 4096.0d);
    }

    public static int sqrt(int i) {
        double d;
        if (i == 0) {
            return 0;
        }
        if (i >= 0) {
            d = i;
        } else {
            if (i > -196606) {
                return 65535;
            }
            d = ((long) i) & 4294967295L;
        }
        return (int) Math.round(Math.sqrt(d));
    }
}
