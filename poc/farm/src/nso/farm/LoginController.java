package nso.farm;

import java.util.*;

/** Nonblocking, one-attempt login. The supervisor owns retry/backoff, never the mod's relogin loop. */
public final class LoginController implements AutoCloseable {
    public enum Phase { IDLE, CONNECTING, WAITING_CHARACTERS, WAITING_MAP, IN_GAME, ERROR }
    public interface Port {
        void connect() throws Exception;
        boolean connected() throws Exception;
        int characterListVersion() throws Exception;
        int mapVersion() throws Exception;
        List<String> characters() throws Exception;
        void login(String username, char[] password) throws Exception;
        void selectCharacter(int index) throws Exception;
        boolean inGame() throws Exception;
        String fatalError() throws Exception;
    }
    private final Port port;
    private Phase phase = Phase.IDLE;
    private String username, characterName, error = "";
    private char[] password;
    private int charVersion, mapVersion;
    private long deadline;
    public LoginController(Port port) { this.port = port; }
    public void begin(String username, char[] password, String characterName, long now) throws Exception {
        if (phase != Phase.IDLE) throw new IllegalStateException("LOGIN_ALREADY_STARTED");
        if (username.isBlank() || password.length == 0) throw new IllegalArgumentException("CREDENTIALS_REQUIRED");
        this.username = username; this.password = password.clone(); this.characterName = characterName;
        Arrays.fill(password,'\0'); charVersion = port.characterListVersion(); mapVersion = port.mapVersion();
        try { port.connect(); phase = Phase.CONNECTING; deadline = now + 15_000; }
        catch (Exception e) { fail("CONNECT_FAILED"); throw e; }
    }
    public void tick(long now) throws Exception {
        if (phase == Phase.IDLE || phase == Phase.ERROR || phase == Phase.IN_GAME) return;
        try {
            String fatal = port.fatalError();
            if (fatal != null && !fatal.isEmpty()) { fail(fatal); return; }
            if (now >= deadline) { fail("LOGIN_TIMEOUT"); return; }
            if (phase == Phase.CONNECTING) {
                if (!port.connected()) return;
                // Take a fresh watermark immediately before sending the single login packet.
                charVersion = port.characterListVersion();
                try { port.login(username,password); } finally { erasePassword(); }
                phase = Phase.WAITING_CHARACTERS; deadline = now + 25_000; return;
            }
            if (!port.connected()) { fail("DISCONNECTED"); return; }
            if (phase == Phase.WAITING_CHARACTERS) {
                if (port.characterListVersion() == charVersion) return;
                List<String> names = port.characters();
                int index;
                if (characterName.isBlank()) {
                    if (names.size() != 1) { fail(names.isEmpty() ? "NO_CHARACTER" : "CHARACTER_SELECTION_REQUIRED"); return; }
                    index = 0;
                } else { index = names.indexOf(characterName); if (index < 0) { fail("CHARACTER_NOT_FOUND"); return; } }
                mapVersion = port.mapVersion(); port.selectCharacter(index);
                phase = Phase.WAITING_MAP; deadline = now + 15_000; return;
            }
            if (phase == Phase.WAITING_MAP && port.mapVersion() != mapVersion && port.inGame())
                phase = Phase.IN_GAME;
        } catch (Exception e) { fail("LOGIN_ADAPTER_FAILED"); throw e; }
    }
    private void erasePassword() { if (password != null) Arrays.fill(password,'\0'); password = null; }
    private void fail(String reason) { error = reason; phase = Phase.ERROR; erasePassword(); }
    public Phase phase() { return phase; }
    public String error() { return error; }
    public void close() { erasePassword(); username = null; }
}
