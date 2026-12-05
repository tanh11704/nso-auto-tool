package javax.microedition.sensor;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface ChannelInfo {
    public static final int TYPE_DOUBLE = 1;
    public static final int TYPE_INT = 2;
    public static final int TYPE_OBJECT = 4;

    float getAccuracy();

    int getDataType();

    MeasurementRange[] getMeasurementRanges();

    String getName();

    int getScale();

    Unit getUnit();
}
