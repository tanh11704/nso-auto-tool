package javax.microedition.media.control;

import java.io.OutputStream;
import javax.microedition.media.Control;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface RecordControl extends Control {
    void commit();

    String getContentType();

    void reset();

    void setRecordLocation(String str);

    int setRecordSizeLimit(int i);

    void setRecordStream(OutputStream outputStream);

    void startRecord();

    void stopRecord();
}
