package nso.farm;

import java.io.*;
import java.lang.instrument.*;
import java.nio.file.*;
import java.security.*;
import java.util.*;
import java.util.jar.*;
import nso.poc.launcher.NsoPoc;

/**
 * In-memory patches of the pinned mod; original jars remain untouched.
 * Always: the remote server-list fetch (bv.s) returns null. Optional (-Dnso.farm.hideHud=true): the in-game info column
 * (bP.x(aL): effect icons, auto status lines, task hints, notices) draws nothing, freeing the map view.
 * Each patch is pinned by class, name, descriptor and static-ness; any mismatch halts the worker (fail closed).
 */
public final class LegacyGuardAgent {
    private static volatile boolean installed, fetchBlocked, hudHidden,observationHooked;
    public static void premain(String game, Instrumentation instrumentation) throws Exception {
        String expected = System.getProperty("nso.farm.gameSha256", NsoPoc.PINNED.get("game.jar"));
        if (!expected.equals(NsoPoc.sha256(Path.of(game))))
            throw new IllegalStateException("UNSUPPORTED_GAME_HASH");
        boolean hideHud=Boolean.getBoolean("nso.farm.hideHud");
        instrumentation.addTransformer(new ClassFileTransformer() {
            @Override public byte[] transform(ClassLoader loader,String name,Class<?> redef,
                                               ProtectionDomain domain,byte[] bytes) {
                try {
                    if ("n".equals(name)&&Boolean.getBoolean("nso.desktop")&&loader instanceof org.microemu.app.classloader.MIDletClassLoader){
                        if(loader instanceof org.microemu.app.classloader.MIDletClassLoader midlet)
                            midlet.disableClassPreporcessing(ObservedHooks.class);
                        return ObservedPatch.menu(bytes);
                    }
                    if ("bK".equals(name)) {
                        // The MIDlet loader isolates game classes. Delegate this callback to the worker's loader.
                        if(loader instanceof org.microemu.app.classloader.MIDletClassLoader midlet)
                            midlet.disableClassPreporcessing(ObservedHooks.class);
                        byte[] patched=ObservedPatch.patch(bytes);observationHooked=true;return patched;}
                    if ("bv".equals(name)) { byte[] patched=blockFetch(bytes); fetchBlocked=true; return patched; }
                    if (hideHud&&"bP".equals(name)) { byte[] patched=hideHud(bytes); hudHidden=true; return patched; }
                    return null;
                } catch (Throwable incompatible) { Runtime.getRuntime().halt(78); return null; }
            }
        });
        installed=true;
    }
    public static void require() {
        if (!installed || !fetchBlocked) throw new IllegalStateException("LEGACY_FETCH_GUARD_REQUIRED");
    }
    public static void requireObservation(){require();if(!observationHooked)throw new IllegalStateException("OBSERVATION_HOOK_REQUIRED");}
    public static boolean blocked() { return installed && fetchBlocked; }
    /** True once the game's info column was patched out (only when requested). */
    public static boolean hudHidden() { return hudHidden; }

    static byte[] blockFetch(byte[] bytes) throws IOException {
        return replaceBody(bytes,"s","()Ljava/lang/String;",true,new byte[]{1,(byte)176},1,0,"FETCH"); // aconst_null; areturn
    }
    static byte[] hideHud(byte[] bytes) throws IOException {
        return replaceBody(bytes,"x","(LaL;)V",false,new byte[]{(byte)177},0,2,"HUD");                   // return
    }

    /**
     * Copy a class file, replacing the Code attribute of exactly one method (name + descriptor) with straight-line code
     * (no branches, so no StackMapTable is needed even for version 50+ classes).
     */
    static byte[] replaceBody(byte[] bytes,String method,String descriptor,boolean isStatic,byte[] code,int maxStack,int maxLocals,String what) throws IOException {
        var in=new DataInputStream(new ByteArrayInputStream(bytes));
        var buffer=new ByteArrayOutputStream();var out=new DataOutputStream(buffer);
        if(in.readInt()!=0xcafebabe)throw new IOException("INVALID_CLASS");
        out.writeInt(0xcafebabe);out.writeShort(in.readUnsignedShort());out.writeShort(in.readUnsignedShort());
        int count=in.readUnsignedShort();out.writeShort(count);String[] utf=new String[count];
        for(int i=1;i<count;i++) {
            int tag=in.readUnsignedByte();out.writeByte(tag);
            if(tag==1){String s=in.readUTF();utf[i]=s;out.writeUTF(s);continue;}
            int length=switch(tag){case 3,4,9,10,11,12,17,18->4;case 5,6->8;case 7,8,16,19,20->2;case 15->3;default->throw new IOException("INVALID_CONSTANT_POOL");};
            out.write(in.readNBytes(length));if(tag==5||tag==6)i++;
        }
        out.write(in.readNBytes(6));int interfaces=in.readUnsignedShort();out.writeShort(interfaces);out.write(in.readNBytes(interfaces*2));
        copyMembers(in,out,utf,null,null,false,null,0,0,what);
        int changed=copyMembers(in,out,utf,method,descriptor,isStatic,code,maxStack,maxLocals,what);
        if(changed!=1)throw new IOException(what+"_MAPPING_MISMATCH");
        out.write(in.readAllBytes());return buffer.toByteArray();
    }
    private static int copyMembers(DataInputStream in,DataOutputStream out,String[] utf,String method,String descriptor,boolean isStatic,
                                   byte[] code,int maxStack,int maxLocals,String what)throws IOException {
        int count=in.readUnsignedShort(),changed=0;out.writeShort(count);
        for(int n=0;n<count;n++) {
            int access=in.readUnsignedShort(),name=in.readUnsignedShort(),desc=in.readUnsignedShort(),attributes=in.readUnsignedShort();
            out.writeShort(access);out.writeShort(name);out.writeShort(desc);out.writeShort(attributes);
            boolean patch=method!=null&&method.equals(utf[name])&&descriptor.equals(utf[desc]);
            if(patch&&((access&8)!=0)!=isStatic)throw new IOException(what+"_STATIC_MISMATCH");
            for(int a=0;a<attributes;a++) {
                int key=in.readUnsignedShort(),length=in.readInt();if(length<0||length>16_000_000)throw new IOException("INVALID_ATTRIBUTE");
                byte[] data=in.readNBytes(length);if(data.length!=length)throw new EOFException();out.writeShort(key);
                if(patch&&"Code".equals(utf[key])) {
                    out.writeInt(12+code.length);out.writeShort(maxStack);out.writeShort(maxLocals);out.writeInt(code.length);
                    out.write(code);
                    out.writeShort(0);out.writeShort(0);changed++; // no exception table, no attributes
                }else {out.writeInt(length);out.write(data);}
            }
        }
        return changed;
    }
}
