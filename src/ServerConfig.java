import java.util.HashMap;
import java.util.Map;

public class ServerConfig {
    private String ip;
    private int port;

    private ServerConfig(String ip, int port) {
        this.ip = ip;
        this.port = port;
    }

    @Override
    public String toString() {
        return "ServerConfig{" +
                "ip='" + ip + '\'' +
                ", port=" + port +
                '}';
    }

    private static Map<String, ServerConfig> instances = new HashMap<>();

    public static ServerConfig getServer(String ip, int port) {
        if (!instances.containsKey(ip)) {
            instances.put(ip, new ServerConfig(ip, port));
        }
        return instances.get(ip);
    }
}
