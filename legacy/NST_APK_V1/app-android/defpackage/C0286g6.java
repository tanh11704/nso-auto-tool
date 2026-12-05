package defpackage;

import java.util.HashMap;

/* JADX INFO: renamed from: g6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Camera2EncoderProfilesProvider.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0286g6 {
    public C0286g6(String str) {
        new HashMap();
        try {
            Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            C0622pk.g("Camera2EncoderProfilesProvider", "Camera id is not an integer: " + str + ", unable to create Camera2EncoderProfilesProvider");
        }
    }
}
