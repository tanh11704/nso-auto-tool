package com.sun.jna;

import com.sun.jna.internal.Cleaner;
import java.io.Closeable;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;

public class CallbackReference extends WeakReference implements Closeable {
   static final Map callbackMap = new WeakHashMap();
   static final Map directCallbackMap = new WeakHashMap();
   static final Map pointerCallbackMap = new WeakHashMap();
   static final Map allocations = Collections.synchronizedMap(new WeakHashMap());
   private static final Map allocatedMemory = new ConcurrentHashMap();
   private static final Method PROXY_CALLBACK_METHOD;
   private static final Class DLL_CALLBACK_CLASS;
   private static final Map initializers;
   Cleaner.Cleanable cleanable;
   Pointer cbstruct;
   Pointer trampoline;
   CallbackProxy proxy;
   Method method;
   int callingConvention;

   static CallbackThreadInitializer setCallbackThreadInitializer(Callback cb, CallbackThreadInitializer initializer) {
      synchronized(initializers) {
         return initializer != null ? (CallbackThreadInitializer)initializers.put(cb, initializer) : (CallbackThreadInitializer)initializers.remove(cb);
      }
   }

   private static ThreadGroup initializeThread(Callback cb, AttachOptions args) {
      CallbackThreadInitializer init = null;
      if (cb instanceof DefaultCallbackProxy) {
         cb = ((DefaultCallbackProxy)cb).getCallback();
      }

      synchronized(initializers) {
         init = (CallbackThreadInitializer)initializers.get(cb);
      }

      ThreadGroup group = null;
      if (init != null) {
         group = init.getThreadGroup(cb);
         args.name = init.getName(cb);
         args.daemon = init.isDaemon(cb);
         args.detach = init.detach(cb);
         args.write();
      }

      return group;
   }

   public static Callback getCallback(Class type, Pointer p) {
      return getCallback(type, p, false);
   }

   private static Callback getCallback(Class type, Pointer p, boolean direct) {
      if (p == null) {
         return null;
      } else if (!type.isInterface()) {
         throw new IllegalArgumentException("Callback type must be an interface");
      } else {
         Map<Callback, CallbackReference> map = direct ? directCallbackMap : callbackMap;
         synchronized(pointerCallbackMap) {
            Reference<Callback>[] array = (Reference[])pointerCallbackMap.get(p);
            Callback cb = getTypeAssignableCallback(type, array);
            if (cb != null) {
               return cb;
            } else {
               cb = createCallback(type, p);
               pointerCallbackMap.put(p, addCallbackToArray(cb, array));
               map.remove(cb);
               return cb;
            }
         }
      }
   }

   private static Callback getTypeAssignableCallback(Class type, Reference[] array) {
      if (array != null) {
         for(int i = 0; i < array.length; ++i) {
            Callback cb = (Callback)array[i].get();
            if (cb != null && type.isAssignableFrom(cb.getClass())) {
               return cb;
            }
         }
      }

      return null;
   }

   private static Reference[] addCallbackToArray(Callback cb, Reference[] array) {
      int reqArraySize = 1;
      if (array != null) {
         for(int i = 0; i < array.length; ++i) {
            if (array[i].get() == null) {
               array[i] = null;
            } else {
               ++reqArraySize;
            }
         }
      }

      Reference<Callback>[] newArray = new Reference[reqArraySize];
      int nidx = 0;
      if (array != null) {
         for(int i = 0; i < array.length; ++i) {
            if (array[i] != null) {
               newArray[nidx++] = array[i];
            }
         }
      }

      newArray[nidx] = new WeakReference(cb);
      return newArray;
   }

   private static Callback createCallback(Class type, Pointer p) {
      int ctype = AltCallingConvention.class.isAssignableFrom(type) ? 63 : 0;
      Map<String, Object> foptions = new HashMap(Native.getLibraryOptions(type));
      foptions.put("invoking-method", getCallbackMethod(type));
      NativeFunctionHandler h = new NativeFunctionHandler(p, ctype, foptions);
      return (Callback)Proxy.newProxyInstance(type.getClassLoader(), new Class[]{type}, h);
   }

   private CallbackReference(Callback callback, int callingConvention, boolean direct) {
      super(callback);
      TypeMapper mapper = Native.getTypeMapper(callback.getClass());
      this.callingConvention = callingConvention;
      boolean ppc = Platform.isPPC();
      if (direct) {
         Method m = getCallbackMethod(callback);
         Class<?>[] ptypes = m.getParameterTypes();

         for(int i = 0; i < ptypes.length; ++i) {
            if (ppc && (ptypes[i] == Float.TYPE || ptypes[i] == Double.TYPE)) {
               direct = false;
               break;
            }

            if (mapper != null && mapper.getFromNativeConverter(ptypes[i]) != null) {
               direct = false;
               break;
            }
         }

         if (mapper != null && mapper.getToNativeConverter(m.getReturnType()) != null) {
            direct = false;
         }
      }

      String encoding = Native.getStringEncoding(callback.getClass());
      long peer = 0L;
      if (direct) {
         this.method = getCallbackMethod(callback);
         Class<?>[] nativeParamTypes = this.method.getParameterTypes();
         Class<?> returnType = this.method.getReturnType();
         int flags = 1;
         if (DLL_CALLBACK_CLASS != null && DLL_CALLBACK_CLASS.isInstance(callback)) {
            flags |= 2;
         }

         peer = Native.createNativeCallback(callback, this.method, nativeParamTypes, returnType, callingConvention, flags, encoding);
      } else {
         if (callback instanceof CallbackProxy) {
            this.proxy = (CallbackProxy)callback;
         } else {
            this.proxy = new DefaultCallbackProxy(getCallbackMethod(callback), mapper, encoding);
         }

         Class<?>[] nativeParamTypes = this.proxy.getParameterTypes();
         Class<?> returnType = this.proxy.getReturnType();
         if (mapper != null) {
            for(int i = 0; i < nativeParamTypes.length; ++i) {
               FromNativeConverter rc = mapper.getFromNativeConverter(nativeParamTypes[i]);
               if (rc != null) {
                  nativeParamTypes[i] = rc.nativeType();
               }
            }

            ToNativeConverter tn = mapper.getToNativeConverter(returnType);
            if (tn != null) {
               returnType = tn.nativeType();
            }
         }

         for(int i = 0; i < nativeParamTypes.length; ++i) {
            nativeParamTypes[i] = this.getNativeType(nativeParamTypes[i]);
            if (!isAllowableNativeType(nativeParamTypes[i])) {
               String msg = "Callback argument " + nativeParamTypes[i] + " requires custom type conversion";
               throw new IllegalArgumentException(msg);
            }
         }

         returnType = this.getNativeType(returnType);
         if (!isAllowableNativeType(returnType)) {
            String msg = "Callback return type " + returnType + " requires custom type conversion";
            throw new IllegalArgumentException(msg);
         }

         int flags = DLL_CALLBACK_CLASS != null && DLL_CALLBACK_CLASS.isInstance(callback) ? 2 : 0;
         peer = Native.createNativeCallback(this.proxy, PROXY_CALLBACK_METHOD, nativeParamTypes, returnType, callingConvention, flags, encoding);
      }

      this.cbstruct = peer != 0L ? new Pointer(peer) : null;
      if (peer != 0L) {
         allocatedMemory.put(peer, new WeakReference(this));
         this.cleanable = Cleaner.getCleaner().register(this, new CallbackReferenceDisposer(this.cbstruct));
      }

   }

   private Class getNativeType(Class cls) {
      if (Structure.class.isAssignableFrom(cls)) {
         Structure.validate(cls);
         if (!Structure.ByValue.class.isAssignableFrom(cls)) {
            return Pointer.class;
         }
      } else {
         if (NativeMapped.class.isAssignableFrom(cls)) {
            return NativeMappedConverter.getInstance(cls).nativeType();
         }

         if (cls == String.class || cls == WString.class || cls == String[].class || cls == WString[].class || Callback.class.isAssignableFrom(cls)) {
            return Pointer.class;
         }
      }

      return cls;
   }

   private static Method checkMethod(Method m) {
      if (m.getParameterTypes().length > 256) {
         String msg = "Method signature exceeds the maximum parameter count: " + m;
         throw new UnsupportedOperationException(msg);
      } else {
         return m;
      }
   }

   static Class findCallbackClass(Class type) {
      if (!Callback.class.isAssignableFrom(type)) {
         throw new IllegalArgumentException(type.getName() + " is not derived from com.sun.jna.Callback");
      } else if (type.isInterface()) {
         return type;
      } else {
         Class<?>[] ifaces = type.getInterfaces();
         int i = 0;

         while(true) {
            if (i < ifaces.length) {
               if (!Callback.class.isAssignableFrom(ifaces[i])) {
                  ++i;
                  continue;
               }

               try {
                  getCallbackMethod(ifaces[i]);
                  return ifaces[i];
               } catch (IllegalArgumentException var4) {
               }
            }

            if (Callback.class.isAssignableFrom(type.getSuperclass())) {
               return findCallbackClass(type.getSuperclass());
            }

            return type;
         }
      }
   }

   private static Method getCallbackMethod(Callback callback) {
      return getCallbackMethod(findCallbackClass(callback.getClass()));
   }

   private static Method getCallbackMethod(Class cls) {
      Method[] pubMethods = cls.getDeclaredMethods();
      Method[] classMethods = cls.getMethods();
      Set<Method> pmethods = new HashSet(Arrays.asList(pubMethods));
      pmethods.retainAll(Arrays.asList(classMethods));
      Iterator<Method> i = pmethods.iterator();

      while(i.hasNext()) {
         Method m = (Method)i.next();
         if (Callback.FORBIDDEN_NAMES.contains(m.getName())) {
            i.remove();
         }
      }

      Method[] methods = (Method[])pmethods.toArray(new Method[0]);
      if (methods.length == 1) {
         return checkMethod(methods[0]);
      } else {
         for(int i = 0; i < methods.length; ++i) {
            Method m = methods[i];
            if ("callback".equals(m.getName())) {
               return checkMethod(m);
            }
         }

         String msg = "Callback must implement a single public method, or one public method named 'callback'";
         throw new IllegalArgumentException(msg);
      }
   }

   private void setCallbackOptions(int options) {
      this.cbstruct.setInt((long)Native.POINTER_SIZE, options);
   }

   public Pointer getTrampoline() {
      if (this.trampoline == null) {
         this.trampoline = this.cbstruct.getPointer(0L);
      }

      return this.trampoline;
   }

   public void close() {
      if (this.cleanable != null) {
         this.cleanable.clean();
      }

      this.cbstruct = null;
   }

   /** @deprecated */
   @Deprecated
   protected void dispose() {
      this.close();
   }

   static void disposeAll() {
      for(Reference r : new LinkedList(allocatedMemory.values())) {
         CallbackReference ref = (CallbackReference)r.get();
         if (ref != null) {
            ref.close();
         }
      }

   }

   private Callback getCallback() {
      return (Callback)this.get();
   }

   private static Pointer getNativeFunctionPointer(Callback cb) {
      if (Proxy.isProxyClass(cb.getClass())) {
         Object handler = Proxy.getInvocationHandler(cb);
         if (handler instanceof NativeFunctionHandler) {
            return ((NativeFunctionHandler)handler).getPointer();
         }
      }

      return null;
   }

   public static Pointer getFunctionPointer(Callback cb) {
      return getFunctionPointer(cb, false);
   }

   private static Pointer getFunctionPointer(Callback cb, boolean direct) {
      Pointer fp = null;
      if (cb == null) {
         return null;
      } else if ((fp = getNativeFunctionPointer(cb)) != null) {
         return fp;
      } else {
         Map<String, ?> options = Native.getLibraryOptions(cb.getClass());
         int callingConvention = cb instanceof AltCallingConvention ? 63 : (options != null && options.containsKey("calling-convention") ? (Integer)options.get("calling-convention") : 0);
         Map<Callback, CallbackReference> map = direct ? directCallbackMap : callbackMap;
         synchronized(pointerCallbackMap) {
            CallbackReference cbref = (CallbackReference)map.get(cb);
            if (cbref == null) {
               cbref = new CallbackReference(cb, callingConvention, direct);
               map.put(cb, cbref);
               pointerCallbackMap.put(cbref.getTrampoline(), addCallbackToArray(cb, (Reference[])null));
               if (initializers.containsKey(cb)) {
                  cbref.setCallbackOptions(1);
               }
            }

            return cbref.getTrampoline();
         }
      }
   }

   private static boolean isAllowableNativeType(Class cls) {
      return cls == Void.TYPE || cls == Void.class || cls == Boolean.TYPE || cls == Boolean.class || cls == Byte.TYPE || cls == Byte.class || cls == Short.TYPE || cls == Short.class || cls == Character.TYPE || cls == Character.class || cls == Integer.TYPE || cls == Integer.class || cls == Long.TYPE || cls == Long.class || cls == Float.TYPE || cls == Float.class || cls == Double.TYPE || cls == Double.class || Structure.ByValue.class.isAssignableFrom(cls) && Structure.class.isAssignableFrom(cls) || Pointer.class.isAssignableFrom(cls);
   }

   private static Pointer getNativeString(Object value, boolean wide) {
      if (value != null) {
         NativeString ns = new NativeString(value.toString(), wide);
         allocations.put(value, ns);
         return ns.getPointer();
      } else {
         return null;
      }
   }

   static {
      try {
         PROXY_CALLBACK_METHOD = CallbackProxy.class.getMethod("callback", Object[].class);
      } catch (Exception var2) {
         throw new Error("Error looking up CallbackProxy.callback() method");
      }

      if (Platform.isWindows()) {
         try {
            DLL_CALLBACK_CLASS = Class.forName("com.sun.jna.win32.DLLCallback");
         } catch (ClassNotFoundException e) {
            throw new Error("Error loading DLLCallback class", e);
         }
      } else {
         DLL_CALLBACK_CLASS = null;
      }

      initializers = new WeakHashMap();
   }

   static class AttachOptions extends Structure {
      public static final List FIELDS = createFieldsOrder(new String[]{"daemon", "detach", "name"});
      public boolean daemon;
      public boolean detach;
      public String name;

      AttachOptions() {
         this.setStringEncoding("utf8");
      }

      protected List getFieldOrder() {
         return FIELDS;
      }
   }

   private class DefaultCallbackProxy implements CallbackProxy {
      private final Method callbackMethod;
      private ToNativeConverter toNative;
      private final FromNativeConverter[] fromNative;
      private final String encoding;

      public DefaultCallbackProxy(Method callbackMethod, TypeMapper mapper, String encoding) {
         this.callbackMethod = callbackMethod;
         this.encoding = encoding;
         Class<?>[] argTypes = callbackMethod.getParameterTypes();
         Class<?> returnType = callbackMethod.getReturnType();
         this.fromNative = new FromNativeConverter[argTypes.length];
         if (NativeMapped.class.isAssignableFrom(returnType)) {
            this.toNative = NativeMappedConverter.getInstance(returnType);
         } else if (mapper != null) {
            this.toNative = mapper.getToNativeConverter(returnType);
         }

         for(int i = 0; i < this.fromNative.length; ++i) {
            if (NativeMapped.class.isAssignableFrom(argTypes[i])) {
               this.fromNative[i] = new NativeMappedConverter(argTypes[i]);
            } else if (mapper != null) {
               this.fromNative[i] = mapper.getFromNativeConverter(argTypes[i]);
            }
         }

         if (!callbackMethod.isAccessible()) {
            try {
               callbackMethod.setAccessible(true);
            } catch (SecurityException var8) {
               throw new IllegalArgumentException("Callback method is inaccessible, make sure the interface is public: " + callbackMethod);
            }
         }

      }

      public Callback getCallback() {
         return CallbackReference.this.getCallback();
      }

      private Object invokeCallback(Object[] args) {
         Class<?>[] paramTypes = this.callbackMethod.getParameterTypes();
         Object[] callbackArgs = new Object[args.length];

         for(int i = 0; i < args.length; ++i) {
            Class<?> type = paramTypes[i];
            Object arg = args[i];
            if (this.fromNative[i] != null) {
               FromNativeContext context = new CallbackParameterContext(type, this.callbackMethod, args, i);
               callbackArgs[i] = this.fromNative[i].fromNative(arg, context);
            } else {
               callbackArgs[i] = this.convertArgument(arg, type);
            }
         }

         Object result = null;
         Callback cb = this.getCallback();
         if (cb != null) {
            try {
               result = this.convertResult(this.callbackMethod.invoke(cb, callbackArgs));
            } catch (IllegalAccessException | IllegalArgumentException e) {
               Native.getCallbackExceptionHandler().uncaughtException(cb, e);
            } catch (InvocationTargetException e) {
               Native.getCallbackExceptionHandler().uncaughtException(cb, e.getTargetException());
            }
         }

         for(int i = 0; i < callbackArgs.length; ++i) {
            if (callbackArgs[i] instanceof Structure && !(callbackArgs[i] instanceof Structure.ByValue)) {
               ((Structure)callbackArgs[i]).autoWrite();
            }
         }

         return result;
      }

      public Object callback(Object[] args) {
         try {
            return this.invokeCallback(args);
         } catch (Throwable t) {
            Native.getCallbackExceptionHandler().uncaughtException(this.getCallback(), t);
            return null;
         }
      }

      private Object convertArgument(Object value, Class dstType) {
         if (value instanceof Pointer) {
            if (dstType == String.class) {
               value = ((Pointer)value).getString(0L, this.encoding);
            } else if (dstType == WString.class) {
               value = new WString(((Pointer)value).getWideString(0L));
            } else if (dstType == String[].class) {
               value = ((Pointer)value).getStringArray(0L, this.encoding);
            } else if (dstType == WString[].class) {
               value = ((Pointer)value).getWideStringArray(0L);
            } else if (Callback.class.isAssignableFrom(dstType)) {
               value = CallbackReference.getCallback(dstType, (Pointer)value);
            } else if (Structure.class.isAssignableFrom(dstType)) {
               if (Structure.ByValue.class.isAssignableFrom(dstType)) {
                  Structure s = Structure.newInstance(dstType);
                  byte[] buf = new byte[s.size()];
                  ((Pointer)value).read(0L, (byte[])buf, 0, buf.length);
                  s.getPointer().write(0L, (byte[])buf, 0, buf.length);
                  s.read();
                  value = s;
               } else {
                  Structure s = Structure.newInstance(dstType, (Pointer)value);
                  s.conditionalAutoRead();
                  value = s;
               }
            }
         } else if ((Boolean.TYPE == dstType || Boolean.class == dstType) && value instanceof Number) {
            value = Function.valueOf(((Number)value).intValue() != 0);
         }

         return value;
      }

      private Object convertResult(Object value) {
         if (this.toNative != null) {
            value = this.toNative.toNative(value, new CallbackResultContext(this.callbackMethod));
         }

         if (value == null) {
            return null;
         } else {
            Class<?> cls = value.getClass();
            if (Structure.class.isAssignableFrom(cls)) {
               return Structure.ByValue.class.isAssignableFrom(cls) ? value : ((Structure)value).getPointer();
            } else if (cls != Boolean.TYPE && cls != Boolean.class) {
               if (cls != String.class && cls != WString.class) {
                  if (cls != String[].class && cls != WString[].class) {
                     return Callback.class.isAssignableFrom(cls) ? CallbackReference.getFunctionPointer((Callback)value) : value;
                  } else {
                     StringArray sa = cls == String[].class ? new StringArray((String[])value, this.encoding) : new StringArray((WString[])value);
                     CallbackReference.allocations.put(value, sa);
                     return sa;
                  }
               } else {
                  return CallbackReference.getNativeString(value, cls == WString.class);
               }
            } else {
               return Boolean.TRUE.equals(value) ? Function.INTEGER_TRUE : Function.INTEGER_FALSE;
            }
         }
      }

      public Class[] getParameterTypes() {
         return this.callbackMethod.getParameterTypes();
      }

      public Class getReturnType() {
         return this.callbackMethod.getReturnType();
      }
   }

   private static class NativeFunctionHandler implements InvocationHandler {
      private final Function function;
      private final Map options;

      public NativeFunctionHandler(Pointer address, int callingConvention, Map options) {
         this.options = options;
         this.function = new Function(address, callingConvention, (String)options.get("string-encoding"));
      }

      public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
         if (Library.Handler.OBJECT_TOSTRING.equals(method)) {
            String str = "Proxy interface to " + this.function;
            Method m = (Method)this.options.get("invoking-method");
            Class<?> cls = CallbackReference.findCallbackClass(m.getDeclaringClass());
            str = str + " (" + cls.getName() + ")";
            return str;
         } else if (Library.Handler.OBJECT_HASHCODE.equals(method)) {
            return this.hashCode();
         } else if (Library.Handler.OBJECT_EQUALS.equals(method)) {
            Object o = args[0];
            return o != null && Proxy.isProxyClass(o.getClass()) ? Function.valueOf(Proxy.getInvocationHandler(o) == this) : Boolean.FALSE;
         } else {
            if (Function.isVarArgs(method)) {
               args = Function.concatenateVarArgs(args);
            }

            return this.function.invoke(method.getReturnType(), args, this.options);
         }
      }

      public Pointer getPointer() {
         return this.function;
      }
   }

   private static final class CallbackReferenceDisposer implements Runnable {
      private Pointer cbstruct;

      public CallbackReferenceDisposer(Pointer cbstruct) {
         this.cbstruct = cbstruct;
      }

      public synchronized void run() {
         if (this.cbstruct != null) {
            try {
               Native.freeNativeCallback(this.cbstruct.peer);
            } finally {
               CallbackReference.allocatedMemory.remove(this.cbstruct.peer);
               this.cbstruct.peer = 0L;
               this.cbstruct = null;
            }
         }

      }
   }
}
