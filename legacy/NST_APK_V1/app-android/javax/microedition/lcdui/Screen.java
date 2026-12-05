package javax.microedition.lcdui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import defpackage.C0415jt;
import defpackage.Vi;
import javax.microedition.lcdui.commands.AbstractSoftKeysBar;
import javax.microedition.lcdui.commands.ScreenSoftBar;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class Screen extends Displayable {
    private LinearLayout layout;

    @Override // javax.microedition.lcdui.Displayable
    public void clearDisplayableView() {
        super.clearDisplayableView();
        this.layout = null;
        AbstractSoftKeysBar abstractSoftKeysBar = this.softBar;
        if (abstractSoftKeysBar != null) {
            abstractSoftKeysBar.closeMenu();
        }
        this.softBar = null;
        clearScreenView();
    }

    public abstract void clearScreenView();

    @Override // javax.microedition.lcdui.Displayable
    public View getDisplayableView() {
        if (this.layout == null) {
            this.layout = (LinearLayout) super.getDisplayableView();
            View screenView = getScreenView();
            screenView.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 1.0f));
            this.layout.addView(screenView);
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.layout.getContext());
            LinearLayout linearLayout = this.layout;
            View viewInflate = layoutInflaterFrom.inflate(2131493020, (ViewGroup) linearLayout, false);
            linearLayout.addView(viewInflate);
            int i = 2131296609;
            Button button = (Button) Vi.f(2131296609, viewInflate);
            if (button != null) {
                i = 2131296648;
                Button button2 = (Button) Vi.f(2131296648, viewInflate);
                if (button2 != null) {
                    i = 2131296753;
                    Button button3 = (Button) Vi.f(2131296753, viewInflate);
                    if (button3 != null) {
                        this.softBar = new ScreenSoftBar(this, new C0415jt(button, button2, button3, (LinearLayout) viewInflate));
                    }
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
        }
        return this.layout;
    }

    public abstract View getScreenView();
}
