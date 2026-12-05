package javax.microedition.location;

import android.annotation.SuppressLint;
import android.location.GpsStatus;
import android.location.OnNmeaMessageListener;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import defpackage.A0;
import defpackage.Da;
import defpackage.RunnableC0371ik;
import defpackage.V4;
import defpackage.Yt;
import javax.microedition.util.ContextHolder;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class LocationProviderImpl extends LocationProvider implements android.location.LocationListener, GpsStatus.NmeaListener, Runnable {
    public static final Object permissionLock = new Object();
    public static boolean permissionResult;
    private boolean gotLocation;
    private LocationListener listener;
    private Location location;
    private String provider;
    private final Thread thread;
    private int timeout;
    private Object timeoutLocationLock = new Object();
    private Object listenerLocationLock = new Object();
    private String[] nmea = new String[7];
    private String currentSatellite = "GP";
    private String nmeaSequence = "";

    public LocationProviderImpl() {
        this.provider = LocationProvider.gpsProviderEnabled ? "gps" : "network";
        ContextHolder.getActivity().runOnUiThread(new V4(14, this));
        if (Build.VERSION.SDK_INT >= 24) {
            ContextHolder.getActivity().runOnUiThread(new RunnableC0371ik(this, 1));
        }
        this.thread = new Thread(this, "LocationProvider Thread");
    }

    private int getLocationMethod() {
        return LocationProvider.gpsProviderEnabled ? 1 : 131072;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getLocation$2() {
        LocationProvider.locationManager.requestSingleUpdate(this.provider, this, (Looper) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        LocationProvider.locationManager.addNmeaListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1() {
        LocationProvider.locationManager.addNmeaListener(new OnNmeaMessageListener() { // from class: javax.microedition.location.LocationProviderImpl.1
            @Override // android.location.OnNmeaMessageListener
            public void onNmeaMessage(String str, long j) {
                LocationProviderImpl.this.parseNmeaMessage(str, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$reset$4() {
        LocationProvider.locationManager.removeUpdates(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setLocationListener$3(int i) {
        LocationProvider.locationManager.requestLocationUpdates(this.provider, i < 0 ? 2000L : ((long) i) * 1000, 0.0f, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void parseNmeaMessage(String str, long j) {
        for (String str2 : str.split("\n")) {
            String[] strArrSplit = str2.split(",");
            String strSubstring = strArrSplit[0].substring(1, 3);
            String strSubstring2 = strArrSplit[0].substring(3, 6);
            if (strSubstring2.equals("GSA")) {
                if (strSubstring.equals(this.currentSatellite)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(this.nmeaSequence);
                    this.nmeaSequence = Yt.d(sb, this.nmeaSequence.length() != 0 ? "\n" : "", str);
                } else {
                    this.nmeaSequence = str;
                    this.currentSatellite = strSubstring;
                }
            } else if (strSubstring.equals(this.currentSatellite) || strSubstring2.equals("GSV")) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.nmeaSequence);
                this.nmeaSequence = Yt.d(sb2, this.nmeaSequence.length() != 0 ? "\n" : "", str);
            }
        }
    }

    public static void requestLocationPermission() {
        if (Da.a(ContextHolder.getActivity(), "android.permission.ACCESS_FINE_LOCATION") != 0) {
            A0.f(ContextHolder.getActivity(), new String[]{"android.permission.ACCESS_FINE_LOCATION"}, 1);
            try {
                Object obj = permissionLock;
                synchronized (obj) {
                    obj.wait();
                }
                if (!permissionResult) {
                    throw new SecurityException();
                }
            } catch (InterruptedException unused) {
            }
        }
    }

    @Override // javax.microedition.location.LocationProvider
    public Location getLocation(int i) throws LocationException {
        requestLocationPermission();
        if (i <= 0 && i != -1) {
            throw new IllegalArgumentException("Timeout value is invalid");
        }
        if (getState() == 3) {
            throw new LocationException("All positioning methods are disabled");
        }
        ContextHolder.getActivity().runOnUiThread(new RunnableC0371ik(this, 2));
        this.location = null;
        try {
            synchronized (this.timeoutLocationLock) {
                try {
                    if (i > 0) {
                        this.timeoutLocationLock.wait(i * 1000);
                    } else {
                        this.timeoutLocationLock.wait();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (InterruptedException unused) {
        }
        Location location = this.location;
        if (location != null) {
            return location;
        }
        throw new LocationException("Location request timed out");
    }

    @Override // javax.microedition.location.LocationProvider
    public int getState() {
        LocationProvider.gpsProviderEnabled = LocationProvider.locationManager.isProviderEnabled("gps");
        boolean zIsProviderEnabled = LocationProvider.locationManager.isProviderEnabled("network");
        LocationProvider.networkProviderEnabled = zIsProviderEnabled;
        return (LocationProvider.gpsProviderEnabled || zIsProviderEnabled) ? 1 : 3;
    }

    @SuppressLint({"WrongConstant"})
    public boolean meetsCriteria(Criteria criteria) {
        if (criteria == null) {
            return true;
        }
        android.location.Criteria criteria2 = new android.location.Criteria();
        criteria2.setAltitudeRequired(criteria.isAltitudeRequired());
        criteria2.setCostAllowed(criteria.isAllowedToCost());
        criteria2.setPowerRequirement(criteria.getPreferredPowerConsumption());
        criteria2.setSpeedRequired(criteria.isSpeedAndCourseRequired());
        criteria2.setBearingRequired(criteria.isSpeedAndCourseRequired());
        return LocationProvider.locationManager.getProvider(this.provider).meetsCriteria(criteria2);
    }

    @Override // android.location.LocationListener
    public void onLocationChanged(android.location.Location location) {
        Location location2 = new Location(location, getLocationMethod(), this.nmeaSequence);
        this.nmeaSequence = "";
        LocationListener locationListener = this.listener;
        if (locationListener != null) {
            locationListener.locationUpdated(this, location2);
        }
        this.location = location2;
        this.gotLocation = true;
        synchronized (this.timeoutLocationLock) {
            this.timeoutLocationLock.notify();
        }
        synchronized (this.listenerLocationLock) {
            this.listenerLocationLock.notify();
        }
    }

    @Override // android.location.GpsStatus.NmeaListener
    public void onNmeaReceived(long j, String str) {
        parseNmeaMessage(str, j);
    }

    @Override // android.location.LocationListener
    public void onProviderDisabled(String str) {
        if (str.equals("gps")) {
            LocationProvider.gpsProviderEnabled = false;
        } else if (str.equals("network")) {
            LocationProvider.networkProviderEnabled = false;
        }
        LocationListener locationListener = this.listener;
        if (locationListener != null) {
            locationListener.providerStateChanged(this, (LocationProvider.gpsProviderEnabled || LocationProvider.networkProviderEnabled) ? 1 : 3);
        }
    }

    @Override // android.location.LocationListener
    public void onProviderEnabled(String str) {
        int i = 1;
        if (str.equals("gps")) {
            LocationProvider.gpsProviderEnabled = true;
        } else if (str.equals("network")) {
            LocationProvider.networkProviderEnabled = true;
        }
        LocationListener locationListener = this.listener;
        if (locationListener != null) {
            if (!LocationProvider.gpsProviderEnabled && !LocationProvider.networkProviderEnabled) {
                i = 3;
            }
            locationListener.providerStateChanged(this, i);
        }
    }

    @Override // android.location.LocationListener
    public void onStatusChanged(String str, int i, Bundle bundle) {
        if (i == 1) {
            onProviderEnabled(str);
        } else {
            onProviderDisabled(str);
        }
    }

    @Override // javax.microedition.location.LocationProvider
    public void reset() {
        ContextHolder.getActivity().runOnUiThread(new RunnableC0371ik(this, 0));
    }

    @Override // java.lang.Runnable
    public void run() {
        LocationListener locationListener;
        while (true) {
            try {
                synchronized (this.listenerLocationLock) {
                    try {
                        int i = this.timeout;
                        if (i > 0) {
                            this.listenerLocationLock.wait(i);
                        } else {
                            this.listenerLocationLock.wait();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (!this.gotLocation && (locationListener = this.listener) != null) {
                    locationListener.locationUpdated(this, new Location(null, getLocationMethod(), null));
                }
                this.gotLocation = false;
            } catch (Exception unused) {
                return;
            }
        }
    }

    @Override // javax.microedition.location.LocationProvider
    public void setLocationListener(LocationListener locationListener, final int i, int i2, int i3) {
        if (locationListener == null) {
            reset();
            return;
        }
        if (i < -1) {
            throw new IllegalArgumentException("interval");
        }
        if (i > 0) {
            if (i2 > i) {
                throw new IllegalArgumentException("timeout > interval");
            }
            if (i2 < 1 && i2 != -1) {
                throw new IllegalArgumentException("timeout");
            }
            if (i3 < 1 && i3 != -1) {
                throw new IllegalArgumentException("maxAge");
            }
            if (i3 > i) {
                throw new IllegalArgumentException("maxAge > interval");
            }
        }
        this.timeout = i2 * 1000;
        requestLocationPermission();
        if (this.listener != null) {
            reset();
        } else {
            this.thread.start();
        }
        this.listener = locationListener;
        ContextHolder.getActivity().runOnUiThread(new Runnable() { // from class: jk
            @Override // java.lang.Runnable
            public final void run() {
                this.b.lambda$setLocationListener$3(i);
            }
        });
    }
}
