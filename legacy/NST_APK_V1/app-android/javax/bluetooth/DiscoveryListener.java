package javax.bluetooth;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface DiscoveryListener {
    public static final int INQUIRY_COMPLETED = 0;
    public static final int INQUIRY_ERROR = 7;
    public static final int INQUIRY_TERMINATED = 5;
    public static final int SERVICE_SEARCH_COMPLETED = 1;
    public static final int SERVICE_SEARCH_DEVICE_NOT_REACHABLE = 6;
    public static final int SERVICE_SEARCH_ERROR = 3;
    public static final int SERVICE_SEARCH_NO_RECORDS = 4;
    public static final int SERVICE_SEARCH_TERMINATED = 2;

    void deviceDiscovered(RemoteDevice remoteDevice, DeviceClass deviceClass);

    void inquiryCompleted(int i);

    void serviceSearchCompleted(int i, int i2);

    void servicesDiscovered(int i, ServiceRecord[] serviceRecordArr);
}
