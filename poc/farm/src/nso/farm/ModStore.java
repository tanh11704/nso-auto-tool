package nso.farm;

import java.io.*;
import java.nio.file.*;
import java.nio.file.attribute.PosixFilePermissions;
import java.security.MessageDigest;
import java.time.Instant;
import java.util.*;
import java.util.zip.ZipException;
import nso.poc.common.Json;
import nso.poc.launcher.NsoPoc;

/**
 * Manages uploaded compatible game mod JARs under {@code <state>/mods/}.
 * Originals are kept intact and verified by SHA-256 on every resolve.
 */
public final class ModStore {
    public static final long MAX_BYTES = 16L << 20;

    public static final class IncompatibleException extends IllegalStateException {
        public final List<String> missing;
        public IncompatibleException(List<String> missing) {
            super("MOD_INCOMPATIBLE");
            this.missing = List.copyOf(missing);
        }
    }

    public record Resolved(Path jar, String sha256, String suite, String name) {}

    private final Path dir;
    private final Path indexFile;
    private final Map<String, Map<String, Object>> index = new LinkedHashMap<>();

    public ModStore(Path farmRoot) throws IOException {
        this.dir = farmRoot.resolve("mods");
        this.indexFile = dir.resolve("index.json");
        Data.privateDir(dir);
        if (Files.isRegularFile(indexFile)) {
            Map<String, Object> loaded = Data.object(Files.readString(indexFile), 2 << 20);
            for (var e : loaded.entrySet()) {
                if (!e.getKey().matches("[a-f0-9]{64}")) throw new IllegalStateException("INVALID_MOD_ID");
                index.put(e.getKey(), Data.copy(Data.map(e.getValue())));
            }
        }
    }

    public synchronized List<Map<String, Object>> list() {
        List<Map<String, Object>> out = new ArrayList<>();
        Map<String, Object> builtin = new LinkedHashMap<>();
        builtin.put("id", "");
        builtin.put("name", "game.jar (gốc)");
        builtin.put("sha256", NsoPoc.PINNED.get("game.jar"));
        builtin.put("size", 0L);
        builtin.put("midletName", "nsotien");
        builtin.put("suite", GameCatalog.SUITE);
        builtin.put("uploadedBy", "");
        builtin.put("uploadedAt", "");
        builtin.put("builtin", true);
        out.add(builtin);
        for (var e : index.entrySet()) {
            Map<String, Object> item = Data.copy(e.getValue());
            item.put("id", e.getKey());
            item.put("builtin", false);
            out.add(item);
        }
        return out;
    }

    public synchronized boolean exists(String id) {
        return id != null && (id.isEmpty() || index.containsKey(id));
    }

    public synchronized Resolved resolve(String id) throws Exception {
        if (id == null || id.isEmpty()) return null;
        Map<String, Object> meta = index.get(id);
        if (meta == null) throw new IllegalStateException("MOD_NOT_FOUND");
        Path jar = jarPath(id);
        if (!Files.isRegularFile(jar)) throw new IllegalStateException("MOD_HASH_MISMATCH");
        if (!id.equals(NsoPoc.sha256(jar))) throw new IllegalStateException("MOD_HASH_MISMATCH");
        return new Resolved(jar, id, Data.str(meta, "suite"), Data.str(meta, "name"));
    }

    public synchronized Map<String, Object> upload(String rawName, InputStream body, long contentLength, String uploadedBy) throws Exception {
        String name = validateName(rawName);
        if (contentLength > MAX_BYTES) throw new IllegalArgumentException("MOD_TOO_LARGE");
        Data.privateDir(dir);
        Path temp = Files.createTempFile(dir, ".upload-", ".tmp", PosixFilePermissions.asFileAttribute(PosixFilePermissions.fromString("rw-------")));
        String sha256;
        long total = 0;
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] buf = new byte[8192];
            try (OutputStream out = Files.newOutputStream(temp)) {
                int n;
                while ((n = body.read(buf)) >= 0) {
                    total += n;
                    if (total > MAX_BYTES) throw new IllegalArgumentException("MOD_TOO_LARGE");
                    md.update(buf, 0, n);
                    out.write(buf, 0, n);
                }
            }
            if (total == 0) throw new IllegalArgumentException("INVALID_MOD_JAR");
            sha256 = HexFormat.of().formatHex(md.digest());
            if (NsoPoc.PINNED.get("game.jar").equals(sha256)) throw new IllegalStateException("MOD_IS_BUILTIN");
            if (index.containsKey(sha256)) throw new IllegalStateException("MOD_EXISTS");

            ModCompat.Result compat;
            try {
                compat = ModCompat.check(temp);
            } catch (ZipException | EOFException e) {
                throw new IllegalArgumentException("INVALID_MOD_JAR");
            }
            if (!compat.ok()) throw new IncompatibleException(compat.missing());

            Path dest = jarPath(sha256);
            Files.move(temp, dest, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            Files.setPosixFilePermissions(dest, PosixFilePermissions.fromString("rw-------"));

            Map<String, Object> entry = new LinkedHashMap<>();
            entry.put("name", name);
            entry.put("sha256", sha256);
            entry.put("size", total);
            entry.put("midletName", compat.midletName());
            entry.put("suite", compat.suite());
            entry.put("uploadedBy", uploadedBy == null ? "" : uploadedBy);
            entry.put("uploadedAt", Instant.now().toString());
            index.put(sha256, entry);
            saveIndex();

            Map<String, Object> out = Data.copy(entry);
            out.put("id", sha256);
            out.put("builtin", false);
            return out;
        } finally {
            Files.deleteIfExists(temp);
        }
    }

    public synchronized void delete(String id, Collection<Map<String, Object>> profiles) throws IOException {
        if (id == null || id.isEmpty()) throw new IllegalArgumentException("CANNOT_DELETE_BUILTIN");
        if (!index.containsKey(id)) throw new IllegalStateException("MOD_NOT_FOUND");
        for (Map<String, Object> p : profiles) {
            if (p.get("game") instanceof Map<?, ?> gm && id.equals(gm.get("mod"))) {
                throw new IllegalStateException("MOD_IN_USE");
            }
        }
        index.remove(id);
        saveIndex();
        Files.deleteIfExists(jarPath(id));
    }

    private Path jarPath(String sha256) {
        if (!sha256.matches("[a-f0-9]{64}")) throw new IllegalArgumentException("INVALID_MOD_ID");
        return dir.resolve(sha256 + ".jar");
    }

    private void saveIndex() throws IOException {
        Data.save(indexFile, Json.write(index));
    }

    static String validateName(String raw) {
        String name = raw == null ? "" : raw.trim();
        if (name.isEmpty() || name.length() > 60) throw new IllegalArgumentException("INVALID_MOD_NAME");
        for (int i = 0; i < name.length(); i++) {
            char c = name.charAt(i);
            if (c < 32 || c == 127 || c == '/' || c == '\\') throw new IllegalArgumentException("INVALID_MOD_NAME");
        }
        return name;
    }
}
