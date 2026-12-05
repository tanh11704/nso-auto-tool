package javax.microedition.location;

import android.location.LocationManager;
import javax.microedition.sensor.SensorInfo;
import javax.microedition.util.ContextHolder;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class LocationProvider {
    public static final int AVAILABLE = 1;
    public static final int OUT_OF_SERVICE = 3;
    public static final int TEMPORARILY_UNAVAILABLE = 2;
    protected static boolean gpsProviderEnabled;
    protected static LocationManager locationManager;
    protected static boolean networkProviderEnabled;

    public static void addProximityListener(ProximityListener proximityListener, Coordinates coordinates, float f) throws LocationException {
        throw new LocationException();
    }

    public static LocationProvider getInstance(Criteria criteria) throws LocationException {
        initLocationManager();
        LocationProviderImpl locationProviderImpl = new LocationProviderImpl();
        if (locationProviderImpl.meetsCriteria(criteria)) {
            return locationProviderImpl;
        }
        return null;
    }

    public static Location getLastKnownLocation() {
        try {
            initLocationManager();
            return new Location(gpsProviderEnabled ? locationManager.getLastKnownLocation("gps") : locationManager.getLastKnownLocation("network"), gpsProviderEnabled ? 1 : 131072, null);
        } catch (LocationException unused) {
            return null;
        }
    }

    private static void initLocationManager() throws LocationException {
        LocationProviderImpl.requestLocationPermission();
        if (locationManager == null) {
            locationManager = (LocationManager) ContextHolder.getActivity().getSystemService(SensorInfo.PROP_LOCATION);
        }
        gpsProviderEnabled = locationManager.isProviderEnabled("gps");
        boolean zIsProviderEnabled = locationManager.isProviderEnabled("network");
        networkProviderEnabled = zIsProviderEnabled;
        if (!gpsProviderEnabled && !zIsProviderEnabled) {
            throw new LocationException("All positioning methods are disabled");
        }
    }

    public abstract Location getLocation(int i);

    public abstract int getState();

    public abstract void reset();

    public abstract void setLocationListener(LocationListener locationListener, int i, int i2, int i3);

    public static void removeProximityListener(ProximityListener proximityListener) {
    }
}
