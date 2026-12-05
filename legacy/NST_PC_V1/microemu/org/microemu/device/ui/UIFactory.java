package org.microemu.device.ui;

import javax.microedition.lcdui.Alert;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.List;
import javax.microedition.lcdui.TextBox;

public interface UIFactory {
   EventDispatcher createEventDispatcher(Display var1);

   AlertUI createAlertUI(Alert var1);

   CanvasUI createCanvasUI(Canvas var1);

   CommandUI createCommandUI(Command var1);

   FormUI createFormUI(Form var1);

   ListUI createListUI(List var1);

   TextBoxUI createTextBoxUI(TextBox var1);
}
