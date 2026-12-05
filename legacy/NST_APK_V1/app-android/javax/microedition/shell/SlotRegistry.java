package javax.microedition.shell;

import defpackage.C0147ca;
import defpackage.Cl;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class SlotRegistry {
    private static final InheritableThreadLocal<SlotSession> CURRENT = new InheritableThreadLocal<>();
    private static final ConcurrentHashMap<Integer, SlotSession> SESSIONS = new ConcurrentHashMap<>();
    private static volatile int focusedSlot;
    private static volatile boolean multiSlot;
    private static volatile SlotSession sole;

    private SlotRegistry() {
    }

    public static ArrayList<SlotSession> all() {
        ArrayList<SlotSession> arrayList = new ArrayList<>(SESSIONS.values());
        arrayList.sort(new C0147ca(3));
        return arrayList;
    }

    public static void bind(SlotSession slotSession) {
        CURRENT.set(slotSession);
    }

    public static SlotSession bound() {
        return CURRENT.get();
    }

    public static int count() {
        return SESSIONS.size();
    }

    public static synchronized SlotSession create(int i) {
        SlotSession slotSession;
        slotSession = new SlotSession(i);
        Cl.a();
        if (SESSIONS.putIfAbsent(Integer.valueOf(i), slotSession) != null) {
            throw new IllegalStateException("Slot " + i + " đang được dùng");
        }
        updateSole();
        return slotSession;
    }

    public static SlotSession current() {
        SlotSession slotSession = CURRENT.get();
        return slotSession != null ? slotSession : sole;
    }

    public static SlotSession focused() {
        SlotSession slotSession = SESSIONS.get(Integer.valueOf(focusedSlot));
        return slotSession != null ? slotSession : sole;
    }

    public static SlotSession get(int i) {
        return SESSIONS.get(Integer.valueOf(i));
    }

    public static int getFocusedSlot() {
        return focusedSlot;
    }

    public static boolean isMultiSlot() {
        return multiSlot;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$all$0(SlotSession slotSession, SlotSession slotSession2) {
        int i = slotSession.slot;
        int i2 = slotSession2.slot;
        if (i == i2) {
            return 0;
        }
        return i < i2 ? -1 : 1;
    }

    public static synchronized boolean remove(SlotSession slotSession) {
        if (slotSession != null) {
            try {
                if (SESSIONS.remove(Integer.valueOf(slotSession.slot), slotSession)) {
                    InheritableThreadLocal<SlotSession> inheritableThreadLocal = CURRENT;
                    if (inheritableThreadLocal.get() == slotSession) {
                        inheritableThreadLocal.remove();
                    }
                    updateSole();
                    return true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return false;
    }

    public static void setFocusedSlot(int i) {
        focusedSlot = i;
    }

    public static void setMultiSlot(boolean z) {
        multiSlot = z;
    }

    public static void unbind() {
        CURRENT.remove();
    }

    private static void updateSole() {
        ConcurrentHashMap<Integer, SlotSession> concurrentHashMap = SESSIONS;
        sole = concurrentHashMap.size() == 1 ? concurrentHashMap.values().iterator().next() : null;
    }
}
