package nso.farm;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
/** macOS Keychain. Secret values only cross stdin, never process arguments or logs. */
public interface Secrets {
    void put(String ref,char[] secret)throws Exception;
    boolean has(String ref)throws Exception;
    char[] read(String ref)throws Exception;
    void delete(String ref)throws Exception;
    final class Keychain implements Secrets {
        private static String quote(String s){
            if(s.indexOf('\0')>=0||s.indexOf('\n')>=0||s.indexOf('\r')>=0)throw new IllegalArgumentException("INVALID_SECRET");
            return "\""+s.replace("\\","\\\\").replace("\"","\\\"")+"\"";
        }
        private static String account(String ref){
            if(!ref.matches("(slot-[0-9]{2,3}|proxy-[a-zA-Z0-9_-]{1,40})"))throw new IllegalArgumentException("INVALID_SECRET_REF");
            return ref;
        }
        public void put(String ref,char[] secret)throws Exception {
            if(secret.length==0||secret.length>1024)throw new IllegalArgumentException("INVALID_SECRET_LENGTH");
            try {
                Process p=new ProcessBuilder("/usr/bin/security","-i").redirectOutput(ProcessBuilder.Redirect.DISCARD).redirectError(ProcessBuilder.Redirect.DISCARD).start();
                try(var out=new OutputStreamWriter(p.getOutputStream(),StandardCharsets.UTF_8)){
                    out.write("add-generic-password -U -s nso-farm -a "+quote(account(ref))+" -w "+quote(new String(secret))+"\n");
                }
                if(!p.waitFor(10,java.util.concurrent.TimeUnit.SECONDS)){
                    p.destroyForcibly();
                    throw new IOException("KEYCHAIN_TIMEOUT");
                }
                if(p.exitValue()!=0||!has(ref))throw new IOException("KEYCHAIN_WRITE_FAILED");
            }finally{
                Arrays.fill(secret,'\0');
            }
        }
        public char[] read(String ref)throws Exception {
            Process p=new ProcessBuilder("/usr/bin/security","find-generic-password","-w","-s","nso-farm","-a",account(ref))
                .redirectError(ProcessBuilder.Redirect.DISCARD).start();
            var task=java.util.concurrent.CompletableFuture.supplyAsync(()->{
                try {return p.getInputStream().readNBytes(8193);}catch(IOException e){throw new java.io.UncheckedIOException(e);}
            });
            byte[] bytes=null;
            try {
                if(!p.waitFor(10,java.util.concurrent.TimeUnit.SECONDS)){p.destroyForcibly();throw new IOException("KEYCHAIN_TIMEOUT");}
                bytes=task.get(1,java.util.concurrent.TimeUnit.SECONDS);
                if(p.exitValue()!=0)throw new IOException("CREDENTIALS_REQUIRED");
                if(bytes.length>8192)throw new IOException("INVALID_SECRET_LENGTH");
                String text=new String(bytes,StandardCharsets.UTF_8);
                if(text.endsWith("\n"))text=text.substring(0,text.length()-1);
                return text.toCharArray();
            }finally {if(bytes!=null)Arrays.fill(bytes,(byte)0);p.destroy();}
        }
        public boolean has(String ref)throws Exception {
            return run("find-generic-password",account(ref))==0;
        }
        public void delete(String ref)throws Exception{
            if(has(ref)&&run("delete-generic-password",account(ref))!=0)throw new IOException("KEYCHAIN_DELETE_FAILED");
        }
        private int run(String cmd,String ref)throws Exception {
            Process p=new ProcessBuilder("/usr/bin/security",cmd,"-s","nso-farm","-a",ref).redirectOutput(ProcessBuilder.Redirect.DISCARD).redirectError(ProcessBuilder.Redirect.DISCARD).start();
            if(!p.waitFor(10,java.util.concurrent.TimeUnit.SECONDS)){
                p.destroyForcibly();
                throw new IOException("KEYCHAIN_TIMEOUT");
            }
            return p.exitValue();
        }
    }
    final class Memory implements Secrets {
        private final Map<String,char[]> values=new HashMap<>();
        public synchronized void put(String r,char[] s){
            delete(r);
            values.put(r,s.clone());
            Arrays.fill(s,'\0');
        }
        public synchronized char[] read(String r)throws IOException {
            char[] value=values.get(r);if(value==null)throw new IOException("CREDENTIALS_REQUIRED");return value.clone();
        }
        public synchronized boolean has(String r){
            return values.containsKey(r);
        }
        public synchronized void delete(String r){
            char[] old=values.remove(r);
            if(old!=null)Arrays.fill(old,'\0');
        }
    }
}
