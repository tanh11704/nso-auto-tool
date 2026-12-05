package javax.microedition.location;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class QualifiedCoordinates extends Coordinates {
    float horizontalAccuracy;
    float verticalAccuracy;

    public QualifiedCoordinates(double d, double d2, float f, float f2, float f3) {
        super(d, d2, f);
        this.horizontalAccuracy = Float.NaN;
        this.verticalAccuracy = Float.NaN;
        setHorizontalAccuracy(f2);
        setVerticalAccuracy(f3);
    }

    @Override // javax.microedition.location.Coordinates
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!super.equals(obj) || !(obj instanceof QualifiedCoordinates)) {
            return false;
        }
        QualifiedCoordinates qualifiedCoordinates = (QualifiedCoordinates) obj;
        return Float.floatToIntBits(getHorizontalAccuracy()) == Float.floatToIntBits(qualifiedCoordinates.getHorizontalAccuracy()) && Float.floatToIntBits(getVerticalAccuracy()) == Float.floatToIntBits(qualifiedCoordinates.getVerticalAccuracy());
    }

    public float getHorizontalAccuracy() {
        return this.horizontalAccuracy;
    }

    public float getVerticalAccuracy() {
        return this.verticalAccuracy;
    }

    @Override // javax.microedition.location.Coordinates
    public int hashCode() {
        return ((Float.floatToIntBits(getVerticalAccuracy()) + ((Float.floatToIntBits(getHorizontalAccuracy()) + 629) * 37)) * 37) + super.hashCode();
    }

    public void setHorizontalAccuracy(float f) {
        if (!Float.isNaN(f) && f < 0.0f) {
            throw new IllegalArgumentException();
        }
        this.horizontalAccuracy = f;
    }

    public void setVerticalAccuracy(float f) {
        if (!Float.isNaN(f) && f < 0.0f) {
            throw new IllegalArgumentException();
        }
        this.verticalAccuracy = f;
    }

    public QualifiedCoordinates clone() {
        return new QualifiedCoordinates(this);
    }

    public QualifiedCoordinates() {
        this(0.0d, 0.0d, Float.NaN, Float.NaN, Float.NaN);
    }

    public QualifiedCoordinates(QualifiedCoordinates qualifiedCoordinates) {
        this(qualifiedCoordinates.latitude, qualifiedCoordinates.longitude, qualifiedCoordinates.altitude, qualifiedCoordinates.horizontalAccuracy, qualifiedCoordinates.verticalAccuracy);
    }
}
