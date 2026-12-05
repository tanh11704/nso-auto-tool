package javax.bluetooth;

import java.util.Arrays;
import java.util.Vector;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class DataElement {
    public static final int BOOL = 40;
    public static final int DATALT = 56;
    public static final int DATSEQ = 48;
    public static final int INT_1 = 16;
    public static final int INT_16 = 20;
    public static final int INT_2 = 17;
    public static final int INT_4 = 18;
    public static final int INT_8 = 19;
    public static final int NULL = 0;
    public static final int STRING = 32;
    public static final int URL = 64;
    public static final int UUID = 24;
    public static final int U_INT_1 = 8;
    public static final int U_INT_16 = 12;
    public static final int U_INT_2 = 9;
    public static final int U_INT_4 = 10;
    public static final int U_INT_8 = 11;
    private Object value;
    private int valueType;

    public DataElement(int i) {
        if (i == 0) {
            this.value = null;
        } else {
            if (i != 48 && i != 56) {
                throw new IllegalArgumentException();
            }
            this.value = new Vector();
        }
        this.valueType = i;
    }

    public void addElement(DataElement dataElement) {
        dataElement.getClass();
        int i = this.valueType;
        if (i != 48 && i != 56) {
            throw new ClassCastException();
        }
        ((Vector) this.value).addElement(dataElement);
    }

    public boolean getBoolean() {
        if (this.valueType == 40) {
            return ((Boolean) this.value).booleanValue();
        }
        throw new ClassCastException();
    }

    public int getDataType() {
        return this.valueType;
    }

    public long getLong() {
        int i = this.valueType;
        switch (i) {
            case 8:
            case 9:
            case 10:
                break;
            default:
                switch (i) {
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                        break;
                    default:
                        throw new ClassCastException();
                }
                break;
        }
        return ((Long) this.value).longValue();
    }

    public int getSize() {
        int i = this.valueType;
        if (i == 48 || i == 56) {
            return ((Vector) this.value).size();
        }
        throw new ClassCastException();
    }

    public Object getValue() {
        int i = this.valueType;
        if (i == 11 || i == 12 || i == 20) {
            Object obj = this.value;
            return Arrays.copyOf((byte[]) obj, ((byte[]) obj).length);
        }
        if (i == 24) {
            return new UUID(this.value.toString(), false);
        }
        if (i != 32) {
            if (i == 48 || i == 56) {
                return ((Vector) this.value).elements();
            }
            if (i != 64) {
                throw new ClassCastException();
            }
        }
        return this.value;
    }

    public void insertElementAt(DataElement dataElement, int i) {
        dataElement.getClass();
        int i2 = this.valueType;
        if (i2 != 48 && i2 != 56) {
            throw new ClassCastException();
        }
        if (i < 0 || i > ((Vector) this.value).size()) {
            throw new IndexOutOfBoundsException();
        }
        ((Vector) this.value).insertElementAt(dataElement, i);
    }

    public boolean removeElement(DataElement dataElement) {
        dataElement.getClass();
        int i = this.valueType;
        if (i == 48 || i == 56) {
            return ((Vector) this.value).removeElement(dataElement);
        }
        throw new ClassCastException();
    }

    public DataElement(boolean z) {
        this.value = z ? Boolean.TRUE : Boolean.FALSE;
        this.valueType = 40;
    }

    public DataElement(int i, long j) {
        switch (i) {
            case 8:
                if (j < 0 || j > 255) {
                    throw new IllegalArgumentException(j + " not U_INT_1");
                }
                break;
            case 9:
                if (j < 0 || j > 65535) {
                    throw new IllegalArgumentException(j + " not U_INT_2");
                }
                break;
            case 10:
                if (j < 0 || j > 4294967295L) {
                    throw new IllegalArgumentException(j + " not U_INT_4");
                }
                break;
            default:
                switch (i) {
                    case 16:
                        if (j < -128 || j > 127) {
                            throw new IllegalArgumentException(j + " not INT_1");
                        }
                        break;
                    case 17:
                        if (j < -32768 || j > 32767) {
                            throw new IllegalArgumentException(j + " not INT_2");
                        }
                        break;
                    case 18:
                        if (j < -2147483648L || j > 2147483647L) {
                            throw new IllegalArgumentException(j + " not INT_4");
                        }
                        break;
                    case 19:
                        break;
                    default:
                        throw new IllegalArgumentException();
                }
                break;
        }
        this.value = new Long(j);
        this.valueType = i;
    }

    public DataElement(int i, Object obj) {
        if (obj != null) {
            if (i != 11) {
                if (i == 12 || i == 20) {
                    if (!(obj instanceof byte[]) || ((byte[]) obj).length != 16) {
                        throw new IllegalArgumentException();
                    }
                } else if (i != 24) {
                    if (i != 32 && i != 64) {
                        throw new IllegalArgumentException();
                    }
                    if (!(obj instanceof String)) {
                        throw new IllegalArgumentException();
                    }
                } else if (!(obj instanceof UUID)) {
                    throw new IllegalArgumentException();
                }
            } else if (!(obj instanceof byte[]) || ((byte[]) obj).length != 8) {
                throw new IllegalArgumentException();
            }
            this.value = obj;
            this.valueType = i;
            return;
        }
        throw new IllegalArgumentException();
    }
}
