package nso.farm;

import java.io.IOException;
import java.nio.file.*;
import java.security.*;
import java.time.Instant;
import java.util.*;
import java.util.function.LongSupplier;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import nso.poc.common.Json;

/**
 * Web user accounts ({@code <state>/users.json}) and revocable sessions.
 * Passwords are stored only as PBKDF2-HMAC-SHA256 hashes (210,000 iterations, 16-byte random salt).
 */
public final class Users {
    public static final int ITERATIONS = 210_000;
    public static final long SESSION_TTL_MS = 12L * 3600_000L;
    static final long REMEMBER_MS = 30L * 24 * 3600_000;
    private final Map<String,Session> remembered = new HashMap<>();
    public static final int MAX_USER_FAILS = 5;
    public static final int MAX_GLOBAL_FAILS = 30;
    public static final long RATE_WINDOW_MS = 60_000L;
    private static final Set<String> ROLES = Set.of("admin", "player", "viewer");
    private static final byte[] DUMMY_SALT = new byte[16];
    private static final byte[] DUMMY_HASH = new byte[32];

    public static final class RateLimitException extends IllegalStateException {
        public RateLimitException() { super("LOGIN_RATE_LIMIT"); }
    }

    public record Session(String username, String role, long expiresAt) {}

    private final Path file;
    private final LongSupplier clock;
    private final SecureRandom rng = new SecureRandom();
    private final Map<String, Map<String, Object>> users = new TreeMap<>();
    private final Map<String, Session> sessions = new HashMap<>();
    private final Map<String, Deque<Long>> userFails = new HashMap<>();
    private final Deque<Long> globalFails = new ArrayDeque<>();
    private java.nio.file.attribute.FileTime lastLoadedTime;

    public Users(Path farmRoot) throws IOException {
        this(farmRoot, System::currentTimeMillis);
    }

    Users(Path farmRoot, LongSupplier clock) throws IOException {
        this.file = farmRoot.resolve("users.json");
        this.clock = clock;
        loadFromDisk();
    }

    private void loadFromDisk() throws IOException {
        users.clear();
        remembered.clear();
        sessions.clear();
        if (Files.isRegularFile(file)) {
            lastLoadedTime = Files.getLastModifiedTime(file);
            Map<String, Object> loaded = Data.object(Files.readString(file), 2 << 20);
            for (var e : loaded.entrySet()) {
                checkUsername(e.getKey());
                Map<String, Object> row = Data.copy(Data.map(e.getValue()));
                String role = Data.str(row, "role");
                if (!ROLES.contains(role)) throw new IllegalArgumentException("INVALID_ROLE");
                if (!Data.str(row, "salt").matches("[a-f0-9]{32}")) throw new IllegalArgumentException("INVALID_SALT");
                if (!Data.str(row, "hash").matches("[a-f0-9]{64}")) throw new IllegalArgumentException("INVALID_HASH");
                Data.integer(row, "iterations", 10000, 5_000_000);
                Data.str(row, "createdAt");
                users.put(e.getKey(), row);
                if(row.containsKey("remembered")){
                    var records=Data.section(row,"remembered");
                    records.entrySet().removeIf(r->!(r.getValue() instanceof Number n)||n.longValue()<=clock.getAsLong());
                    records.forEach((digest,until)->remembered.put(digest,new Session(e.getKey(),role,((Number)until).longValue())));
                }
            }
        } else {
            lastLoadedTime = null;
        }
    }

    private void reloadIfChanged() throws IOException {
        if (Files.isRegularFile(file)) {
            var mtime = Files.getLastModifiedTime(file);
            if (!mtime.equals(lastLoadedTime)) loadFromDisk();
        } else if(lastLoadedTime!=null)loadFromDisk();
    }

    public static void checkUsername(String username) {
        if (username == null || !username.matches("[a-z0-9_.-]{3,32}"))
            throw new IllegalArgumentException("INVALID_USERNAME");
    }

    public static void checkRole(String role) {
        if (role == null || !ROLES.contains(role))
            throw new IllegalArgumentException("INVALID_ROLE");
    }

    public static void checkPassword(char[] password) {
        if (password == null || password.length < 8 || password.length > 128)
            throw new IllegalArgumentException("INVALID_PASSWORD_LENGTH");
    }

    public synchronized List<Map<String, Object>> list() throws IOException {
        reloadIfChanged();
        List<Map<String, Object>> out = new ArrayList<>();
        for (var e : users.entrySet()) {
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("username", e.getKey());
            row.put("role", e.getValue().get("role"));
            row.put("createdAt", e.getValue().get("createdAt"));
            out.add(row);
        }
        return out;
    }

    public synchronized Map<String, Object> create(String username, String role, char[] password) throws Exception {
        try {
            checkUsername(username);
            checkRole(role);
            checkPassword(password);
            if (users.containsKey(username)) throw new IllegalStateException("USER_EXISTS");
            Map<String, Object> entry = new LinkedHashMap<>();
            entry.put("role", role);
            setHash(entry, password);
            entry.put("createdAt", Instant.ofEpochMilli(clock.getAsLong()).toString());
            users.put(username, entry);
            save();
            return Map.of("username", username, "role", role, "createdAt", entry.get("createdAt"));
        } finally {
            if (password != null) Arrays.fill(password, '\0');
        }
    }

    public synchronized Map<String, Object> upsertCli(String username, String role, char[] password) throws Exception {
        try {
            checkUsername(username);
            checkRole(role);
            checkPassword(password);
            Map<String, Object> existing = users.get(username);
            if (existing == null) return create(username, role, password.clone());
            if ("admin".equals(existing.get("role")) && !"admin".equals(role) && adminCount() <= 1) {
                throw new IllegalStateException("LAST_ADMIN");
            }
            existing.put("role", role);
            setHash(existing, password);
            revokeUserSessions(username);
            save();
            return Map.of("username", username, "role", role, "createdAt", existing.get("createdAt"));
        } finally {
            if (password != null) Arrays.fill(password, '\0');
        }
    }

    public synchronized Map<String, Object> update(String username, String role, char[] password) throws Exception {
        try {
            checkUsername(username);
            Map<String, Object> entry = users.get(username);
            if (entry == null) throw new IllegalStateException("USER_NOT_FOUND");
            if (role != null) {
                checkRole(role);
                if ("admin".equals(entry.get("role")) && !"admin".equals(role) && adminCount() <= 1) {
                    throw new IllegalStateException("LAST_ADMIN");
                }
                entry.put("role", role);
            }
            if (password != null) {
                checkPassword(password);
                setHash(entry, password);
            }
            revokeUserSessions(username);
            save();
            return Map.of("username", username, "role", entry.get("role"), "createdAt", entry.get("createdAt"));
        } finally {
            if (password != null) Arrays.fill(password, '\0');
        }
    }

    public synchronized void delete(String username) throws IOException {
        checkUsername(username);
        Map<String, Object> entry = users.get(username);
        if (entry == null) throw new IllegalStateException("USER_NOT_FOUND");
        if ("admin".equals(entry.get("role")) && adminCount() <= 1) {
            throw new IllegalStateException("LAST_ADMIN");
        }
        users.remove(username);
        revokeUserSessions(username);
        save();
    }

    public synchronized Map<String, Object> login(String username, char[] password) throws Exception {
        reloadIfChanged();
        try {
            long now = clock.getAsLong();
            String key = username == null ? "" : username;
            if (isRateLimited(key, now)) throw new RateLimitException();
            Map<String, Object> entry = users.get(key);
            byte[] salt = entry == null ? DUMMY_SALT : HexFormat.of().parseHex(Data.str(entry, "salt"));
            byte[] expected = entry == null ? DUMMY_HASH : HexFormat.of().parseHex(Data.str(entry, "hash"));
            int iters = entry == null ? ITERATIONS : Data.integer(entry, "iterations", 10000, 5_000_000);
            byte[] candidate = pbkdf2(password == null ? new char[0] : password, salt, iters);
            boolean match = MessageDigest.isEqual(expected, candidate);
            Arrays.fill(candidate, (byte) 0);
            if (entry == null || !match) {
                recordFailure(key, now);
                throw new IllegalStateException("INVALID_CREDENTIALS");
            }
            userFails.remove(key);
            byte[] raw = new byte[32];
            rng.nextBytes(raw);
            String token = HexFormat.of().formatHex(raw);
            String role = Data.str(entry, "role");
            sessions.put(token, new Session(key, role, now + SESSION_TTL_MS));
            return Map.of("token", token, "role", role, "username", key);
        } finally {
            if (password != null) Arrays.fill(password, '\0');
        }
    }

    private static String digest(String token){
        try{return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(HexFormat.of().parseHex(token)));}
        catch(NoSuchAlgorithmException impossible){throw new AssertionError(impossible);}
    }

    public synchronized void remember(String token)throws IOException {
        var session=sessions.remove(token);
        if(session==null)throw new IllegalStateException("INVALID_SESSION");
        String key=digest(token);
        long now=clock.getAsLong(),until=now+REMEMBER_MS;
        var row=users.get(session.username());
        row.putIfAbsent("remembered",new LinkedHashMap<String,Object>());
        var records=Data.section(row,"remembered");
        records.entrySet().removeIf(e->((Number)e.getValue()).longValue()<=now);
        remembered.values().removeIf(s->s.expiresAt()<=now);
        while(records.size()>=16){
            var oldest=Collections.min(records.entrySet(),Comparator.comparingLong(e->((Number)e.getValue()).longValue())).getKey();
            records.remove(oldest);remembered.remove(oldest);
        }
        records.put(key,until);
        save();
        remembered.put(key,new Session(session.username(),session.role(),until));
    }

    public synchronized void revoke(String username)throws IOException{
        reloadIfChanged();
        if(!users.containsKey(username))throw new IllegalStateException("USER_NOT_FOUND");
        revokeUserSessions(username);
        save();
    }

    public synchronized Session resolveSession(String token) {
        if (token == null || !token.matches("[0-9a-f]{64}")) return null;
        try{reloadIfChanged();}catch(IOException|RuntimeException unavailable){return null;}
        long now = clock.getAsLong();
        Session s = sessions.get(token);
        if(s==null){
            var saved=remembered.get(digest(token));
            return saved!=null&&now<saved.expiresAt()?saved:null;
        }
        if (now >= s.expiresAt()) {
            sessions.remove(token);
            return null;
        }
        Session renewed = new Session(s.username(), s.role(), now + SESSION_TTL_MS);
        sessions.put(token, renewed);
        return renewed;
    }

    public synchronized void logout(String token)throws IOException {
        if(token==null||!token.matches("[a-f0-9]{64}"))return;
        reloadIfChanged();
        sessions.remove(token);
        String key=digest(token);
        var saved=remembered.remove(key);
        if(saved!=null){
            Data.section(users.get(saved.username()),"remembered").remove(key);
            save();
        }
    }

    private void revokeUserSessions(String username) {
        if(users.containsKey(username))users.get(username).remove("remembered");
        remembered.values().removeIf(s->s.username().equals(username));
        sessions.entrySet().removeIf(e -> username.equals(e.getValue().username()));
    }

    private long adminCount() {
        return users.values().stream().filter(u -> "admin".equals(u.get("role"))).count();
    }

    private boolean isRateLimited(String username, long now) {
        prune(globalFails, now);
        if (globalFails.size() >= MAX_GLOBAL_FAILS) return true;
        Deque<Long> uf = userFails.get(username);
        if (uf != null) {
            prune(uf, now);
            if (uf.size() >= MAX_USER_FAILS) return true;
        }
        return false;
    }

    private void recordFailure(String username, long now) {
        prune(globalFails, now);
        globalFails.addLast(now);
        Deque<Long> uf = userFails.computeIfAbsent(username, k -> new ArrayDeque<>());
        prune(uf, now);
        uf.addLast(now);
    }

    private static void prune(Deque<Long> q, long now) {
        long cutoff = now - RATE_WINDOW_MS;
        while (!q.isEmpty() && q.peekFirst() <= cutoff) q.removeFirst();
    }

    private void setHash(Map<String, Object> entry, char[] password) throws Exception {
        byte[] salt = new byte[16];
        rng.nextBytes(salt);
        byte[] hash = pbkdf2(password, salt, ITERATIONS);
        entry.put("salt", HexFormat.of().formatHex(salt));
        entry.put("hash", HexFormat.of().formatHex(hash));
        entry.put("iterations", ITERATIONS);
        Arrays.fill(hash, (byte) 0);
    }

    private static byte[] pbkdf2(char[] password, byte[] salt, int iterations) throws Exception {
        PBEKeySpec spec = new PBEKeySpec(password, salt, iterations, 256);
        try {
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
        } finally {
            spec.clearPassword();
        }
    }

    private void save() throws IOException {
        Data.save(file, Json.write(users));
        lastLoadedTime = Files.getLastModifiedTime(file);
    }
}
