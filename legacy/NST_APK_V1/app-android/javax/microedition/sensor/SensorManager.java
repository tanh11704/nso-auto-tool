package javax.microedition.sensor;

import java.util.ArrayList;
import java.util.Hashtable;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class SensorManager {
    private static final int ACCELEROMETER_SCALE = 1000;
    private static final char SCHEME_COLON = ':';
    private static final String SCHEME_CONTEXT = "contextType";
    private static final char SCHEME_EQUALS = '=';
    private static final String SCHEME_LOCATION = "location";
    private static final String SCHEME_MODEL = "model";
    private static final String SCHEME_QUERY_SEP = "?";
    private static final char SCHEME_SEMICOLON = ';';
    private static final String SCHEME_SENSOR = "sensor:";
    private static final ChannelInfo[] accelerometerChannelInfo;
    private static final MeasurementRange[] accelerometerMeasurementRanges;
    private static final SensorInfo accelerometerSensorInfo;
    private static final SensorInfo[] sensorInfos;

    static {
        MeasurementRange[] measurementRangeArr = {new MeasurementRange(-9800.0d, 9800.0d, 10.0d)};
        accelerometerMeasurementRanges = measurementRangeArr;
        ChannelInfo[] channelInfoArr = {new ChannelInfoImpl(-1.0f, 2, measurementRangeArr, "axis_x", ACCELEROMETER_SCALE, Unit.getUnit("m/s^2")), new ChannelInfoImpl(-1.0f, 2, measurementRangeArr, "axis_y", ACCELEROMETER_SCALE, Unit.getUnit("m/s^2")), new ChannelInfoImpl(-1.0f, 2, measurementRangeArr, "axis_z", ACCELEROMETER_SCALE, Unit.getUnit("m/s^2"))};
        accelerometerChannelInfo = channelInfoArr;
        SensorInfoImpl sensorInfoImpl = new SensorInfoImpl(channelInfoArr, 1, SensorInfo.CONTEXT_TYPE_USER, "Accelerometer data", "default", "acceleration");
        accelerometerSensorInfo = sensorInfoImpl;
        sensorInfos = new SensorInfo[]{sensorInfoImpl};
    }

    public static void addSensorListener(SensorListener sensorListener, String str) {
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00c2  */
    public static SensorInfo[] findSensors(String str) {
        boolean z;
        String str2;
        String str3;
        String str4;
        Object property;
        if (!str.startsWith(SCHEME_SENSOR)) {
            throw new IllegalArgumentException();
        }
        String strSubstring = str.substring(7);
        if (strSubstring.indexOf(58) > -1) {
            throw new IllegalArgumentException();
        }
        int iIndexOf = strSubstring.indexOf(59, 0);
        if (iIndexOf < 0) {
            iIndexOf = strSubstring.indexOf(SCHEME_QUERY_SEP, 0);
        }
        if (iIndexOf < 0) {
            iIndexOf = strSubstring.length();
            z = true;
        } else {
            z = false;
        }
        String strSubstring2 = strSubstring.substring(0, iIndexOf);
        if (strSubstring2.length() == 0) {
            throw new IllegalArgumentException();
        }
        if (z) {
            str2 = null;
            str3 = null;
            str4 = null;
        } else {
            Hashtable property2 = parseProperty(strSubstring.substring(strSubstring2.length() + 1));
            str2 = (String) property2.remove(SCHEME_CONTEXT);
            if (str2 != null && !isValidContext(str2)) {
                throw new IllegalArgumentException();
            }
            str3 = (String) property2.remove("location");
            str4 = (String) property2.remove(SCHEME_MODEL);
            if (property2.size() != 0) {
                throw new IllegalArgumentException();
            }
        }
        ArrayList arrayList = new ArrayList();
        for (SensorInfo sensorInfo : sensorInfos) {
            if (sensorInfo.getQuantity().equals(strSubstring2) && ((str2 == null || str2.equals(sensorInfo.getContextType())) && (str4 == null || str4.equals(sensorInfo.getModel())))) {
                if (str3 != null) {
                    try {
                        property = sensorInfo.getProperty("location");
                    } catch (IllegalArgumentException unused) {
                        property = null;
                    }
                    if (str3.equals(property)) {
                        arrayList.add(sensorInfo);
                    }
                } else {
                    arrayList.add(sensorInfo);
                }
            }
        }
        return (SensorInfo[]) arrayList.toArray(new SensorInfo[0]);
    }

    private static boolean isValidContext(String str) {
        return str.equals(SensorInfo.CONTEXT_TYPE_AMBIENT) || str.equals(SensorInfo.CONTEXT_TYPE_DEVICE) || str.equals(SensorInfo.CONTEXT_TYPE_USER) || str.equals(SensorInfo.CONTEXT_TYPE_VEHICLE);
    }

    private static Hashtable parseProperty(String str) {
        Hashtable hashtable = new Hashtable();
        int length = str.length();
        int i = 0;
        while (i >= 0 && i < length) {
            int iIndexOf = str.indexOf(61, i);
            if (-1 == iIndexOf) {
                throw new IllegalArgumentException();
            }
            String strSubstring = str.substring(i, iIndexOf);
            int i2 = iIndexOf + 1;
            int iIndexOf2 = str.indexOf(59, i2);
            if (-1 == iIndexOf2 && i2 < length) {
                iIndexOf2 = length;
            }
            if (-1 == iIndexOf2) {
                throw new IllegalArgumentException();
            }
            hashtable.put(strSubstring, str.substring(i2, iIndexOf2));
            i = iIndexOf2 + 1;
        }
        return hashtable;
    }

    public static void addSensorListener(SensorListener sensorListener, SensorInfo sensorInfo) {
    }

    public static SensorInfo[] findSensors(String str, String str2) {
        if (str == null && str2 == null) {
            return sensorInfos;
        }
        if (str == null) {
            if (isValidContext(str2)) {
                ArrayList arrayList = new ArrayList();
                for (SensorInfo sensorInfo : sensorInfos) {
                    if (sensorInfo.getContextType().equals(str2)) {
                        arrayList.add(sensorInfo);
                    }
                }
                return (SensorInfo[]) arrayList.toArray(new SensorInfo[0]);
            }
            throw new IllegalArgumentException();
        }
        String strConcat = SCHEME_SENSOR.concat(str);
        if (str2 != null) {
            strConcat = strConcat + ";contextType=" + str2;
        }
        return findSensors(strConcat);
    }

    public static void removeSensorListener(SensorListener sensorListener) {
    }
}
