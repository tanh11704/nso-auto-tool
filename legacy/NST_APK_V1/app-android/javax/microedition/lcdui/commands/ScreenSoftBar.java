package javax.microedition.lcdui.commands;

import android.view.View;
import android.widget.Button;
import android.widget.PopupWindow;
import defpackage.C0415jt;
import defpackage.Xc;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.Screen;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class ScreenSoftBar extends AbstractSoftKeysBar {
    private final C0415jt binding;

    public ScreenSoftBar(Screen screen, C0415jt c0415jt) {
        super(screen, true);
        this.binding = c0415jt;
        int i = 4;
        c0415jt.a.setOnClickListener(new Xc(i, this));
        c0415jt.b.setOnClickListener(new Xc(i, this));
        c0415jt.c.setOnClickListener(new Xc(4, this));
        notifyChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onClick(View view) {
        Object tag = view.getTag();
        if (tag != null) {
            this.target.fireCommandAction((Command) tag);
            return;
        }
        PopupWindow popupWindowPrepareMenu = prepareMenu(this.menuStartIndex);
        int height = this.binding.c.getHeight();
        View rootView = this.binding.c.getRootView();
        popupWindowPrepareMenu.setWidth(Math.min(rootView.getWidth(), rootView.getHeight()) / 2);
        popupWindowPrepareMenu.setHeight(-2);
        popupWindowPrepareMenu.showAtLocation(rootView, 83, 0, height);
    }

    private void setCommand(Button button, Command command) {
        button.setVisibility(0);
        button.setText(command.getAndroidLabel());
        button.setTag(command);
    }

    @Override // javax.microedition.lcdui.commands.AbstractSoftKeysBar
    public void onCommandsChanged() {
        this.binding.a.setTag(null);
        this.binding.b.setTag(null);
        this.binding.c.setTag(null);
        this.binding.a.setText("");
        this.binding.b.setText("");
        this.binding.c.setText("");
        this.binding.a.setVisibility(4);
        this.binding.b.setVisibility(4);
        this.binding.c.setVisibility(4);
        super.onCommandsChanged();
        int size = this.commands.size();
        if (size == 0) {
            this.binding.d.setVisibility(8);
            return;
        }
        int i = this.menuStartIndex;
        if (size - i > 1) {
            this.binding.a.setVisibility(0);
            this.binding.a.setText(2131820719);
        } else if (i < size) {
            setCommand(this.binding.a, this.commands.get(i));
        }
        Command command = this.right;
        if (command != null) {
            setCommand(this.binding.c, command);
            Command command2 = this.middle;
            if (command2 != null) {
                setCommand(this.binding.b, command2);
            }
        } else {
            Command command3 = this.middle;
            if (command3 != null) {
                setCommand(this.binding.c, command3);
            }
        }
        this.binding.d.setVisibility(0);
    }
}
