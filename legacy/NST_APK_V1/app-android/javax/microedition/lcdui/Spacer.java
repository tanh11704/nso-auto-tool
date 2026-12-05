package javax.microedition.lcdui;

import android.view.View;
import android.widget.Space;
import javax.microedition.util.ContextHolder;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Spacer extends Item {
    private int height;
    private View view;
    private int width;

    public Spacer(int i, int i2) {
        this.width = i;
        this.height = i2;
    }

    @Override // javax.microedition.lcdui.Item
    public void clearItemContentView() {
        this.view = null;
    }

    @Override // javax.microedition.lcdui.Item
    public View getItemContentView() {
        if (this.view == null) {
            Space space = new Space(ContextHolder.getActivity());
            this.view = space;
            space.setMinimumWidth(this.width);
            this.view.setMinimumHeight(this.height);
        }
        return this.view;
    }

    public void setMinimumSize(int i, int i2) {
        this.width = i;
        this.height = i2;
        View view = this.view;
        if (view != null) {
            view.setMinimumWidth(i);
            this.view.setMinimumHeight(i2);
        }
    }
}
