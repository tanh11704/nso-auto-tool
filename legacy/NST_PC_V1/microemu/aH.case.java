import javax.swing.text.AttributeSet;
import javax.swing.text.PlainDocument;

final class aH extends PlainDocument {
   private final aG a;

   aH(aG var1) {
      this.a = var1;
   }

   public final void insertString(int var1, String var2, AttributeSet var3) {
      if (var2 != null) {
         char[] var4 = var2.toCharArray();

         for(int var5 = 0; var5 < var4.length; ++var5) {
            if (!Character.isDigit(var4[var5])) {
               return;
            }
         }

         String var7 = this.getText(0, this.getLength());
         super.insertString(var1, var2, var3);
         if ((var1 = Integer.parseInt(this.getText(0, this.getLength()))) < aG.a(this.a) | var1 > aG.b(this.a)) {
            this.replace(0, this.getLength(), var7, var3);
         }

      }
   }
}
