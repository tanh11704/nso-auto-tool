package javax.microedition.lcdui.commands;

import android.R;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import defpackage.G;
import defpackage.I;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.ViewHandler;
import javax.microedition.shell.MicroActivity;
import javax.microedition.util.ContextHolder;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class AbstractSoftKeysBar {
    private ArrayAdapter<Command> adapter;
    protected final List<Command> commands = new ArrayList();
    protected int menuStartIndex;
    protected Command middle;
    protected boolean middleSoft;
    private PopupWindow popup;
    protected Command right;
    protected final Displayable target;

    public AbstractSoftKeysBar(Displayable displayable, boolean z) {
        this.target = displayable;
        this.middleSoft = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$prepareMenu$0() {
        this.adapter.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onMenuItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        this.target.fireCommandAction((Command) adapterView.getItemAtPosition(i));
        this.popup.dismiss();
    }

    public void closeMenu() {
        PopupWindow popupWindow = this.popup;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        this.popup.dismiss();
    }

    public void notifyChanged() {
        ViewHandler.postEvent(new I(0, this));
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003e  */
    /* JADX WARN: Code duplicated, block: B:18:0x0043  */
    /* JADX WARN: Code duplicated, block: B:38:0x004a A[SYNTHETIC] */
    public void onCommandsChanged() {
        int i;
        this.commands.clear();
        Command[] commands = this.target.getCommands();
        Arrays.sort(commands);
        this.commands.addAll(Arrays.asList(commands));
        this.middle = null;
        this.right = null;
        for (Command command : commands) {
            int commandType = command.getCommandType();
            if (commandType == 2) {
                if (this.right != null) {
                    this.right = command;
                    this.commands.remove(command);
                }
            } else if (commandType != 4) {
                if (commandType == 7) {
                    if (this.right != null) {
                        this.right = command;
                        this.commands.remove(command);
                    }
                }
            } else if (this.middle == null) {
                this.middle = command;
                this.commands.remove(command);
            }
        }
        Command command2 = this.middle;
        if (command2 != null) {
            this.commands.add(0, command2);
            i = 1;
            if (this.commands.size() == 1 || !this.middleSoft) {
                this.middle = null;
                i = 0;
            }
        } else {
            i = 0;
        }
        Command command3 = this.right;
        if (command3 != null) {
            this.commands.add(0, command3);
            i++;
        }
        this.menuStartIndex = i;
    }

    public PopupWindow prepareMenu(int i) {
        List<Command> listSubList;
        if (this.popup == null) {
            MicroActivity activity = ContextHolder.getActivity();
            PopupWindow popupWindow = new PopupWindow(activity, (AttributeSet) null, 2130968610);
            this.popup = popupWindow;
            if (Build.VERSION.SDK_INT >= 23) {
                popupWindow.setExitTransition(null);
            }
            this.popup.setOutsideTouchable(true);
            this.popup.setFocusable(true);
            ListView listView = new ListView(activity);
            this.popup.setContentView(listView);
            ArrayAdapter<Command> arrayAdapter = new ArrayAdapter<>(activity, R.layout.simple_list_item_1);
            this.adapter = arrayAdapter;
            arrayAdapter.setNotifyOnChange(true);
            listView.setAdapter((ListAdapter) this.adapter);
            listView.setOnItemClickListener(new G(0, this));
            this.popup.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: H
                @Override // android.widget.PopupWindow.OnDismissListener
                public final void onDismiss() {
                    this.b.lambda$prepareMenu$0();
                }
            });
        }
        ArrayAdapter<Command> arrayAdapter2 = this.adapter;
        if (i == 0) {
            listSubList = this.commands;
        } else {
            List<Command> list = this.commands;
            listSubList = list.subList(i, list.size());
        }
        arrayAdapter2.addAll(listSubList);
        return this.popup;
    }
}
