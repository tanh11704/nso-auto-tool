package com.vodafone.util;

import android.graphics.Bitmap;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class ImageEncoder {
    public static int FORMAT_JPEG = 1;
    public static int FORMAT_PNG;
    private int format;

    public ImageEncoder(int i) {
        this.format = i;
    }

    public static ImageEncoder createEncoder(int i) {
        if (i == FORMAT_PNG || i == FORMAT_JPEG) {
            return new ImageEncoder(i);
        }
        throw new IllegalArgumentException();
    }

    public byte[] encodeOffscreen(Image image, int i, int i2, int i3, int i4) throws IOException {
        Bitmap bitmap = Image.createImage(image, i, i2, i3, i4, 0).getBitmap();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(this.format == FORMAT_PNG ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArrayOutputStream.close();
        return byteArray;
    }

    public void setJpegOption(int i) {
    }
}
