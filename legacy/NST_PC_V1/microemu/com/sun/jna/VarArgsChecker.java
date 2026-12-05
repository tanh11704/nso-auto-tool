package com.sun.jna;

import java.lang.reflect.Method;

abstract class VarArgsChecker {
   private VarArgsChecker() {
   }

   static VarArgsChecker create() {
      try {
         Method isVarArgsMethod = Method.class.getMethod("isVarArgs");
         return (VarArgsChecker)(isVarArgsMethod != null ? new RealVarArgsChecker() : new NoVarArgsChecker());
      } catch (SecurityException | NoSuchMethodException var1) {
         return new NoVarArgsChecker();
      }
   }

   abstract boolean isVarArgs(Method var1);

   abstract int fixedArgs(Method var1);

   private static final class RealVarArgsChecker extends VarArgsChecker {
      private RealVarArgsChecker() {
      }

      boolean isVarArgs(Method m) {
         return m.isVarArgs();
      }

      int fixedArgs(Method m) {
         return m.isVarArgs() ? m.getParameterTypes().length - 1 : 0;
      }
   }

   private static final class NoVarArgsChecker extends VarArgsChecker {
      private NoVarArgsChecker() {
      }

      boolean isVarArgs(Method m) {
         return false;
      }

      int fixedArgs(Method m) {
         return 0;
      }
   }
}
