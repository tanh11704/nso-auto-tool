package javax.microedition.lcdui;

public class Spacer extends Item {
   public Spacer(int var1, int var2) {
      super((String)null);
      this.setMinimumSize(var1, var2);
   }

   public void setLabel(String var1) {
      throw new IllegalStateException("Spacer items can't have labels");
   }

   public void addCommand(Command var1) {
      throw new IllegalStateException("Spacer items can't have commands");
   }

   public void setDefaultCommand(Command var1) {
      throw new IllegalStateException("Spacer items can't have commands");
   }

   public void setMinimumSize(int var1, int var2) {
      if (var1 < 0 || var2 < 0) {
         throw new IllegalArgumentException();
      }
   }

   int paint(Graphics var1) {
      return 0;
   }
}
