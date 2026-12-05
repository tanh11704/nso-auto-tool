package javax.microedition.lcdui;

public class Gauge extends Item {
   static int HEIGHT = 15;
   int value;
   int maxValue;
   boolean interactive;
   public static final int INDEFINITE = -1;
   public static final int CONTINUOUS_IDLE = 0;
   public static final int INCREMENTAL_IDLE = 1;
   public static final int CONTINUOUS_RUNNING = 2;
   public static final int INCREMENTAL_UPDATING = 3;
   private int indefiniteFrame;
   private static final int IDEFINITE_FRAMES = 4;
   static int PAINT_TIMEOUT = 500;
   int prefWidth;
   int prefHeight;

   public Gauge(String var1, boolean var2, int var3, int var4) {
      super(var1);
      this.interactive = var2;
      this.setMaxValue(var3);
      this.setValue(var4);
   }

   public void setValue(int var1) {
      if (this.hasIndefiniteRange()) {
         if (var1 != 0 && var1 != 2 && var1 != 1 && var1 != 3) {
            throw new IllegalArgumentException();
         } else if (var1 == 3 && this.value == 3) {
            this.updateIndefiniteFrame();
         } else {
            this.value = var1;
            this.repaint();
         }
      } else {
         if (var1 < 0) {
            var1 = 0;
         }

         if (var1 > this.maxValue) {
            var1 = this.maxValue;
         }

         this.value = var1;
         this.repaint();
      }
   }

   public int getValue() {
      return this.value;
   }

   public void setMaxValue(int var1) {
      if (var1 > 0) {
         this.maxValue = var1;
         this.setValue(this.getValue());
      } else if (this.isInteractive()) {
         throw new IllegalArgumentException();
      } else if (var1 != -1) {
         throw new IllegalArgumentException();
      } else if (this.maxValue != -1) {
         this.maxValue = -1;
         this.value = 1;
         this.repaint();
      }
   }

   public int getMaxValue() {
      return this.maxValue;
   }

   public boolean isInteractive() {
      return this.interactive;
   }

   public boolean hasIndefiniteRange() {
      return !this.isInteractive() && this.getMaxValue() == -1;
   }

   public void updateIndefiniteFrame() {
      if (this.hasIndefiniteRange() && (this.getValue() == 2 || this.getValue() == 3)) {
         if (this.indefiniteFrame + 1 < 4) {
            ++this.indefiniteFrame;
         } else {
            this.indefiniteFrame = 0;
         }

         this.repaint();
      }

   }

   int getHeight() {
      return super.getHeight() + HEIGHT;
   }

   boolean isFocusable() {
      return this.interactive;
   }

   void keyPressed(int var1) {
      if (Display.getGameAction(var1) == 2 && this.value > 0) {
         --this.value;
         this.repaint();
      } else {
         if (Display.getGameAction(var1) == 5 && this.value < this.maxValue) {
            ++this.value;
            this.repaint();
         }

      }
   }

   int paint(Graphics var1) {
      super.paintContent(var1);
      var1.translate(0, super.getHeight());
      if (this.hasFocus()) {
         var1.drawRect(2, 2, this.owner.getWidth() - 5, HEIGHT - 5);
      }

      if (this.hasIndefiniteRange()) {
         if (this.getValue() != 0 && this.getValue() != 1) {
            int var5;
            int var3 = ((var5 = (this.owner.getWidth() - 8 << 1) / 4) >>> 1) * this.indefiniteFrame;
            int var4 = 0;
            if (var3 + var5 > this.owner.getWidth() - 8) {
               var4 = var3 + var5 - (this.owner.getWidth() - 8);
               var5 -= var4;
            }

            var1.fillRect(var3 + 4, 4, var5, HEIGHT - 8);
            if (var4 != 0) {
               var1.fillRect(4, 4, var4, HEIGHT - 8);
            }
         } else {
            int var2 = this.owner.getWidth() - 9;
            var1.drawRect(4, 4, var2, HEIGHT - 9);
         }
      } else {
         int var6 = (this.owner.getWidth() - 8) * this.value / this.maxValue;
         var1.fillRect(4, 4, var6, HEIGHT - 8);
      }

      var1.translate(0, -super.getHeight());
      return this.getHeight();
   }

   int traverse(int var1, int var2, int var3, boolean var4) {
      if (var1 == 1) {
         return var2 > 0 ? -var2 : Integer.MAX_VALUE;
      } else if (var1 == 6) {
         return this.getHeight() > var3 ? this.getHeight() - var3 : Integer.MAX_VALUE;
      } else {
         return 0;
      }
   }

   public void setPreferredSize(int var1, int var2) {
      Screen var3;
      if ((var3 = this.getOwner()) == null || !(var3 instanceof Alert)) {
         super.setPreferredSize(var1, var2);
      }
   }

   public void setLayout(int var1) {
      if (this.owner == null || !(this.owner instanceof Alert)) {
         super.setLayout(var1);
      }
   }

   public void setLabel(String var1) {
      if (this.owner == null || !(this.owner instanceof Alert)) {
         super.setLabel(var1);
      }
   }

   public void addCommand(Command var1) {
      if (this.owner == null || !(this.owner instanceof Alert)) {
         super.addCommand(var1);
      }
   }

   public void setDefaultCommand(Command var1) {
      if (this.owner == null || !(this.owner instanceof Alert)) {
         super.setDefaultCommand(var1);
      }
   }

   public void setItemCommandListener(ItemCommandListener var1) {
      if (this.owner == null || !(this.owner instanceof Alert)) {
         super.setItemCommandListener(var1);
      }
   }
}
