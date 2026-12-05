package javax.microedition.media;

import android.webkit.MimeTypeMap;
import com.arthenica.mobileffmpeg.FFmpeg;
import com.arthenica.mobileffmpeg.FFprobe;
import com.arthenica.mobileffmpeg.MediaInformation;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import javax.microedition.media.protocol.DataSource;
import javax.microedition.media.protocol.SourceStream;
import javax.microedition.util.ContextHolder;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class InternalDataSource extends DataSource {
    private static final String TAG = "javax.microedition.media.InternalDataSource";
    private File mediaFile;
    private String type;

    public InternalDataSource(InputStream inputStream, String str) throws IOException {
        super(null);
        this.mediaFile = File.createTempFile("media", "." + MimeTypeMap.getSingleton().getExtensionFromMimeType(str), ContextHolder.getCacheDir());
        this.type = str;
        RandomAccessFile randomAccessFile = new RandomAccessFile(this.mediaFile, "rw");
        this.mediaFile.getName();
        int iAvailable = inputStream.available();
        if (iAvailable >= 0) {
            randomAccessFile.setLength(iAvailable);
        }
        byte[] bArr = new byte[65536];
        while (true) {
            try {
                try {
                    int i = inputStream.read(bArr);
                    if (i > 0) {
                        randomAccessFile.write(bArr, 0, i);
                    } else if (i < 0) {
                        break;
                    }
                } catch (IOException e) {
                    e.toString();
                }
            } catch (Throwable th) {
                inputStream.close();
                throw th;
            }
        }
        randomAccessFile.close();
        inputStream.close();
        try {
            convert();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    private void convert() {
        MediaInformation mediaInformation = FFprobe.getMediaInformation(this.mediaFile.getPath());
        if (mediaInformation == null || !mediaInformation.getStreams().get(0).getCodec().contains("adpcm")) {
            return;
        }
        String str = this.mediaFile.getPath() + ".wav";
        int iExecute = FFmpeg.execute("-i " + this.mediaFile.getPath() + " -acodec pcm_u8 -ar 16000 " + str);
        if (iExecute != 0) {
            String.format("Command execution failed with rc=%d and the output below.", Integer.valueOf(iExecute));
        } else {
            this.mediaFile.delete();
            this.mediaFile = new File(str);
        }
    }

    @Override // javax.microedition.media.protocol.DataSource
    public void disconnect() {
        if (this.mediaFile.delete()) {
            this.mediaFile.getAbsolutePath();
        }
    }

    @Override // javax.microedition.media.protocol.DataSource
    public String getContentType() {
        return this.type;
    }

    @Override // javax.microedition.media.protocol.DataSource, javax.microedition.media.Controllable
    public Control getControl(String str) {
        return null;
    }

    @Override // javax.microedition.media.protocol.DataSource, javax.microedition.media.Controllable
    public Control[] getControls() {
        return new Control[0];
    }

    @Override // javax.microedition.media.protocol.DataSource
    public String getLocator() {
        return this.mediaFile.getAbsolutePath();
    }

    @Override // javax.microedition.media.protocol.DataSource
    public SourceStream[] getStreams() {
        return new SourceStream[0];
    }

    @Override // javax.microedition.media.protocol.DataSource
    public void connect() {
    }

    @Override // javax.microedition.media.protocol.DataSource
    public void start() {
    }

    @Override // javax.microedition.media.protocol.DataSource
    public void stop() {
    }
}
