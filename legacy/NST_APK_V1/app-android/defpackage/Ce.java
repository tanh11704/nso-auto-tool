package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: FilterType.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public enum Ce {
    /* JADX INFO: Fake field, exist only in values array */
    FILTER_NONE(0),
    /* JADX INFO: Fake field, exist only in values array */
    FILTER_SUB(1),
    /* JADX INFO: Fake field, exist only in values array */
    FILTER_UP(2),
    /* JADX INFO: Fake field, exist only in values array */
    FILTER_AVERAGE(3),
    /* JADX INFO: Fake field, exist only in values array */
    FILTER_PAETH(4),
    /* JADX INFO: Fake field, exist only in values array */
    FILTER_DEFAULT(-1),
    /* JADX INFO: Fake field, exist only in values array */
    FILTER_AGGRESSIVE(-2),
    /* JADX INFO: Fake field, exist only in values array */
    FILTER_VERYAGGRESSIVE(-4),
    /* JADX INFO: Fake field, exist only in values array */
    FILTER_ADAPTIVE_FULL(-4),
    /* JADX INFO: Fake field, exist only in values array */
    FILTER_ADAPTIVE_MEDIUM(-3),
    /* JADX INFO: Fake field, exist only in values array */
    FILTER_ADAPTIVE_FAST(-2),
    /* JADX INFO: Fake field, exist only in values array */
    FILTER_SUPER_ADAPTIVE(-10),
    /* JADX INFO: Fake field, exist only in values array */
    FILTER_PRESERVE(-40),
    /* JADX INFO: Fake field, exist only in values array */
    FILTER_CYCLIC(-50),
    /* JADX INFO: Fake field, exist only in values array */
    FILTER_UNKNOWN(-100);

    public static final HashMap<Integer, Ce> c = new HashMap<>();
    public final int b;

    static {
        for (Ce ce : values()) {
            c.put(Integer.valueOf(ce.b), ce);
        }
    }

    Ce(int i) {
        this.b = i;
    }
}
