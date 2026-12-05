package javax.microedition.location;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Coordinates {
    public static final int DD_MM = 2;
    public static final int DD_MM_SS = 1;
    double latitude = Double.NaN;
    double longitude = Double.NaN;
    float altitude = Float.NaN;

    public Coordinates(double d, double d2, float f) {
        setLatitude(d);
        setLongitude(d2);
        setAltitude(f);
    }

    private static double ConvertCoordinate(String str) {
        int i;
        char cCharAt = str.charAt(0);
        int iIndexOf = str.indexOf(58);
        int degrees = parseDegrees(str, iIndexOf, cCharAt);
        if (cCharAt == '-') {
            degrees = -degrees;
            i = -1;
        } else {
            i = 1;
        }
        if (str.length() < iIndexOf + 2) {
            throw new IllegalArgumentException();
        }
        String strSubstring = str.substring(iIndexOf + 1);
        int minutes = parseMinutes(strSubstring);
        int length = strSubstring.length();
        if (length <= 2) {
            return getValueMM(i, degrees, minutes, 0.0d);
        }
        if (length < 4) {
            throw new IllegalArgumentException();
        }
        char cCharAt2 = strSubstring.charAt(2);
        if (cCharAt2 == ':') {
            if (length >= 5) {
                return getValueSS(i, degrees, minutes, parseSeconds(strSubstring.substring(3)));
            }
            throw new IllegalArgumentException();
        }
        if (cCharAt2 == '.') {
            return getValueMM(i, degrees, minutes, parseFraction(strSubstring.substring(3), 5));
        }
        throw new IllegalArgumentException();
    }

    public static double convert(String str) {
        try {
            if (str == null) {
                throw new NullPointerException();
            }
            String strTrim = str.trim();
            if (strTrim.length() < 4) {
                throw new IllegalArgumentException();
            }
            double dConvertCoordinate = ConvertCoordinate(strTrim);
            if (dConvertCoordinate >= 180.0d || dConvertCoordinate < -180.0d) {
                throw new IllegalArgumentException();
            }
            return dConvertCoordinate;
        } catch (NumberFormatException unused) {
            throw new IllegalArgumentException();
        }
    }

    private static int decimalToValue(int i) {
        return i != 5 ? 1000 : 100000;
    }

    private static String double2IntDotIntString(double d, int i) {
        StringBuffer stringBuffer = new StringBuffer(i + 4);
        int iDecimalToValue = decimalToValue(i);
        double d2 = iDecimalToValue;
        Double.isNaN(d2);
        int iFloor = (int) Math.floor((d2 * d) + 0.5d);
        int i2 = iFloor / iDecimalToValue;
        int i3 = iFloor % iDecimalToValue;
        if (i2 < 10) {
            stringBuffer.append('0');
        }
        stringBuffer.append(i2);
        if (i3 > 0) {
            String string = Integer.toString(i3);
            stringBuffer.append('.');
            stringBuffer.append(new char[]{'0', '0', '0', '0', '0', '0'}, 0, i - string.length());
            stringBuffer.append(string);
        }
        return stringBuffer.toString();
    }

    private static double getValueMM(int i, int i2, int i3, double d) {
        double d2 = i;
        double d3 = i2;
        double d4 = i3;
        Double.isNaN(d4);
        Double.isNaN(d3);
        Double.isNaN(d2);
        return (((d4 + d) / 60.0d) + d3) * d2;
    }

    private static double getValueSS(int i, int i2, int i3, double d) {
        double d2 = i;
        double d3 = i2;
        double d4 = i3;
        Double.isNaN(d4);
        Double.isNaN(d3);
        Double.isNaN(d2);
        return ((d4 / 60.0d) + d3 + d) * d2;
    }

    private static int parse2Digits(String str) {
        char cCharAt = str.charAt(0);
        if (cCharAt < '0' || cCharAt > '5') {
            throw new IllegalArgumentException();
        }
        char cCharAt2 = str.charAt(1);
        if (cCharAt2 < '0' || cCharAt2 > '9') {
            throw new IllegalArgumentException();
        }
        return Character.digit(cCharAt2, 10) + (Character.digit(cCharAt, 10) * 10);
    }

    private static int parseDegrees(String str, int i, char c) {
        if (i < 1) {
            throw new IllegalArgumentException();
        }
        if ((i > 1 && c == '0') || (i > 2 && c == '-' && str.charAt(1) == '0')) {
            throw new IllegalArgumentException();
        }
        int i2 = Integer.parseInt(str.substring(0, i));
        if (i2 >= 180 || i2 < 65356) {
            throw new IllegalArgumentException();
        }
        return i2;
    }

    private static double parseFraction(String str, int i) {
        if (str.length() > i || str.length() < 1) {
            throw new IllegalArgumentException();
        }
        return Double.parseDouble("0.".concat(str));
    }

    private static int parseMinutes(String str) {
        try {
            return parse2Digits(str);
        } catch (IllegalArgumentException unused) {
            throw new IllegalArgumentException();
        }
    }

    private static double parseSeconds(String str) {
        double fraction;
        try {
            int i = parse2Digits(str);
            if (str.length() <= 2) {
                fraction = 0.0d;
            } else {
                if (str.charAt(2) != '.') {
                    throw new IllegalArgumentException();
                }
                fraction = parseFraction(str.substring(3), 3);
            }
            double d = i;
            Double.isNaN(d);
            return (d + fraction) / 3600.0d;
        } catch (IllegalArgumentException unused) {
            throw new IllegalArgumentException();
        }
    }

    public float azimuthTo(Coordinates coordinates) {
        coordinates.getClass();
        double latitude = coordinates.getLatitude();
        double longitude = coordinates.getLongitude();
        if (Double.isNaN(this.latitude) || Double.isNaN(this.longitude) || Double.isNaN(latitude) || Double.isNaN(longitude)) {
            return Float.NaN;
        }
        if (latitude == this.latitude && longitude == this.longitude) {
            return 0.0f;
        }
        android.location.Location location = new android.location.Location("");
        location.setLatitude(this.latitude);
        location.setLongitude(this.longitude);
        android.location.Location location2 = new android.location.Location("");
        location2.setLatitude(latitude);
        location2.setLongitude(longitude);
        return location.bearingTo(location2);
    }

    public float distance(Coordinates coordinates) {
        coordinates.getClass();
        double latitude = coordinates.getLatitude();
        double longitude = coordinates.getLongitude();
        if (Double.isNaN(this.latitude) || Double.isNaN(this.longitude) || Double.isNaN(latitude) || Double.isNaN(longitude)) {
            return Float.NaN;
        }
        if (latitude == this.latitude && longitude == this.longitude) {
            return 0.0f;
        }
        android.location.Location location = new android.location.Location("");
        location.setLatitude(this.latitude);
        location.setLongitude(this.longitude);
        android.location.Location location2 = new android.location.Location("");
        location2.setLatitude(latitude);
        location2.setLongitude(longitude);
        return location.distanceTo(location2);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!super.equals(obj) || !(obj instanceof Coordinates)) {
            return false;
        }
        Coordinates coordinates = (Coordinates) obj;
        return Double.doubleToLongBits(getLatitude()) == Double.doubleToLongBits(coordinates.getLatitude()) && Double.doubleToLongBits(getLongitude()) == Double.doubleToLongBits(coordinates.getLongitude()) && Float.floatToIntBits(getAltitude()) == Float.floatToIntBits(coordinates.getAltitude());
    }

    public float getAltitude() {
        return this.altitude;
    }

    public double getLatitude() {
        return this.latitude;
    }

    public double getLongitude() {
        return this.longitude;
    }

    public int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(getLatitude());
        long jDoubleToLongBits2 = Double.doubleToLongBits(getLongitude());
        return Float.floatToIntBits(getAltitude()) + ((((629 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >> 32)))) * 37) + ((int) ((jDoubleToLongBits2 >> 32) ^ jDoubleToLongBits2))) * 37);
    }

    public void setAltitude(float f) {
        this.altitude = f;
    }

    public void setLatitude(double d) {
        if (Double.isNaN(d)) {
            throw new IllegalArgumentException();
        }
        if (d < -90.0d || d > 90.0d) {
            throw new IllegalArgumentException();
        }
        this.latitude = d;
    }

    public void setLongitude(double d) {
        if (Double.isNaN(d)) {
            throw new IllegalArgumentException();
        }
        if (d < -180.0d || d >= 180.0d) {
            throw new IllegalArgumentException();
        }
        this.longitude = d;
    }

    public static String convert(double d, int i) {
        byte b;
        if (d < 180.0d && d >= -180.0d) {
            if (Double.isNaN(d)) {
                throw new IllegalArgumentException();
            }
            if (i == 2) {
                b = d >= 0.0d ? (byte) 1 : (byte) -1;
                double dAbs = Math.abs(d);
                int i2 = (int) dAbs;
                double d2 = i2;
                Double.isNaN(d2);
                double d3 = (dAbs - d2) * 60.0d;
                StringBuilder sb = new StringBuilder();
                sb.append(b >= 0 ? "" : "-");
                sb.append(i2);
                sb.append(":");
                sb.append(double2IntDotIntString(d3, 5));
                return sb.toString();
            }
            if (i == 1) {
                b = d >= 0.0d ? (byte) 1 : (byte) -1;
                double dAbs2 = Math.abs(d);
                int i3 = (int) dAbs2;
                double d4 = i3;
                Double.isNaN(d4);
                double d5 = (dAbs2 - d4) * 60.0d;
                int i4 = (int) d5;
                double d6 = i4;
                Double.isNaN(d6);
                double dFloor = (int) Math.floor(((d5 - d6) * 60.0d * 100.0d) + 0.5d);
                Double.isNaN(dFloor);
                double d7 = dFloor / 100.0d;
                if (d7 >= 60.0d) {
                    i4++;
                    d7 -= 60.0d;
                }
                if (i4 >= 60) {
                    i3++;
                    i4 -= 60;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(b >= 0 ? "" : "-");
                sb2.append(i3);
                sb2.append(":");
                sb2.append(i4 < 10 ? "0" : "");
                sb2.append(i4);
                sb2.append(":");
                sb2.append(double2IntDotIntString(d7, 3));
                return sb2.toString();
            }
            throw new IllegalArgumentException();
        }
        throw new IllegalArgumentException();
    }
}
