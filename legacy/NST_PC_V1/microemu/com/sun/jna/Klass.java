package com.sun.jna;

import java.lang.reflect.InvocationTargetException;

abstract class Klass {
   private Klass() {
   }

   public static Object newInstance(Class klass) {
      try {
         return klass.getDeclaredConstructor().newInstance();
      } catch (IllegalArgumentException | InstantiationException | NoSuchMethodException | SecurityException | IllegalAccessException e) {
         String msg = "Can't create an instance of " + klass + ", requires a public no-arg constructor: " + e;
         throw new IllegalArgumentException(msg, e);
      } catch (InvocationTargetException e) {
         if (e.getCause() instanceof RuntimeException) {
            throw (RuntimeException)e.getCause();
         } else {
            String msg = "Can't create an instance of " + klass + ", requires a public no-arg constructor: " + e;
            throw new IllegalArgumentException(msg, e);
         }
      }
   }
}
