import java.util.Calendar;
import java.util.Date;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.DateField;
import javax.microedition.lcdui.Displayable;

public final class j implements CommandListener {
   private final DateField a;

   public j(DateField var1) {
      this.a = var1;
   }

   public final void commandAction(Command var1, Displayable var2) {
      if (var1 == DateField.backCommand) {
         this.a.getOwner().currentDisplay.setCurrent(this.a.owner);
      } else {
         if (var1 == DateField.saveCommand) {
            Calendar var4 = Calendar.getInstance();
            Calendar var3;
            (var3 = Calendar.getInstance()).setTime(new Date(0L));
            if (var2 == this.a.dateCanvas) {
               (var2 = this.a.dateCanvas).a.set(1, var2.d);
               var2.a.set(2, var2.b);
               var2.a.set(5, var2.c);
               var4.setTime(var2.a.getTime());
               var3.set(5, var4.get(5));
               var3.set(2, var4.get(2));
               var3.set(1, var4.get(1));
               this.a.date = var3.getTime();
            } else {
               (var2 = this.a.timeCanvas).a.set(11, var2.c);
               var2.a.set(12, var2.b);
               var4.setTime(var2.a.getTime());
               var3.set(11, var4.get(11));
               var3.set(12, var4.get(12));
               this.a.time = var3.getTime();
            }

            this.a.updateDateTimeString();
            this.a.getOwner().currentDisplay.setCurrent(this.a.owner);
         }

      }
   }
}
