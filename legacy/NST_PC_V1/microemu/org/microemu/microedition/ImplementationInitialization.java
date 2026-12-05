package org.microemu.microedition;

import java.util.Map;

public interface ImplementationInitialization {
   String PARAM_EMULATOR_ID = "emulatorID";

   void registerImplementation(Map var1);

   void notifyMIDletStart();

   void notifyMIDletDestroyed();
}
