package defpackage;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: renamed from: kb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Debug.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
@SuppressLint({"LogConditional"})
public final class C0433kb {
    public static String a(Context context, int i) {
        if (i == -1) {
            return "UNKNOWN";
        }
        try {
            return context.getResources().getResourceEntryName(i);
        } catch (Exception unused) {
            return Yt.c(i, "?");
        }
    }
}
