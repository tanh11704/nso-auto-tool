package javax.bluetooth;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface ServiceRecord {
    public static final int AUTHENTICATE_ENCRYPT = 2;
    public static final int AUTHENTICATE_NOENCRYPT = 1;
    public static final int NOAUTHENTICATE_NOENCRYPT = 0;

    int[] getAttributeIDs();

    DataElement getAttributeValue(int i);

    String getConnectionURL(int i, boolean z);

    RemoteDevice getHostDevice();

    boolean populateRecord(int[] iArr);

    boolean setAttributeValue(int i, DataElement dataElement);

    void setDeviceServiceClasses(int i);
}
