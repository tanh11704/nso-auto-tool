package nso.farm;

import java.lang.reflect.*;
import java.util.*;

/** One reflection implementation for all obfuscated member descriptors. */
public final class LegacyAccess {
    private final ClassLoader loader;
    public LegacyAccess(ClassLoader loader) { this.loader = loader; }
    public Class<?> type(String name) throws ClassNotFoundException { return Class.forName(name,true,loader); }
    public Field field(String owner,String name,Class<?> type) throws Exception {
        for (Field f : type(owner).getDeclaredFields()) if (f.getName().equals(name) && f.getType() == type) {
            f.setAccessible(true); return f;
        }
        throw new NoSuchFieldException("MAPPING_MISMATCH: " + owner + "." + name + ":" + type.getTypeName());
    }
    public Object get(String owner,String name,Class<?> type,Object receiver) throws Exception {
        return field(owner,name,type).get(receiver);
    }
    public void put(String owner,String name,Class<?> type,Object receiver,Object value) throws Exception {
        Field f = field(owner,name,type); f.set(receiver,value);
        if (!Objects.deepEquals(f.get(receiver),value)) throw new IllegalStateException("READBACK_FAILED");
    }
    public Method method(String owner,String name,Class<?> result,Class<?>... parameters) throws Exception {
        for (Method m : type(owner).getDeclaredMethods())
            if (m.getName().equals(name) && m.getReturnType() == result && Arrays.equals(m.getParameterTypes(),parameters)) {
                m.setAccessible(true); return m;
            }
        throw new NoSuchMethodException("MAPPING_MISMATCH: " + owner + "." + name);
    }
    public Object invoke(String owner,String name,Class<?> result,Object receiver,Class<?>[] parameters,Object... args) throws Exception {
        try { return method(owner,name,result,parameters).invoke(receiver,args); }
        catch (InvocationTargetException e) { throw new IllegalStateException("LEGACY_CALL_FAILED",e.getCause()); }
    }
    public List<Object> list(Object vector) throws Exception {
        if (vector == null) return List.of();
        Method size=vector.getClass().getMethod("size"), at=vector.getClass().getMethod("elementAt",int.class);
        List<Object> result=new ArrayList<>();
        synchronized(vector) { for (int n=0;n<(int)size.invoke(vector);n++) result.add(at.invoke(vector,n)); }
        return result;
    }
}
