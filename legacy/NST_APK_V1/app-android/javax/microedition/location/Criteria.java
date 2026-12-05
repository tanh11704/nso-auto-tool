package javax.microedition.location;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Criteria {
    public static final int NO_REQUIREMENT = 0;
    public static final int POWER_USAGE_HIGH = 3;
    public static final int POWER_USAGE_LOW = 1;
    public static final int POWER_USAGE_MEDIUM = 2;
    private int horizontalAccuracy = 0;
    private int verticalAccuracy = 0;
    private int maxResponseTime = 0;
    private int powerConsumption = 0;
    private boolean costAllowed = true;
    private boolean speedRequired = false;
    private boolean altitudeRequired = false;
    private boolean addressInfoRequired = false;

    public int getHorizontalAccuracy() {
        return this.horizontalAccuracy;
    }

    public int getPreferredPowerConsumption() {
        return this.powerConsumption;
    }

    public int getPreferredResponseTime() {
        return this.maxResponseTime;
    }

    public int getVerticalAccuracy() {
        return this.verticalAccuracy;
    }

    public boolean isAddressInfoRequired() {
        return this.addressInfoRequired;
    }

    public boolean isAllowedToCost() {
        return this.costAllowed;
    }

    public boolean isAltitudeRequired() {
        return this.altitudeRequired;
    }

    public boolean isSpeedAndCourseRequired() {
        return this.speedRequired;
    }

    public void setAddressInfoRequired(boolean z) {
        this.addressInfoRequired = z;
    }

    public void setAltitudeRequired(boolean z) {
        this.altitudeRequired = z;
    }

    public void setCostAllowed(boolean z) {
        this.costAllowed = z;
    }

    public void setHorizontalAccuracy(int i) {
        this.horizontalAccuracy = i;
    }

    public void setPreferredPowerConsumption(int i) {
        this.powerConsumption = i;
    }

    public void setPreferredResponseTime(int i) {
        this.maxResponseTime = i;
    }

    public void setSpeedAndCourseRequired(boolean z) {
        this.speedRequired = z;
    }

    public void setVerticalAccuracy(int i) {
        this.verticalAccuracy = i;
    }
}
