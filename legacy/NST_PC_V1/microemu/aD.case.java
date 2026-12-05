import java.awt.Color;
import java.awt.Component;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import org.microemu.app.ui.swing.RecordStoreManagerDialog;

public final class aD extends DefaultTableCellRenderer {
   private Color a = new Color(240, 240, 240);

   public aD(RecordStoreManagerDialog var1) {
   }

   public final Component getTableCellRendererComponent(JTable var1, Object var2, boolean var3, boolean var4, int var5, int var6) {
      if (var5 % 2 == 0) {
         this.setBackground(Color.WHITE);
      } else {
         this.setBackground(this.a);
      }

      return super.getTableCellRendererComponent(var1, var2, var3, var4, var5, var6);
   }
}
