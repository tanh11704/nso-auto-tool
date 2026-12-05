package defpackage;

import android.annotation.SuppressLint;
import android.text.Editable;

/* JADX INFO: renamed from: gd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EmojiEditableFactory.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0293gd extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile C0293gd b;
    public static Class<?> c;

    @SuppressLint({"PrivateApi"})
    public C0293gd() {
        try {
            c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, C0293gd.class.getClassLoader());
        } catch (Throwable unused) {
        }
    }

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class<?> cls = c;
        return cls != null ? new C0559nt(cls, charSequence) : super.newEditable(charSequence);
    }
}
