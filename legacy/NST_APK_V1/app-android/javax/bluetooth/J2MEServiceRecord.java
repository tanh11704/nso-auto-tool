package javax.bluetooth;

import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
class J2MEServiceRecord implements ServiceRecord {
    private static final int ATTRIBUTE_ID_SERVICE_NAME = 256;
    private static final int PROTOCOL_DESCRIPTOR_LIST = 4;
    private static final int SERVICE_CLASS_ID_LIST = 1;
    private boolean btl2cap;
    private HashMap<Integer, DataElement> dataElements = new HashMap<>();
    private RemoteDevice dev;
    private boolean skipAfterWrite;
    private UUID uuid;
    private static final UUID RFCOMM_PROTOCOL_UUID = new UUID(3);
    private static final UUID L2CAP_PROTOCOL_UUID = new UUID(256);
    private static final UUID SERIAL_PORT_UUID = new UUID(4353);

    public J2MEServiceRecord(RemoteDevice remoteDevice, UUID uuid, boolean z, boolean z2) {
        this.dev = remoteDevice;
        this.uuid = uuid;
        this.skipAfterWrite = z;
        this.btl2cap = z2;
        if (z2) {
            populateL2capRecords();
        } else {
            populateSppRecords();
        }
    }

    private void populateL2capRecords() {
        DataElement dataElement = new DataElement(48);
        dataElement.addElement(new DataElement(24, this.uuid));
        setAttributeValue(1, dataElement);
        DataElement dataElement2 = new DataElement(48);
        DataElement dataElement3 = new DataElement(48);
        dataElement3.addElement(new DataElement(24, L2CAP_PROTOCOL_UUID));
        dataElement3.addElement(new DataElement(9, 0L));
        dataElement2.addElement(dataElement3);
        setAttributeValue(4, dataElement2);
    }

    private void populateSppRecords() {
        DataElement dataElement = new DataElement(48);
        dataElement.addElement(new DataElement(24, this.uuid));
        dataElement.addElement(new DataElement(24, SERIAL_PORT_UUID));
        setAttributeValue(1, dataElement);
        DataElement dataElement2 = new DataElement(48);
        DataElement dataElement3 = new DataElement(48);
        dataElement3.addElement(new DataElement(24, L2CAP_PROTOCOL_UUID));
        dataElement2.addElement(dataElement3);
        DataElement dataElement4 = new DataElement(48);
        dataElement4.addElement(new DataElement(24, RFCOMM_PROTOCOL_UUID));
        dataElement4.addElement(new DataElement(8, 0L));
        dataElement2.addElement(dataElement4);
        setAttributeValue(4, dataElement2);
    }

    @Override // javax.bluetooth.ServiceRecord
    public int[] getAttributeIDs() {
        int[] iArr = new int[this.dataElements.size()];
        Iterator<Integer> it = this.dataElements.keySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr[i] = it.next().intValue();
            i++;
        }
        return iArr;
    }

    @Override // javax.bluetooth.ServiceRecord
    public DataElement getAttributeValue(int i) {
        return this.dataElements.get(Integer.valueOf(i));
    }

    @Override // javax.bluetooth.ServiceRecord
    public String getConnectionURL(int i, boolean z) {
        StringBuilder sb = this.btl2cap ? new StringBuilder("btl2cap://") : new StringBuilder("btspp://");
        RemoteDevice remoteDevice = this.dev;
        if (remoteDevice != null) {
            sb.append(remoteDevice.getBluetoothAddress());
        } else {
            sb.append("localhost");
        }
        sb.append(":");
        sb.append(this.uuid.toString());
        if (i == 0) {
            sb.append(";authenticate=false;encrypt=false");
        } else if (i == 1) {
            sb.append(";authenticate=true;encrypt=false");
        } else {
            if (i != 2) {
                throw new IllegalArgumentException();
            }
            sb.append(";authenticate=true;encrypt=true");
        }
        if (z) {
            sb.append(";master=true");
        } else {
            sb.append(";master=false");
        }
        if (this.skipAfterWrite) {
            sb.append(";skipAfterWrite=true");
        }
        return sb.toString();
    }

    @Override // javax.bluetooth.ServiceRecord
    public RemoteDevice getHostDevice() {
        return this.dev;
    }

    @Override // javax.bluetooth.ServiceRecord
    public boolean populateRecord(int[] iArr) {
        iArr.getClass();
        for (int i : iArr) {
            if (this.dataElements.containsKey(Integer.valueOf(i))) {
                return true;
            }
        }
        return false;
    }

    @Override // javax.bluetooth.ServiceRecord
    public boolean setAttributeValue(int i, DataElement dataElement) {
        if (i == 0) {
            throw new IllegalArgumentException("attrID is ServiceRecordHandle (0x0000)");
        }
        if (dataElement == null) {
            return false;
        }
        this.dataElements.put(Integer.valueOf(i), dataElement);
        return true;
    }

    public void setServiceName(String str) {
        setAttributeValue(256, new DataElement(32, str));
    }

    @Override // javax.bluetooth.ServiceRecord
    public void setDeviceServiceClasses(int i) {
    }
}
