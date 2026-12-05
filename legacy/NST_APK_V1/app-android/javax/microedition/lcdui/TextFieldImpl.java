package javax.microedition.lcdui;

import android.content.Context;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import defpackage.C0246f2;
import javax.microedition.lcdui.event.SimpleEvent;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
class TextFieldImpl {
    private int constraints;
    private int maxSize;
    private final SimpleEvent msgSetText = new SimpleEvent() { // from class: javax.microedition.lcdui.TextFieldImpl.1
        @Override // javax.microedition.lcdui.event.Event
        public void process() {
            TextFieldImpl.this.textview.setText(TextFieldImpl.this.text);
        }
    };
    private String text;
    private EditText textview;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getView$0(Item item, View view, boolean z) {
        if (z) {
            return;
        }
        item.notifyStateChanged();
    }

    public void clearScreenView() {
        this.textview = null;
    }

    public void delete(int i, int i2) {
        setString(new StringBuilder(this.text).delete(i, i2 + i).toString());
    }

    public int getCaretPosition() {
        EditText editText = this.textview;
        if (editText != null) {
            return editText.getSelectionEnd();
        }
        return 0;
    }

    public int getChars(char[] cArr) {
        String str = this.text;
        str.getChars(0, str.length(), cArr, 0);
        return this.text.length();
    }

    public int getConstraints() {
        return this.constraints;
    }

    public int getMaxSize() {
        return this.maxSize;
    }

    public String getString() {
        return this.text;
    }

    public EditText getView(Context context, final Item item) {
        if (this.textview == null) {
            C0246f2 c0246f2 = new C0246f2(context, null);
            this.textview = c0246f2;
            c0246f2.setImeOptions(c0246f2.getImeOptions() | 301989888);
            setMaxSize(this.maxSize);
            setConstraints(this.constraints);
            setString(this.text);
            this.textview.addTextChangedListener(new TextWatcher() { // from class: javax.microedition.lcdui.TextFieldImpl.2
                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable editable) {
                    TextFieldImpl.this.text = editable.toString();
                    Item item2 = item;
                    if (item2 != null) {
                        item2.notifyStateChanged();
                    }
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }
            });
            if (item != null) {
                this.textview.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: javax.microedition.lcdui.f
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view, boolean z) {
                        TextFieldImpl.lambda$getView$0(item, view, z);
                    }
                });
            } else {
                this.textview.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                this.textview.setGravity(48);
            }
        }
        return this.textview;
    }

    public void insert(String str, int i) {
        setString(new StringBuilder(this.text).insert(i, str).toString());
    }

    public void setConstraints(int i) {
        int i2;
        this.constraints = i;
        EditText editText = this.textview;
        if (editText != null) {
            int i3 = 65535 & i;
            if (i3 == 1) {
                i2 = 33;
            } else if (i3 != 2) {
                i2 = 3;
                if (i3 != 3) {
                    if (i3 != 4) {
                        i2 = i3 != 5 ? 1 : 12290;
                    } else {
                        i2 = 17;
                    }
                }
            } else {
                i2 = 4098;
            }
            if ((i & 524288) != 0 || (262144 & i) != 0 || (i & 65536) != 0) {
                i2 |= 524288;
            }
            if ((1048576 & i) != 0) {
                i2 |= 8192;
            }
            if ((2097152 & i) != 0) {
                i2 |= 16384;
            }
            editText.setInputType(i2);
            this.textview.setSingleLine(true);
            this.textview.setMaxLines(50);
            this.textview.setHorizontallyScrolling(false);
            this.textview.setEnabled((131072 & i) == 0);
            if ((i & 65536) != 0) {
                this.textview.setTransformationMethod(new PasswordTransformationMethod());
            }
        }
    }

    public int setMaxSize(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("max size must be > 0");
        }
        this.maxSize = i;
        EditText editText = this.textview;
        if (editText != null) {
            editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(i)});
        }
        return i;
    }

    public void setString(String str) {
        if (str != null && str.length() > this.maxSize) {
            throw new IllegalArgumentException("text length exceeds max size");
        }
        if (str != null) {
            this.text = str;
        } else {
            this.text = "";
        }
        if (this.textview != null) {
            ViewHandler.postEvent(this.msgSetText);
        }
    }

    public int size() {
        return this.text.length();
    }
}
