package javax.microedition.shell;

import android.content.Context;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import defpackage.I;
import java.util.Arrays;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class SlotTabBar extends LinearLayout {
    private static final int BUTTON_WIDTH_DP = 44;
    private static final int COLOR_BAR = -14932684;
    private static final int COLOR_TAB_ON = -14784046;
    private static final int COLOR_TEXT_OFF = -4274478;
    private static final int COLOR_TEXT_ON = -1;
    public static final int HEIGHT_DP = 44;
    private static final int TAB_WIDTH_DP = 42;
    private final Listener listener;
    private final Runnable scrollToFocused;
    private final HorizontalScrollView scroller;
    private int shownFocused;
    private int[] shownLabels;
    private final int tabWidth;
    private final LinearLayout tabs;

    public interface Listener {
        void onAddMany();

        void onAddOne();

        void onCloseCurrent();

        void onHideToBubble();

        void onTabSelected(int i);
    }

    public SlotTabBar(Context context, final Listener listener) {
        super(context);
        this.scrollToFocused = new I(25, this);
        this.shownLabels = new int[0];
        this.shownFocused = -1;
        this.listener = listener;
        this.tabWidth = dp(context, 42);
        setOrientation(0);
        setGravity(16);
        setBackgroundColor(COLOR_BAR);
        setFocusable(false);
        setFocusableInTouchMode(false);
        setDescendantFocusability(393216);
        LinearLayout linearLayout = new LinearLayout(context);
        this.tabs = linearLayout;
        linearLayout.setOrientation(0);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.scroller = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setFillViewport(false);
        horizontalScrollView.addView(linearLayout, new LinearLayout.LayoutParams(-2, -1));
        addView(horizontalScrollView, new LinearLayout.LayoutParams(0, -1, 1.0f));
        final int i = 0;
        addView(button(context, "−", new View.OnClickListener() { // from class: dt
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i) {
                    case 0:
                        listener.onCloseCurrent();
                        break;
                    default:
                        listener.onAddMany();
                        break;
                }
            }
        }));
        final int i2 = 0;
        addView(button(context, "+", new View.OnClickListener() { // from class: et
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i2) {
                    case 0:
                        listener.onAddOne();
                        break;
                    default:
                        listener.onHideToBubble();
                        break;
                }
            }
        }));
        final int i3 = 1;
        addView(button(context, "++", new View.OnClickListener() { // from class: dt
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i3) {
                    case 0:
                        listener.onCloseCurrent();
                        break;
                    default:
                        listener.onAddMany();
                        break;
                }
            }
        }));
        final int i4 = 1;
        addView(button(context, "Ẩn", new View.OnClickListener() { // from class: et
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i4) {
                    case 0:
                        listener.onAddOne();
                        break;
                    default:
                        listener.onHideToBubble();
                        break;
                }
            }
        }));
    }

    private static TextView button(Context context, String str, View.OnClickListener onClickListener) {
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextSize(2, 18.0f);
        textView.setTextColor(-1);
        textView.setGravity(17);
        textView.setSingleLine(true);
        textView.setClickable(true);
        textView.setOnClickListener(onClickListener);
        textView.setLayoutParams(new LinearLayout.LayoutParams(dp(context, 44), -1));
        return textView;
    }

    private static int dp(Context context, int i) {
        return Math.round(i * context.getResources().getDisplayMetrics().density);
    }

    public static int heightPx(Context context) {
        return dp(context, 44);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$tab$4(int i, View view) {
        this.listener.onTabSelected(i);
    }

    private void paint(int i, boolean z) {
        if (i < 0 || i >= this.tabs.getChildCount()) {
            return;
        }
        TextView textView = (TextView) this.tabs.getChildAt(i);
        textView.setTextColor(z ? -1 : COLOR_TEXT_OFF);
        textView.setBackgroundColor(z ? COLOR_TAB_ON : 0);
    }

    private void postScroll() {
        if (this.shownFocused < 0) {
            return;
        }
        this.scroller.removeCallbacks(this.scrollToFocused);
        this.scroller.post(this.scrollToFocused);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scrollFocusedIntoView() {
        int i = this.shownFocused;
        if (i < 0) {
            return;
        }
        HorizontalScrollView horizontalScrollView = this.scroller;
        horizontalScrollView.smoothScrollTo(Math.max(0, (this.tabWidth / 2) + ((i * this.tabWidth) - (horizontalScrollView.getWidth() / 2))), 0);
    }

    private TextView tab(Context context, final int i) {
        TextView textView = new TextView(context);
        textView.setTextSize(2, 16.0f);
        textView.setGravity(17);
        textView.setSingleLine(true);
        textView.setOnClickListener(new View.OnClickListener() { // from class: ct
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.b.lambda$tab$4(i, view);
            }
        });
        return textView;
    }

    public void refresh(int[] iArr, int i) {
        if (iArr == null) {
            iArr = new int[0];
        }
        int length = iArr.length;
        if (i < 0 || i >= length) {
            i = length > 0 ? length - 1 : -1;
        }
        if (Arrays.equals(iArr, this.shownLabels)) {
            int i2 = this.shownFocused;
            if (i == i2) {
                return;
            }
            paint(i2, false);
            paint(i, true);
            this.shownFocused = i;
            postScroll();
            return;
        }
        while (this.tabs.getChildCount() > length) {
            LinearLayout linearLayout = this.tabs;
            linearLayout.removeViewAt(linearLayout.getChildCount() - 1);
        }
        Context context = getContext();
        for (int childCount = this.tabs.getChildCount(); childCount < length; childCount++) {
            this.tabs.addView(tab(context, childCount), new LinearLayout.LayoutParams(this.tabWidth, -1));
        }
        this.shownLabels = (int[]) iArr.clone();
        this.shownFocused = i;
        int i3 = 0;
        while (i3 < length) {
            ((TextView) this.tabs.getChildAt(i3)).setText(String.valueOf(iArr[i3]));
            paint(i3, i3 == i);
            i3++;
        }
        postScroll();
    }
}
