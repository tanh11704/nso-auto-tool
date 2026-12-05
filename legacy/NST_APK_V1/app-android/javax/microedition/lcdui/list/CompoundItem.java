package javax.microedition.lcdui.list;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class CompoundItem {
    private final Image icon;
    private Drawable imageDrawable;
    private Font mFont;
    private boolean selected;
    private final String text;

    public CompoundItem(String str) {
        this(str, null);
    }

    public Drawable getDrawable(float f) {
        Image image;
        if (this.imageDrawable == null && (image = this.icon) != null) {
            Bitmap bitmap = image.getBitmap();
            int iRound = Math.round((bitmap.getWidth() * f) / bitmap.getHeight());
            BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmap);
            this.imageDrawable = bitmapDrawable;
            bitmapDrawable.setBounds(0, 0, iRound, Math.round(f));
        }
        return this.imageDrawable;
    }

    public Font getFont() {
        return this.mFont;
    }

    public Image getImage() {
        return this.icon;
    }

    public String getString() {
        return this.text;
    }

    public boolean isSelected() {
        return this.selected;
    }

    public void setFont(Font font) {
        if (font == null) {
            font = Font.getDefaultFont();
        }
        this.mFont = font;
    }

    public void setSelected(boolean z) {
        this.selected = z;
    }

    public CompoundItem(String str, Image image) {
        this.selected = false;
        this.mFont = Font.getDefaultFont();
        this.text = str;
        this.icon = image;
    }
}
