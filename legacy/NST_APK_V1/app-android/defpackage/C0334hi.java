package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: renamed from: hi, reason: case insensitive filesystem */
/* JADX INFO: compiled from: InputConnectionCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0334hi extends InputConnectionWrapper {
    public final /* synthetic */ R2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0334hi(InputConnection inputConnection, R2 r2) {
        super(inputConnection, false);
        this.a = r2;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        C0404ji c0404ji = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            c0404ji = new C0404ji(new C0404ji.a(inputContentInfo));
        }
        if (this.a.d(c0404ji, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
