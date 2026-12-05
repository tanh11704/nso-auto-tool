package com.kddi.media;

import defpackage.C0505mb;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import javax.microedition.media.MMFConverter;
import javax.microedition.media.Manager;
import javax.microedition.media.MediaException;
import javax.microedition.media.Player;
import javax.microedition.util.ContextHolder;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class MediaResource {
    private Player player;
    private String type;

    public MediaResource(String str) {
        this.player = null;
        this.type = "devm39z";
        try {
            InputStream resourceAsStream = ContextHolder.getResourceAsStream(null, str.replace("resource://", ""));
            try {
                try {
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(new MMFConverter().convertToMDI(C0505mb.M(resourceAsStream)));
                    try {
                        Player playerCreatePlayer = Manager.createPlayer(byteArrayInputStream, "audio/midi");
                        this.player = playerCreatePlayer;
                        playerCreatePlayer.realize();
                        byteArrayInputStream.close();
                    } catch (Throwable th) {
                        try {
                            byteArrayInputStream.close();
                        } catch (Throwable th2) {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                        }
                        throw th;
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                } catch (MediaException e2) {
                    e2.printStackTrace();
                }
                resourceAsStream.close();
            } catch (Throwable th3) {
                if (resourceAsStream != null) {
                    try {
                        resourceAsStream.close();
                    } catch (Throwable th4) {
                        try {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th3, th4);
                        } catch (Exception unused) {
                        }
                    }
                }
                throw th3;
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    public Player _getPlayer() {
        return this.player;
    }

    public void dispose() {
        Player player = this.player;
        if (player != null) {
            player.close();
            this.player = null;
        }
    }

    public MediaPlayerBox[] getPlayer() {
        return new MediaPlayerBox[0];
    }

    public String getType() {
        return this.type;
    }

    public String toString() {
        return super.toString();
    }

    public MediaResource(byte[] bArr, String str) {
        this.player = null;
        this.type = str;
        str.getClass();
        switch (str) {
            case "dev4anm":
            case "devm39z":
            case "devm53z":
            case "devmfan":
                try {
                    try {
                        try {
                            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(new MMFConverter().convertToMDI(bArr));
                            try {
                                Player playerCreatePlayer = Manager.createPlayer(byteArrayInputStream, "audio/midi");
                                this.player = playerCreatePlayer;
                                playerCreatePlayer.realize();
                                byteArrayInputStream.close();
                                return;
                            } catch (Throwable th) {
                                try {
                                    byteArrayInputStream.close();
                                    break;
                                } catch (Throwable th2) {
                                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                                }
                                throw th;
                            }
                        } catch (IOException e) {
                            e.printStackTrace();
                            return;
                        }
                    } catch (MediaException e2) {
                        e2.printStackTrace();
                        return;
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                    return;
                }
            default:
                return;
        }
    }
}
