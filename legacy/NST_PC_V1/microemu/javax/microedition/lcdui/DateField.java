package javax.microedition.lcdui;

import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

public class DateField extends Item {
   public static final int DATE = 1;
   public static final int TIME = 2;
   public static final int DATE_TIME = 3;
   public Date date;
   public Date time;
   String label;
   int mode;
   ChoiceGroup dateTime;
   public .i dateCanvas;
   public .z timeCanvas;
   public static Command saveCommand = new Command("Save", 4, 0);
   public static Command backCommand = new Command("Back", 2, 0);
   CommandListener dateTimeListener;

   public DateField(String var1, int var2) {
      this(var1, var2, (TimeZone)null);
   }

   public DateField(String var1, int var2, TimeZone var3) {
      super((String)null);
      this.dateTimeListener = new .j(this);
      this.label = var1;
      this.setInputMode(var2);
      this.dateCanvas = new .i();
      this.dateCanvas.addCommand(saveCommand);
      this.dateCanvas.addCommand(backCommand);
      this.dateCanvas.setCommandListener(this.dateTimeListener);
      this.timeCanvas = new .z();
      this.timeCanvas.addCommand(saveCommand);
      this.timeCanvas.addCommand(backCommand);
      this.timeCanvas.setCommandListener(this.dateTimeListener);
   }

   public Date getDate() {
      return this.date;
   }

   public void setDate(Date var1) {
      this.date = var1;
      this.updateDateTimeString();
   }

   public int getInputMode() {
      return this.mode;
   }

   public void setInputMode(int var1) {
      if (var1 > 0 && var1 <= 3) {
         this.mode = var1;
         this.dateTime = new ChoiceGroup(this.label, 3, false);
         if ((var1 & 1) != 0) {
            this.dateTime.append("[date]", (Image)null);
         }

         if ((var1 & 2) != 0) {
            this.dateTime.append("[time]", (Image)null);
         }

      } else {
         throw new IllegalArgumentException();
      }
   }

   boolean isFocusable() {
      return true;
   }

   int getHeight() {
      return super.getHeight() + this.dateTime.getHeight();
   }

   int paint(Graphics var1) {
      super.paintContent(var1);
      var1.translate(0, super.getHeight());
      this.dateTime.paint(var1);
      var1.translate(0, -super.getHeight());
      return this.getHeight();
   }

   void setFocus(boolean var1) {
      super.setFocus(var1);
      this.dateTime.setFocus(var1);
   }

   boolean select() {
      this.dateTime.select();
      if (this.dateTime.getSelectedIndex() == 0 && (this.mode & 1) != 0) {
         if (this.date != null) {
            this.dateCanvas.a(this.date);
         } else {
            this.dateCanvas.a(new Date());
         }

         this.getOwner().currentDisplay.setCurrent(this.dateCanvas);
      } else {
         if (this.time != null) {
            this.timeCanvas.a(this.time);
         } else {
            Calendar var1;
            (var1 = Calendar.getInstance()).set(1, 1970);
            var1.set(2, 0);
            var1.set(5, 1);
            var1.set(11, 12);
            var1.set(12, 0);
            var1.set(13, 0);
            this.timeCanvas.a(var1.getTime());
         }

         this.getOwner().currentDisplay.setCurrent(this.timeCanvas);
      }

      return true;
   }

   int traverse(int var1, int var2, int var3, boolean var4) {
      return this.dateTime.traverse(var1, var2, var3, var4);
   }

   private String formatDate() {
      if (this.date == null) {
         return "[date]";
      } else {
         Calendar var1;
         (var1 = Calendar.getInstance()).setTime(this.date);
         int var2 = var1.get(5);
         int var3 = var1.get(2) + 1;
         int var4 = var1.get(1);
         return Integer.toString(var2) + "-" + var3 + "-" + var4;
      }
   }

   private String formatTime() {
      if (this.time == null) {
         return "[time]";
      } else {
         Calendar var1;
         (var1 = Calendar.getInstance()).setTime(this.time);
         int var2 = var1.get(11);
         int var3 = var1.get(12);
         return Integer.toString(var2) + ":" + (var3 < 10 ? "0" : "") + var3;
      }
   }

   public void updateDateTimeString() {
      if ((this.mode & 1) != 0) {
         this.dateTime.set(0, this.formatDate(), (Image)null);
      }

      if ((this.mode & 2) != 0) {
         this.dateTime.set((this.mode & 1) != 0 ? 1 : 0, this.formatTime(), (Image)null);
      }

   }
}
