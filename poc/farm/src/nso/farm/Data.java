package nso.farm;
import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.PosixFilePermissions;
import java.util.*;
import nso.poc.common.Json;
/** Strict, bounded JSON reader for persisted profiles and untrusted HTTP requests. */
public final class Data {
    private final String text;
    private int p, depth;
    private Data(String s,int limit) {
        text=s;
        if(s.length()>limit) throw new IllegalArgumentException("JSON_TOO_LARGE");
    }
    public static Object parse(String s) {
        return parse(s,65536);
    }
    /** Explicit larger limit, only for trusted local worker replies that carry a frame. */
    public static Object parse(String s,int limit) {
        Data r=new Data(s,limit);
        Object v=r.value();
        r.ws();
        if(r.p!=s.length()) r.bad();
        return v;
    }
    @SuppressWarnings("unchecked") public static Map<String,Object> map(Object v) {
        if(!(v instanceof Map)) throw new IllegalArgumentException("EXPECTED_OBJECT");
        return (Map<String,Object>)v;
    }
    public static Map<String,Object> object(String s) {
        return map(parse(s));
    }
    public static Map<String,Object> object(String s,int limit) {
        return map(parse(s,limit));
    }
    public static Map<String,Object> section(Map<String,Object> m,String k) {
        return map(m.get(k));
    }
    public static String str(Map<String,Object> m,String k) {
        Object v=m.get(k);
        if(!(v instanceof String)) throw new IllegalArgumentException("STRING_REQUIRED: "+k);
        return (String)v;
    }
    public static boolean bool(Map<String,Object> m,String k) {
        Object v=m.get(k);
        if(!(v instanceof Boolean)) throw new IllegalArgumentException("BOOLEAN_REQUIRED: "+k);
        return (Boolean)v;
    }
    public static int integer(Map<String,Object> m,String k,int min,int max) {
        Object v=m.get(k);
        if(!(v instanceof Long || v instanceof Integer) || ((Number)v).longValue()<min || ((Number)v).longValue()>max) throw new IllegalArgumentException("INVALID_NUMBER: "+k);
        return ((Number)v).intValue();
    }
    public static Map<String,Object> copy(Map<String,Object> m) {
        return object(Json.write(m));
    }
    public static void privateDir(Path p) throws IOException {
        Files.createDirectories(p);
        Files.setPosixFilePermissions(p,PosixFilePermissions.fromString("rwx------"));
    }
    public static void save(Path p,String s) throws IOException {
        privateDir(p.getParent());
        Path temp=Files.createTempFile(p.getParent(),".write-",".tmp",PosixFilePermissions.asFileAttribute(PosixFilePermissions.fromString("rw-------")));
        try {
            Files.writeString(temp,s);
            Files.move(temp,p,StandardCopyOption.ATOMIC_MOVE,StandardCopyOption.REPLACE_EXISTING);
        } finally {
            Files.deleteIfExists(temp);
        }
    }
    private void ws(){
        while(p<text.length() && " \n\r\t".indexOf(text.charAt(p))>=0)p++;
    }
    private void bad(){
        throw new IllegalArgumentException("INVALID_JSON at "+p);
    }
    private char take(){
        if(p>=text.length())bad();
        return text.charAt(p++);
    }
    private Object value(){
        ws();
        if(++depth>32)bad();
        Object v;
        char c=take();
        if(c=='{'){
            Map<String,Object> m=new LinkedHashMap<>();
            ws();
            if(p<text.length()&&text.charAt(p)=='}'){
                p++;
                v=m;
            }else{
                while(true){
                    ws();
                    if(take()!='"')bad();
                    String k=string();
                    ws();
                    if(take()!=':')bad();
                    if(m.containsKey(k))bad();
                    m.put(k,value());
                    ws();
                    char end=take();
                    if(end=='}')break;
                    if(end!=',')bad();
                }
                v=m;
            }
        }
        else if(c=='['){
            List<Object> l=new ArrayList<>();
            ws();
            if(p<text.length()&&text.charAt(p)==']')p++;
            else while(true){
                l.add(value());
                ws();
                char end=take();
                if(end==']')break;
                if(end!=',')bad();
            }
            v=l;
        }
        else if(c=='"')v=string();
        else if(c=='t'&&literal("rue"))v=true;
        else if(c=='f'&&literal("alse"))v=false;
        else if(c=='n'&&literal("ull"))v=null;
        else {
            int start=p-1;
            while(p<text.length()&&" \r\n\t,]}".indexOf(text.charAt(p))<0)p++;
            String n=text.substring(start,p);
            if(!n.matches("-?(0|[1-9][0-9]*)(\\.[0-9]+)?([eE][+-]?[0-9]+)?"))bad();
            try{
                if(n.contains(".")||n.contains("e")||n.contains("E"))v=Double.valueOf(n);
                else v=Long.valueOf(n);
            }catch(NumberFormatException e){
                bad();
                return null;
            }
        }
        depth--;
        return v;
    }
    private boolean literal(String s){
        if(!text.startsWith(s,p))bad();
        p+=s.length();
        return true;
    }
    private String string(){
        StringBuilder b=new StringBuilder();
        while(true){
            char c=take();
            if(c=='"')return b.toString();
            if(c<32)bad();
            if(c=='\\'){
                c=take();
                switch(c){
                    case '"':case '\\':case '/':break;
                    case 'b':c='\b';
                    break;
                    case 'f':c='\f';
                    break;
                    case 'n':c='\n';
                    break;
                    case 'r':c='\r';
                    break;
                    case 't':c='\t';
                    break;
                    case 'u':try{
                        c=(char)Integer.parseInt(text.substring(p,p+4),16);
                        p+=4;
                    }catch(RuntimeException e){
                        bad();
                    }
                    break;
                    default:bad();
                }
            }
            b.append(c);
        }
    }
}
