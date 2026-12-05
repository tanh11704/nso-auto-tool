package javax.microedition.lcdui.event;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class SimpleEvent extends Event {
    @Override // javax.microedition.lcdui.event.Event
    public boolean placeableAfter(Event event) {
        return true;
    }

    @Override // javax.microedition.lcdui.event.Event
    public void enterQueue() {
    }

    @Override // javax.microedition.lcdui.event.Event
    public void leaveQueue() {
    }

    @Override // javax.microedition.lcdui.event.Event
    public void recycle() {
    }
}
