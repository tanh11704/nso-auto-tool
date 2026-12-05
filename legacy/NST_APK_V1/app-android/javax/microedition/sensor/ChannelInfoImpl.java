package javax.microedition.sensor;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class ChannelInfoImpl implements ChannelInfo {
    private float accuracy;
    private int dataType;
    private MeasurementRange[] measurementRanges;
    private String name;
    private int scale;
    private Unit unit;

    public ChannelInfoImpl(float f, int i, MeasurementRange[] measurementRangeArr, String str, int i2, Unit unit) {
        this.accuracy = f;
        this.dataType = i;
        this.measurementRanges = measurementRangeArr;
        this.name = str;
        this.scale = i2;
        this.unit = unit;
    }

    @Override // javax.microedition.sensor.ChannelInfo
    public float getAccuracy() {
        return this.accuracy;
    }

    @Override // javax.microedition.sensor.ChannelInfo
    public int getDataType() {
        return this.dataType;
    }

    @Override // javax.microedition.sensor.ChannelInfo
    public MeasurementRange[] getMeasurementRanges() {
        return this.measurementRanges;
    }

    @Override // javax.microedition.sensor.ChannelInfo
    public String getName() {
        return this.name;
    }

    @Override // javax.microedition.sensor.ChannelInfo
    public int getScale() {
        return this.scale;
    }

    @Override // javax.microedition.sensor.ChannelInfo
    public Unit getUnit() {
        return this.unit;
    }
}
