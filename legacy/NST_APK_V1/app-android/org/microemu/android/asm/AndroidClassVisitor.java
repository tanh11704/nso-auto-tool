package org.microemu.android.asm;

import defpackage.AbstractC0616pe;
import defpackage.Ul;
import defpackage.Z8;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class AndroidClassVisitor extends Z8 {
    public AndroidClassVisitor(Z8 z8) {
        super(589824, z8);
    }

    @Override // defpackage.Z8
    public void visit(int i, int i2, String str, String str2, String str3, String[] strArr) {
        super.visit(i, i2, str, str2, str3.replace("java/util/Timer", "javax/microedition/shell/custom/Timer"), strArr);
    }

    @Override // defpackage.Z8
    public AbstractC0616pe visitField(int i, String str, String str2, String str3, Object obj) {
        return super.visitField(i, str, str2.replace("java/util/Timer", "javax/microedition/shell/custom/Timer"), str3, obj);
    }

    @Override // defpackage.Z8
    public Ul visitMethod(int i, String str, String str2, String str3, String[] strArr) {
        return new AndroidMethodVisitor(super.visitMethod(i, str, str2.replace("java/util/Timer", "javax/microedition/shell/custom/Timer"), str3, strArr));
    }
}
