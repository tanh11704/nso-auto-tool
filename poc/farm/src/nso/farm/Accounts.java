package nso.farm;

import java.io.IOException;
import java.nio.file.*;
import java.security.SecureRandom;
import java.util.*;
import nso.poc.common.Json;

/**
 * Reusable game account catalog persisted under {@code <state>/accounts.json}.
 * Passwords never touch disk here: they live in {@link Secrets} under {@code account-<id>}.
 */
public final class Accounts {
    private static final SecureRandom RNG = new SecureRandom();
    private final Path file;
    private final Secrets secrets;
    private final Set<String> servers;
    private final Map<String, Map<String, Object>> accounts = new LinkedHashMap<>();

    public Accounts(Path farmRoot, Secrets secrets, Set<String> servers) throws IOException {
        this.file = farmRoot.resolve("accounts.json");
        this.secrets = secrets;
        this.servers = Set.copyOf(servers);
        if (Files.isRegularFile(file)) {
            Map<String, Object> loaded = Data.object(Files.readString(file), 2 << 20);
            for (var e : loaded.entrySet()) {
                checkId(e.getKey());
                accounts.put(e.getKey(), validateFields(Data.map(e.getValue())));
            }
        }
    }

    public static void checkId(String id) {
        if (id == null || !id.matches("acc-[a-f0-9]{8}")) throw new IllegalArgumentException("INVALID_ACCOUNT_ID");
    }

    private Map<String, Object> validateFields(Map<String, Object> raw) {
        Map<String, Object> m = Data.copy(raw);
        if (!Set.of("label", "server", "username", "characterName").equals(m.keySet()))
            throw new IllegalArgumentException("INVALID_ACCOUNT_FIELDS");
        String label = Data.str(m, "label").trim();
        if (label.isEmpty() || label.length() > 60) throw new IllegalArgumentException("INVALID_ACCOUNT_LABEL");
        String server = Data.str(m, "server");
        if (!servers.contains(server)) throw new IllegalArgumentException("UNKNOWN_SERVER");
        String username = Data.str(m, "username").trim();
        if (username.isEmpty() || username.length() > 60) throw new IllegalArgumentException("USERNAME_REQUIRED");
        String characterName = Data.str(m, "characterName").trim();
        if (characterName.length() > 60) throw new IllegalArgumentException("INVALID_CHARACTER_NAME");
        Map<String, Object> out = new LinkedHashMap<>();
        out.put("label", label);
        out.put("server", server);
        out.put("username", username);
        out.put("characterName", characterName);
        return out;
    }

    public synchronized List<Map<String, Object>> listAdmin() {
        List<Map<String, Object>> out = new ArrayList<>();
        for (var e : accounts.entrySet()) {
            Map<String, Object> row = Data.copy(e.getValue());
            row.put("id", e.getKey());
            row.put("hasPassword", hasPassword(e.getKey()));
            out.add(row);
        }
        return out;
    }

    /** Redacted view for non-admin players: no login username. */
    public synchronized List<Map<String, Object>> listPlayer() {
        List<Map<String, Object>> out = new ArrayList<>();
        for (var e : accounts.entrySet()) {
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("id", e.getKey());
            row.put("label", e.getValue().get("label"));
            row.put("server", e.getValue().get("server"));
            out.add(row);
        }
        return out;
    }

    public synchronized Map<String, Object> get(String id) {
        checkId(id);
        Map<String, Object> entry = accounts.get(id);
        if (entry == null) throw new IllegalStateException("ACCOUNT_NOT_FOUND");
        return Data.copy(entry);
    }

    public synchronized boolean exists(String id) {
        return id != null && accounts.containsKey(id);
    }

    public synchronized Map<String, Object> create(Map<String, Object> input) throws IOException {
        Map<String, Object> entry = validateFields(input);
        String id;
        do {
            byte[] b = new byte[4];
            RNG.nextBytes(b);
            id = "acc-" + HexFormat.of().formatHex(b);
        } while (accounts.containsKey(id));
        accounts.put(id, entry);
        save();
        Map<String, Object> out = Data.copy(entry);
        out.put("id", id);
        out.put("hasPassword", false);
        return out;
    }

    public synchronized Map<String, Object> update(String id, Map<String, Object> input) throws IOException {
        checkId(id);
        if (!accounts.containsKey(id)) throw new IllegalStateException("ACCOUNT_NOT_FOUND");
        Map<String, Object> entry = validateFields(input);
        accounts.put(id, entry);
        save();
        Map<String, Object> out = Data.copy(entry);
        out.put("id", id);
        out.put("hasPassword", hasPassword(id));
        return out;
    }

    public synchronized void credentials(String id, char[] secret) throws Exception {
        checkId(id);
        try {
            if (!accounts.containsKey(id)) throw new IllegalStateException("ACCOUNT_NOT_FOUND");
            secrets.put("account-" + id, secret);
        } finally {
            Arrays.fill(secret, '\0');
        }
    }

    public synchronized void delete(String id, Collection<Map<String, Object>> profiles) throws Exception {
        checkId(id);
        if (!accounts.containsKey(id)) throw new IllegalStateException("ACCOUNT_NOT_FOUND");
        for (Map<String, Object> p : profiles) {
            if (p.get("account") instanceof Map<?, ?> acc && id.equals(acc.get("accountRef"))) {
                throw new IllegalStateException("ACCOUNT_IN_USE");
            }
        }
        accounts.remove(id);
        save();
        secrets.delete("account-" + id);
    }

    public synchronized void applyToProfile(String id, Map<String, Object> profile) {
        Map<String, Object> entry = get(id);
        Map<String, Object> acc = Data.section(profile, "account");
        acc.put("accountRef", id);
        acc.put("server", entry.get("server"));
        acc.put("username", entry.get("username"));
        acc.put("characterName", entry.get("characterName"));
        acc.put("passwordRef", "keychain:nso/account-" + id);
    }

    private boolean hasPassword(String id) {
        try {
            return secrets.has("account-" + id);
        } catch (Exception e) {
            return false;
        }
    }

    private void save() throws IOException {
        Data.save(file, Json.write(accounts));
    }
}
