package org.microemu.device.ui;

import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.Item;

public interface FormUI extends DisplayableUI {
   int append(Image var1);

   int append(Item var1);

   int append(String var1);

   void delete(int var1);

   void deleteAll();

   void insert(int var1, Item var2);

   void set(int var1, Item var2);
}
