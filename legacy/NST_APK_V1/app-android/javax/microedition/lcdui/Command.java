package javax.microedition.lcdui;

import android.text.TextUtils;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Command implements Comparable<Command> {
    public static final int BACK = 2;
    public static final int CANCEL = 3;
    public static final int EXIT = 7;
    public static final int HELP = 5;
    public static final int ITEM = 8;
    public static final int OK = 4;
    public static final int SCREEN = 1;
    public static final int STOP = 6;
    private final int commandType;
    private final String longLabel;
    private final int priority;
    private final String shortLabel;

    public Command(String str, int i, int i2) {
        this(str, null, i, i2);
    }

    public String getAndroidLabel() {
        if (this.shortLabel.length() > 0) {
            return this.shortLabel;
        }
        switch (this.commandType) {
            case 1:
                return "Screen";
            case 2:
                return "Back";
            case 3:
                return "Cancel";
            case 4:
                return "OK";
            case 5:
                return "Help";
            case 6:
                return "Stop";
            case 7:
                return "Exit";
            case 8:
                return "Item";
            default:
                return this.shortLabel;
        }
    }

    public int getCommandType() {
        return this.commandType;
    }

    public String getLabel() {
        return this.shortLabel;
    }

    public String getLongLabel() {
        return this.longLabel;
    }

    public int getPriority() {
        return this.priority;
    }

    public int hashCode() {
        String str = this.shortLabel;
        int iHashCode = (291 + (str != null ? str.hashCode() : 0)) * 97;
        String str2 = this.longLabel;
        return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 97) + this.commandType) * 97) + this.priority;
    }

    public String toString() {
        return TextUtils.isEmpty(this.longLabel) ? getAndroidLabel() : this.longLabel;
    }

    public Command(String str, String str2, int i, int i2) {
        this.shortLabel = str;
        this.longLabel = str2;
        this.commandType = i;
        this.priority = i2;
    }

    @Override // java.lang.Comparable
    public int compareTo(Command command) {
        int i = this.commandType - command.commandType;
        return i != 0 ? i : this.priority - command.priority;
    }
}
