package javax.microedition.media;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import javax.microedition.m3g.Texture2D;
import javax.microedition.media.tone.MidiToneConstants;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class MMFConverter {
    static final byte FORMAT_TYPE_HANDY_PHONE = 0;
    static final byte FORMAT_TYPE_MOBILE_STANDARD_COMPRESS = 1;
    static final byte FORMAT_TYPE_MOBILE_STANDARD_NO_COMPRESS = 2;
    int timeBaseD;
    int timeBaseG;

    public class EOSMessage extends TrackEvent {
        public EOSMessage(int i) {
            super(i);
        }

        @Override // javax.microedition.media.MMFConverter.TrackEvent
        public void output(DataOutputStream dataOutputStream, int i) throws IOException {
            MMFConverter.this.writeVariableLengthValue(this.timestamp - i, dataOutputStream);
            dataOutputStream.write(new byte[]{-1, 47, 0});
            System.out.println(String.format("timestamp: %d, EOS", Integer.valueOf(this.timestamp)));
        }
    }

    public static class NOPMessage extends TrackEvent {
        public NOPMessage(int i) {
            super(i);
        }

        @Override // javax.microedition.media.MMFConverter.TrackEvent
        public void output(DataOutputStream dataOutputStream, int i) {
            System.out.println(String.format("timestamp: %d, NOP", Integer.valueOf(this.timestamp)));
        }
    }

    public class NoteMessage extends TrackEvent {
        int channel;
        int gateTime;
        int keyVelocity;
        int noteNumber;
        boolean noteOn;

        public NoteMessage(int i, boolean z, int i2, int i3, int i4, int i5) {
            super(i);
            this.channel = i2;
            this.noteOn = z;
            this.noteNumber = i3;
            this.keyVelocity = i4;
            this.gateTime = i5;
        }

        @Override // javax.microedition.media.MMFConverter.TrackEvent
        public void output(DataOutputStream dataOutputStream, int i) throws IOException {
            MMFConverter.this.writeVariableLengthValue(this.timestamp - i, dataOutputStream);
            if (this.noteOn) {
                dataOutputStream.writeByte((this.channel | Texture2D.WRAP_CLAMP) & 159);
            } else {
                dataOutputStream.writeByte((this.channel | Texture2D.WRAP_CLAMP) & 143);
            }
            dataOutputStream.writeByte(this.noteNumber);
            dataOutputStream.writeByte(this.keyVelocity);
        }
    }

    public class ProgramChange extends TrackEvent {
        int channel;
        int programNumber;

        public ProgramChange(int i, int i2, int i3) {
            super(i);
            this.channel = i2;
            this.programNumber = i3;
        }

        @Override // javax.microedition.media.MMFConverter.TrackEvent
        public void output(DataOutputStream dataOutputStream, int i) throws IOException {
            MMFConverter.this.writeVariableLengthValue(this.timestamp - i, dataOutputStream);
            dataOutputStream.writeByte((this.channel | (-16)) & 207);
            dataOutputStream.writeByte(this.programNumber);
        }
    }

    public static abstract class TrackEvent {
        int timestamp;

        public TrackEvent(int i) {
            this.timestamp = i;
        }

        public int getTimestamp() {
            return this.timestamp;
        }

        public abstract void output(DataOutputStream dataOutputStream, int i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$parseMTR$0(TrackEvent trackEvent, TrackEvent trackEvent2) {
        return trackEvent.getTimestamp() - trackEvent2.getTimestamp();
    }

    public int convertTimebase(byte b) {
        if (b == 1) {
            return 2;
        }
        if (b == 2) {
            return 4;
        }
        if (b == 3) {
            return 5;
        }
        switch (b) {
            case 16:
                return 10;
            case 17:
                return 20;
            case 18:
                return 40;
            case 19:
                return 50;
            default:
                return 1;
        }
    }

    public byte[] convertToMDI(byte[] bArr) throws Exception {
        byte[] bArr2 = new byte[4];
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
                try {
                    dataInputStream.read(bArr2, 0, 4);
                    if (!Arrays.equals(bArr2, "MMMD".getBytes())) {
                        throw new Exception("Signature is not match MMMD: " + Arrays.toString(bArr2));
                    }
                    dataInputStream.readInt();
                    dataInputStream.read(bArr2, 0, 4);
                    if (!Arrays.equals(bArr2, "CNTI".getBytes())) {
                        throw new Exception("Signature is not match CNTI: " + Arrays.toString(bArr2));
                    }
                    int i = dataInputStream.readInt();
                    dataInputStream.read(new byte[i], 0, i);
                    dataInputStream.read(bArr2, 0, 4);
                    if (!Arrays.equals(bArr2, "OPDA".getBytes())) {
                        throw new Exception("Signature is not match OPDA: " + Arrays.toString(bArr2));
                    }
                    int i2 = dataInputStream.readInt();
                    dataInputStream.read(new byte[i2], 0, i2);
                    dataInputStream.read(bArr2, 0, 4);
                    if (!Arrays.equals(Arrays.copyOf(bArr2, 3), "MTR".getBytes())) {
                        throw new Exception("Signature is not match MTR: ".concat(new String(bArr2)));
                    }
                    int i3 = dataInputStream.readInt();
                    byte[] bArr3 = new byte[i3];
                    if (dataInputStream.read(bArr3, 0, i3) != i3) {
                        throw new Exception("blockSize does not match");
                    }
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                        try {
                            parseMTR(bArr3, dataOutputStream);
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            dataOutputStream.close();
                            byteArrayOutputStream.close();
                            dataInputStream.close();
                            byteArrayInputStream.close();
                            return byteArray;
                        } catch (Throwable th) {
                            try {
                                dataOutputStream.close();
                            } catch (Throwable th2) {
                                try {
                                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                                } catch (Exception unused) {
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (Throwable th4) {
                            try {
                                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th3, th4);
                            } catch (Exception unused2) {
                            }
                        }
                        throw th3;
                    }
                } catch (Throwable th5) {
                    try {
                        dataInputStream.close();
                    } catch (Throwable th6) {
                        try {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th5, th6);
                        } catch (Exception unused3) {
                        }
                    }
                    throw th5;
                }
            } catch (Throwable th7) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th8) {
                    try {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th7, th8);
                    } catch (Exception unused4) {
                    }
                }
                throw th7;
            }
        } catch (IOException e) {
            e.printStackTrace();
            throw new Exception("track is not found");
        }
    }

    public void parseMTR(byte[] bArr, DataOutputStream dataOutputStream) {
        int i = 2;
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
                try {
                    byte b = dataInputStream.readByte();
                    dataInputStream.readByte();
                    this.timeBaseD = convertTimebase(dataInputStream.readByte());
                    this.timeBaseG = convertTimebase(dataInputStream.readByte());
                    if (b == 1 || b == 2) {
                        dataInputStream.read(new byte[16], 0, 16);
                    } else {
                        dataInputStream.read(new byte[2], 0, 2);
                    }
                    byte[] bArr2 = new byte[4];
                    while (dataInputStream.read(bArr2, 0, 4) == 4) {
                        if (Arrays.equals(bArr2, "Mtsq".getBytes())) {
                            int i2 = dataInputStream.readInt();
                            byte[] bArr3 = new byte[i2];
                            if (dataInputStream.read(bArr3, 0, i2) != i2) {
                                throw new Exception("chunkSize is not match: " + i2);
                            }
                            ArrayList<TrackEvent> sequenceDataChunk = parseSequenceDataChunk(bArr3);
                            dataOutputStream.write("MThd".getBytes());
                            dataOutputStream.writeInt(6);
                            byte[] bArr4 = new byte[i];
                            // fill-array-data instruction
                            bArr4[0] = 0;
                            bArr4[1] = 1;
                            dataOutputStream.write(bArr4);
                            byte[] bArr5 = new byte[i];
                            // fill-array-data instruction
                            bArr5[0] = 0;
                            bArr5[1] = 1;
                            dataOutputStream.write(bArr5);
                            byte[] bArr6 = new byte[i];
                            // fill-array-data instruction
                            bArr6[0] = 1;
                            bArr6[1] = -32;
                            dataOutputStream.write(bArr6);
                            dataOutputStream.write("MTrk".getBytes());
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            try {
                                DataOutputStream dataOutputStream2 = new DataOutputStream(byteArrayOutputStream);
                                try {
                                    int i3 = this.timeBaseD * 480000;
                                    dataOutputStream2.write(new byte[]{0, -1, 81, 3});
                                    dataOutputStream2.writeByte(i3 >>> 16);
                                    dataOutputStream2.writeByte(i3 >>> 8);
                                    dataOutputStream2.writeByte(i3);
                                    Collections.sort(sequenceDataChunk, new Comparator() { // from class: javax.microedition.media.a
                                        @Override // java.util.Comparator
                                        public final int compare(Object obj, Object obj2) {
                                            return MMFConverter.lambda$parseMTR$0((MMFConverter.TrackEvent) obj, (MMFConverter.TrackEvent) obj2);
                                        }
                                    });
                                    int timestamp = 0;
                                    for (TrackEvent trackEvent : sequenceDataChunk) {
                                        trackEvent.output(dataOutputStream2, timestamp);
                                        timestamp = trackEvent.getTimestamp();
                                    }
                                    dataOutputStream.writeInt(dataOutputStream2.size());
                                    dataOutputStream.write(byteArrayOutputStream.toByteArray());
                                    dataOutputStream2.close();
                                    byteArrayOutputStream.close();
                                } catch (Throwable th) {
                                    try {
                                        dataOutputStream2.close();
                                        throw th;
                                    } catch (Throwable th2) {
                                        try {
                                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                                            throw th;
                                        } catch (Exception unused) {
                                            throw th;
                                        }
                                    }
                                }
                            } catch (Throwable th3) {
                                try {
                                    byteArrayOutputStream.close();
                                    throw th3;
                                } catch (Throwable th4) {
                                    try {
                                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th3, th4);
                                        throw th3;
                                    } catch (Exception unused2) {
                                        throw th3;
                                    }
                                }
                            }
                        } else if (Arrays.equals(bArr2, "MspI".getBytes())) {
                            int i4 = dataInputStream.readInt();
                            if (dataInputStream.read(new byte[i4], 0, i4) != i4) {
                                throw new Exception("chunkSize is not match: " + i4);
                            }
                        } else if (Arrays.equals(bArr2, "Mtsu".getBytes())) {
                            int i5 = dataInputStream.readInt();
                            if (dataInputStream.read(new byte[i5], 0, i5) != i5) {
                                throw new Exception("chunkSize is not match: " + i5);
                            }
                        } else {
                            continue;
                        }
                        i = 2;
                    }
                    dataInputStream.close();
                    byteArrayInputStream.close();
                } catch (Throwable th5) {
                    try {
                        dataInputStream.close();
                        throw th5;
                    } catch (Throwable th6) {
                        try {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th5, th6);
                            throw th5;
                        } catch (Exception unused3) {
                            throw th5;
                        }
                    }
                }
            } catch (Throwable th7) {
                try {
                    byteArrayInputStream.close();
                    throw th7;
                } catch (Throwable th8) {
                    try {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th7, th8);
                        throw th7;
                    } catch (Exception unused4) {
                        throw th7;
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:130:0x0051 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x00dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x010b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x00c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x00bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x006d  */
    /* JADX WARN: Code duplicated, block: B:23:0x0071 A[Catch: all -> 0x003a, TryCatch #11 {all -> 0x003a, blocks: (B:12:0x0032, B:19:0x0051, B:20:0x006c, B:23:0x0071, B:25:0x007d, B:28:0x008e, B:29:0x0095, B:32:0x0099, B:34:0x009f, B:37:0x00ac, B:39:0x00b2, B:40:0x00bb, B:41:0x00c0, B:42:0x00c1, B:43:0x00c6, B:44:0x00c7, B:45:0x00dc, B:46:0x00e1, B:47:0x00e2, B:48:0x00f3, B:49:0x010b, B:50:0x0110), top: B:126:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0096  */
    /* JADX WARN: Code duplicated, block: B:32:0x0099 A[Catch: all -> 0x003a, TryCatch #11 {all -> 0x003a, blocks: (B:12:0x0032, B:19:0x0051, B:20:0x006c, B:23:0x0071, B:25:0x007d, B:28:0x008e, B:29:0x0095, B:32:0x0099, B:34:0x009f, B:37:0x00ac, B:39:0x00b2, B:40:0x00bb, B:41:0x00c0, B:42:0x00c1, B:43:0x00c6, B:44:0x00c7, B:45:0x00dc, B:46:0x00e1, B:47:0x00e2, B:48:0x00f3, B:49:0x010b, B:50:0x0110), top: B:126:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x009f A[Catch: all -> 0x003a, TryCatch #11 {all -> 0x003a, blocks: (B:12:0x0032, B:19:0x0051, B:20:0x006c, B:23:0x0071, B:25:0x007d, B:28:0x008e, B:29:0x0095, B:32:0x0099, B:34:0x009f, B:37:0x00ac, B:39:0x00b2, B:40:0x00bb, B:41:0x00c0, B:42:0x00c1, B:43:0x00c6, B:44:0x00c7, B:45:0x00dc, B:46:0x00e1, B:47:0x00e2, B:48:0x00f3, B:49:0x010b, B:50:0x0110), top: B:126:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ac A[Catch: all -> 0x003a, TryCatch #11 {all -> 0x003a, blocks: (B:12:0x0032, B:19:0x0051, B:20:0x006c, B:23:0x0071, B:25:0x007d, B:28:0x008e, B:29:0x0095, B:32:0x0099, B:34:0x009f, B:37:0x00ac, B:39:0x00b2, B:40:0x00bb, B:41:0x00c0, B:42:0x00c1, B:43:0x00c6, B:44:0x00c7, B:45:0x00dc, B:46:0x00e1, B:47:0x00e2, B:48:0x00f3, B:49:0x010b, B:50:0x0110), top: B:126:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00b2 A[Catch: all -> 0x003a, TryCatch #11 {all -> 0x003a, blocks: (B:12:0x0032, B:19:0x0051, B:20:0x006c, B:23:0x0071, B:25:0x007d, B:28:0x008e, B:29:0x0095, B:32:0x0099, B:34:0x009f, B:37:0x00ac, B:39:0x00b2, B:40:0x00bb, B:41:0x00c0, B:42:0x00c1, B:43:0x00c6, B:44:0x00c7, B:45:0x00dc, B:46:0x00e1, B:47:0x00e2, B:48:0x00f3, B:49:0x010b, B:50:0x0110), top: B:126:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c7 A[Catch: all -> 0x003a, TryCatch #11 {all -> 0x003a, blocks: (B:12:0x0032, B:19:0x0051, B:20:0x006c, B:23:0x0071, B:25:0x007d, B:28:0x008e, B:29:0x0095, B:32:0x0099, B:34:0x009f, B:37:0x00ac, B:39:0x00b2, B:40:0x00bb, B:41:0x00c0, B:42:0x00c1, B:43:0x00c6, B:44:0x00c7, B:45:0x00dc, B:46:0x00e1, B:47:0x00e2, B:48:0x00f3, B:49:0x010b, B:50:0x0110), top: B:126:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00e2 A[Catch: all -> 0x003a, TryCatch #11 {all -> 0x003a, blocks: (B:12:0x0032, B:19:0x0051, B:20:0x006c, B:23:0x0071, B:25:0x007d, B:28:0x008e, B:29:0x0095, B:32:0x0099, B:34:0x009f, B:37:0x00ac, B:39:0x00b2, B:40:0x00bb, B:41:0x00c0, B:42:0x00c1, B:43:0x00c6, B:44:0x00c7, B:45:0x00dc, B:46:0x00e1, B:47:0x00e2, B:48:0x00f3, B:49:0x010b, B:50:0x0110), top: B:126:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00f3 A[Catch: all -> 0x003a, TryCatch #11 {all -> 0x003a, blocks: (B:12:0x0032, B:19:0x0051, B:20:0x006c, B:23:0x0071, B:25:0x007d, B:28:0x008e, B:29:0x0095, B:32:0x0099, B:34:0x009f, B:37:0x00ac, B:39:0x00b2, B:40:0x00bb, B:41:0x00c0, B:42:0x00c1, B:43:0x00c6, B:44:0x00c7, B:45:0x00dc, B:46:0x00e1, B:47:0x00e2, B:48:0x00f3, B:49:0x010b, B:50:0x0110), top: B:126:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0111  */
    /* JADX WARN: Code duplicated, block: B:60:0x0174 A[Catch: all -> 0x0168, TRY_LEAVE, TryCatch #4 {all -> 0x0168, blocks: (B:54:0x0149, B:60:0x0174), top: B:112:0x0149 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0196  */
    public ArrayList<TrackEvent> parseSequenceDataChunk(byte[] bArr) throws Throwable {
        Throwable th;
        DataInputStream dataInputStream;
        Throwable th2;
        byte b;
        int i;
        int i2;
        int i3;
        DataInputStream dataInputStream2;
        int i4;
        Integer num;
        DataInputStream dataInputStream3;
        byte b2;
        int variableLengthValue;
        byte[] bArr2;
        byte b3 = MidiToneConstants.MIDI_NOTE_OFF;
        ArrayList<TrackEvent> arrayList = new ArrayList<>();
        HashMap map = new HashMap();
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                try {
                    DataInputStream dataInputStream4 = new DataInputStream(byteArrayInputStream);
                    try {
                        byte[] bArr3 = new byte[1];
                        int i5 = 0;
                        for (int i6 = 0; dataInputStream4.read(bArr3, i6, 1) == 1; i6 = 0) {
                            byte b4 = bArr3[i6];
                            int i7 = b4 & 127;
                            if ((b4 & b3) == b3) {
                                try {
                                    i7 = (dataInputStream4.readByte() & 127) + (i7 << 7);
                                    b = dataInputStream4.readByte();
                                    i = i5 + i7;
                                    i2 = (b & 255) >>> 4;
                                    switch (i2) {
                                        case 8:
                                            i3 = i;
                                            dataInputStream2 = dataInputStream4;
                                            i4 = b & 15;
                                            int i8 = dataInputStream2.readByte() & 127;
                                            try {
                                                int variableLengthValue2 = readVariableLengthValue(dataInputStream2);
                                                num = (Integer) map.get(Integer.valueOf(i4));
                                                if (num == null) {
                                                    try {
                                                        num = 64;
                                                        map.put(Integer.valueOf(i4), num);
                                                    } catch (Throwable th3) {
                                                        th2 = th3;
                                                        dataInputStream = dataInputStream2;
                                                    }
                                                }
                                                dataInputStream = dataInputStream2;
                                                try {
                                                    arrayList.add(new NoteMessage(i3, true, i4, i8, num.intValue(), variableLengthValue2));
                                                    arrayList.add(new NoteMessage(i3 + variableLengthValue2, false, i4, i8, 0, variableLengthValue2));
                                                    byteArrayInputStream = byteArrayInputStream;
                                                    dataInputStream4 = dataInputStream;
                                                    i5 = i3;
                                                    bArr3 = bArr3;
                                                    b3 = MidiToneConstants.MIDI_NOTE_OFF;
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    th2 = th;
                                                    dataInputStream.close();
                                                    throw th2;
                                                }
                                            } catch (Throwable th5) {
                                                th = th5;
                                                dataInputStream = dataInputStream2;
                                            }
                                            break;
                                        case 9:
                                            int i9 = b & 15;
                                            try {
                                                int i10 = dataInputStream4.readByte() & 127;
                                                int i11 = dataInputStream4.readByte() & 127;
                                                int variableLengthValue3 = readVariableLengthValue(dataInputStream4);
                                                map.put(Integer.valueOf(i9), Integer.valueOf(i11));
                                                i3 = i;
                                                dataInputStream3 = dataInputStream4;
                                                try {
                                                    arrayList.add(new NoteMessage(i, true, i9, i10, i11, variableLengthValue3));
                                                    arrayList.add(new NoteMessage(i3 + variableLengthValue3, false, i9, i10, 0, variableLengthValue3));
                                                    dataInputStream = dataInputStream3;
                                                    byteArrayInputStream = byteArrayInputStream;
                                                    dataInputStream4 = dataInputStream;
                                                    i5 = i3;
                                                    bArr3 = bArr3;
                                                    b3 = MidiToneConstants.MIDI_NOTE_OFF;
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                    dataInputStream = dataInputStream3;
                                                    th2 = th;
                                                    dataInputStream.close();
                                                    throw th2;
                                                }
                                            } catch (Throwable th7) {
                                                th = th7;
                                                dataInputStream3 = dataInputStream4;
                                            }
                                            break;
                                        case 10:
                                            throw new Exception("Not Implemented");
                                        case 11:
                                            arrayList.add(new ControlChange(i, b & 15, dataInputStream4.readByte() & 127, dataInputStream4.readByte() & 127));
                                            i3 = i;
                                            dataInputStream = dataInputStream4;
                                            byteArrayInputStream = byteArrayInputStream;
                                            dataInputStream4 = dataInputStream;
                                            i5 = i3;
                                            bArr3 = bArr3;
                                            b3 = MidiToneConstants.MIDI_NOTE_OFF;
                                            break;
                                        case 12:
                                            arrayList.add(new ProgramChange(i, b & 15, dataInputStream4.readByte() & 127));
                                            i3 = i;
                                            dataInputStream = dataInputStream4;
                                            byteArrayInputStream = byteArrayInputStream;
                                            dataInputStream4 = dataInputStream;
                                            i5 = i3;
                                            bArr3 = bArr3;
                                            b3 = MidiToneConstants.MIDI_NOTE_OFF;
                                            break;
                                        case 13:
                                            throw new Exception("Not Implemented");
                                        case 14:
                                            arrayList.add(new PitchBend(i, dataInputStream4.readByte() & 127, dataInputStream4.readByte() & 127));
                                            i3 = i;
                                            dataInputStream = dataInputStream4;
                                            byteArrayInputStream = byteArrayInputStream;
                                            dataInputStream4 = dataInputStream;
                                            i5 = i3;
                                            bArr3 = bArr3;
                                            b3 = MidiToneConstants.MIDI_NOTE_OFF;
                                            break;
                                        case 15:
                                            if (b == -16) {
                                                variableLengthValue = readVariableLengthValue(dataInputStream4);
                                                bArr2 = new byte[variableLengthValue];
                                                if (dataInputStream4.read(bArr2, i6, variableLengthValue) == variableLengthValue || bArr2[variableLengthValue - 1] != -9) {
                                                    throw new Exception("Malformed");
                                                }
                                            } else if (b == -1) {
                                                b2 = dataInputStream4.readByte();
                                                if (b2 == 0) {
                                                    arrayList.add(new NOPMessage(i));
                                                } else {
                                                    if (47 == b2) {
                                                        throw new Exception("Not Implemented");
                                                    }
                                                    if (dataInputStream4.readByte() == 0) {
                                                        throw new Exception("Not Implemented");
                                                    }
                                                    arrayList.add(new EOSMessage(i));
                                                }
                                            }
                                            i3 = i;
                                            dataInputStream = dataInputStream4;
                                            byteArrayInputStream = byteArrayInputStream;
                                            dataInputStream4 = dataInputStream;
                                            i5 = i3;
                                            bArr3 = bArr3;
                                            b3 = MidiToneConstants.MIDI_NOTE_OFF;
                                            break;
                                        default:
                                            throw new Exception("Not Implemented: " + toHex((byte) i2));
                                    }
                                } catch (Throwable th8) {
                                    th2 = th8;
                                    dataInputStream = dataInputStream4;
                                }
                            } else {
                                b = dataInputStream4.readByte();
                                i = i5 + i7;
                                i2 = (b & 255) >>> 4;
                                switch (i2) {
                                    case 8:
                                        i3 = i;
                                        dataInputStream2 = dataInputStream4;
                                        i4 = b & 15;
                                        int i12 = dataInputStream2.readByte() & 127;
                                        int variableLengthValue4 = readVariableLengthValue(dataInputStream2);
                                        num = (Integer) map.get(Integer.valueOf(i4));
                                        if (num == null) {
                                            num = 64;
                                            map.put(Integer.valueOf(i4), num);
                                        }
                                        dataInputStream = dataInputStream2;
                                        arrayList.add(new NoteMessage(i3, true, i4, i12, num.intValue(), variableLengthValue4));
                                        arrayList.add(new NoteMessage(i3 + variableLengthValue4, false, i4, i12, 0, variableLengthValue4));
                                        byteArrayInputStream = byteArrayInputStream;
                                        dataInputStream4 = dataInputStream;
                                        i5 = i3;
                                        bArr3 = bArr3;
                                        b3 = MidiToneConstants.MIDI_NOTE_OFF;
                                        break;
                                    case 9:
                                        int i13 = b & 15;
                                        int i14 = dataInputStream4.readByte() & 127;
                                        int i15 = dataInputStream4.readByte() & 127;
                                        int variableLengthValue5 = readVariableLengthValue(dataInputStream4);
                                        map.put(Integer.valueOf(i13), Integer.valueOf(i15));
                                        i3 = i;
                                        dataInputStream3 = dataInputStream4;
                                        arrayList.add(new NoteMessage(i, true, i13, i14, i15, variableLengthValue5));
                                        arrayList.add(new NoteMessage(i3 + variableLengthValue5, false, i13, i14, 0, variableLengthValue5));
                                        dataInputStream = dataInputStream3;
                                        byteArrayInputStream = byteArrayInputStream;
                                        dataInputStream4 = dataInputStream;
                                        i5 = i3;
                                        bArr3 = bArr3;
                                        b3 = MidiToneConstants.MIDI_NOTE_OFF;
                                        break;
                                    case 10:
                                        throw new Exception("Not Implemented");
                                    case 11:
                                        arrayList.add(new ControlChange(i, b & 15, dataInputStream4.readByte() & 127, dataInputStream4.readByte() & 127));
                                        i3 = i;
                                        dataInputStream = dataInputStream4;
                                        byteArrayInputStream = byteArrayInputStream;
                                        dataInputStream4 = dataInputStream;
                                        i5 = i3;
                                        bArr3 = bArr3;
                                        b3 = MidiToneConstants.MIDI_NOTE_OFF;
                                        break;
                                    case 12:
                                        arrayList.add(new ProgramChange(i, b & 15, dataInputStream4.readByte() & 127));
                                        i3 = i;
                                        dataInputStream = dataInputStream4;
                                        byteArrayInputStream = byteArrayInputStream;
                                        dataInputStream4 = dataInputStream;
                                        i5 = i3;
                                        bArr3 = bArr3;
                                        b3 = MidiToneConstants.MIDI_NOTE_OFF;
                                        break;
                                    case 13:
                                        throw new Exception("Not Implemented");
                                    case 14:
                                        arrayList.add(new PitchBend(i, dataInputStream4.readByte() & 127, dataInputStream4.readByte() & 127));
                                        i3 = i;
                                        dataInputStream = dataInputStream4;
                                        byteArrayInputStream = byteArrayInputStream;
                                        dataInputStream4 = dataInputStream;
                                        i5 = i3;
                                        bArr3 = bArr3;
                                        b3 = MidiToneConstants.MIDI_NOTE_OFF;
                                        break;
                                    case 15:
                                        if (b == -16) {
                                            variableLengthValue = readVariableLengthValue(dataInputStream4);
                                            bArr2 = new byte[variableLengthValue];
                                            if (dataInputStream4.read(bArr2, i6, variableLengthValue) == variableLengthValue) {
                                            }
                                            throw new Exception("Malformed");
                                        }
                                        if (b == -1) {
                                            b2 = dataInputStream4.readByte();
                                            if (b2 == 0) {
                                                arrayList.add(new NOPMessage(i));
                                            } else {
                                                if (47 == b2) {
                                                    throw new Exception("Not Implemented");
                                                }
                                                if (dataInputStream4.readByte() == 0) {
                                                    throw new Exception("Not Implemented");
                                                }
                                                arrayList.add(new EOSMessage(i));
                                            }
                                        }
                                        i3 = i;
                                        dataInputStream = dataInputStream4;
                                        byteArrayInputStream = byteArrayInputStream;
                                        dataInputStream4 = dataInputStream;
                                        i5 = i3;
                                        bArr3 = bArr3;
                                        b3 = MidiToneConstants.MIDI_NOTE_OFF;
                                        break;
                                    default:
                                        throw new Exception("Not Implemented: " + toHex((byte) i2));
                                }
                            }
                            try {
                                dataInputStream.close();
                                throw th2;
                            } catch (Throwable th9) {
                                try {
                                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th9);
                                    throw th2;
                                } catch (Exception unused) {
                                    throw th2;
                                }
                            }
                        }
                        ByteArrayInputStream byteArrayInputStream2 = byteArrayInputStream;
                        dataInputStream4.close();
                        byteArrayInputStream2.close();
                        return arrayList;
                    } catch (Throwable th10) {
                        th = th10;
                        dataInputStream = dataInputStream4;
                    }
                } catch (Throwable th11) {
                    th = th11;
                    th = th;
                    try {
                        byteArrayInputStream.close();
                        throw th;
                    } catch (Throwable th12) {
                        try {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th12);
                            throw th;
                        } catch (Exception unused2) {
                            throw th;
                        }
                    }
                }
            } catch (Throwable th13) {
                th = th13;
                th = th;
                byteArrayInputStream.close();
                throw th;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public int readVariableLengthValue(DataInputStream dataInputStream) throws IOException {
        boolean z = true;
        int i = 0;
        while (z) {
            byte b = dataInputStream.readByte();
            i = (i << 7) + (b & 127);
            z = (b & MidiToneConstants.MIDI_NOTE_OFF) == -128;
        }
        return i;
    }

    public String toHex(byte b) {
        char[] charArray = "0123456789ABCDEF".toCharArray();
        return ("0x" + charArray[(b & 255) >>> 4]) + charArray[b & 15];
    }

    public void writeVariableLengthValue(int i, DataOutputStream dataOutputStream) throws IOException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Byte.valueOf((byte) (i & 127)));
        while (true) {
            i >>>= 7;
            if (i <= 0) {
                break;
            } else {
                arrayList.add(Byte.valueOf((byte) ((i & 127) | (-128))));
            }
        }
        Collections.reverse(arrayList);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            dataOutputStream.writeByte(((Byte) it.next()).byteValue());
        }
    }

    public static class ControlChange extends TrackEvent {
        int channel;
        int controlNumber;
        int controlValue;

        public ControlChange(int i, int i2, int i3, int i4) {
            super(i);
            this.channel = i2;
            this.controlNumber = i3;
            this.controlValue = i4;
        }

        @Override // javax.microedition.media.MMFConverter.TrackEvent
        public void output(DataOutputStream dataOutputStream, int i) {
        }
    }

    public static class PitchBend extends TrackEvent {
        int channel;
        int pitchBendChangeLSB;
        int pitchBendChangeMSB;

        public PitchBend(int i, int i2, int i3) {
            super(0);
            this.channel = i;
            this.pitchBendChangeLSB = i2;
            this.pitchBendChangeMSB = i3;
        }

        @Override // javax.microedition.media.MMFConverter.TrackEvent
        public void output(DataOutputStream dataOutputStream, int i) {
        }
    }
}
