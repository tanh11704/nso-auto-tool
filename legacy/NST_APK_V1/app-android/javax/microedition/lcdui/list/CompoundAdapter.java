package javax.microedition.lcdui.list;

import android.database.DataSetObserver;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Adapter;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class CompoundAdapter implements Adapter, Handler.Callback {
    private static final int ADD = 4;
    private static final int APPEND = 3;
    private static final int APPEND_AND_SELECT = 14;
    private static final int CLEAR = 8;
    private static final int DELETE = 7;
    private static final int NOTIFY_CHANGED = 1;
    private static final int NOTIFY_INVALIDATED = 2;
    private static final int SET = 6;
    private static final int SET_ALL = 9;
    private static final int SET_EXCLUSIVE_SELECTION = 13;
    private static final int SET_FONT = 12;
    private static final int SET_SELECTION = 11;
    private static final int SET_SELECTION_MULTIPLE = 10;
    private final Handler mHandler = new Handler(Looper.getMainLooper(), this);
    private final ArrayList<CompoundItem> items = new ArrayList<>();
    private final ArrayList<DataSetObserver> observers = new ArrayList<>();

    public void add(String str, Image image) {
        this.mHandler.obtainMessage(3, new CompoundItem(str, image)).sendToTarget();
    }

    public void delete(int i) {
        this.mHandler.obtainMessage(7, i, 0).sendToTarget();
    }

    public void deleteAll() {
        this.mHandler.obtainMessage(8).sendToTarget();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.items.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public int getItemViewType(int i) {
        return 0;
    }

    @Override // android.widget.Adapter
    public abstract View getView(int i, View view, ViewGroup viewGroup);

    public View getView(int i, View view, ViewGroup viewGroup, int i2, boolean z) {
        TextView textView = view instanceof TextView ? (TextView) view : (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(i2, (ViewGroup) null);
        CompoundItem compoundItem = this.items.get(i);
        if (!z || compoundItem.getImage() == null) {
            textView.setText(compoundItem.getString());
        } else {
            Paint.FontMetrics fontMetrics = textView.getPaint().getFontMetrics();
            Drawable drawable = compoundItem.getDrawable((fontMetrics.leading + fontMetrics.bottom) - fontMetrics.top);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
            spannableStringBuilder.setSpan(new ImageSpan(drawable, 0), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) compoundItem.getString());
            textView.setText(spannableStringBuilder);
        }
        return textView;
    }

    @Override // android.widget.Adapter
    public int getViewTypeCount() {
        return 1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:42:0x0102  */
    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        Iterator<DataSetObserver> it;
        switch (message.what) {
            case 1:
                it = this.observers.iterator();
                while (it.hasNext()) {
                    try {
                        it.next().onChanged();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                return true;
            case 2:
                Iterator<DataSetObserver> it2 = this.observers.iterator();
                while (it2.hasNext()) {
                    it2.next().onInvalidated();
                }
                return true;
            case 3:
                this.items.add((CompoundItem) message.obj);
                it = this.observers.iterator();
                while (it.hasNext()) {
                    it.next().onChanged();
                }
                return true;
            case 4:
                if (message.arg2 == 1) {
                    Iterator<CompoundItem> it3 = this.items.iterator();
                    while (it3.hasNext()) {
                        it3.next().setSelected(false);
                    }
                }
                this.items.add(message.arg1, (CompoundItem) message.obj);
                it = this.observers.iterator();
                while (it.hasNext()) {
                    it.next().onChanged();
                }
                return true;
            case 5:
            default:
                return false;
            case 6:
                this.items.set(message.arg1, (CompoundItem) message.obj);
                it = this.observers.iterator();
                while (it.hasNext()) {
                    it.next().onChanged();
                }
                return true;
            case 7:
                this.items.remove(message.arg1);
                it = this.observers.iterator();
                while (it.hasNext()) {
                    it.next().onChanged();
                }
                return true;
            case 8:
                this.items.clear();
                it = this.observers.iterator();
                while (it.hasNext()) {
                    it.next().onChanged();
                }
                return true;
            case 9:
                this.items.clear();
                this.items.addAll((Collection) message.obj);
                it = this.observers.iterator();
                while (it.hasNext()) {
                    it.next().onChanged();
                }
                return true;
            case 10:
                boolean[] zArr = (boolean[]) message.obj;
                int size = this.items.size();
                for (int i = 0; i < size; i++) {
                    this.items.get(i).setSelected(zArr[i]);
                }
                it = this.observers.iterator();
                while (it.hasNext()) {
                    it.next().onChanged();
                }
                return true;
            case 11:
                this.items.get(message.arg1).setSelected(message.arg2 == 1);
                it = this.observers.iterator();
                while (it.hasNext()) {
                    it.next().onChanged();
                }
                return true;
            case 12:
                this.items.get(message.arg1).setFont((Font) message.obj);
                it = this.observers.iterator();
                while (it.hasNext()) {
                    it.next().onChanged();
                }
                return true;
            case 13:
                Iterator<CompoundItem> it4 = this.items.iterator();
                while (it4.hasNext()) {
                    it4.next().setSelected(false);
                }
                this.items.get(message.arg1).setSelected(true);
                it = this.observers.iterator();
                while (it.hasNext()) {
                    it.next().onChanged();
                }
                return true;
            case 14:
                Iterator<CompoundItem> it5 = this.items.iterator();
                while (it5.hasNext()) {
                    it5.next().setSelected(false);
                }
                this.items.add((CompoundItem) message.obj);
                it = this.observers.iterator();
                while (it.hasNext()) {
                    it.next().onChanged();
                }
                return true;
        }
    }

    @Override // android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    public void insert(int i, String str, Image image) {
        this.mHandler.obtainMessage(4, i, 0, new CompoundItem(str, image)).sendToTarget();
    }

    @Override // android.widget.Adapter
    public boolean isEmpty() {
        return this.items.isEmpty();
    }

    @Override // android.widget.Adapter
    public void registerDataSetObserver(DataSetObserver dataSetObserver) {
        if (this.observers.contains(dataSetObserver)) {
            return;
        }
        this.observers.add(dataSetObserver);
    }

    public void set(int i, String str, Image image) {
        this.mHandler.obtainMessage(6, i, 0, new CompoundItem(str, image)).sendToTarget();
    }

    public void setAll(ArrayList<CompoundItem> arrayList) {
        this.mHandler.obtainMessage(9, arrayList).sendToTarget();
    }

    public void setExclusiveSelection(int i) {
        this.mHandler.obtainMessage(13, i, 0).sendToTarget();
    }

    public void setFont(int i, Font font) {
        this.mHandler.obtainMessage(12, i, 0, font).sendToTarget();
    }

    public void setSelection(int i, boolean z) {
        this.mHandler.obtainMessage(11, i, z ? 1 : 0).sendToTarget();
    }

    public void setSelectionFlags(boolean[] zArr) {
        this.mHandler.obtainMessage(10, zArr.clone()).sendToTarget();
    }

    @Override // android.widget.Adapter
    public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
        this.observers.remove(dataSetObserver);
    }

    public void add(CompoundItem compoundItem) {
        this.mHandler.obtainMessage(3, compoundItem).sendToTarget();
    }

    @Override // android.widget.Adapter
    public CompoundItem getItem(int i) {
        return this.items.get(i);
    }

    public void insert(int i, CompoundItem compoundItem, boolean z) {
        this.mHandler.obtainMessage(4, i, z ? 1 : 0, compoundItem).sendToTarget();
    }
}
