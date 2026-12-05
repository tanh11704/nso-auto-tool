package javax.microedition.lcdui;

import android.util.TypedValue;
import android.view.MenuItem;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import defpackage.A6;
import defpackage.I;
import defpackage.RunnableC0459l1;
import defpackage.RunnableC0653qf;
import defpackage.V0;
import defpackage.W6;
import java.util.ArrayList;
import java.util.Iterator;
import javax.microedition.shell.MicroActivity;
import javax.microedition.util.ContextHolder;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Form extends Screen {
    private static final float BORDER_PADDING = 7.0f;
    private final ArrayList<Item> items = new ArrayList<>();
    private LinearLayout layout;
    private ItemStateListener listener;
    private ScrollView scrollview;

    public Form(String str) {
        setTitle(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$append$0(Item item) {
        LinearLayout linearLayout = this.layout;
        if (linearLayout != null) {
            linearLayout.addView(item.getItemView());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$delete$3(int i) {
        LinearLayout linearLayout = this.layout;
        if (linearLayout != null) {
            linearLayout.removeViewAt(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$deleteAll$4() {
        LinearLayout linearLayout = this.layout;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$insert$1(Item item, int i) {
        LinearLayout linearLayout = this.layout;
        if (linearLayout != null) {
            linearLayout.addView(item.getItemView(), i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$set$2(Item item, int i) {
        LinearLayout linearLayout = this.layout;
        if (linearLayout != null) {
            View itemView = item.getItemView();
            linearLayout.removeViewAt(i);
            linearLayout.addView(itemView, i);
        }
    }

    public int append(String str) {
        return append(new StringItem(null, str));
    }

    @Override // javax.microedition.lcdui.Screen
    public void clearScreenView() {
        this.scrollview = null;
        this.layout = null;
        for (Item item : (Item[]) this.items.toArray(new Item[0])) {
            item.clearItemView();
        }
    }

    public void contextMenuItemSelected(MenuItem menuItem) {
        for (Item item : this.items) {
            if (menuItem.getGroupId() == item.hashCode() && item.contextMenuItemSelected(menuItem)) {
                return;
            }
        }
    }

    public void delete(int i) {
        this.items.remove(i).setOwnerForm(null);
        ViewHandler.postEvent(new RunnableC0653qf(i, 0, this));
    }

    public void deleteAll() {
        Iterator<Item> it = this.items.iterator();
        while (it.hasNext()) {
            it.next().setOwnerForm(null);
        }
        this.items.clear();
        ViewHandler.postEvent(new I(16, this));
    }

    public Item get(int i) {
        return this.items.get(i);
    }

    @Override // javax.microedition.lcdui.Screen
    public View getScreenView() {
        if (this.scrollview == null) {
            MicroActivity activity = ContextHolder.getActivity();
            LinearLayout linearLayout = new LinearLayout(activity);
            this.layout = linearLayout;
            linearLayout.setOrientation(1);
            int iRound = Math.round(TypedValue.applyDimension(1, BORDER_PADDING, activity.getResources().getDisplayMetrics()));
            this.layout.setPadding(iRound, iRound, iRound, iRound);
            ScrollView scrollView = new ScrollView(activity);
            this.scrollview = scrollView;
            scrollView.addView(this.layout);
            Iterator<Item> it = this.items.iterator();
            while (it.hasNext()) {
                this.layout.addView(it.next().getItemView());
            }
        }
        return this.scrollview;
    }

    public void insert(int i, Item item) {
        if (item.hasOwnerForm()) {
            throw new IllegalStateException();
        }
        this.items.add(i, item);
        item.setOwnerForm(this);
        ViewHandler.postEvent(new W6(this, item, i, 1));
    }

    public void notifyItemStateChanged(Item item) {
        ItemStateListener itemStateListener = this.listener;
        if (itemStateListener != null) {
            itemStateListener.itemStateChanged(item);
        }
    }

    public void set(int i, Item item) {
        if (item.hasOwnerForm()) {
            throw new IllegalStateException();
        }
        this.items.set(i, item).setOwnerForm(null);
        item.setOwnerForm(this);
        ViewHandler.postEvent(new A6(this, item, i, 1));
    }

    public void setItemStateListener(ItemStateListener itemStateListener) {
        this.listener = itemStateListener;
    }

    public int size() {
        return this.items.size();
    }

    public int append(Image image) {
        return append(new ImageItem(null, image, 0, null));
    }

    public int append(Item item) {
        if (!item.hasOwnerForm()) {
            this.items.add(item);
            item.setOwnerForm(this);
            ViewHandler.postEvent(new RunnableC0459l1(this, 10, item));
            return this.items.size() - 1;
        }
        throw new IllegalStateException();
    }

    public Form(String str, Item[] itemArr) {
        setTitle(str);
        if (itemArr == null) {
            return;
        }
        int length = itemArr.length;
        for (int i = 0; i < length; i++) {
            Item item = itemArr[i];
            if (item != null) {
                if (item.hasOwnerForm()) {
                    throw new IllegalStateException(V0.p("Item at index ", i, " is already owned by another container"));
                }
            } else {
                throw new NullPointerException(V0.p("Item at index ", i, " is null"));
            }
        }
        for (Item item2 : itemArr) {
            this.items.add(item2);
            item2.setOwnerForm(this);
        }
    }
}
