package nso.farm;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
/**
 * Credential store. macOS: Keychain (values only cross stdin, never process arguments or logs). Linux: {@link FileStore},
 * AES-256-GCM files under the farm state, keyed by a systemd credential or an owner-only key file.
 */
public interface Secrets {
    void put(String ref,char[] secret)throws Exception;
    boolean has(String ref)throws Exception;
    char[] read(String ref)throws Exception;
    void delete(String ref)throws Exception;
    static String checkRef(String ref){
        if(ref==null||!ref.matches("(notify|slot-[0-9]{2,3}|proxy-[a-zA-Z0-9_-]{1,40}|account-acc-[a-f0-9]{8})"))throw new IllegalArgumentException("INVALID_SECRET_REF");
        return ref;
    }
    /** The store for this host; an unsupported platform is refused rather than falling back to plain text. */
    static Secrets forPlatform(java.nio.file.Path farmRoot){
        switch(nso.poc.common.Platform.os()){
            case MACOS:return new Keychain();
            case LINUX:return FileStore.forFarm(farmRoot);
            default:throw new IllegalStateException("UNSUPPORTED_PLATFORM");
        }
    }
    final class Keychain implements Secrets {
        private static String quote(String s){
            if(s.indexOf('\0')>=0||s.indexOf('\n')>=0||s.indexOf('\r')>=0)throw new IllegalArgumentException("INVALID_SECRET");
            return "\""+s.replace("\\","\\\\").replace("\"","\\\"")+"\"";
        }
        private static String account(String ref){
            return checkRef(ref);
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
    /**
     * Encrypted files for hosts without a Keychain (Linux VPS). Each ref is {@code <dir>/<ref>.sec} (0600):
     * "NSO1" | 12-byte IV | AES-256-GCM(secret, AAD = ref). The 32-byte key comes from the systemd credential
     * {@code $CREDENTIALS_DIRECTORY/nso-farm.key} when present, otherwise from {@code <farm>/secret.key}, created
     * owner-only on first use. A key or directory readable by group/others is refused.
     */
    final class FileStore implements Secrets {
        static final String SYSTEMD_CREDENTIAL="nso-farm.key";
        private static final byte[] MAGIC={'N','S','O','1'};
        private final java.nio.file.Path dir,keyFile;
        private final boolean createKey;
        public FileStore(java.nio.file.Path dir,java.nio.file.Path keyFile,boolean createKey){
            this.dir=dir;this.keyFile=keyFile;this.createKey=createKey;
        }
        static FileStore forFarm(java.nio.file.Path farmRoot){
            String credentials=System.getenv("CREDENTIALS_DIRECTORY");
            if(credentials!=null&&!credentials.isEmpty()){
                java.nio.file.Path key=java.nio.file.Path.of(credentials,SYSTEMD_CREDENTIAL);
                if(java.nio.file.Files.exists(key))return new FileStore(farmRoot.resolve("secrets"),key,false);
            }
            return new FileStore(farmRoot.resolve("secrets"),farmRoot.resolve("secret.key"),true);
        }
        private static void ownerOnly(java.nio.file.Path p,String code)throws IOException{
            var perms=java.nio.file.Files.getPosixFilePermissions(p,java.nio.file.LinkOption.NOFOLLOW_LINKS);
            for(var bad:new java.nio.file.attribute.PosixFilePermission[]{
                java.nio.file.attribute.PosixFilePermission.GROUP_READ,java.nio.file.attribute.PosixFilePermission.GROUP_WRITE,java.nio.file.attribute.PosixFilePermission.GROUP_EXECUTE,
                java.nio.file.attribute.PosixFilePermission.OTHERS_READ,java.nio.file.attribute.PosixFilePermission.OTHERS_WRITE,java.nio.file.attribute.PosixFilePermission.OTHERS_EXECUTE})
                if(perms.contains(bad))throw new IOException(code);
        }
        /** Systemd 255+ mounts credential files root:root 0440 with a POSIX ACL mask granting the unit user read-only access. */
        private static void systemdCredentialPerms(java.nio.file.Path p,String code)throws IOException{
            var perms=java.nio.file.Files.getPosixFilePermissions(p,java.nio.file.LinkOption.NOFOLLOW_LINKS);
            for(var bad:new java.nio.file.attribute.PosixFilePermission[]{
                java.nio.file.attribute.PosixFilePermission.GROUP_WRITE,java.nio.file.attribute.PosixFilePermission.GROUP_EXECUTE,
                java.nio.file.attribute.PosixFilePermission.OTHERS_READ,java.nio.file.attribute.PosixFilePermission.OTHERS_WRITE,java.nio.file.attribute.PosixFilePermission.OTHERS_EXECUTE})
                if(perms.contains(bad))throw new IOException(code);
        }
        private javax.crypto.SecretKey key()throws IOException{
            if(!java.nio.file.Files.exists(keyFile,java.nio.file.LinkOption.NOFOLLOW_LINKS)){
                if(!createKey)throw new IOException("SECRET_KEY_MISSING");
                Data.privateDir(keyFile.getParent());
                byte[] fresh=new byte[32];new java.security.SecureRandom().nextBytes(fresh);
                try{
                    java.nio.file.Files.write(java.nio.file.Files.createFile(keyFile,java.nio.file.attribute.PosixFilePermissions.asFileAttribute(java.nio.file.attribute.PosixFilePermissions.fromString("rw-------"))),fresh);
                }catch(java.nio.file.FileAlreadyExistsException raced){/* another writer created it: read theirs */}
                finally{Arrays.fill(fresh,(byte)0);}
            }
            if(java.nio.file.Files.isSymbolicLink(keyFile)&&createKey)throw new IOException("SECRET_KEY_SYMLINK");
            if(createKey)ownerOnly(keyFile,"SECRET_KEY_PERMISSIONS");
            else systemdCredentialPerms(keyFile,"SECRET_KEY_PERMISSIONS");
            byte[] raw=java.nio.file.Files.readAllBytes(keyFile);
            try{
                if(raw.length!=32)throw new IOException("SECRET_KEY_INVALID");
                return new javax.crypto.spec.SecretKeySpec(raw,"AES");
            }finally{Arrays.fill(raw,(byte)0);}
        }
        private java.nio.file.Path file(String ref)throws IOException{
            if(java.nio.file.Files.exists(dir)){
                if(java.nio.file.Files.isSymbolicLink(dir))throw new IOException("SECRET_DIR_SYMLINK");
                ownerOnly(dir,"SECRET_DIR_PERMISSIONS");
            }
            return dir.resolve(checkRef(ref)+".sec");
        }
        private static byte[] aad(String ref){return ("nso-farm:"+ref).getBytes(StandardCharsets.UTF_8);}
        public synchronized void put(String ref,char[] secret)throws Exception{
            byte[] plain=null;
            try{
                if(secret.length==0||secret.length>1024)throw new IllegalArgumentException("INVALID_SECRET_LENGTH");
                java.nio.file.Path target=file(ref);
                var encoded=StandardCharsets.UTF_8.newEncoder().encode(java.nio.CharBuffer.wrap(secret));
                plain=new byte[encoded.remaining()];encoded.get(plain);
                if(encoded.hasArray())Arrays.fill(encoded.array(),(byte)0);
                byte[] iv=new byte[12];new java.security.SecureRandom().nextBytes(iv);
                var cipher=javax.crypto.Cipher.getInstance("AES/GCM/NoPadding");
                cipher.init(javax.crypto.Cipher.ENCRYPT_MODE,key(),new javax.crypto.spec.GCMParameterSpec(128,iv));
                cipher.updateAAD(aad(ref));
                byte[] sealed=cipher.doFinal(plain);
                byte[] out=new byte[MAGIC.length+iv.length+sealed.length];
                System.arraycopy(MAGIC,0,out,0,MAGIC.length);System.arraycopy(iv,0,out,MAGIC.length,iv.length);System.arraycopy(sealed,0,out,MAGIC.length+iv.length,sealed.length);
                Data.privateDir(dir);
                java.nio.file.Path temp=java.nio.file.Files.createTempFile(dir,".write-",".tmp",java.nio.file.attribute.PosixFilePermissions.asFileAttribute(java.nio.file.attribute.PosixFilePermissions.fromString("rw-------")));
                try{
                    java.nio.file.Files.write(temp,out);
                    java.nio.file.Files.move(temp,target,java.nio.file.StandardCopyOption.REPLACE_EXISTING,java.nio.file.StandardCopyOption.ATOMIC_MOVE);
                }finally{java.nio.file.Files.deleteIfExists(temp);}
            }finally{
                Arrays.fill(secret,'\0');
                if(plain!=null)Arrays.fill(plain,(byte)0);
            }
        }
        public synchronized boolean has(String ref)throws Exception{
            return java.nio.file.Files.isRegularFile(file(ref),java.nio.file.LinkOption.NOFOLLOW_LINKS);
        }
        public synchronized char[] read(String ref)throws Exception{
            java.nio.file.Path f=file(ref);
            if(!java.nio.file.Files.isRegularFile(f,java.nio.file.LinkOption.NOFOLLOW_LINKS))throw new IOException("CREDENTIALS_REQUIRED");
            ownerOnly(f,"SECRET_FILE_PERMISSIONS");
            byte[] in=java.nio.file.Files.readAllBytes(f);
            if(in.length<MAGIC.length+12+16||!Arrays.equals(Arrays.copyOf(in,MAGIC.length),MAGIC))throw new IOException("SECRET_FILE_INVALID");
            byte[] plain=null;
            try{
                var cipher=javax.crypto.Cipher.getInstance("AES/GCM/NoPadding");
                cipher.init(javax.crypto.Cipher.DECRYPT_MODE,key(),new javax.crypto.spec.GCMParameterSpec(128,in,MAGIC.length,12));
                cipher.updateAAD(aad(ref));
                try{plain=cipher.doFinal(in,MAGIC.length+12,in.length-MAGIC.length-12);}
                catch(javax.crypto.AEADBadTagException tampered){throw new IOException("SECRET_FILE_INVALID");}
                var chars=StandardCharsets.UTF_8.newDecoder().decode(java.nio.ByteBuffer.wrap(plain));
                char[] out=new char[chars.remaining()];chars.get(out);
                if(chars.hasArray())Arrays.fill(chars.array(),'\0');
                return out;
            }finally{if(plain!=null)Arrays.fill(plain,(byte)0);}
        }
        public synchronized void delete(String ref)throws Exception{
            java.nio.file.Files.deleteIfExists(file(ref));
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
