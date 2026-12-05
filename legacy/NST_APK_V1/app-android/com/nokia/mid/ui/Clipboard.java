package com.nokia.mid.ui;

import android.content.ClipData;
import android.content.ClipboardManager;
import javax.microedition.util.ContextHolder;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class Clipboard {
    private static final ClipboardManager clipboardmgr = (ClipboardManager) ContextHolder.getActivity().getSystemService("clipboard");

    public static String copyFromClipboard() {
        ClipboardManager clipboardManager = clipboardmgr;
        return (clipboardManager.hasPrimaryClip() && clipboardManager.getPrimaryClipDescription().hasMimeType("text/plain")) ? clipboardManager.getPrimaryClip().getItemAt(0).getText().toString() : "";
    }

    public static void copyToClipboard(String str) {
        clipboardmgr.setPrimaryClip(ClipData.newPlainText("", str));
    }
}
