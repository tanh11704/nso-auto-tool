package nso.farm;
import java.util.Map;
public interface Worker extends AutoCloseable {
    void start() throws Exception;
    boolean alive();
    Map<String,Object> request(Map<String,Object> command) throws Exception;
    void close() throws Exception;
    default void purge() throws Exception {
    }
    default Map<String,Object> snapshot() throws Exception {
        return request(Map.of("cmd","snapshot"));
    }
}
