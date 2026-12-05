package javax.microedition.sensor;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class RangeCondition implements Condition {
    public final double getLowerLimit() {
        return 0.0d;
    }

    public final String getLowerOp() {
        return null;
    }

    public final double getUpperLimit() {
        return 0.0d;
    }

    public final String getUpperOp() {
        return null;
    }

    @Override // javax.microedition.sensor.Condition
    public boolean isMet(double d) {
        return false;
    }

    @Override // javax.microedition.sensor.Condition
    public boolean isMet(Object obj) {
        return false;
    }
}
