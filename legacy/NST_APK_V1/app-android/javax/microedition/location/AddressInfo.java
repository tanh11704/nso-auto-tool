package javax.microedition.location;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class AddressInfo {
    public static final int BUILDING_FLOOR = 11;
    public static final int BUILDING_NAME = 10;
    public static final int BUILDING_ROOM = 12;
    public static final int BUILDING_ZONE = 13;
    public static final int CITY = 4;
    public static final int COUNTRY = 7;
    public static final int COUNTRY_CODE = 8;
    public static final int COUNTY = 5;
    public static final int CROSSING1 = 14;
    public static final int CROSSING2 = 15;
    public static final int DISTRICT = 9;
    public static final int EXTENSION = 1;
    private static final int MAX_FIELD_SIZE = 255;
    static final int NUM_FIELDS = 17;
    public static final int PHONE_NUMBER = 17;
    public static final int POSTAL_CODE = 3;
    public static final int STATE = 6;
    public static final int STREET = 2;
    public static final int URL = 16;
    String[] addressFields;

    public AddressInfo() {
        this.addressFields = new String[17];
    }

    public String getField(int i) {
        if (i < 1 || i > 17) {
            throw new IllegalArgumentException();
        }
        return this.addressFields[i - 1];
    }

    public void setField(int i, String str) {
        if (i < 1 || i > 17) {
            throw new IllegalArgumentException();
        }
        if (str == null || str.length() <= 255) {
            this.addressFields[i - 1] = str;
        } else {
            this.addressFields[i - 1] = str.substring(0, 255);
        }
    }

    public AddressInfo clone() {
        return new AddressInfo(this);
    }

    public AddressInfo(AddressInfo addressInfo) {
        this.addressFields = new String[17];
        for (int i = 0; i < 17; i++) {
            this.addressFields[i] = addressInfo.addressFields[i];
        }
    }
}
