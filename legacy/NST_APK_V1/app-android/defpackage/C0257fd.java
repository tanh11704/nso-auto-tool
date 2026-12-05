package defpackage;

import android.os.Build;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import androidx.emoji2.text.c;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: renamed from: fd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EmojiEditTextHelper.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0257fd {
    public final b a;

    /* JADX INFO: renamed from: fd$a */
    /* JADX INFO: compiled from: EmojiEditTextHelper.java */
    public static class a extends b {
        public final EditText a;
        public final C0543nd b;

        public a(EditText editText) {
            this.a = editText;
            C0543nd c0543nd = new C0543nd(editText);
            this.b = c0543nd;
            editText.addTextChangedListener(c0543nd);
            if (C0293gd.b == null) {
                synchronized (C0293gd.a) {
                    try {
                        if (C0293gd.b == null) {
                            C0293gd.b = new C0293gd();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            editText.setEditableFactory(C0293gd.b);
        }

        @Override // defpackage.C0257fd.b
        public final KeyListener a(KeyListener keyListener) {
            if (keyListener instanceof C0399jd) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            return keyListener instanceof NumberKeyListener ? keyListener : new C0399jd(keyListener);
        }

        @Override // defpackage.C0257fd.b
        public final InputConnection b(InputConnection inputConnection, EditorInfo editorInfo) {
            return inputConnection instanceof C0329hd ? inputConnection : new C0329hd(this.a, inputConnection, editorInfo);
        }

        @Override // defpackage.C0257fd.b
        public final void c(boolean z) {
            C0543nd c0543nd = this.b;
            if (c0543nd.e != z) {
                if (c0543nd.d != null) {
                    c cVarA = c.a();
                    C0543nd.a aVar = c0543nd.d;
                    cVarA.getClass();
                    C0509mf.g("initCallback cannot be null", aVar);
                    ReentrantReadWriteLock reentrantReadWriteLock = cVarA.a;
                    reentrantReadWriteLock.writeLock().lock();
                    try {
                        cVarA.b.remove(aVar);
                        reentrantReadWriteLock.writeLock().unlock();
                    } catch (Throwable th) {
                        reentrantReadWriteLock.writeLock().unlock();
                        throw th;
                    }
                }
                c0543nd.e = z;
                if (z) {
                    C0543nd.a(c0543nd.b, c.a().b());
                }
            }
        }
    }

    public C0257fd(EditText editText) {
        C0509mf.g("editText cannot be null", editText);
        if (Build.VERSION.SDK_INT < 19) {
            this.a = new b();
        } else {
            this.a = new a(editText);
        }
    }

    /* JADX INFO: renamed from: fd$b */
    /* JADX INFO: compiled from: EmojiEditTextHelper.java */
    public static class b {
        public KeyListener a(KeyListener keyListener) {
            return keyListener;
        }

        public void c(boolean z) {
        }

        public InputConnection b(InputConnection inputConnection, EditorInfo editorInfo) {
            return inputConnection;
        }
    }
}
