package org.microemu.device.impl;

public abstract class Shape implements Cloneable {
   public Object clone() {
      return super.clone();
   }

   public abstract Rectangle getBounds();

   public abstract boolean contains(int var1, int var2);
}
