package org.microemu.app.launcher;

import java.util.Vector;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.List;
import javax.microedition.midlet.MIDlet;
import org.microemu.MIDletEntry;
import org.microemu.app.CommonInterface;

public class Launcher extends MIDlet implements CommandListener {
   protected static final Command CMD_LAUNCH = new Command("Start", 8, 0);
   protected static final String NOMIDLETS = "[no midlets]";
   protected CommonInterface common;
   protected List menuList;
   protected static String midletSuiteName = null;
   protected static Vector midletEntries = new Vector();
   protected MIDlet currentMIDlet = null;

   public Launcher(CommonInterface var1) {
      this.common = var1;
   }

   public String getSuiteName() {
      return midletSuiteName;
   }

   public static void setSuiteName(String var0) {
      midletSuiteName = var0;
   }

   public static void addMIDletEntry(MIDletEntry var0) {
      midletEntries.addElement(var0);
   }

   public static void removeMIDletEntries() {
      midletEntries.removeAllElements();
   }

   public MIDletEntry getSelectedMidletEntry() {
      if (this.menuList != null) {
         int var1 = this.menuList.getSelectedIndex();
         if (!this.menuList.getString(var1).equals("[no midlets]")) {
            return (MIDletEntry)midletEntries.elementAt(var1);
         }
      }

      return null;
   }

   public MIDlet getCurrentMIDlet() {
      return this.currentMIDlet;
   }

   public void setCurrentMIDlet(MIDlet var1) {
      this.currentMIDlet = var1;
   }

   public void destroyApp(boolean var1) {
   }

   public void pauseApp() {
   }

   public void startApp() {
      this.menuList = new List("Launcher", 3);
      this.menuList.addCommand(CMD_LAUNCH);
      this.menuList.setCommandListener(this);
      if (midletEntries.size() == 0) {
         this.menuList.append("[no midlets]", (Image)null);
      } else {
         for(int var1 = 0; var1 < midletEntries.size(); ++var1) {
            this.menuList.append(((MIDletEntry)midletEntries.elementAt(var1)).getName(), (Image)null);
         }
      }

      Display.getDisplay(this).setCurrent(this.menuList);
   }

   public void commandAction(Command var1, Displayable var2) {
      if (var2 == this.menuList && (var1 == List.SELECT_COMMAND || var1 == CMD_LAUNCH) && this.getSelectedMidletEntry() != null) {
         this.common.initMIDlet(true);
      }

   }
}
