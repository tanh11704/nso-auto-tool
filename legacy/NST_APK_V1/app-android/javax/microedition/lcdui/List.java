package javax.microedition.lcdui;

import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import defpackage.I;
import defpackage.V0;
import java.util.ArrayList;
import javax.microedition.lcdui.event.SimpleEvent;
import javax.microedition.lcdui.list.CompoundItem;
import javax.microedition.lcdui.list.CompoundListAdapter;
import javax.microedition.util.ContextHolder;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class List extends Screen implements Choice {
    public static final Command SELECT_COMMAND = new Command("", 1, 0);
    private final CompoundListAdapter adapter;
    private int fitPolicy;
    private ListView list;
    private final int listType;
    private int mSize;
    private final SimpleEvent msgSetContextMenuListener;
    private Command selectCommand;
    private int selectedIndex;

    /* JADX INFO: renamed from: javax.microedition.lcdui.List$1, reason: invalid class name */
    public class AnonymousClass1 extends SimpleEvent {
        public AnonymousClass1() {
        }

        @Override // javax.microedition.lcdui.event.Event
        public void process() {
            List list = List.this;
            if (list.listener == null) {
                list.list.setLongClickable(false);
                return;
            }
            ListView listView = list.list;
            final List list2 = List.this;
            listView.setOnCreateContextMenuListener(new View.OnCreateContextMenuListener() { // from class: javax.microedition.lcdui.e
                @Override // android.view.View.OnCreateContextMenuListener
                public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
                    List.access$100(list2, contextMenu, view, contextMenuInfo);
                }
            });
        }
    }

    public List(String str, int i) {
        this.selectedIndex = -1;
        this.selectCommand = SELECT_COMMAND;
        this.msgSetContextMenuListener = new AnonymousClass1();
        if (i != 1 && i != 2 && i != 3) {
            throw new IllegalArgumentException(V0.p("list type ", i, " is not supported"));
        }
        this.listType = i;
        this.adapter = new CompoundListAdapter(i);
        setTitle(str);
    }

    public static /* synthetic */ void access$100(List list, ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        list.onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        contextMenu.clear();
        for (Command command : getCommands()) {
            if (command == this.selectCommand || command.getCommandType() == 8) {
                contextMenu.add(hashCode(), command.hashCode(), command.getPriority(), command.getAndroidLabel());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        setSelectedIndex(i, !this.adapter.getItem(i).isSelected());
        if (this.listType == 3) {
            fireCommandAction(this.selectCommand);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long j) {
        setSelectedIndex(i, !this.adapter.getItem(i).isSelected());
        return getCommands().length == 0;
    }

    @Override // javax.microedition.lcdui.Choice
    public synchronized int append(String str, Image image) {
        int i;
        i = this.mSize;
        insert(i, str, image);
        return i;
    }

    @Override // javax.microedition.lcdui.Screen
    public void clearScreenView() {
        this.list = null;
    }

    public void contextMenuItemSelected(MenuItem menuItem, int i) {
        if (this.listener == null) {
            return;
        }
        this.selectedIndex = i;
        int itemId = menuItem.getItemId();
        for (Command command : getCommands()) {
            if (command.hashCode() == itemId) {
                fireCommandAction(command);
                return;
            }
        }
    }

    @Override // javax.microedition.lcdui.Choice
    public synchronized void delete(int i) {
        if (i >= 0) {
            try {
                int i2 = this.mSize;
                if (i < i2) {
                    int i3 = i2 - 1;
                    this.mSize = i3;
                    if (i3 == 0) {
                        this.selectedIndex = -1;
                    }
                    this.adapter.delete(i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        throw new IndexOutOfBoundsException("elementNum = " + i + ", but size = " + this.mSize);
    }

    @Override // javax.microedition.lcdui.Choice
    public synchronized void deleteAll() {
        this.mSize = 0;
        this.selectedIndex = -1;
        this.adapter.deleteAll();
    }

    @Override // javax.microedition.lcdui.Choice
    public int getFitPolicy() {
        return this.fitPolicy;
    }

    @Override // javax.microedition.lcdui.Choice
    public synchronized Font getFont(int i) {
        return this.adapter.getItem(i).getFont();
    }

    @Override // javax.microedition.lcdui.Choice
    public synchronized Image getImage(int i) {
        if (i >= 0) {
            if (i < this.mSize) {
            }
        }
        throw new IndexOutOfBoundsException("elementNum = " + i + ", but size = " + this.mSize);
        return this.adapter.getItem(i).getImage();
    }

    @Override // javax.microedition.lcdui.Screen
    public View getScreenView() {
        int i;
        this.list = new ListView(ContextHolder.getActivity());
        this.adapter.setFitPolicy(this.fitPolicy);
        this.list.setAdapter((ListAdapter) this.adapter);
        if (this.listType == 3 && (i = this.selectedIndex) >= 0 && i < this.mSize) {
            this.list.setSelection(i);
        }
        this.list.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: Ij
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i2, long j) {
                this.b.onItemClick(adapterView, view, i2, j);
            }
        });
        this.list.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() { // from class: Jj
            @Override // android.widget.AdapterView.OnItemLongClickListener
            public final boolean onItemLongClick(AdapterView adapterView, View view, int i2, long j) {
                return this.a.onItemLongClick(adapterView, view, i2, j);
            }
        });
        this.list.setOnCreateContextMenuListener(new View.OnCreateContextMenuListener() { // from class: Kj
            @Override // android.view.View.OnCreateContextMenuListener
            public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
                this.b.onCreateContextMenu(contextMenu, view, contextMenuInfo);
            }
        });
        return this.list;
    }

    @Override // javax.microedition.lcdui.Choice
    public synchronized int getSelectedFlags(boolean[] zArr) {
        int i;
        try {
            int i2 = this.mSize;
            if (zArr.length < i2) {
                throw new IllegalArgumentException("return array is too short");
            }
            int i3 = 0;
            i = 0;
            while (i3 < i2) {
                boolean zIsSelected = this.adapter.getItem(i3).isSelected();
                int i4 = i3 + 1;
                zArr[i3] = zIsSelected;
                if (zIsSelected) {
                    i++;
                }
                i3 = i4;
            }
            while (i3 < zArr.length) {
                int i5 = i3 + 1;
                zArr[i3] = false;
                i3 = i5;
            }
        } catch (Throwable th) {
            throw th;
        }
        return i;
    }

    @Override // javax.microedition.lcdui.Choice
    public synchronized int getSelectedIndex() {
        return this.selectedIndex;
    }

    @Override // javax.microedition.lcdui.Choice
    public synchronized String getString(int i) {
        if (i >= 0) {
            if (i < this.mSize) {
            }
        }
        throw new IndexOutOfBoundsException("elementNum = " + i + ", but size = " + this.mSize);
        return this.adapter.getItem(i).getString();
    }

    @Override // javax.microedition.lcdui.Choice
    public synchronized void insert(int i, String str, Image image) {
        if (i >= 0) {
            try {
                if (i <= this.mSize) {
                    CompoundItem compoundItem = new CompoundItem(str, image);
                    boolean z = this.mSize == 0 && this.listType != 2;
                    if (z) {
                        this.selectedIndex = i;
                        compoundItem.setSelected(true);
                    }
                    this.adapter.insert(i, compoundItem, z);
                    this.mSize++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        throw new IndexOutOfBoundsException("elementNum = " + i + ", but size = " + this.mSize);
    }

    @Override // javax.microedition.lcdui.Choice
    public synchronized boolean isSelected(int i) {
        if (i >= 0) {
            if (i < this.mSize) {
            }
        }
        throw new IndexOutOfBoundsException("elementNum = " + i + ", but size = " + this.mSize);
        return this.adapter.getItem(i).isSelected();
    }

    @Override // javax.microedition.lcdui.Choice
    public synchronized void set(int i, String str, Image image) {
        if (i >= 0) {
            if (i < this.mSize) {
                this.adapter.set(i, str, image);
            }
        }
        throw new IndexOutOfBoundsException("elementNum = " + i + ", but size = " + this.mSize);
    }

    @Override // javax.microedition.lcdui.Choice
    public void setFitPolicy(int i) {
        this.fitPolicy = i;
        this.adapter.setFitPolicy(i);
        ListView listView = this.list;
        if (listView != null) {
            listView.post(new I(18, listView));
        }
    }

    @Override // javax.microedition.lcdui.Choice
    public synchronized void setFont(int i, Font font) {
        if (i >= 0) {
            if (i < this.mSize) {
                this.adapter.setFont(i, font);
            }
        }
        throw new IndexOutOfBoundsException("elementNum = " + i + ", but size = " + this.mSize);
    }

    public void setSelectCommand(Command command) {
        Command command2 = this.selectCommand;
        Command command3 = SELECT_COMMAND;
        if (command2 != command3) {
            removeCommand(command2);
        }
        if (command == null) {
            this.selectCommand = command3;
        } else {
            this.selectCommand = command;
            addCommand(command);
        }
    }

    @Override // javax.microedition.lcdui.Choice
    public synchronized void setSelectedFlags(boolean[] zArr) {
        if (zArr.length < this.mSize) {
            throw new IllegalArgumentException("array is too short");
        }
        int i = this.listType;
        if (i == 1 || i == 3) {
            for (int i2 = 0; i2 < zArr.length; i2++) {
                if (zArr[i2]) {
                    setSelectedIndex(i2, true);
                    return;
                }
            }
        }
        this.adapter.setSelectionFlags(zArr);
    }

    @Override // javax.microedition.lcdui.Choice
    public synchronized void setSelectedIndex(int i, boolean z) {
        if (!z) {
            if (this.listType != 2) {
                return;
            }
        }
        this.selectedIndex = i;
        if (this.listType == 2) {
            this.adapter.setSelection(i, z);
        } else {
            this.adapter.setExclusiveSelection(i);
        }
    }

    @Override // javax.microedition.lcdui.Choice
    public synchronized int size() {
        return this.mSize;
    }

    public List(String str, int i, String[] strArr, Image[] imageArr) {
        this(str, i);
        if (strArr != null) {
            int length = strArr.length;
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                if (strArr[i3] == null) {
                    throw new NullPointerException(V0.p("String element [", i3, "] is NULL"));
                }
            }
            if (imageArr != null && imageArr.length != length) {
                throw new IllegalArgumentException("String and image arrays have different length");
            }
            ArrayList<CompoundItem> arrayList = new ArrayList<>(length);
            if (imageArr != null) {
                while (i2 < length) {
                    arrayList.add(new CompoundItem(strArr[i2], imageArr[i2]));
                    i2++;
                }
            } else {
                int length2 = strArr.length;
                while (i2 < length2) {
                    arrayList.add(new CompoundItem(strArr[i2]));
                    i2++;
                }
            }
            this.adapter.setAll(arrayList);
            this.mSize = length;
            return;
        }
        throw new NullPointerException("String elements array is NULL");
    }
}
