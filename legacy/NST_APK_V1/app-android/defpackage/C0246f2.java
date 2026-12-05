package defpackage;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;

/* JADX INFO: renamed from: f2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatEditText.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class C0246f2 extends EditText implements Xv, On, InterfaceC0097aw {
    public final M1 b;
    public final C0855w2 c;
    public final C0819v2 d;
    public final Av e;
    public final C0282g2 f;
    public a g;

    /* JADX INFO: renamed from: f2$a */
    /* JADX INFO: compiled from: AppCompatEditText.java */
    public class a {
        public a() {
        }
    }

    public C0246f2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private a getSuperCaller() {
        if (this.g == null) {
            this.g = new a();
        }
        return this.g;
    }

    @Override // defpackage.On
    public final Aa a(Aa aa) {
        return this.e.a(this, aa);
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        M1 m1 = this.b;
        if (m1 != null) {
            m1.a();
        }
        C0855w2 c0855w2 = this.c;
        if (c0855w2 != null) {
            c0855w2.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return C0992zv.h(super.getCustomSelectionActionModeCallback());
    }

    @Override // defpackage.Xv
    public ColorStateList getSupportBackgroundTintList() {
        M1 m1 = this.b;
        if (m1 != null) {
            return m1.b();
        }
        return null;
    }

    @Override // defpackage.Xv
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        M1 m1 = this.b;
        if (m1 != null) {
            return m1.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.c.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.c.e();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        C0819v2 c0819v2;
        if (Build.VERSION.SDK_INT >= 28 || (c0819v2 = this.d) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = c0819v2.b;
        return textClassifier == null ? C0819v2.a.a(c0819v2.a) : textClassifier;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0058 A[PHI: r1
      0x0058: PHI (r1v13 java.lang.String[]) = (r1v8 java.lang.String[]), (r1v14 java.lang.String[]) binds: [B:30:0x006b, B:22:0x0056] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        int i;
        String[] strArrN;
        String[] stringArray;
        InputConnection c0369ii;
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.c.getClass();
        C0855w2.h(this, inputConnectionOnCreateInputConnection, editorInfo);
        C0505mb.F(inputConnectionOnCreateInputConnection, editorInfo, this);
        if (inputConnectionOnCreateInputConnection != null && (i = Build.VERSION.SDK_INT) <= 30 && (strArrN = Fx.n(this)) != null) {
            if (i >= 25) {
                editorInfo.contentMimeTypes = strArrN;
            } else {
                if (editorInfo.extras == null) {
                    editorInfo.extras = new Bundle();
                }
                editorInfo.extras.putStringArray("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES", strArrN);
                editorInfo.extras.putStringArray("android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES", strArrN);
            }
            R2 r2 = new R2(11, this);
            if (i >= 25) {
                c0369ii = new C0334hi(inputConnectionOnCreateInputConnection, r2);
            } else {
                String[] strArr = C0115bd.a;
                if (i >= 25) {
                    stringArray = editorInfo.contentMimeTypes;
                    if (stringArray != null) {
                        strArr = stringArray;
                    }
                } else {
                    Bundle bundle = editorInfo.extras;
                    if (bundle != null) {
                        stringArray = bundle.getStringArray("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES");
                        if (stringArray == null) {
                            stringArray = editorInfo.extras.getStringArray("android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES");
                        }
                        if (stringArray != null) {
                            strArr = stringArray;
                        }
                    }
                }
                if (strArr.length != 0) {
                    c0369ii = new C0369ii(inputConnectionOnCreateInputConnection, r2);
                }
            }
            inputConnectionOnCreateInputConnection = c0369ii;
        }
        C0257fd c0257fd = (C0257fd) this.f.c;
        if (inputConnectionOnCreateInputConnection != null) {
            return c0257fd.a.b(inputConnectionOnCreateInputConnection, editorInfo);
        }
        c0257fd.getClass();
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onDragEvent(DragEvent dragEvent) {
        Activity activity;
        int i = Build.VERSION.SDK_INT;
        boolean zA = false;
        if (i < 31 && i >= 24 && dragEvent.getLocalState() == null && Fx.n(this) != null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    activity = null;
                    break;
                }
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (activity == null) {
                toString();
            } else if (dragEvent.getAction() != 1 && dragEvent.getAction() == 3) {
                zA = C0640q2.a(dragEvent, this, activity);
            }
        }
        if (zA) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31 || Fx.n(this) == null || !(i == 16908322 || i == 16908337)) {
            return super.onTextContextMenuItem(i);
        }
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            Aa.b aVar = i2 >= 31 ? new Aa.a(primaryClip, 1) : new Aa.c(primaryClip, 1);
            aVar.c(i == 16908322 ? 0 : 1);
            Fx.x(this, aVar.build());
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        M1 m1 = this.b;
        if (m1 != null) {
            m1.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        M1 m1 = this.b;
        if (m1 != null) {
            m1.f(i);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C0855w2 c0855w2 = this.c;
        if (c0855w2 != null) {
            c0855w2.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C0855w2 c0855w2 = this.c;
        if (c0855w2 != null) {
            c0855w2.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(C0992zv.i(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        ((C0257fd) this.f.c).a.c(z);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f.c(keyListener));
    }

    @Override // defpackage.Xv
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        M1 m1 = this.b;
        if (m1 != null) {
            m1.h(colorStateList);
        }
    }

    @Override // defpackage.Xv
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        M1 m1 = this.b;
        if (m1 != null) {
            m1.i(mode);
        }
    }

    @Override // defpackage.InterfaceC0097aw
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C0855w2 c0855w2 = this.c;
        c0855w2.l(colorStateList);
        c0855w2.b();
    }

    @Override // defpackage.InterfaceC0097aw
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C0855w2 c0855w2 = this.c;
        c0855w2.m(mode);
        c0855w2.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C0855w2 c0855w2 = this.c;
        if (c0855w2 != null) {
            c0855w2.g(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        C0819v2 c0819v2;
        if (Build.VERSION.SDK_INT >= 28 || (c0819v2 = this.d) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            c0819v2.b = textClassifier;
        }
    }

    public C0246f2(Context context, AttributeSet attributeSet, int i) {
        super(Tv.a(context), attributeSet, 2130968999);
        Gv.a(getContext(), this);
        M1 m1 = new M1(this);
        this.b = m1;
        m1.d(attributeSet, 2130968999);
        C0855w2 c0855w2 = new C0855w2(this);
        this.c = c0855w2;
        c0855w2.f(attributeSet, 2130968999);
        c0855w2.b();
        this.d = new C0819v2(this);
        this.e = new Av();
        C0282g2 c0282g2 = new C0282g2(this);
        this.f = c0282g2;
        c0282g2.d(attributeSet, 2130968999);
        KeyListener keyListener = getKeyListener();
        if (!(keyListener instanceof NumberKeyListener)) {
            boolean zIsFocusable = super.isFocusable();
            boolean zIsClickable = super.isClickable();
            boolean zIsLongClickable = super.isLongClickable();
            int inputType = super.getInputType();
            KeyListener keyListenerC = c0282g2.c(keyListener);
            if (keyListenerC == keyListener) {
                return;
            }
            super.setKeyListener(keyListenerC);
            super.setRawInputType(inputType);
            super.setFocusable(zIsFocusable);
            super.setClickable(zIsClickable);
            super.setLongClickable(zIsLongClickable);
        }
    }

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        return Build.VERSION.SDK_INT >= 28 ? super.getText() : super.getEditableText();
    }
}
