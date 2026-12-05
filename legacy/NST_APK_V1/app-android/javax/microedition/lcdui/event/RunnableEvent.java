package javax.microedition.lcdui.event;

import android.widget.Toast;
import defpackage.H3;
import javax.microedition.lcdui.ViewHandler;
import javax.microedition.util.ArrayStack;
import javax.microedition.util.ContextHolder;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class RunnableEvent extends Event {
    private static int queued;
    private static final ArrayStack<RunnableEvent> recycled = new ArrayStack<>();
    private Runnable runnable;

    public static Event getInstance(Runnable runnable) {
        RunnableEvent runnableEventPop = recycled.pop();
        if (runnableEventPop == null) {
            runnableEventPop = new RunnableEvent();
        }
        runnableEventPop.runnable = runnable;
        return runnableEventPop;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$enterQueue$0() {
        Toast.makeText(ContextHolder.getAppContext(), "Immediate mode disabled due to stack overflow", 0).show();
    }

    @Override // javax.microedition.lcdui.event.Event
    public void enterQueue() {
        int i = queued + 1;
        queued = i;
        if (i <= 50 || !EventQueue.isImmediate()) {
            return;
        }
        EventQueue.setImmediate(false);
        ViewHandler.postEvent(new H3(4));
    }

    @Override // javax.microedition.lcdui.event.Event
    public void leaveQueue() {
        queued--;
    }

    @Override // javax.microedition.lcdui.event.Event
    public boolean placeableAfter(Event event) {
        return true;
    }

    @Override // javax.microedition.lcdui.event.Event
    public void process() {
        this.runnable.run();
    }

    @Override // javax.microedition.lcdui.event.Event
    public void recycle() {
        this.runnable = null;
        recycled.push(this);
    }
}
