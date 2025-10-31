import java.util.*;

public class ConnectionMonitor {
    private Set<String> suspiciousIPs;

    public ConnectionMonitor() {
        suspiciousIPs = new HashSet<>(Arrays.asList("192.168.1.100", "10.0.0.5"));
    }

    public void monitorConnection(String ip, int port) {
        if (suspiciousIPs.contains(ip)) {
            LoggerUtil.logAlert("Suspicious connection detected: " + ip + ":" + port);
        }
    }
}
