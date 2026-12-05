package javax.microedition.shell;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class SlotCell extends FrameLayout {
    private final OnEmptyTap onEmptyTap;
    private TextView placeholder;
    public final int slot;

    public interface OnEmptyTap {
        void onEmptyCell(int i);
    }

    public SlotCell(Context context, int i, OnEmptyTap onEmptyTap) {
        super(context);
        this.slot = i;
        this.onEmptyTap = onEmptyTap;
        showPlaceholder();
    }

    public void clearPlaceholder() {
        TextView textView = this.placeholder;
        if (textView != null) {
            removeView(textView);
            this.placeholder = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            if (isEmpty()) {
                this.onEmptyTap.onEmptyCell(this.slot);
                return true;
            }
            SlotSession slotSession = SlotRegistry.get(this.slot);
            if (slotSession != null) {
                SlotRegistry.bind(slotSession);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public boolean isEmpty() {
        return this.placeholder != null;
    }

    public void showPlaceholder() {
        if (this.placeholder != null) {
            return;
        }
        TextView textView = new TextView(getContext());
        this.placeholder = textView;
        textView.setText(getContext().getString(2131821042));
        this.placeholder.setGravity(17);
        this.placeholder.setTextColor(-1);
        this.placeholder.setBackgroundColor(-4342339);
        addView(this.placeholder, new FrameLayout.LayoutParams(-1, -1));
    }
}
