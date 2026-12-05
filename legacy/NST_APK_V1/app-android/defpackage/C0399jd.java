package defpackage;

import android.os.Build;
import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.View;
import androidx.emoji2.text.e;

/* JADX INFO: renamed from: jd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EmojiKeyListener.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0399jd implements KeyListener {
    public final KeyListener a;
    public final a b;

    /* JADX INFO: renamed from: jd$a */
    /* JADX INFO: compiled from: EmojiKeyListener.java */
    public static class a {
    }

    public C0399jd(KeyListener keyListener) {
        a aVar = new a();
        this.a = keyListener;
        this.b = aVar;
    }

    @Override // android.text.method.KeyListener
    public final void clearMetaKeyState(View view, Editable editable, int i) {
        this.a.clearMetaKeyState(view, editable, i);
    }

    @Override // android.text.method.KeyListener
    public final int getInputType() {
        return this.a.getInputType();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    @Override // android.text.method.KeyListener
    public final boolean onKeyDown(View view, Editable editable, int i, KeyEvent keyEvent) {
        boolean z;
        boolean zA;
        this.b.getClass();
        if (Build.VERSION.SDK_INT < 19) {
            z = false;
        } else {
            if (i != 67) {
                zA = i != 112 ? false : e.a(editable, keyEvent, true);
            } else {
                zA = e.a(editable, keyEvent, false);
            }
            if (zA) {
                MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
                z = true;
            } else {
                z = false;
            }
        }
        return z || this.a.onKeyDown(view, editable, i, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyOther(View view, Editable editable, KeyEvent keyEvent) {
        return this.a.onKeyOther(view, editable, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyUp(View view, Editable editable, int i, KeyEvent keyEvent) {
        return this.a.onKeyUp(view, editable, i, keyEvent);
    }
}
