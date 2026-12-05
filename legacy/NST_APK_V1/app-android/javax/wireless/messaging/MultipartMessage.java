package javax.wireless.messaging;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
interface MultipartMessage extends Message {
    boolean addAddress(String str, String str2);

    void addMessagePart(MessagePart messagePart);

    @Override // javax.wireless.messaging.Message
    String getAddress();

    String[] getAddresses(String str);

    String getHeader(String str);

    MessagePart getMessagePart(String str);

    MessagePart[] getMessageParts();

    String getStartContentId();

    String getSubject();

    boolean removeAddress(String str, String str2);

    void removeAddresses();

    void removeAddresses(String str);

    boolean removeMessagePart(MessagePart messagePart);

    boolean removeMessagePartId(String str);

    boolean removeMessagePartLocation(String str);

    @Override // javax.wireless.messaging.Message
    void setAddress(String str);

    void setHeader(String str, String str2);

    void setStartContentId(String str);

    void setSubject(String str);
}
