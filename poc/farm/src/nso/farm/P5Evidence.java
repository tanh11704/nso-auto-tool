package nso.farm;

import java.nio.file.*;
import java.util.*;

/** Operator assertions are explicit and separate from catalog provenance and network approval. */
public final class P5Evidence {
    private P5Evidence() {}
    public static boolean endpointVerified(Path root,Map<String,Object> server)throws Exception {
        Path file=root.resolve("p5-evidence/operator.json");if(!Files.exists(file))return false;
        var evidence=Data.object(Files.readString(file));
        for(Object value:(List<?>)evidence.getOrDefault("endpoints",List.of())) {
            var row=Data.map(value);
            if(Boolean.TRUE.equals(row.get("verifiedByUser"))&&Objects.equals(row.get("server"),server.get("name"))
                &&Objects.equals(row.get("host"),server.get("host"))&&Data.integer(row,"port",1,65535)==Data.integer(server,"port",1,65535))return true;
        }
        return false;
    }
    public static boolean secondaryAccount(Path root,Map<String,Object> profile)throws Exception {
        Path file=root.resolve("p5-evidence/operator.json");if(!Files.exists(file))return false;
        var evidence=Data.object(Files.readString(file));
        for(Object value:(List<?>)evidence.getOrDefault("accounts",List.of())) {
            var row=Data.map(value);
            if(Boolean.TRUE.equals(row.get("secondaryAccountConfirmed"))&&Objects.equals(row.get("slot"),profile.get("slot"))
                &&Objects.equals(row.get("profileSha256"),P5Policy.hash(profile)))return true;
        }
        return false;
    }
}
