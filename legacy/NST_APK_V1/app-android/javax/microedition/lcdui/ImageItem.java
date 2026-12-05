package javax.microedition.lcdui;

import android.view.View;
import android.widget.ImageView;
import defpackage.C0424k2;
import defpackage.Xc;
import javax.microedition.lcdui.event.SimpleEvent;
import javax.microedition.util.ContextHolder;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class ImageItem extends Item {
    private String altText;
    private final int appearanceMode;
    private Image image;
    private ImageView imageView;
    private final SimpleEvent msgUpdateImageView;

    public ImageItem(String str, Image image, int i, String str2) {
        this(str, image, i, str2, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getItemContentView$0(View view) {
        fireDefaultCommandAction();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateImageView() {
        if (this.image == null) {
            this.imageView.setImageBitmap(null);
            return;
        }
        float displayWidth = ContextHolder.getDisplayWidth() / Displayable.getVirtualWidth();
        int width = (int) (this.image.getWidth() * displayWidth);
        int height = (int) (this.image.getHeight() * displayWidth);
        this.imageView.setMinimumWidth(width);
        this.imageView.setMinimumHeight(height);
        this.imageView.setImageBitmap(this.image.getBitmap());
    }

    @Override // javax.microedition.lcdui.Item
    public void clearItemContentView() {
        this.imageView = null;
    }

    public String getAltText() {
        return this.altText;
    }

    public int getAppearanceMode() {
        return this.appearanceMode;
    }

    public Image getImage() {
        return this.image;
    }

    @Override // javax.microedition.lcdui.Item
    public View getItemContentView() {
        if (this.imageView == null) {
            C0424k2 c0424k2 = new C0424k2(ContextHolder.getActivity());
            this.imageView = c0424k2;
            c0424k2.setScaleType(ImageView.ScaleType.FIT_XY);
            this.imageView.setOnClickListener(new Xc(1, this));
            updateImageView();
        }
        return this.imageView;
    }

    public void setAltText(String str) {
        this.altText = str;
    }

    public void setImage(Image image) {
        this.image = image;
        if (this.imageView != null) {
            ViewHandler.postEvent(this.msgUpdateImageView);
        }
    }

    public ImageItem(String str, Image image, int i, String str2, int i2) {
        this.msgUpdateImageView = new SimpleEvent() { // from class: javax.microedition.lcdui.ImageItem.1
            @Override // javax.microedition.lcdui.event.Event
            public void process() {
                ImageItem.this.updateImageView();
            }
        };
        setLabel(str);
        setImage(image);
        setLayout(i);
        setAltText(str2);
        this.appearanceMode = i2;
    }
}
