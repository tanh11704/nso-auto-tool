package javax.microedition.lcdui;

import defpackage.I;
import defpackage.V4;
import javax.microedition.amms.control.audioeffect.ReverbSourceControl;
import javax.microedition.lcdui.event.Event;
import javax.microedition.lcdui.event.EventQueue;
import javax.microedition.lcdui.event.RunnableEvent;
import javax.microedition.midlet.MIDlet;
import javax.microedition.shell.SlotRegistry;
import javax.microedition.shell.SlotSession;
import javax.microedition.util.ContextHolder;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Display {
    public static final int ALERT = 3;
    public static final int CHOICE_GROUP_ELEMENT = 2;
    private static final int[] COLORS = {-3092272, -16777088, -16777088, -1, -1, -16777088};
    public static final int COLOR_BACKGROUND = 0;
    public static final int COLOR_BORDER = 4;
    public static final int COLOR_FOREGROUND = 1;
    public static final int COLOR_HIGHLIGHTED_BACKGROUND = 2;
    public static final int COLOR_HIGHLIGHTED_BORDER = 5;
    public static final int COLOR_HIGHLIGHTED_FOREGROUND = 3;
    public static final int LIST_ELEMENT = 1;
    private static Display instance;
    private static boolean multiTouchSupported;
    private static String pointerNumber;
    static EventQueue queue;
    private Displayable current;
    private final SlotSession ownerSession;

    static {
        EventQueue eventQueue = new EventQueue();
        queue = eventQueue;
        eventQueue.startProcessing();
    }

    private Display(SlotSession slotSession) {
        this.ownerSession = slotSession;
    }

    private static void applyNokiaUiEnhancement(MIDlet mIDlet) {
        String appProperty = mIDlet.getAppProperty("Nokia-UI-Enhancement");
        if (appProperty != null) {
            multiTouchSupported = appProperty.contains("EnableMultiPointTouchEvents");
        }
    }

    public static Display getDisplay(MIDlet mIDlet) {
        SlotSession slotSessionCurrent = SlotRegistry.current();
        if (slotSessionCurrent == null) {
            if (instance == null && mIDlet != null) {
                applyNokiaUiEnhancement(mIDlet);
                instance = new Display(null);
            }
            return instance;
        }
        if (slotSessionCurrent.getDisplay() == null && mIDlet != null) {
            applyNokiaUiEnhancement(mIDlet);
            slotSessionCurrent.setDisplay(new Display(slotSessionCurrent));
        }
        return slotSessionCurrent.getDisplay();
    }

    public static EventQueue getEventQueue() {
        SlotSession slotSessionCurrent = SlotRegistry.current();
        return slotSessionCurrent != null ? slotSessionCurrent.eventQueue() : queue;
    }

    public static String getPointerNumber() {
        return pointerNumber;
    }

    public static void initDisplay() {
        instance = null;
        SlotSession slotSessionCurrent = SlotRegistry.current();
        if (slotSessionCurrent != null) {
            slotSessionCurrent.setDisplay(null);
        }
    }

    public static boolean isMultiTouchSupported() {
        return multiTouchSupported;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$showAlert$0(Alert alert) {
        alert.prepareDialog().show();
        if (alert.finiteTimeout()) {
            ViewHandler.postDelayed(new I(14, alert), alert.getTimeout());
        }
    }

    public static void postEvent(Event event) {
        getEventQueue().postEvent(event);
    }

    public static void resetPointerNumber() {
        pointerNumber = null;
    }

    public static void setPointerNumber(int i) {
        pointerNumber = String.valueOf(i);
    }

    private void showAlert(Alert alert) {
        ViewHandler.postEvent(new V4(10, alert));
    }

    private void showCurrent() {
        ContextHolder.getActivity().setCurrent(this.ownerSession, this.current);
    }

    public void callSerially(Runnable runnable) {
        postEventOnQueue(RunnableEvent.getInstance(runnable));
    }

    public boolean flashBacklight(int i) {
        return false;
    }

    public int getBestImageHeight(int i) {
        return 0;
    }

    public int getBestImageWidth(int i) {
        return 0;
    }

    public int getBorderStyle(boolean z) {
        return !z ? 1 : 0;
    }

    public int getColor(int i) {
        return COLORS[i];
    }

    public Displayable getCurrent() {
        return this.current;
    }

    public EventQueue getOwnerEventQueue() {
        SlotSession slotSession = this.ownerSession;
        return slotSession != null ? slotSession.eventQueue() : getEventQueue();
    }

    public int getSlotId() {
        SlotSession slotSession = this.ownerSession;
        if (slotSession != null) {
            return slotSession.slot;
        }
        return 0;
    }

    public boolean isColor() {
        return true;
    }

    public int numAlphaLevels() {
        return 256;
    }

    public int numColors() {
        return ReverbSourceControl.DISCONNECT;
    }

    public void postEventOnQueue(Event event) {
        SlotSession slotSession = this.ownerSession;
        (slotSession != null ? slotSession.eventQueue() : getEventQueue()).postEvent(event);
    }

    public void setCurrent(Displayable displayable) {
        Displayable displayable2 = this.current;
        if (displayable == displayable2) {
            return;
        }
        if (displayable2 instanceof Canvas) {
            ((Canvas) displayable2).setInvisible();
        }
        if (displayable instanceof Alert) {
            Alert alert = (Alert) displayable;
            alert.setReturnScreen(this.current);
            showAlert(alert);
        }
        if (displayable != null) {
            displayable.setOwnerDisplay(this);
        }
        this.current = displayable;
        showCurrent();
    }

    public void setCurrentItem(Item item) {
        if (item.hasOwnerForm()) {
            setCurrent(item.getOwnerForm());
        }
    }

    public boolean vibrate(int i) {
        return ContextHolder.vibrate(i);
    }

    public void setCurrent(Alert alert, Displayable displayable) {
        displayable.getClass();
        alert.setReturnScreen(displayable);
        alert.setOwnerDisplay(this);
        showAlert(alert);
        this.current = alert;
        showCurrent();
    }
}
