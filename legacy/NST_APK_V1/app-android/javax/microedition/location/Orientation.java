package javax.microedition.location;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Orientation {
    private float azimuth;
    private boolean isMagnetic;
    private float pitch;
    private float roll;

    public Orientation(float f, boolean z, float f2, float f3) {
        this.azimuth = f;
        this.isMagnetic = z;
        this.pitch = f2;
        this.roll = f3;
    }

    public static Orientation getOrientation() throws LocationException {
        throw new LocationException();
    }

    public float getCompassAzimuth() {
        return this.azimuth;
    }

    public float getPitch() {
        return this.pitch;
    }

    public float getRoll() {
        return this.roll;
    }

    public boolean isOrientationMagnetic() {
        return this.isMagnetic;
    }
}
