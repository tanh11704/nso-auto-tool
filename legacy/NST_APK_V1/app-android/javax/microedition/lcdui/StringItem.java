package javax.microedition.lcdui;

import android.R;
import android.text.SpannableStringBuilder;
import android.text.style.URLSpan;
import android.view.View;
import android.widget.TextView;
import defpackage.C0927y2;
import defpackage.N1;
import defpackage.Xc;
import javax.microedition.lcdui.event.SimpleEvent;
import javax.microedition.shell.MicroActivity;
import javax.microedition.util.ContextHolder;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class StringItem extends Item {
    private final int appearanceMode;
    private final SimpleEvent msgSetText;
    private String text;
    private TextView textview;

    public StringItem(String str, String str2) {
        this(str, str2, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getItemContentView$0(View view) {
        fireDefaultCommandAction();
    }

    @Override // javax.microedition.lcdui.Item
    public void clearItemContentView() {
        this.textview = null;
    }

    public int getAppearanceMode() {
        return this.appearanceMode;
    }

    public Font getFont() {
        return Font.getDefaultFont();
    }

    @Override // javax.microedition.lcdui.Item
    public View getItemContentView() {
        if (this.textview == null) {
            MicroActivity activity = ContextHolder.getActivity();
            if (this.appearanceMode == 2) {
                this.textview = new N1(activity, null);
            } else {
                this.textview = new C0927y2(activity, null);
            }
            this.textview.setTextAppearance(activity, R.style.TextAppearance.Small);
            if (this.appearanceMode != 1 || this.text == null) {
                this.textview.setText(this.text);
            } else {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.text);
                spannableStringBuilder.setSpan(new URLSpan(this.text), 0, spannableStringBuilder.length(), 17);
                this.textview.setText(spannableStringBuilder);
            }
            this.textview.setOnClickListener(new Xc(6, this));
        }
        return this.textview;
    }

    public String getText() {
        return this.text;
    }

    public void setText(String str) {
        this.text = str;
        if (this.textview != null) {
            ViewHandler.postEvent(this.msgSetText);
        }
    }

    public StringItem(String str, String str2, int i) {
        this.msgSetText = new SimpleEvent() { // from class: javax.microedition.lcdui.StringItem.1
            @Override // javax.microedition.lcdui.event.Event
            public void process() {
                if (StringItem.this.appearanceMode != 1 || StringItem.this.text == null) {
                    StringItem.this.textview.setText(StringItem.this.text);
                    return;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(StringItem.this.text);
                spannableStringBuilder.setSpan(new URLSpan(StringItem.this.text), 0, spannableStringBuilder.length(), 17);
                StringItem.this.textview.setText(spannableStringBuilder);
            }
        };
        setLabel(str);
        setText(str2);
        this.appearanceMode = i;
    }

    public void setFont(Font font) {
    }
}
