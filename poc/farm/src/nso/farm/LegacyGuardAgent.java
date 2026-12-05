package nso.farm;

import java.io.*;
import java.lang.instrument.*;
import java.nio.file.*;
import java.security.*;
import java.util.*;
import java.util.jar.*;
import nso.poc.launcher.NsoPoc;

/** In-memory patch of the pinned mod's remote server-list fetch; original jars remain untouched. */
public final class LegacyGuardAgent {
    private static volatile boolean installed, fetchBlocked;
    public static void premain(String game, Instrumentation instrumentation) throws Exception {
        if (!NsoPoc.PINNED.get("game.jar").equals(NsoPoc.sha256(Path.of(game))))
            throw new IllegalStateException("UNSUPPORTED_GAME_HASH");
        instrumentation.addTransformer(new ClassFileTransformer() {
            @Override public byte[] transform(ClassLoader loader,String name,Class<?> redef,
                                               ProtectionDomain domain,byte[] bytes) {
                if (!"bv".equals(name)) return null;
                try { byte[] patched=blockFetch(bytes); fetchBlocked=true; return patched; }
                catch (Throwable incompatible) { Runtime.getRuntime().halt(78); return null; }
            }
        });
        installed=true;
    }
    public static void require() {
        if (!installed || !fetchBlocked) throw new IllegalStateException("LEGACY_FETCH_GUARD_REQUIRED");
    }
    public static boolean blocked() { return installed && fetchBlocked; }
    static byte[] blockFetch(byte[] bytes) throws IOException {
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
        copyMembers(in,out,utf,false);
        int changed=copyMembers(in,out,utf,true);
        if(changed!=1)throw new IOException("FETCH_MAPPING_MISMATCH");
        out.write(in.readAllBytes());return buffer.toByteArray();
    }
    private static int copyMembers(DataInputStream in,DataOutputStream out,String[] utf,boolean methods)throws IOException {
        int count=in.readUnsignedShort(),changed=0;out.writeShort(count);
        for(int n=0;n<count;n++) {
            int access=in.readUnsignedShort(),name=in.readUnsignedShort(),descriptor=in.readUnsignedShort(),attributes=in.readUnsignedShort();
            out.writeShort(access);out.writeShort(name);out.writeShort(descriptor);out.writeShort(attributes);
            boolean patch=methods&&"s".equals(utf[name])&&"()Ljava/lang/String;".equals(utf[descriptor]);
            if(patch&&(access&8)==0)throw new IOException("FETCH_NOT_STATIC");
            for(int a=0;a<attributes;a++) {
                int key=in.readUnsignedShort(),length=in.readInt();if(length<0||length>16_000_000)throw new IOException("INVALID_ATTRIBUTE");
                byte[] data=in.readNBytes(length);if(data.length!=length)throw new EOFException();out.writeShort(key);
                if(patch&&"Code".equals(utf[key])) {
                    out.writeInt(14);out.writeShort(1);out.writeShort(0);out.writeInt(2);
                    out.writeByte(1);out.writeByte(176); // aconst_null; areturn
                    out.writeShort(0);out.writeShort(0);changed++;
                }else {out.writeInt(length);out.write(data);}
            }
        }
        return changed;
    }
}
