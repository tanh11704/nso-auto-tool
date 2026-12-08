package nso.farm;
import java.util.Map;
public interface Worker extends AutoCloseable {
    void start() throws Exception;
    boolean alive();
    Map<String,Object> request(Map<String,Object> command) throws Exception;
    void close() throws Exception;
    default void purge() throws Exception {
    }
    /** A latched egress failure (for example PROXY_DOWN) that must stop the slot instead of letting the game reconnect. */
    default String networkFailure() {
        return null;
    }
    /** The worker's MicroEmulator RMS suite directory (read-only use by the daemon), or null when there is no real client. */
    /** OS process id of the worker JVM, or -1; used only to sample RSS/threads/FDs for soak evidence. */
    default long pid() {
        return -1;
    }
    default java.nio.file.Path rmsSuite() {
        return null;
    }
    default Map<String,Object> snapshot() throws Exception {
        return request(Map.of("cmd","snapshot"));
    }
}
