package org.microemu.midp.media.audio;

import javax.microedition.media.control.ToneControl;

public class PCToneControl implements ToneControl {
   public byte[] sequence;

   public void setSequence(byte[] var1) {
      this.sequence = var1;
   }

   public byte[] getSequence() {
      return this.sequence;
   }
}
