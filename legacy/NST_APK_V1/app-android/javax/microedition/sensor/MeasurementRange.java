package javax.microedition.sensor;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class MeasurementRange {
    private double largest;
    private double resolution;
    private double smallest;

    public MeasurementRange(double d, double d2, double d3) {
        if (d > d2 || d3 < 0.0d) {
            throw new IllegalArgumentException();
        }
        this.smallest = d;
        this.largest = d2;
        this.resolution = d3;
    }

    public double getLargestValue() {
        return this.largest;
    }

    public double getResolution() {
        return this.resolution;
    }

    public double getSmallestValue() {
        return this.smallest;
    }
}
