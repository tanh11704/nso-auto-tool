package javax.bluetooth;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.ParcelUuid;
import android.os.Parcelable;
import defpackage.V0;
import defpackage.Yt;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Set;
import javax.microedition.util.ContextHolder;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class DiscoveryAgent {
    public static final int CACHED = 0;
    public static final int GIAC = 10390323;
    public static final int LIAC = 10390272;
    public static final int NOT_DISCOVERABLE = 0;
    public static final int PREKNOWN = 1;
    static BluetoothAdapter adapter = null;
    private static int maxID = 1;
    private LinkedList<Transaction> transList = new LinkedList<>();
    private HashSet<BluetoothDevice> discoveredList = new HashSet<>();

    public class Transaction extends BroadcastReceiver {
        public final int[] attrs;
        public final RemoteDevice dev;
        private int id;
        public final DiscoveryListener listener;
        public final int transID;
        public final UUID[] uuids;
        public volatile boolean stop = false;
        public volatile boolean discovering = false;
        private String serviceName = null;
        private boolean btl2cap = false;

        public Transaction(int i, int[] iArr, UUID[] uuidArr, RemoteDevice remoteDevice, DiscoveryListener discoveryListener) {
            this.transID = i;
            this.attrs = iArr;
            this.uuids = uuidArr;
            this.dev = remoteDevice;
            this.listener = discoveryListener;
        }

        private java.util.UUID byteSwappedUuid(java.util.UUID uuid) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
            byteBufferAllocate.putLong(uuid.getLeastSignificantBits()).putLong(uuid.getMostSignificantBits());
            byteBufferAllocate.rewind();
            byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
            return new java.util.UUID(byteBufferAllocate.getLong(), byteBufferAllocate.getLong());
        }

        public boolean equals(Object obj) {
            return obj != null && (obj instanceof Transaction) && ((Transaction) obj).transID == this.transID;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            UUID[] uuidArr;
            int i = 1;
            if ("android.bluetooth.device.action.UUID".equals(intent.getAction()) && ((BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE")).equals(this.dev.dev)) {
                LinkedList linkedList = new LinkedList();
                UUID uuid = new UUID(4353L);
                UUID uuid2 = new UUID(4354L);
                Parcelable[] parcelableArrayExtra = intent.getParcelableArrayExtra("android.bluetooth.device.extra.UUID");
                if (parcelableArrayExtra != null) {
                    int length = parcelableArrayExtra.length;
                    uuidArr = new UUID[length];
                    for (int i2 = 0; i2 < length; i2++) {
                        uuidArr[i2] = new UUID(((ParcelUuid) parcelableArrayExtra[i2]).getUuid());
                    }
                } else {
                    uuidArr = null;
                }
                boolean z = false;
                for (int i3 = 0; !this.stop && uuidArr != null && i3 < uuidArr.length; i3++) {
                    if (uuidArr[i3].equals(uuid)) {
                        z = true;
                    }
                    if (uuidArr[i3].equals(uuid2) && !this.btl2cap && this.serviceName == null) {
                        try {
                            BluetoothSocket bluetoothSocketCreateInsecureRfcommSocketToServiceRecord = this.dev.dev.createInsecureRfcommSocketToServiceRecord(uuid2.uuid);
                            if (!bluetoothSocketCreateInsecureRfcommSocketToServiceRecord.isConnected()) {
                                bluetoothSocketCreateInsecureRfcommSocketToServiceRecord.connect();
                            }
                            InputStream inputStream = bluetoothSocketCreateInsecureRfcommSocketToServiceRecord.getInputStream();
                            byte[] bArr = new byte[256];
                            this.btl2cap = inputStream.read() == 1;
                            inputStream.read(bArr);
                            int[] iArr = this.attrs;
                            if (iArr != null && iArr.length > 0) {
                                this.serviceName = new String(bArr).trim();
                            }
                            bluetoothSocketCreateInsecureRfcommSocketToServiceRecord.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                    int i4 = 0;
                    while (!this.stop) {
                        UUID[] uuidArr2 = this.uuids;
                        if (i4 >= uuidArr2.length) {
                            break;
                        }
                        if (uuidArr[i3].uuid.equals(uuidArr2[i4].uuid) || uuidArr[i3].uuid.equals(byteSwappedUuid(this.uuids[i4].uuid))) {
                            linkedList.add(new J2MEServiceRecord(this.dev, this.uuids[i4], false, this.btl2cap));
                        }
                        i4++;
                    }
                }
                if (this.serviceName != null) {
                    Iterator it = linkedList.iterator();
                    while (it.hasNext()) {
                        ((J2MEServiceRecord) it.next()).setServiceName(this.serviceName);
                    }
                }
                if (!linkedList.isEmpty()) {
                    this.listener.servicesDiscovered(this.transID, (J2MEServiceRecord[]) linkedList.toArray(new J2MEServiceRecord[0]));
                } else if (z) {
                    this.listener.servicesDiscovered(this.transID, new J2MEServiceRecord[]{new J2MEServiceRecord(this.dev, new UUID(4353L), true, false)});
                }
                DiscoveryListener discoveryListener = this.listener;
                int i5 = this.transID;
                if (linkedList.isEmpty() && !z) {
                    i = 4;
                } else if (this.stop) {
                    i = 2;
                }
                discoveryListener.serviceSearchCompleted(i5, i);
                ContextHolder.getAppContext().unregisterReceiver(this);
                synchronized (DiscoveryAgent.this.transList) {
                    DiscoveryAgent.this.transList.remove(this);
                }
            }
        }
    }

    public DiscoveryAgent() throws BluetoothStateException {
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        adapter = defaultAdapter;
        if (defaultAdapter == null) {
            throw new BluetoothStateException();
        }
    }

    public boolean cancelInquiry(DiscoveryListener discoveryListener) {
        if (discoveryListener == null) {
            throw new NullPointerException("DiscoveryListener is null");
        }
        boolean zCancelDiscovery = adapter.cancelDiscovery();
        discoveryListener.inquiryCompleted(5);
        return zCancelDiscovery;
    }

    public boolean cancelServiceSearch(int i) {
        synchronized (this.transList) {
            try {
                ListIterator<Transaction> listIterator = this.transList.listIterator();
                while (listIterator.hasNext()) {
                    Transaction next = listIterator.next();
                    if (next.transID == i) {
                        next.stop = true;
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    public RemoteDevice[] retrieveDevices(int i) {
        Set<BluetoothDevice> bondedDevices;
        if (i == 0) {
            bondedDevices = this.discoveredList;
        } else {
            if (i != 1) {
                throw new IllegalArgumentException();
            }
            bondedDevices = adapter.getBondedDevices();
        }
        RemoteDevice[] remoteDeviceArr = new RemoteDevice[bondedDevices.size()];
        Iterator<BluetoothDevice> it = bondedDevices.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            remoteDeviceArr[i2] = new RemoteDevice(it.next());
            i2++;
        }
        return remoteDeviceArr;
    }

    public int searchServices(int[] iArr, UUID[] uuidArr, RemoteDevice remoteDevice, DiscoveryListener discoveryListener) {
        if (uuidArr == null) {
            throw new NullPointerException("uuidSet is null");
        }
        if (uuidArr.length == 0) {
            throw new IllegalArgumentException("uuidSet is empty");
        }
        int i = 0;
        while (i < uuidArr.length) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < uuidArr.length; i3++) {
                if (uuidArr[i].equals(uuidArr[i3])) {
                    throw new IllegalArgumentException("uuidSet has duplicate values " + uuidArr[i].toString());
                }
            }
            i = i2;
        }
        if (remoteDevice == null) {
            throw new NullPointerException("RemoteDevice is null");
        }
        if (discoveryListener == null) {
            throw new NullPointerException("DiscoveryListener is null");
        }
        for (int i4 = 0; iArr != null && i4 < iArr.length; i4++) {
            int i5 = iArr[i4];
            if (i5 < 0 || i5 > 65535) {
                throw new IllegalArgumentException(V0.p("attrSet[", i4, "] not in range"));
            }
        }
        Transaction transaction = new Transaction(maxID, iArr, uuidArr, remoteDevice, discoveryListener);
        this.transList.add(transaction);
        ContextHolder.getAppContext().registerReceiver(transaction, new IntentFilter("android.bluetooth.device.action.UUID"));
        if (!adapter.isDiscovering()) {
            synchronized (this.transList) {
                try {
                    for (Transaction transaction2 : this.transList) {
                        if (!transaction2.discovering) {
                            transaction2.dev.dev.fetchUuidsWithSdp();
                            transaction2.discovering = true;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        int i6 = maxID;
        maxID = i6 + 1;
        return i6;
    }

    public String selectService(UUID uuid, int i, boolean z) {
        return null;
    }

    public boolean startInquiry(int i, final DiscoveryListener discoveryListener) {
        if (discoveryListener == null) {
            throw new NullPointerException("DiscoveryListener is null");
        }
        if (i != 10390272 && i != 10390323 && (i < 10390272 || i > 10390335)) {
            throw new IllegalArgumentException(Yt.c(i, "Invalid accessCode "));
        }
        if (adapter.isDiscovering()) {
            return false;
        }
        synchronized (this.transList) {
            try {
                if (!this.transList.isEmpty()) {
                    return false;
                }
                IntentFilter intentFilter = new IntentFilter("android.bluetooth.device.action.FOUND");
                intentFilter.addAction("android.bluetooth.adapter.action.DISCOVERY_FINISHED");
                new Thread(new Runnable() { // from class: javax.bluetooth.DiscoveryAgent.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            Thread.sleep(15000L);
                            if (DiscoveryAgent.adapter.isDiscovering()) {
                                DiscoveryAgent.adapter.cancelDiscovery();
                            }
                        } catch (InterruptedException unused) {
                        }
                    }
                }).start();
                ContextHolder.getAppContext().registerReceiver(new BroadcastReceiver() { // from class: javax.bluetooth.DiscoveryAgent.2
                    @Override // android.content.BroadcastReceiver
                    public void onReceive(Context context, Intent intent) {
                        String action = intent.getAction();
                        if ("android.bluetooth.device.action.FOUND".equals(action)) {
                            BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                            if (DiscoveryAgent.this.discoveredList.add(bluetoothDevice)) {
                                discoveryListener.deviceDiscovered(new RemoteDevice(bluetoothDevice), new DeviceClass());
                                return;
                            }
                            return;
                        }
                        if ("android.bluetooth.adapter.action.DISCOVERY_FINISHED".equals(action)) {
                            discoveryListener.inquiryCompleted(0);
                            synchronized (DiscoveryAgent.this.transList) {
                                try {
                                    if (!DiscoveryAgent.this.transList.isEmpty()) {
                                        for (Transaction transaction : DiscoveryAgent.this.transList) {
                                            if (!transaction.discovering) {
                                                transaction.dev.dev.fetchUuidsWithSdp();
                                                transaction.discovering = true;
                                            }
                                        }
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            ContextHolder.getAppContext().unregisterReceiver(this);
                        }
                    }
                }, intentFilter);
                this.discoveredList.clear();
                return adapter.startDiscovery();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
