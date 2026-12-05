package defpackage;

import android.text.TextUtils;

/* JADX INFO: compiled from: NewFolderFragment.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Xm extends Zm {
    @Override // defpackage.Zm
    public final boolean i0(String str) {
        return (TextUtils.isEmpty(str) || str.contains("/") || str.equals(".") || str.equals("..")) ? false : true;
    }
}
