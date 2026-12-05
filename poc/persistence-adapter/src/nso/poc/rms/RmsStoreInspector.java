package nso.poc.rms;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

/**
 * Offline reader/validator for MicroEmulator 2.0.4 FileRecordStoreManager files.
 *
 * Layout (verified from org.microemu.util.RecordStoreImpl.write/<init>(DataInputStream)):
 *   UTF name, int version, long lastModified, int nextRecordId, then repeated {int id, int len, byte[len]} until EOF.
 * Location: ${user.home}/.microemulator/suite-<suiteName>/<escaped store name>.rs
 *
 * Why this exists: the legacy loader uses read() instead of readFully() (truncated record silently shortened),
 * allocates byte[len] from untrusted length, and on IOException returns null -> NPE in openRecordStore.
 * Writes are truncate-then-write without fsync/rename (not crash-atomic). The adapter validates strictly
 * BEFORE the runtime starts and quarantines broken stores instead of letting the legacy code fail at random.
 */
public final class RmsStoreInspector {
    public static final int MAX_RECORD_BYTES = 1 << 20; // FileRecordStoreManager.getSizeAvailable() == 1 MiB

    private RmsStoreInspector() {}

    public static final class Store {
        public String file;
        public String name;
        public int version;
        public long lastModified;
        public int nextRecordId;
        public final Map<Integer, byte[]> records = new LinkedHashMap<>();
        public String error;

        public Map<String, Object> toMap() {
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("file", file);
            m.put("name", name);
            m.put("version", version);
            m.put("next_record_id", nextRecordId);
            m.put("records", records.size());
            m.put("valid", error == null);
            if (error != null) m.put("error", error);
            return m;
        }
    }

    public static Store parse(byte[] bytes, String file) {
        Store s = new Store();
        s.file = file;
        try (DataInputStream in = new DataInputStream(new ByteArrayInputStream(bytes))) {
            s.name = in.readUTF();
            s.version = in.readInt();
            s.lastModified = in.readLong();
            s.nextRecordId = in.readInt();
            if (s.nextRecordId < 1) throw new IOException("nextRecordId < 1");
            while (true) {
                int id;
                try {
                    id = in.readInt();
                } catch (EOFException eof) {
                    break; // clean end
                }
                int len = in.readInt();
                if (id < 1 || id >= s.nextRecordId) throw new IOException("record id out of range: " + id);
                if (len < 0 || len > MAX_RECORD_BYTES) throw new IOException("record length out of range: " + len);
                if (s.records.containsKey(id)) throw new IOException("duplicate record id: " + id);
                byte[] b = new byte[len];
                in.readFully(b); // strict, unlike legacy read()
                s.records.put(id, b);
            }
        } catch (IOException e) {
            s.error = e.getClass().getSimpleName() + ": " + e.getMessage();
        }
        return s;
    }

    public static Store parse(Path p) throws IOException {
        return parse(Files.readAllBytes(p), p.toString());
    }

    public static List<Path> storeFiles(Path home) throws IOException {
        Path root = home.resolve(".microemulator");
        List<Path> out = new ArrayList<>();
        if (!Files.isDirectory(root)) return out;
        try (Stream<Path> w = Files.walk(root, 2)) {
            w.filter(p -> p.getFileName().toString().endsWith(".rs") && p.getParent().getFileName().toString().startsWith("suite-"))
                .sorted().forEach(out::add);
        }
        return out;
    }

    public static List<Object> scan(Path home) {
        List<Object> out = new ArrayList<>();
        try {
            for (Path p : storeFiles(home)) out.add(parse(p).toMap());
        } catch (IOException e) {
            out.add(Map.of("error", e.toString()));
        }
        return out;
    }

    public static final class Preflight {
        public boolean ok = true;
        public final List<Object> valid = new ArrayList<>();
        public final List<Object> corrupt = new ArrayList<>();
        public final List<String> quarantined = new ArrayList<>();

        public Map<String, Object> toMap() {
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("ok", ok);
            m.put("valid", valid.size());
            m.put("corrupt", corrupt);
            m.put("quarantined", quarantined);
            return m;
        }
    }

    /** Validate every store; optionally move corrupt ones to home/.microemulator-quarantine/ (never deletes). */
    public static Preflight preflight(Path home, boolean quarantine) throws IOException {
        Preflight pf = new Preflight();
        for (Path p : storeFiles(home)) {
            Store s = parse(p);
            if (s.error == null) {
                pf.valid.add(s.name);
                continue;
            }
            pf.ok = false;
            pf.corrupt.add(s.toMap());
            if (quarantine) {
                Path q = home.resolve(".microemulator-quarantine").resolve(p.getParent().getFileName().toString());
                Files.createDirectories(q);
                Path dest = q.resolve(p.getFileName() + "." + System.currentTimeMillis());
                Files.move(p, dest, StandardCopyOption.ATOMIC_MOVE);
                pf.quarantined.add(dest.toString());
            }
        }
        return pf;
    }

    /** Consistent offline backup copy (runtime must be stopped: legacy writes are not atomic). */
    public static List<String> backup(Path home, Path dest) throws IOException {
        List<String> out = new ArrayList<>();
        for (Path p : storeFiles(home)) {
            Store s = parse(p);
            if (s.error != null) continue;
            Path d = dest.resolve(home.resolve(".microemulator").relativize(p));
            Files.createDirectories(d.getParent());
            Files.copy(p, d, StandardCopyOption.REPLACE_EXISTING);
            out.add(d.toString());
        }
        return out;
    }
}
