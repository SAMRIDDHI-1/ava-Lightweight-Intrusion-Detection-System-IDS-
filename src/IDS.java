public class IDS {
    public static void main(String[] args) throws Exception {
        ConnectionMonitor cm = new ConnectionMonitor();
        FileMonitor fm = new FileMonitor("config/rules.txt");

        // Simulate suspicious connections
        cm.monitorConnection("192.168.1.100", 22);
        cm.monitorConnection("192.168.1.101", 80);

        // Simulate file monitoring (replace with actual SHA-256 hash)
        fm.checkFileIntegrity("expectedSHA256HashHere");

        System.out.println("Monitoring complete. Check alerts.log for suspicious activity.");
    }
}
