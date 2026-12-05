import java.util.TimerTask;
import org.microemu.app.Main;

public abstract class at extends TimerTask {
   protected int a;

   public at(Main var1, int var2) {
      this.a = var2;
   }
}
