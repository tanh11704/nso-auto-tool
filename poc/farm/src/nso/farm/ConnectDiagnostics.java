package nso.farm;

import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.PosixFilePermissions;
import java.util.*;
import nso.poc.common.Json;

/**
 * Private evidence for connection failures the client did not classify (CONNECT_FAILED, LOGIN_TIMEOUT, DISCONNECTED,
 * LOGIN_REJECTED): when the game shows text during a maintenance window, this is where it can be read afterwards.
 * Unlike {@link SlotEvents}, a line may carry the client's own alert text, so it stays in a 0600 file and is never
 * served over HTTP or sent to notifications. The account name and character name are masked before writing.
 */
public final class ConnectDiagnostics {
    static final long MAX_BYTES=256*1024;
    private final Path dir;
    private long writeFailures;
    public ConnectDiagnostics(Path root){dir=root.resolve("diagnostics");}
    public synchronized void record(String id,String at,String error,String phase,int retry,String alert,Collection<String> masked) {
        Profiles.id(id);
        Map<String,Object> line=new LinkedHashMap<>();
        line.put("at",at);line.put("error",code(error));line.put("phase",code(phase));line.put("retry",retry);
        line.put("alert",sanitize(alert,masked));
        try {
            Data.privateDir(dir);Path file=dir.resolve("connect-slot-"+id+".log");
            String text=Json.write(line)+"\n";
            if(Files.isSymbolicLink(file))throw new IOException("INVALID_DIAGNOSTIC_FILE");
            if(Files.exists(file)&&Files.size(file)+text.length()>MAX_BYTES)Files.move(file,file.resolveSibling(file.getFileName()+".1"),StandardCopyOption.REPLACE_EXISTING);
            if(!Files.exists(file))Files.createFile(file,PosixFilePermissions.asFileAttribute(PosixFilePermissions.fromString("rw-------")));
            Files.setPosixFilePermissions(file,PosixFilePermissions.fromString("rw-------"));
            Files.writeString(file,text,StandardOpenOption.APPEND);
        }catch(IOException failure){writeFailures++;} // evidence must never stop the supervisor
    }
    static String sanitize(String alert,Collection<String> masked) {
        String text=Objects.toString(alert,"").replaceAll("\\p{Cntrl}"," ");
        for(String secret:masked)if(secret!=null&&secret.length()>=2)
            text=text.replaceAll("(?iu)"+java.util.regex.Pattern.quote(secret),"***");
        return text.length()>200?text.substring(0,200):text;
    }
    private static String code(String value){return value!=null&&value.matches("[A-Z][A-Z0-9_]{0,60}")?value:"";}
    public synchronized long writeFailures(){return writeFailures;}
    public synchronized void delete(String id)throws IOException{
        Profiles.id(id);Files.deleteIfExists(dir.resolve("connect-slot-"+id+".log"));Files.deleteIfExists(dir.resolve("connect-slot-"+id+".log.1"));
    }
}
