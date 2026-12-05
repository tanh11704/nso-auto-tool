package javax.microedition.lcdui;

public abstract class Screen extends Displayable {
   Screen(String var1) {
      super(var1);
   }

   void scroll(int var1) {
      this.viewPortY += this.traverse(var1, this.viewPortY, this.viewPortY + this.viewPortHeight);
      this.repaint();
   }

   abstract int traverse(int var1, int var2, int var3);

   void keyPressed(int var1) {
      if ((var1 = Display.getGameAction(var1)) == 1 || var1 == 6) {
         this.viewPortY += this.traverse(var1, this.viewPortY, this.viewPortY + this.viewPortHeight);
         this.repaint();
      }

   }

   void hideNotify() {
      super.hideNotify();
   }

   void keyRepeated(int var1) {
      this.keyPressed(var1);
   }

   final void paint(Graphics var1) {
      int var2 = 0;
      if (this.viewPortY == 0) {
         this.currentDisplay.setScrollUp(false);
      } else {
         this.currentDisplay.setScrollUp(true);
      }

      var1.setGrayScale(255);
      var1.fillRect(0, 0, this.getWidth(), this.getHeight());
      var1.setGrayScale(0);
      if (this.getTicker() != null) {
         var2 = 0 + this.getTicker().paintContent(var1);
      }

      var1.translate(0, var2);
      .w var4 = new .w(this.getTitle());
      int var5 = var2 + var4.a(var1);
      var1.drawLine(0, var4.b(), this.getWidth(), var4.b());
      ++var5;
      var1.translate(0, var5 - var2);
      var1.setClip(0, 0, this.getWidth(), this.getHeight() - var5);
      var1.translate(0, -this.viewPortY);
      var2 = var5 + this.paintContent(var1);
      var1.translate(0, this.viewPortY);
      if (var2 - this.viewPortY > this.getHeight()) {
         this.currentDisplay.setScrollDown(true);
      } else {
         this.currentDisplay.setScrollDown(false);
      }

      var1.translate(0, -var5);
   }

   abstract int paintContent(Graphics var1);

   public void repaint() {
      super.repaint();
   }

   void showNotify() {
      this.viewPortY = 0;
      super.showNotify();
   }
}
