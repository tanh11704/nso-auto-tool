package org.microemu.device.j2se;

import java.awt.event.KeyEvent;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.Vector;
import javax.microedition.lcdui.Command;
import org.microemu.DisplayAccess;
import org.microemu.MIDletAccess;
import org.microemu.MIDletBridge;
import org.microemu.device.DeviceFactory;
import org.microemu.device.InputMethodEvent;
import org.microemu.device.impl.ButtonDetaultDeviceKeyCodes;
import org.microemu.device.impl.ButtonName;
import org.microemu.device.impl.InputMethodImpl;
import org.microemu.device.impl.SoftButton;
import org.microemu.device.impl.ui.CommandManager;
import org.microemu.util.ThreadUtils;

public class J2SEInputMethod extends InputMethodImpl {
   private boolean a;
   private Timer b = ThreadUtils.createTimer("InputKeyReleasedDelayTimer");
   private List c = new Vector();

   public int getGameAction(int var1) {
      Iterator var2 = DeviceFactory.getDevice().getButtons().iterator();

      while(var2.hasNext()) {
         J2SEButton var3;
         if ((var3 = (J2SEButton)var2.next()).getKeyCode() == var1) {
            return ButtonDetaultDeviceKeyCodes.getGameAction(var3.getFunctionalName());
         }
      }

      return 0;
   }

   public int getKeyCode(int var1) {
      return J2SEDeviceButtonsHelper.getButton(ButtonDetaultDeviceKeyCodes.getButtonNameByGameAction(var1)).getKeyCode();
   }

   public String getKeyName(int var1) {
      Iterator var2 = DeviceFactory.getDevice().getButtons().iterator();

      while(var2.hasNext()) {
         J2SEButton var3;
         if ((var3 = (J2SEButton)var2.next()).getKeyCode() == var1) {
            return var3.getName();
         }
      }

      return Character.toString((char)var1);
   }

   protected boolean fireInputMethodListener(J2SEButton var1, char var2) {
      MIDletAccess var3;
      if ((var3 = MIDletBridge.getMIDletAccess()) == null) {
         return false;
      } else {
         DisplayAccess var12;
         if ((var12 = var3.getDisplayAccess()) == null) {
            return false;
         } else {
            int var4 = var2;
            if (var1 != null && var2 == 0) {
               var4 = var1.getKeyCode();
            }

            if (this.inputMethodListener == null) {
               var12.keyPressed(var4);
               return true;
            } else if (var1 == null) {
               return true;
            } else {
               ButtonName var14;
               if ((var14 = var1.getFunctionalName()) != ButtonName.UP && var14 != ButtonName.DOWN) {
                  int var13 = this.inputMethodListener.getCaretPosition();
                  if (var1.isModeChange()) {
                     switch (this.inputMethodListener.getConstraints() & 65535) {
                        case 0:
                        case 1:
                        case 4:
                           if (this.getInputMode() == 1) {
                              this.setInputMode(2);
                           } else if (this.getInputMode() == 2) {
                              this.setInputMode(3);
                           } else if (this.getInputMode() == 3) {
                              this.setInputMode(1);
                           }

                           synchronized(this) {
                              if (this.lastButton != null) {
                                 ++var13;
                                 this.lastButton = null;
                                 this.lastButtonCharIndex = -1;
                              }
                           }

                           InputMethodEvent var23 = new InputMethodEvent(1, var13, this.inputMethodListener.getText());
                           this.inputMethodListener.caretPositionChanged(var23);
                        case 2:
                        case 3:
                        default:
                           return true;
                     }
                  } else if (var14 != ButtonName.LEFT && var14 != ButtonName.RIGHT) {
                     if (var14 == ButtonName.BACK_SPACE) {
                        String var22 = "";
                        synchronized(this) {
                           if (this.lastButton != null) {
                              ++var13;
                              this.lastButton = null;
                              this.lastButtonCharIndex = -1;
                           }

                           if (var13 > 0) {
                              --var13;
                              if (var13 > 0) {
                                 var22 = var22 + this.inputMethodListener.getText().substring(0, var13);
                              }

                              if (var13 < this.inputMethodListener.getText().length() - 1) {
                                 var22 = var22 + this.inputMethodListener.getText().substring(var13 + 1);
                              }
                           }
                        }

                        if (!validate(var22, this.inputMethodListener.getConstraints())) {
                           return true;
                        } else {
                           InputMethodEvent var18 = new InputMethodEvent(2, var13, var22);
                           this.inputMethodListener.inputMethodTextChanged(var18);
                           var18 = new InputMethodEvent(1, var13, var22);
                           this.inputMethodListener.caretPositionChanged(var18);
                           return true;
                        }
                     } else if (var14 == ButtonName.DELETE) {
                        String var21 = this.inputMethodListener.getText();
                        synchronized(this) {
                           if (this.lastButton != null) {
                              this.lastButton = null;
                              this.lastButtonCharIndex = -1;
                           }

                           if (var13 != this.inputMethodListener.getText().length()) {
                              var21 = this.inputMethodListener.getText().substring(0, var13) + this.inputMethodListener.getText().substring(var13 + 1);
                           }
                        }

                        if (!validate(var21, this.inputMethodListener.getConstraints())) {
                           return true;
                        } else {
                           InputMethodEvent var16 = new InputMethodEvent(2, var13, var21);
                           this.inputMethodListener.inputMethodTextChanged(var16);
                           var16 = new InputMethodEvent(1, var13, var21);
                           this.inputMethodListener.caretPositionChanged(var16);
                           return true;
                        }
                     } else {
                        if (this.inputMethodListener.getText().length() < this.maxSize) {
                           StringBuffer var20 = new StringBuffer(this.inputMethodListener.getText());
                           synchronized(this) {
                              label169: {
                                 ++this.lastButtonCharIndex;
                                 char[] var6 = this.filterConstraints(this.filterInputMode(var1.getChars(this.getInputMode())));
                                 if (var2 != 0) {
                                    var20.append(var2);
                                    ++var13;
                                 } else if (var6.length > 0) {
                                    if (this.lastButtonCharIndex == var6.length) {
                                       if (var6.length == 1) {
                                          if (this.lastButton != null) {
                                             ++var13;
                                          }

                                          this.lastButton = null;
                                       } else {
                                          this.lastButtonCharIndex = 0;
                                       }
                                    }

                                    if (this.lastButton != var1) {
                                       if (this.lastButton != null) {
                                          ++var13;
                                       }

                                       if (var20.length() < var13) {
                                          var20.append(var6[0]);
                                       } else {
                                          var20.insert(var13, var6[0]);
                                       }

                                       this.lastButton = var1;
                                       this.lastButtonCharIndex = 0;
                                    } else {
                                       var20.setCharAt(var13, var6[this.lastButtonCharIndex]);
                                       this.lastButton = var1;
                                    }
                                    break label169;
                                 }

                                 this.lastButton = null;
                                 this.lastButtonCharIndex = -1;
                              }

                              this.resetKey = false;
                              this.notify();
                           }

                           if (!validate(var20.toString(), this.inputMethodListener.getConstraints())) {
                              return false;
                           }

                           InputMethodEvent var15 = new InputMethodEvent(2, var13, var20.toString());
                           this.inputMethodListener.inputMethodTextChanged(var15);
                        }

                        return false;
                     }
                  } else {
                     synchronized(this) {
                        if (var14 == ButtonName.LEFT && var13 > 0) {
                           --var13;
                        } else if (var14 == ButtonName.RIGHT && var13 < this.inputMethodListener.getText().length()) {
                           ++var13;
                        }

                        this.lastButton = null;
                        this.lastButtonCharIndex = -1;
                     }

                     InputMethodEvent var5 = new InputMethodEvent(1, var13, this.inputMethodListener.getText());
                     this.inputMethodListener.caretPositionChanged(var5);
                     return true;
                  }
               } else {
                  var12.keyPressed(var1.getKeyCode());
                  return true;
               }
            }
         }
      }
   }

   public void buttonTyped(J2SEButton var1) {
      if (!this.a) {
         ;
      }
   }

   public void clipboardPaste(String var1) {
      if (this.inputMethodListener != null && this.inputMethodListener.getText() != null && this.inputMethodListener.getText().length() + var1.length() <= this.maxSize) {
         this.insertText(var1);
      }

      this.a = true;
   }

   public void buttonPressed(J2SEButton var1, char var2) {
      int var3 = var2;
      if (var1 != null && var2 == 0) {
         var3 = var1.getKeyCode();
      }

      this.a = false;
      if (DeviceFactory.getDevice().hasRepeatEvents()) {
         if (this.c.contains(var3)) {
            MIDletAccess var8;
            if ((var8 = MIDletBridge.getMIDletAccess()) == null) {
               return;
            }

            DisplayAccess var9;
            if ((var9 = var8.getDisplayAccess()) == null) {
               return;
            }

            var9.keyRepeated(var3);
            this.a = true;
            return;
         }

         this.c.add(var3);
      }

      boolean var4 = DeviceFactory.getDevice().getDeviceDisplay().isFullScreenMode();
      Command var7;
      if (var1 instanceof SoftButton && !var4 && (var7 = ((SoftButton)var1).getCommand()) != null) {
         MIDletAccess var5;
         if ((var5 = MIDletBridge.getMIDletAccess()) != null) {
            DisplayAccess var6;
            if ((var6 = var5.getDisplayAccess()) != null) {
               if (var7.equals(CommandManager.CMD_MENU)) {
                  CommandManager.getInstance().commandAction(var7);
               } else {
                  var6.commandAction(var7, var6.getCurrent());
               }

               this.a = true;
            }
         }
      } else if (this.fireInputMethodListener(var1, var2)) {
         this.a = true;
      }
   }

   public void buttonReleased(J2SEButton var1, char var2) {
      int var3 = var2;
      if (var1 != null && var2 == 0) {
         var3 = var1.getKeyCode();
      }

      if (DeviceFactory.getDevice().hasRepeatEvents()) {
         this.c.remove(var3);
         this.b.schedule(new .bV(this, var3), 50L);
      } else {
         MIDletAccess var4;
         if ((var4 = MIDletBridge.getMIDletAccess()) != null) {
            DisplayAccess var5;
            if ((var5 = var4.getDisplayAccess()) != null) {
               var5.keyReleased(var3);
               this.a = false;
            }
         }
      }
   }

   public J2SEButton getButton(KeyEvent var1) {
      J2SEButton var2;
      if ((var2 = J2SEDeviceButtonsHelper.getButton(var1)) != null) {
         return var2;
      } else {
         if (this.getInputMode() != 1) {
            Enumeration var3 = DeviceFactory.getDevice().getButtons().elements();

            while(var3.hasMoreElements()) {
               if ((var2 = (J2SEButton)var3.nextElement()).isChar(var1.getKeyChar(), this.getInputMode())) {
                  return var2;
               }
            }
         }

         return null;
      }
   }

   public static boolean a(J2SEInputMethod var0, boolean var1) {
      return var0.a = false;
   }
}
