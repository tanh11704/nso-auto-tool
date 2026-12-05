package javax.microedition.media;

import android.media.MediaMetadataRetriever;
import android.media.MediaPlayer;
import java.io.IOException;
import javax.microedition.amms.control.PanControl;
import javax.microedition.media.control.MetaDataControl;
import javax.microedition.media.control.VolumeControl;
import javax.microedition.media.protocol.DataSource;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class MicroPlayer extends BasePlayer implements MediaPlayer.OnCompletionListener, VolumeControl, PanControl {
    private final InternalMetaData metadata;
    private final MediaPlayer player;
    protected DataSource source;

    public MicroPlayer(DataSource dataSource) {
        AndroidPlayer androidPlayer = new AndroidPlayer();
        this.player = androidPlayer;
        androidPlayer.setOnCompletionListener(this);
        this.source = dataSource;
        InternalMetaData internalMetaData = new InternalMetaData();
        this.metadata = internalMetaData;
        addControl(MetaDataControl.class.getName(), internalMetaData);
    }

    @Override // javax.microedition.media.BasePlayer
    public void doClose() {
        this.player.release();
        this.source.disconnect();
    }

    @Override // javax.microedition.media.BasePlayer
    public String doGetContentType() {
        return this.source.getContentType();
    }

    @Override // javax.microedition.media.BasePlayer
    public long doGetDuration() {
        return ((long) this.player.getDuration()) * 1000;
    }

    @Override // javax.microedition.media.BasePlayer
    public long doGetMediaTime() {
        return ((long) this.player.getCurrentPosition()) * 1000;
    }

    @Override // javax.microedition.media.BasePlayer
    public void doPrefetch() throws IOException {
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        mediaMetadataRetriever.setDataSource(this.source.getLocator());
        this.metadata.updateMetaData(mediaMetadataRetriever);
        mediaMetadataRetriever.release();
    }

    @Override // javax.microedition.media.BasePlayer
    public void doRealize() throws IOException {
        this.source.connect();
        this.player.setDataSource(this.source.getLocator());
    }

    @Override // javax.microedition.media.BasePlayer
    public void doReset() {
        this.player.reset();
    }

    @Override // javax.microedition.media.BasePlayer
    public void doSetLooping(boolean z) {
        this.player.setLooping(z);
    }

    @Override // javax.microedition.media.BasePlayer
    public void doSetMediaTime(long j) {
        this.player.seekTo(((int) j) / 1000);
    }

    @Override // javax.microedition.media.BasePlayer
    public void doSetVolume(float f, float f2) {
        this.player.setVolume(f, f2);
    }

    @Override // javax.microedition.media.BasePlayer
    public void doStart() {
        this.player.start();
    }

    @Override // javax.microedition.media.BasePlayer
    public void doStop() {
        this.player.pause();
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public synchronized void onCompletion(MediaPlayer mediaPlayer) {
        complete();
    }
}
