package javax.obex;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface HeaderSet {
    public static final int APPLICATION_PARAMETER = 76;
    public static final int COUNT = 192;
    public static final int DESCRIPTION = 5;
    public static final int HTTP = 71;
    public static final int LENGTH = 195;
    public static final int NAME = 1;
    public static final int OBJECT_CLASS = 79;
    public static final int TARGET = 70;
    public static final int TIME_4_BYTE = 196;
    public static final int TIME_ISO_8601 = 68;
    public static final int TYPE = 66;
    public static final int WHO = 74;

    void createAuthenticationChallenge(String str, boolean z, boolean z2);

    Object getHeader(int i);

    int[] getHeaderList();

    int getResponseCode();

    void setHeader(int i, Object obj);
}
