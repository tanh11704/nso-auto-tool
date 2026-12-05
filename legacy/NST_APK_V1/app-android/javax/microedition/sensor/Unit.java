package javax.microedition.sensor;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Unit {
    private String symbol;

    public Unit(String str) {
        this.symbol = str;
    }

    public static Unit getUnit(String str) {
        return new Unit(str);
    }

    public String toString() {
        return this.symbol;
    }
}
