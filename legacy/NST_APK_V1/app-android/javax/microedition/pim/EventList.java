package javax.microedition.pim;

import java.util.Enumeration;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface EventList extends PIMList {
    public static final int ENDING = 1;
    public static final int OCCURRING = 2;
    public static final int STARTING = 0;

    Event createEvent();

    int[] getSupportedRepeatRuleFields(int i);

    Event importEvent(Event event);

    Enumeration items(int i, long j, long j2, boolean z);

    void removeEvent(Event event);
}
