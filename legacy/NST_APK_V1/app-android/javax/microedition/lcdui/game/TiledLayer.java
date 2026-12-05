package javax.microedition.lcdui.game;

import java.lang.reflect.Array;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class TiledLayer extends Layer {
    private int[] anim_to_static;
    private int cellHeight;
    private int[][] cellMatrix;
    private int cellWidth;
    private int columns;
    private int numOfAnimTiles;
    private int numberOfTiles;
    private int rows;
    Image sourceImage;
    int[] tileSetX;
    int[] tileSetY;

    /* JADX WARN: Illegal instructions before constructor call */
    public TiledLayer(int i, int i2, Image image, int i3, int i4) {
        int i5 = -1;
        int i6 = (i < 1 || i3 < 1) ? -1 : i * i3;
        if (i2 >= 1 && i4 >= 1) {
            i5 = i2 * i4;
        }
        super(i6, i5);
        if (image.getWidth() % i3 != 0 || image.getHeight() % i4 != 0) {
            throw new IllegalArgumentException();
        }
        this.columns = i;
        this.rows = i2;
        this.cellMatrix = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i2, i);
        createStaticSet(image, ((image.getHeight() / i4) * (image.getWidth() / i3)) + 1, i3, i4, true);
    }

    private void createStaticSet(Image image, int i, int i2, int i3, boolean z) {
        this.cellWidth = i2;
        this.cellHeight = i3;
        int width = image.getWidth();
        int height = image.getHeight();
        this.sourceImage = image;
        this.numberOfTiles = i;
        this.tileSetX = new int[i];
        this.tileSetY = new int[i];
        int i4 = 1;
        if (!z) {
            this.rows = 0;
            while (true) {
                int i5 = this.rows;
                int[][] iArr = this.cellMatrix;
                if (i5 >= iArr.length) {
                    break;
                }
                int length = iArr[i5].length;
                this.columns = 0;
                while (true) {
                    int i6 = this.columns;
                    if (i6 < length) {
                        this.cellMatrix[this.rows][i6] = 0;
                        this.columns = i6 + 1;
                    }
                }
                this.rows++;
            }
            this.anim_to_static = null;
        }
        int i7 = 0;
        while (i7 < height) {
            int i8 = 0;
            while (i8 < width) {
                this.tileSetX[i4] = i8;
                this.tileSetY[i4] = i7;
                i4++;
                i8 += i2;
            }
            i7 += i3;
        }
    }

    public int createAnimatedTile(int i) {
        if (i < 0 || i >= this.numberOfTiles) {
            throw new IndexOutOfBoundsException();
        }
        int[] iArr = this.anim_to_static;
        if (iArr == null) {
            this.anim_to_static = new int[4];
            this.numOfAnimTiles = 1;
        } else if (this.numOfAnimTiles == iArr.length) {
            int[] iArr2 = new int[iArr.length * 2];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            this.anim_to_static = iArr2;
        }
        int[] iArr3 = this.anim_to_static;
        int i2 = this.numOfAnimTiles;
        iArr3[i2] = i;
        this.numOfAnimTiles = i2 + 1;
        return -i2;
    }

    public void fillCells(int i, int i2, int i3, int i4, int i5) {
        int i6;
        int i7;
        int i8;
        int i9;
        if (i3 < 0 || i4 < 0) {
            throw new IllegalArgumentException();
        }
        if (i < 0 || i >= (i6 = this.columns) || i2 < 0 || i2 >= (i7 = this.rows) || (i8 = i3 + i) > i6 || (i9 = i4 + i2) > i7) {
            throw new IndexOutOfBoundsException();
        }
        if (i5 > 0) {
            if (i5 >= this.numberOfTiles) {
                throw new IndexOutOfBoundsException();
            }
        } else if (i5 < 0 && (this.anim_to_static == null || (-i5) >= this.numOfAnimTiles)) {
            throw new IndexOutOfBoundsException();
        }
        while (i2 < i9) {
            for (int i10 = i; i10 < i8; i10++) {
                this.cellMatrix[i2][i10] = i5;
            }
            i2++;
        }
    }

    public int getAnimatedTile(int i) {
        int i2 = -i;
        int[] iArr = this.anim_to_static;
        if (iArr == null || i2 <= 0 || i2 >= this.numOfAnimTiles) {
            throw new IndexOutOfBoundsException();
        }
        return iArr[i2];
    }

    public int getCell(int i, int i2) {
        if (i < 0 || i >= this.columns || i2 < 0 || i2 >= this.rows) {
            throw new IndexOutOfBoundsException();
        }
        return this.cellMatrix[i2][i];
    }

    public final int getCellHeight() {
        return this.cellHeight;
    }

    public final int getCellWidth() {
        return this.cellWidth;
    }

    public final int getColumns() {
        return this.columns;
    }

    public final int getRows() {
        return this.rows;
    }

    @Override // javax.microedition.lcdui.game.Layer
    public final void paint(Graphics graphics) {
        graphics.getClass();
        if (!this.visible) {
            return;
        }
        int i = this.columns;
        int i2 = this.rows;
        int clipX = graphics.getClipX();
        int i3 = this.x;
        int i4 = this.cellWidth;
        int i5 = (clipX - i3) / i4;
        if (i5 <= 0) {
            i5 = 0;
        }
        int clipWidth = (((this.columns * i4) + i3) - (graphics.getClipWidth() + graphics.getClipX())) / this.cellWidth;
        if (clipWidth > 0) {
            i -= clipWidth;
        }
        int clipY = graphics.getClipY();
        int i6 = this.y;
        int i7 = this.cellHeight;
        int i8 = (clipY - i6) / i7;
        int i9 = i8 > 0 ? i8 : 0;
        int clipHeight = ((this.rows * i7) + i6) - (graphics.getClipHeight() + graphics.getClipY());
        int i10 = this.cellHeight;
        int i11 = clipHeight / i10;
        if (i11 > 0) {
            i2 -= i11;
        }
        int i12 = this.y;
        int i13 = i10 * i9;
        while (true) {
            i13 += i12;
            if (i9 >= i2) {
                return;
            }
            int i14 = i5;
            int i15 = (this.cellWidth * i5) + this.x;
            while (i14 < i) {
                int animatedTile = this.cellMatrix[i9][i14];
                if (animatedTile != 0) {
                    if (animatedTile < 0) {
                        animatedTile = getAnimatedTile(animatedTile);
                    }
                    graphics.drawRegion(this.sourceImage, this.tileSetX[animatedTile], this.tileSetY[animatedTile], this.cellWidth, this.cellHeight, 0, i15, i13, 20);
                }
                i14++;
                i15 += this.cellWidth;
            }
            i9++;
            i12 = this.cellHeight;
        }
    }

    public void setAnimatedTile(int i, int i2) {
        if (i2 < 0 || i2 >= this.numberOfTiles) {
            throw new IndexOutOfBoundsException();
        }
        int i3 = -i;
        int[] iArr = this.anim_to_static;
        if (iArr == null || i3 <= 0 || i3 >= this.numOfAnimTiles) {
            throw new IndexOutOfBoundsException();
        }
        iArr[i3] = i2;
    }

    public void setCell(int i, int i2, int i3) {
        if (i < 0 || i >= this.columns || i2 < 0 || i2 >= this.rows) {
            throw new IndexOutOfBoundsException();
        }
        if (i3 > 0) {
            if (i3 >= this.numberOfTiles) {
                throw new IndexOutOfBoundsException();
            }
        } else if (i3 < 0 && (this.anim_to_static == null || (-i3) >= this.numOfAnimTiles)) {
            throw new IndexOutOfBoundsException();
        }
        this.cellMatrix[i2][i] = i3;
    }

    public void setStaticTileSet(Image image, int i, int i2) {
        if (i < 1 || i2 < 1 || image.getWidth() % i != 0 || image.getHeight() % i2 != 0) {
            throw new IllegalArgumentException();
        }
        setWidthImpl(this.columns * i);
        setHeightImpl(this.rows * i2);
        int height = (image.getHeight() / i2) * (image.getWidth() / i);
        if (height >= this.numberOfTiles - 1) {
            createStaticSet(image, height + 1, i, i2, true);
        } else {
            createStaticSet(image, height + 1, i, i2, false);
        }
    }
}
