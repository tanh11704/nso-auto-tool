package javax.microedition.media;

import android.media.MediaRecorder;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import javax.microedition.io.Connector;
import javax.microedition.media.control.RecordControl;
import javax.microedition.util.ContextHolder;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class RecordPlayer extends BasePlayer implements RecordControl {
    private static final int RECORD_CLOSED = 0;
    private static final int RECORD_PREPARED = 1;
    private static final int RECORD_STARTED = 2;
    private static final int RECORD_STOPPED = 3;
    private File outputFile;
    private MediaRecorder recorder = new MediaRecorder();
    private int state = 0;
    private OutputStream stream;

    public RecordPlayer() {
        addControl(RecordControl.class.getName(), this);
    }

    private void prepare() {
        try {
            this.recorder.setAudioSource(1);
            this.recorder.setOutputFormat(1);
            this.recorder.setAudioEncoder(2);
            File fileCreateTempFile = File.createTempFile("record", ".3gpp", ContextHolder.getCacheDir());
            this.outputFile = fileCreateTempFile;
            this.recorder.setOutputFile(fileCreateTempFile.getAbsolutePath());
            this.recorder.prepare();
            this.state = 1;
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override // javax.microedition.media.control.RecordControl
    public void commit() throws IOException {
        stopRecord();
        if (this.state == 0) {
            return;
        }
        FileInputStream fileInputStream = new FileInputStream(this.outputFile);
        OutputStream outputStream = this.stream;
        byte[] bArr = new byte[16384];
        while (true) {
            int i = fileInputStream.read(bArr);
            if (i == -1) {
                fileInputStream.close();
                this.stream.close();
                this.outputFile.delete();
                this.state = 0;
                return;
            }
            outputStream.write(bArr, 0, i);
        }
    }

    @Override // javax.microedition.media.control.RecordControl
    public void reset() {
        stopRecord();
        this.outputFile.delete();
        prepare();
    }

    @Override // javax.microedition.media.control.RecordControl
    public void setRecordLocation(String str) {
        if (str == null) {
            throw new IllegalArgumentException();
        }
        int i = this.state;
        if (i == 1 || i == 2) {
            throw new IllegalStateException();
        }
        this.stream = Connector.openOutputStream(str);
        prepare();
    }

    @Override // javax.microedition.media.control.RecordControl
    public int setRecordSizeLimit(int i) {
        return 0;
    }

    @Override // javax.microedition.media.control.RecordControl
    public void setRecordStream(OutputStream outputStream) {
        if (outputStream == null) {
            throw new IllegalArgumentException();
        }
        int i = this.state;
        if (i == 1 || i == 2) {
            throw new IllegalStateException();
        }
        this.stream = outputStream;
        prepare();
    }

    @Override // javax.microedition.media.control.RecordControl
    public void startRecord() {
        if (this.state != 1) {
            throw new IllegalStateException();
        }
        this.recorder.start();
        this.state = 2;
    }

    @Override // javax.microedition.media.control.RecordControl
    public void stopRecord() {
        if (this.state == 2) {
            this.recorder.stop();
            this.state = 3;
        }
    }
}
