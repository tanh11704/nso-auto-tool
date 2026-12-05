package javax.microedition.lcdui;

public abstract class CustomItem extends Item {
   protected static final int TRAVERSE_HORIZONTAL = 1;
   protected static final int TRAVERSE_VERTICAL = 2;
   protected static final int KEY_PRESS = 4;
   protected static final int KEY_RELEASE = 8;
   protected static final int KEY_REPEAT = 16;
   protected static final int POINTER_PRESS = 32;
   protected static final int POINTER_RELEASE = 64;
   protected static final int POINTER_DRAG = 128;
   protected static final int NONE = 0;
   int width = 0;
   int height = 0;

   protected CustomItem(String var1) {
      super(var1);
   }

   public int getGameAction(int var1) {
      return 0;
   }

   protected final int getInteractionModes() {
      return 0;
   }

   protected abstract int getMinContentHeight();

   protected abstract int getMinContentWidth();

   protected abstract int getPrefContentHeight(int var1);

   protected abstract int getPrefContentWidth(int var1);

   protected void hideNotify() {
   }

   protected final void invalidate() {
      this.repaintOwner();
   }

   protected void keyPressed(int var1) {
   }

   protected void keyReleased(int var1) {
   }

   protected void keyRepeated(int var1) {
   }

   protected abstract void paint(Graphics var1, int var2, int var3);

   protected void pointerDragged(int var1, int var2) {
   }

   protected void pointerPressed(int var1, int var2) {
   }

   protected void pointerReleased(int var1, int var2) {
   }

   protected final void repaint() {
      super.repaint();
   }

   protected final void repaint(int var1, int var2, int var3, int var4) {
      this.repaint();
   }

   protected void showNotify() {
   }

   protected void sizeChanged(int var1, int var2) {
   }

   protected boolean traverse(int var1, int var2, int var3, int[] var4) {
      return false;
   }

   protected void traverseOut() {
   }

   int paint(Graphics var1) {
      this.width = this.getPrefContentWidth(-1);
      this.height = this.getPrefContentHeight(-1);
      super.paintContent(var1);
      var1.translate(0, super.getHeight());
      this.paint(var1, this.width, this.height);
      return this.height;
   }

   int getHeight() {
      return super.getHeight() + this.height;
   }

   int traverse(int var1, int var2, int var3, boolean var4) {
      Font var5 = Font.getDefaultFont();
      if (var1 == 1) {
         if (var2 > 0) {
            return var2 % var5.getHeight() == 0 ? -var5.getHeight() : -(var2 % var5.getHeight());
         } else {
            return Integer.MAX_VALUE;
         }
      } else if (var1 == 6) {
         if (var3 < this.getHeight()) {
            return this.getHeight() - var3 < var5.getHeight() ? this.getHeight() - var3 : var5.getHeight();
         } else {
            return Integer.MAX_VALUE;
         }
      } else {
         return 0;
      }
   }
}
