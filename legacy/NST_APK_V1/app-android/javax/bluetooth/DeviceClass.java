package javax.bluetooth;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class DeviceClass {
    private static final int MAJOR_MASK = 7936;
    private static final int MINOR_MASK = 252;
    private static final int SERVICE_MASK = 16769024;
    private int record;

    public DeviceClass(int i) {
        if (((-16777216) & i) != 0) {
            throw new IllegalArgumentException();
        }
        this.record = i;
    }

    public int getMajorDeviceClass() {
        return this.record & MAJOR_MASK;
    }

    public int getMinorDeviceClass() {
        return this.record & 252;
    }

    public int getServiceClasses() {
        return this.record & SERVICE_MASK;
    }

    public DeviceClass() {
        this(4194820);
    }
}
