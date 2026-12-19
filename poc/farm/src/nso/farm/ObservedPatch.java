package nso.farm;

import java.io.*;
import java.util.*;

/** Append straight-line wrappers; existing native method code, exception tables and frames stay byte-for-byte intact. */
final class ObservedPatch {
    private record Hook(String method,String desc,String callback,int argc){}
    private static final List<Hook> HOOKS=List.of(new Hook("Q","(I)V","pickup",1),new Hook("F","(I)V","use",1),new Hook("b","(III)V","buy",3),new Hook("a","(BIII)V","npc",4));
    private static final class Pool {
        int count;final ByteArrayOutputStream bytes=new ByteArrayOutputStream();final DataOutputStream out=new DataOutputStream(bytes);
        Pool(int count){this.count=count;}
        int utf(String text)throws IOException{int id=count++;out.writeByte(1);out.writeUTF(text);return id;}
        int cls(String name)throws IOException{int utf=utf(name),id=count++;out.writeByte(7);out.writeShort(utf);return id;}
        int ref(int owner,int name,int desc)throws IOException{int pair=count++;out.writeByte(12);out.writeShort(name);out.writeShort(desc);int id=count++;out.writeByte(10);out.writeShort(owner);out.writeShort(pair);return id;}
    }
    static byte[] patch(byte[] original)throws IOException {return wrap(original,HOOKS,false);}
    static byte[] menu(byte[] original)throws IOException {return wrap(original,List.of(new Hook("R","()V","menu",0)),true);}
    private static byte[] wrap(byte[] original,List<Hook> hooks,boolean menu)throws IOException {
        var in=new DataInputStream(new ByteArrayInputStream(original));var buf=new ByteArrayOutputStream();var out=new DataOutputStream(buf);
        if(in.readInt()!=0xcafebabe)throw new IOException("OBSERVATION_MAPPING_MISMATCH");out.writeInt(0xcafebabe);out.writeShort(in.readUnsignedShort());out.writeShort(in.readUnsignedShort());
        int count=in.readUnsignedShort();String[] utf=new String[count];var oldPool=new ByteArrayOutputStream();var cp=new DataOutputStream(oldPool);
        for(int i=1;i<count;i++){int tag=in.readUnsignedByte();cp.writeByte(tag);if(tag==1){utf[i]=in.readUTF();cp.writeUTF(utf[i]);}else{int size=switch(tag){case 3,4,9,10,11,12,17,18->4;case 5,6->8;case 7,8,16,19,20->2;case 15->3;default->throw new IOException("INVALID_CONSTANT_POOL");};cp.write(in.readNBytes(size));if(tag==5||tag==6)i++;}}
        if(Arrays.stream(utf).anyMatch(name->name!=null&&name.startsWith("$nso$observed$")))throw new IOException("OBSERVATION_MAPPING_MISMATCH");
        Pool added=new Pool(count);int callbackClass=added.cls("nso/farm/ObservedHooks"),selfClass=added.cls(menu?"n":"bK"),codeName=added.utf("Code");
        int stackMap=added.utf("StackMapTable");
        Map<Hook,int[]> constants=new LinkedHashMap<>();
        for(Hook hook:hooks){int name=added.utf(hook.method),desc=added.utf(hook.desc),internal=added.utf("$nso$observed$"+hook.method),callback=added.utf(hook.callback);constants.put(hook,new int[]{name,desc,internal,added.ref(callbackClass,callback,hook.callback.equals("pickup")?added.utf("(I)Z"):desc),added.ref(selfClass,internal,desc)});}
        out.writeShort(added.count);out.write(oldPool.toByteArray());out.write(added.bytes.toByteArray());out.write(in.readNBytes(6));int interfaces=in.readUnsignedShort();out.writeShort(interfaces);out.write(in.readNBytes(interfaces*2));copyMembers(in,out);
        int methods=in.readUnsignedShort();out.writeShort(methods+hooks.size());Set<Hook> found=new HashSet<>();
        for(int m=0;m<methods;m++){
            int access=in.readUnsignedShort(),name=in.readUnsignedShort(),desc=in.readUnsignedShort(),attrs=in.readUnsignedShort();Hook selected=null;
            for(Hook h:hooks)if(h.method.equals(utf[name])&&h.desc.equals(utf[desc]))selected=h;
            if(selected!=null){if(((access&8)!=0)!=menu||!found.add(selected))throw new IOException("OBSERVATION_MAPPING_MISMATCH");out.writeShort((access&~5)|2);out.writeShort(constants.get(selected)[2]);}else{out.writeShort(access);out.writeShort(name);}out.writeShort(desc);out.writeShort(attrs);copyAttributes(in,out,attrs);
        }
        if(found.size()!=hooks.size())throw new IOException("OBSERVATION_MAPPING_MISMATCH");
        for(var entry:constants.entrySet()){
            Hook hook=entry.getKey();int[] ids=entry.getValue();var body=new ByteArrayOutputStream();var code=new DataOutputStream(body);
            boolean pickup=hook.callback.equals("pickup");
            if(pickup){
                // iload_1; invokestatic pickup; ifeq return; aload_0; iload_1; invokespecial Q
                code.writeByte(27);code.writeByte(184);code.writeShort(ids[3]);
                code.writeByte(153);code.writeShort(8);code.writeByte(42);code.writeByte(27);
                code.writeByte(183);code.writeShort(ids[4]);
            }else if(menu){
                code.writeByte(184);code.writeShort(ids[4]);
                code.writeByte(184);code.writeShort(ids[3]);
            }else{
            for(int i=1;i<=hook.argc;i++){if(i<=3)code.writeByte(26+i);else{code.writeByte(21);code.writeByte(i);}}
            code.writeByte(184);code.writeShort(ids[3]);code.writeByte(42);
            for(int i=1;i<=hook.argc;i++){if(i<=3)code.writeByte(26+i);else{code.writeByte(21);code.writeByte(i);}}
            code.writeByte(183);code.writeShort(ids[4]);}
            code.writeByte(177);byte[] instructions=body.toByteArray();
            out.writeShort(menu?9:17);out.writeShort(ids[0]);out.writeShort(ids[1]);out.writeShort(1);out.writeShort(codeName);out.writeInt(12+instructions.length+(pickup?9:0));out.writeShort(hook.argc+1);out.writeShort(hook.argc+1);out.writeInt(instructions.length);out.write(instructions);out.writeShort(0);out.writeShort(pickup?1:0);
            if(pickup){out.writeShort(stackMap);out.writeInt(3);out.writeShort(1);out.writeByte(12);}
        }
        out.write(in.readAllBytes());return buf.toByteArray();
    }
    private static void copyAttributes(DataInputStream in,DataOutputStream out,int attrs)throws IOException{for(int i=0;i<attrs;i++){out.writeShort(in.readUnsignedShort());int n=in.readInt();if(n<0||n>16_000_000)throw new IOException("INVALID_ATTRIBUTE");out.writeInt(n);out.write(in.readNBytes(n));}}
    private static void copyMembers(DataInputStream in,DataOutputStream out)throws IOException{int count=in.readUnsignedShort();out.writeShort(count);for(int i=0;i<count;i++){out.write(in.readNBytes(6));int attrs=in.readUnsignedShort();out.writeShort(attrs);copyAttributes(in,out,attrs);}}
}
