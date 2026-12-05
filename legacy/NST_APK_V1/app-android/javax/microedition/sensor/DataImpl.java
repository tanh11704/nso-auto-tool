package javax.microedition.sensor;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class DataImpl implements Data {
    private final ChannelInfo channelInfo;
    private double[] doubleValues;
    private int[] intValues;
    private Object[] objectValues;
    private long[] timestamps;

    public DataImpl(ChannelInfo channelInfo) {
        this.channelInfo = channelInfo;
    }

    @Override // javax.microedition.sensor.Data
    public ChannelInfo getChannelInfo() {
        return this.channelInfo;
    }

    @Override // javax.microedition.sensor.Data
    public double[] getDoubleValues() {
        Object[] objArr;
        double[] dArr = this.doubleValues;
        if (dArr != null) {
            return dArr;
        }
        int dataType = this.channelInfo.getDataType();
        if (dataType == 1) {
            return this.doubleValues;
        }
        int i = 0;
        if (dataType == 2) {
            int[] iArr = this.intValues;
            if (iArr != null) {
                this.doubleValues = new double[iArr.length];
                while (true) {
                    int[] iArr2 = this.intValues;
                    if (i >= iArr2.length) {
                        return this.doubleValues;
                    }
                    double[] dArr2 = this.doubleValues;
                    double d = iArr2[i];
                    Double.isNaN(d);
                    dArr2[i] = d * 0.001d;
                    i++;
                }
            }
        } else if (dataType == 4 && (objArr = this.objectValues) != null) {
            this.doubleValues = new double[objArr.length];
            while (true) {
                Object[] objArr2 = this.objectValues;
                if (i >= objArr2.length) {
                    return this.doubleValues;
                }
                Object obj = objArr2[i];
                if (!(obj instanceof Number)) {
                    throw new IllegalStateException();
                }
                this.doubleValues[i] = ((Number) obj).doubleValue();
                i++;
            }
        }
        throw new IllegalStateException();
    }

    @Override // javax.microedition.sensor.Data
    public int[] getIntValues() {
        if (this.channelInfo.getDataType() == 2) {
            return this.intValues;
        }
        throw new IllegalStateException();
    }

    @Override // javax.microedition.sensor.Data
    public Object[] getObjectValues() {
        if (this.channelInfo.getDataType() == 4) {
            return this.objectValues;
        }
        throw new IllegalStateException();
    }

    @Override // javax.microedition.sensor.Data
    public long getTimestamp(int i) {
        long[] jArr = this.timestamps;
        if (jArr != null) {
            return jArr[i];
        }
        throw new IllegalStateException();
    }

    @Override // javax.microedition.sensor.Data
    public float getUncertainty(int i) {
        return 0.0f;
    }

    @Override // javax.microedition.sensor.Data
    public boolean isValid(int i) {
        return true;
    }

    public DataImpl(ChannelInfo channelInfo, double[] dArr, long[] jArr) {
        this.channelInfo = channelInfo;
        this.doubleValues = dArr;
        this.timestamps = jArr;
    }

    public DataImpl(ChannelInfo channelInfo, int[] iArr, long[] jArr) {
        this.channelInfo = channelInfo;
        this.intValues = iArr;
        this.timestamps = jArr;
    }

    public DataImpl(ChannelInfo channelInfo, Object[] objArr, long[] jArr) {
        this.channelInfo = channelInfo;
        this.objectValues = objArr;
        this.timestamps = jArr;
    }
}
