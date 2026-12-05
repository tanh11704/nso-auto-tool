package javax.microedition.lcdui.event;

import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Item;
import javax.microedition.lcdui.ItemCommandListener;
import javax.microedition.util.ArrayStack;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class CommandActionEvent extends Event {
    private static final ArrayStack<CommandActionEvent> recycled = new ArrayStack<>();
    private Command command;
    private Displayable displayable;
    private Item item;
    private ItemCommandListener itemlistener;
    private CommandListener listener;

    public static Event getInstance(CommandListener commandListener, Command command, Displayable displayable) {
        CommandActionEvent commandActionEventPop = recycled.pop();
        if (commandActionEventPop == null) {
            commandActionEventPop = new CommandActionEvent();
        }
        commandActionEventPop.listener = commandListener;
        commandActionEventPop.command = command;
        commandActionEventPop.displayable = displayable;
        return commandActionEventPop;
    }

    @Override // javax.microedition.lcdui.event.Event
    public boolean placeableAfter(Event event) {
        return true;
    }

    @Override // javax.microedition.lcdui.event.Event
    public void process() {
        CommandListener commandListener = this.listener;
        if (commandListener != null) {
            commandListener.commandAction(this.command, this.displayable);
            return;
        }
        ItemCommandListener itemCommandListener = this.itemlistener;
        if (itemCommandListener != null) {
            itemCommandListener.commandAction(this.command, this.item);
        }
    }

    @Override // javax.microedition.lcdui.event.Event
    public void recycle() {
        this.listener = null;
        this.itemlistener = null;
        this.command = null;
        this.displayable = null;
        this.item = null;
        recycled.push(this);
    }

    public static Event getInstance(ItemCommandListener itemCommandListener, Command command, Item item) {
        CommandActionEvent commandActionEventPop = recycled.pop();
        if (commandActionEventPop == null) {
            commandActionEventPop = new CommandActionEvent();
        }
        commandActionEventPop.itemlistener = itemCommandListener;
        commandActionEventPop.command = command;
        commandActionEventPop.item = item;
        return commandActionEventPop;
    }

    @Override // javax.microedition.lcdui.event.Event
    public void enterQueue() {
    }

    @Override // javax.microedition.lcdui.event.Event
    public void leaveQueue() {
    }
}
