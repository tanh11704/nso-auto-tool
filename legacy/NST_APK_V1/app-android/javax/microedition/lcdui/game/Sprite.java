package javax.microedition.lcdui.game;

import android.graphics.Matrix;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Sprite extends Layer {
    private static final int ALPHA_BITMASK = -16777216;
    private static final int FULLY_OPAQUE_ALPHA = -16777216;
    private static final int INVERTED_AXES = 4;
    public static final int TRANS_MIRROR = 2;
    public static final int TRANS_MIRROR_ROT180 = 1;
    public static final int TRANS_MIRROR_ROT270 = 4;
    public static final int TRANS_MIRROR_ROT90 = 7;
    public static final int TRANS_NONE = 0;
    public static final int TRANS_ROT180 = 3;
    public static final int TRANS_ROT270 = 6;
    public static final int TRANS_ROT90 = 5;
    private static final int X_FLIP = 2;
    private static final int Y_FLIP = 1;
    int collisionRectHeight;
    int collisionRectWidth;
    int collisionRectX;
    int collisionRectY;
    private boolean customSequenceDefined;
    int dRefX;
    int dRefY;
    int[] frameCoordsX;
    int[] frameCoordsY;
    int[] frameSequence;
    int numberFrames;
    private int sequenceIndex;
    Image sourceImage;
    int srcFrameHeight;
    int srcFrameWidth;
    int t_collisionRectHeight;
    int t_collisionRectWidth;
    int t_collisionRectX;
    int t_collisionRectY;
    int t_currentTransformation;

    public Sprite(Image image) {
        super(image.getWidth(), image.getHeight());
        initializeFrames(image, image.getWidth(), image.getHeight(), false);
        initCollisionRectBounds();
        setTransformImpl(0);
    }

    private void computeTransformedBounds(int i) {
        switch (i) {
            case 0:
                this.t_collisionRectX = this.collisionRectX;
                this.t_collisionRectY = this.collisionRectY;
                this.t_collisionRectWidth = this.collisionRectWidth;
                this.t_collisionRectHeight = this.collisionRectHeight;
                this.width = this.srcFrameWidth;
                this.height = this.srcFrameHeight;
                return;
            case 1:
                int i2 = this.srcFrameHeight;
                int i3 = this.collisionRectY;
                int i4 = this.collisionRectHeight;
                this.t_collisionRectY = i2 - (i3 + i4);
                this.t_collisionRectX = this.collisionRectX;
                this.t_collisionRectWidth = this.collisionRectWidth;
                this.t_collisionRectHeight = i4;
                this.width = this.srcFrameWidth;
                this.height = i2;
                return;
            case 2:
                int i5 = this.srcFrameWidth;
                int i6 = this.collisionRectX;
                int i7 = this.collisionRectWidth;
                this.t_collisionRectX = i5 - (i6 + i7);
                this.t_collisionRectY = this.collisionRectY;
                this.t_collisionRectWidth = i7;
                this.t_collisionRectHeight = this.collisionRectHeight;
                this.width = i5;
                this.height = this.srcFrameHeight;
                return;
            case 3:
                int i8 = this.srcFrameWidth;
                int i9 = this.collisionRectWidth;
                this.t_collisionRectX = i8 - (this.collisionRectX + i9);
                int i10 = this.srcFrameHeight;
                int i11 = this.collisionRectHeight;
                this.t_collisionRectY = i10 - (this.collisionRectY + i11);
                this.t_collisionRectWidth = i9;
                this.t_collisionRectHeight = i11;
                this.width = i8;
                this.height = i10;
                return;
            case 4:
                this.t_collisionRectY = this.collisionRectX;
                this.t_collisionRectX = this.collisionRectY;
                this.t_collisionRectHeight = this.collisionRectWidth;
                this.t_collisionRectWidth = this.collisionRectHeight;
                this.width = this.srcFrameHeight;
                this.height = this.srcFrameWidth;
                return;
            case 5:
                int i12 = this.srcFrameHeight;
                int i13 = this.collisionRectHeight;
                this.t_collisionRectX = i12 - (this.collisionRectY + i13);
                this.t_collisionRectY = this.collisionRectX;
                this.t_collisionRectHeight = this.collisionRectWidth;
                this.t_collisionRectWidth = i13;
                this.width = i12;
                this.height = this.srcFrameWidth;
                return;
            case 6:
                this.t_collisionRectX = this.collisionRectY;
                int i14 = this.srcFrameWidth;
                int i15 = this.collisionRectWidth;
                this.t_collisionRectY = i14 - (this.collisionRectX + i15);
                this.t_collisionRectHeight = i15;
                this.t_collisionRectWidth = this.collisionRectHeight;
                this.width = this.srcFrameHeight;
                this.height = i14;
                return;
            case 7:
                int i16 = this.srcFrameHeight;
                int i17 = this.collisionRectHeight;
                this.t_collisionRectX = i16 - (this.collisionRectY + i17);
                int i18 = this.srcFrameWidth;
                int i19 = this.collisionRectWidth;
                this.t_collisionRectY = i18 - (this.collisionRectX + i19);
                this.t_collisionRectHeight = i19;
                this.t_collisionRectWidth = i17;
                this.width = i16;
                this.height = i18;
                return;
            default:
                throw new IllegalArgumentException();
        }
    }

    private static boolean doPixelCollision(int i, int i2, int i3, int i4, Image image, int i5, Image image2, int i6, int i7, int i8) {
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19 = i8 * i7;
        int[] iArr = new int[i19];
        int[] iArr2 = new int[i19];
        if ((i5 & 4) != 0) {
            if ((i5 & 1) != 0) {
                i18 = i19 - i8;
                i12 = -i8;
            } else {
                i12 = i8;
                i18 = 0;
            }
            if ((i5 & 2) != 0) {
                i11 = i18 + (i8 - 1);
                i9 = -1;
            } else {
                i11 = i18;
                i9 = 1;
            }
            image.getRGB(iArr, 0, i8, i, i2, i8, i7);
        } else {
            if ((i5 & 1) != 0) {
                i10 = i19 - i7;
                i9 = -i7;
            } else {
                i9 = i7;
                i10 = 0;
            }
            if ((i5 & 2) != 0) {
                i11 = (i7 - 1) + i10;
                i12 = -1;
            } else {
                i11 = i10;
                i12 = 1;
            }
            image.getRGB(iArr, 0, i7, i, i2, i7, i8);
        }
        if ((i6 & 4) != 0) {
            if ((i6 & 1) != 0) {
                int i20 = i19 - i8;
                i16 = -i8;
                i17 = i20;
            } else {
                i16 = i8;
                i17 = 0;
            }
            if ((i6 & 2) != 0) {
                i15 = i17 + (i8 - 1);
                i13 = -1;
            } else {
                i15 = i17;
                i13 = 1;
            }
            image2.getRGB(iArr2, 0, i8, i3, i4, i8, i7);
        } else {
            if ((i6 & 1) != 0) {
                i14 = i19 - i7;
                i13 = -i7;
            } else {
                i13 = i7;
                i14 = 0;
            }
            if ((i6 & 2) != 0) {
                i15 = (i7 - 1) + i14;
                i16 = -1;
            } else {
                i15 = i14;
                i16 = 1;
            }
            image2.getRGB(iArr2, 0, i7, i3, i4, i7, i8);
        }
        for (int i21 = 0; i21 < i8; i21++) {
            int i22 = i15;
            int i23 = i11;
            for (int i24 = 0; i24 < i7; i24++) {
                if ((iArr[i23] & (-16777216)) == -16777216 && (iArr2[i22] & (-16777216)) == -16777216) {
                    return true;
                }
                i23 += i12;
                i22 += i16;
            }
            i11 += i9;
            i15 += i13;
        }
        return false;
    }

    private int getImageTopLeftX(int i, int i2, int i3, int i4) {
        int i5;
        switch (this.t_currentTransformation) {
            case 0:
            case 1:
                i5 = i - this.x;
                break;
            case 2:
            case 3:
                i5 = (this.x + this.width) - i3;
                break;
            case 4:
            case 5:
                i5 = i2 - this.y;
                break;
            case 6:
            case 7:
                i5 = (this.y + this.height) - i4;
                break;
            default:
                return 0;
        }
        return i5 + this.frameCoordsX[this.frameSequence[this.sequenceIndex]];
    }

    private int getImageTopLeftY(int i, int i2, int i3, int i4) {
        int i5;
        switch (this.t_currentTransformation) {
            case 0:
            case 2:
                i5 = i2 - this.y;
                break;
            case 1:
            case 3:
                i5 = (this.y + this.height) - i4;
                break;
            case 4:
            case 6:
                i5 = i - this.x;
                break;
            case 5:
            case 7:
                i5 = (this.x + this.width) - i3;
                break;
            default:
                return 0;
        }
        return i5 + this.frameCoordsY[this.frameSequence[this.sequenceIndex]];
    }

    private int getTransformedPtX(int i, int i2, int i3) {
        int i4;
        int i5;
        switch (i3) {
            case 0:
            case 1:
                return i;
            case 2:
                i4 = this.srcFrameWidth;
                return (i4 - i) - 1;
            case 3:
                i4 = this.srcFrameWidth;
                return (i4 - i) - 1;
            case 4:
            case 6:
                return i2;
            case 5:
                i5 = this.srcFrameHeight;
                return (i5 - i2) - 1;
            case 7:
                i5 = this.srcFrameHeight;
                return (i5 - i2) - 1;
            default:
                return 0;
        }
    }

    private int getTransformedPtY(int i, int i2, int i3) {
        int i4;
        int i5;
        switch (i3) {
            case 0:
            case 2:
                return i2;
            case 1:
                i4 = this.srcFrameHeight;
                return (i4 - i2) - 1;
            case 3:
                i4 = this.srcFrameHeight;
                return (i4 - i2) - 1;
            case 4:
            case 5:
                return i;
            case 6:
                i5 = this.srcFrameWidth;
                return (i5 - i) - 1;
            case 7:
                i5 = this.srcFrameWidth;
                return (i5 - i) - 1;
            default:
                return 0;
        }
    }

    private void initCollisionRectBounds() {
        this.collisionRectX = 0;
        this.collisionRectY = 0;
        this.collisionRectWidth = this.width;
        this.collisionRectHeight = this.height;
    }

    private void initializeFrames(Image image, int i, int i2, boolean z) {
        int width = image.getWidth();
        int height = image.getHeight();
        this.sourceImage = image;
        this.srcFrameWidth = i;
        this.srcFrameHeight = i2;
        int i3 = (width / i) * (height / i2);
        this.numberFrames = i3;
        this.frameCoordsX = new int[i3];
        this.frameCoordsY = new int[i3];
        if (!z) {
            this.sequenceIndex = 0;
        }
        if (!this.customSequenceDefined) {
            this.frameSequence = new int[i3];
        }
        int i4 = 0;
        int i5 = 0;
        while (i4 < height) {
            int i6 = 0;
            while (i6 < width) {
                this.frameCoordsX[i5] = i6;
                this.frameCoordsY[i5] = i4;
                if (!this.customSequenceDefined) {
                    this.frameSequence[i5] = i5;
                }
                i5++;
                i6 += i;
            }
            i4 += i2;
        }
    }

    private boolean intersectRect(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        return i5 < i3 && i6 < i4 && i7 > i && i8 > i2;
    }

    private void setTransformImpl(int i) {
        this.x = (this.x + getTransformedPtX(this.dRefX, this.dRefY, this.t_currentTransformation)) - getTransformedPtX(this.dRefX, this.dRefY, i);
        this.y = (this.y + getTransformedPtY(this.dRefX, this.dRefY, this.t_currentTransformation)) - getTransformedPtY(this.dRefX, this.dRefY, i);
        computeTransformedBounds(i);
        this.t_currentTransformation = i;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static Matrix transformMatrix(int i, float f, float f2) {
        Matrix matrix = new Matrix();
        switch (i) {
            case 1:
                matrix.preRotate(180.0f, f, f2);
                matrix.preScale(-1.0f, 1.0f, f, f2);
                return matrix;
            case 2:
                matrix.preScale(-1.0f, 1.0f, f, f2);
                return matrix;
            case 3:
                matrix.preRotate(180.0f, f, f2);
                return matrix;
            case 4:
                matrix.preRotate(270.0f, f, f2);
                matrix.preScale(-1.0f, 1.0f, f, f2);
                return matrix;
            case 5:
                matrix.preRotate(90.0f, f, f2);
                return matrix;
            case 6:
                matrix.preRotate(270.0f, f, f2);
                return matrix;
            case 7:
                matrix.preRotate(90.0f, f, f2);
                matrix.preScale(-1.0f, 1.0f, f, f2);
                return matrix;
            default:
                return matrix;
        }
    }

    public final boolean collidesWith(Sprite sprite, boolean z) {
        int i;
        int i2;
        if (sprite.visible && this.visible) {
            int i3 = sprite.x + sprite.t_collisionRectX;
            int i4 = sprite.y + sprite.t_collisionRectY;
            int i5 = i3 + sprite.t_collisionRectWidth;
            int i6 = i4 + sprite.t_collisionRectHeight;
            int i7 = this.x + this.t_collisionRectX;
            int i8 = this.y + this.t_collisionRectY;
            int i9 = i7 + this.t_collisionRectWidth;
            int i10 = i8 + this.t_collisionRectHeight;
            if (intersectRect(i3, i4, i5, i6, i7, i8, i9, i10)) {
                if (!z) {
                    return true;
                }
                int i11 = this.t_collisionRectX;
                int i12 = i11 < 0 ? this.x : i7;
                int i13 = this.t_collisionRectY;
                int i14 = i13 < 0 ? this.y : i8;
                int i15 = i11 + this.t_collisionRectWidth;
                int i16 = this.width;
                if (i15 > i16) {
                    i9 = this.x + i16;
                }
                int i17 = i9;
                int i18 = i13 + this.t_collisionRectHeight;
                int i19 = this.height;
                if (i18 > i19) {
                    i10 = this.y + i19;
                }
                int i20 = i10;
                int i21 = sprite.t_collisionRectX;
                if (i21 < 0) {
                    i3 = sprite.x;
                }
                int i22 = sprite.t_collisionRectY;
                if (i22 < 0) {
                    i4 = sprite.y;
                }
                int i23 = i21 + sprite.t_collisionRectWidth;
                int i24 = sprite.width;
                if (i23 > i24) {
                    i5 = sprite.x + i24;
                }
                int i25 = i22 + sprite.t_collisionRectHeight;
                int i26 = sprite.height;
                if (i25 > i26) {
                    i6 = sprite.y + i26;
                }
                int i27 = i14;
                int i28 = i12;
                if (!intersectRect(i3, i4, i5, i6, i12, i14, i17, i20)) {
                    return false;
                }
                int i29 = i28 < i3 ? i3 : i28;
                int i30 = i27 < i4 ? i4 : i27;
                if (i17 >= i5) {
                    i = i5;
                }
                if (
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r24v1 int
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                    */
                /*
                    Method dump skipped, instruction units count: 265
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: javax.microedition.lcdui.game.Sprite.collidesWith(javax.microedition.lcdui.game.Sprite, boolean):boolean");
            }

            public void defineCollisionRectangle(int i, int i2, int i3, int i4) {
                if (i3 < 0 || i4 < 0) {
                    throw new IllegalArgumentException();
                }
                this.collisionRectX = i;
                this.collisionRectY = i2;
                this.collisionRectWidth = i3;
                this.collisionRectHeight = i4;
                setTransformImpl(this.t_currentTransformation);
            }

            public void defineReferencePixel(int i, int i2) {
                this.dRefX = i;
                this.dRefY = i2;
            }

            public final int getFrame() {
                return this.sequenceIndex;
            }

            public int getFrameSequenceLength() {
                return this.frameSequence.length;
            }

            public int getRawFrameCount() {
                return this.numberFrames;
            }

            public int getRefPixelX() {
                return this.x + getTransformedPtX(this.dRefX, this.dRefY, this.t_currentTransformation);
            }

            public int getRefPixelY() {
                return this.y + getTransformedPtY(this.dRefX, this.dRefY, this.t_currentTransformation);
            }

            public void nextFrame() {
                this.sequenceIndex = (this.sequenceIndex + 1) % this.frameSequence.length;
            }

            @Override // javax.microedition.lcdui.game.Layer
            public final void paint(Graphics graphics) {
                graphics.getClass();
                if (this.visible) {
                    Image image = this.sourceImage;
                    int[] iArr = this.frameCoordsX;
                    int i = this.frameSequence[this.sequenceIndex];
                    graphics.drawRegion(image, iArr[i], this.frameCoordsY[i], this.srcFrameWidth, this.srcFrameHeight, this.t_currentTransformation, this.x, this.y, 20);
                }
            }

            public void prevFrame() {
                int i = this.sequenceIndex;
                if (i == 0) {
                    this.sequenceIndex = this.frameSequence.length - 1;
                } else {
                    this.sequenceIndex = i - 1;
                }
            }

            public void setFrame(int i) {
                if (i < 0 || i >= this.frameSequence.length) {
                    throw new IndexOutOfBoundsException();
                }
                this.sequenceIndex = i;
            }

            public void setFrameSequence(int[] iArr) {
                if (iArr == null) {
                    this.sequenceIndex = 0;
                    this.customSequenceDefined = false;
                    this.frameSequence = new int[this.numberFrames];
                    for (int i = 0; i < this.numberFrames; i++) {
                        this.frameSequence[i] = i;
                    }
                    return;
                }
                if (iArr.length < 1) {
                    throw new IllegalArgumentException();
                }
                for (int i2 : iArr) {
                    if (i2 < 0 || i2 >= this.numberFrames) {
                        throw new ArrayIndexOutOfBoundsException();
                    }
                }
                this.customSequenceDefined = true;
                int[] iArr2 = new int[iArr.length];
                this.frameSequence = iArr2;
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                this.sequenceIndex = 0;
            }

            public void setImage(Image image, int i, int i2) {
                boolean z = true;
                if (i < 1 || i2 < 1 || image.getWidth() % i != 0 || image.getHeight() % i2 != 0) {
                    throw new IllegalArgumentException();
                }
                if ((image.getHeight() / i2) * (image.getWidth() / i) < this.numberFrames) {
                    z = false;
                    this.customSequenceDefined = false;
                }
                if (this.srcFrameWidth == i && this.srcFrameHeight == i2) {
                    initializeFrames(image, i, i2, z);
                    return;
                }
                int transformedPtX = this.x + getTransformedPtX(this.dRefX, this.dRefY, this.t_currentTransformation);
                int transformedPtY = this.y + getTransformedPtY(this.dRefX, this.dRefY, this.t_currentTransformation);
                setWidthImpl(i);
                setHeightImpl(i2);
                initializeFrames(image, i, i2, z);
                initCollisionRectBounds();
                this.x = transformedPtX - getTransformedPtX(this.dRefX, this.dRefY, this.t_currentTransformation);
                this.y = transformedPtY - getTransformedPtY(this.dRefX, this.dRefY, this.t_currentTransformation);
                computeTransformedBounds(this.t_currentTransformation);
            }

            public void setRefPixelPosition(int i, int i2) {
                this.x = i - getTransformedPtX(this.dRefX, this.dRefY, this.t_currentTransformation);
                this.y = i2 - getTransformedPtY(this.dRefX, this.dRefY, this.t_currentTransformation);
            }

            public void setTransform(int i) {
                setTransformImpl(i);
            }

            public Sprite(Image image, int i, int i2) {
                super(i, i2);
                if (i >= 1 && i2 >= 1 && image.getWidth() % i == 0 && image.getHeight() % i2 == 0) {
                    initializeFrames(image, i, i2, false);
                    initCollisionRectBounds();
                    setTransformImpl(0);
                    return;
                }
                throw new IllegalArgumentException();
            }

            public Sprite(Sprite sprite) {
                super(sprite != null ? sprite.getWidth() : 0, sprite != null ? sprite.getHeight() : 0);
                sprite.getClass();
                this.sourceImage = Image.createImage(sprite.sourceImage);
                int i = sprite.numberFrames;
                this.numberFrames = i;
                int[] iArr = new int[i];
                this.frameCoordsX = iArr;
                this.frameCoordsY = new int[i];
                System.arraycopy(sprite.frameCoordsX, 0, iArr, 0, sprite.getRawFrameCount());
                System.arraycopy(sprite.frameCoordsY, 0, this.frameCoordsY, 0, sprite.getRawFrameCount());
                this.x = sprite.getX();
                this.y = sprite.getY();
                this.dRefX = sprite.dRefX;
                this.dRefY = sprite.dRefY;
                this.collisionRectX = sprite.collisionRectX;
                this.collisionRectY = sprite.collisionRectY;
                this.collisionRectWidth = sprite.collisionRectWidth;
                this.collisionRectHeight = sprite.collisionRectHeight;
                this.srcFrameWidth = sprite.srcFrameWidth;
                this.srcFrameHeight = sprite.srcFrameHeight;
                setTransformImpl(sprite.t_currentTransformation);
                setVisible(sprite.isVisible());
                this.frameSequence = new int[sprite.getFrameSequenceLength()];
                setFrameSequence(sprite.frameSequence);
                setFrame(sprite.getFrame());
                setRefPixelPosition(sprite.getRefPixelX(), sprite.getRefPixelY());
            }

            public final boolean collidesWith(TiledLayer tiledLayer, boolean z) {
                if (!tiledLayer.visible || !this.visible) {
                    return false;
                }
                int i = tiledLayer.x;
                int i2 = tiledLayer.y;
                int i3 = i + tiledLayer.width;
                int i4 = i2 + tiledLayer.height;
                int cellWidth = tiledLayer.getCellWidth();
                int cellHeight = tiledLayer.getCellHeight();
                int i5 = this.x + this.t_collisionRectX;
                int i6 = this.y + this.t_collisionRectY;
                int i7 = i5 + this.t_collisionRectWidth;
                int i8 = i6 + this.t_collisionRectHeight;
                int columns = tiledLayer.getColumns();
                int rows = tiledLayer.getRows();
                if (!intersectRect(i, i2, i3, i4, i5, i6, i7, i8)) {
                    return false;
                }
                int i9 = i5 <= i ? 0 : (i5 - i) / cellWidth;
                int i10 = 
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: ?: TERNARY (r6v3 'i10' int) = ((r21v0 int) < (r14v0 'i3' int)) ? (wrap ??:0x007a: ARITH (wrap int:0x0079: ARITH (wrap int:0x0077: ARITH (r6v0 'i7' int) - (1 int) A[WRAPPED]) - (r12v0 'i' int) A[WRAPPED]) / (r16v0 'cellWidth' int) A[WRAPPED] (LINE:51)) : (wrap ??:0x007f: ARITH (r18v0 'columns' int) - (1 int) A[WRAPPED]) in method: javax.microedition.lcdui.game.Sprite.collidesWith(javax.microedition.lcdui.game.TiledLayer, boolean):boolean, file: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r21v0 int
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                    */
                /*
                    Method dump skipped, instruction units count: 430
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: javax.microedition.lcdui.game.Sprite.collidesWith(javax.microedition.lcdui.game.TiledLayer, boolean):boolean");
            }

            public final boolean collidesWith(Image image, int i, int i2, boolean z) {
                if (!this.visible) {
                    return false;
                }
                int width = image.getWidth() + i;
                int height = image.getHeight() + i2;
                int i3 = this.x + this.t_collisionRectX;
                int i4 = this.y + this.t_collisionRectY;
                int i5 = i3 + this.t_collisionRectWidth;
                int i6 = i4 + this.t_collisionRectHeight;
                if (!intersectRect(i, i2, width, height, i3, i4, i5, i6)) {
                    return false;
                }
                if (!z) {
                    return true;
                }
                int i7 = this.t_collisionRectX;
                if (i7 < 0) {
                    i3 = this.x;
                }
                int i8 = this.t_collisionRectY;
                int i9 = i8 < 0 ? this.y : i4;
                int i10 = i7 + this.t_collisionRectWidth;
                int i11 = this.width;
                if (i10 > i11) {
                    i5 = this.x + i11;
                }
                int i12 = i5;
                int i13 = i8 + this.t_collisionRectHeight;
                int i14 = this.height;
                if (i13 > i14) {
                    i6 = this.y + i14;
                }
                int i15 = i6;
                int i16 = i9;
                if (!intersectRect(i, i2, width, height, i3, i9, i12, i15)) {
                    return false;
                }
                if (i3 < i) {
                    i3 = i;
                }
                int i17 = i16 < i2 ? i2 : i16;
                if (i12 < width) {
                    width = i12;
                }
                if (i15 < height) {
                    height = i15;
                }
                return doPixelCollision(getImageTopLeftX(i3, i17, width, height), getImageTopLeftY(i3, i17, width, height), i3 - i, i17 - i2, this.sourceImage, this.t_currentTransformation, image, 0, Math.abs(width - i3), Math.abs(height - i17));
            }
        }
