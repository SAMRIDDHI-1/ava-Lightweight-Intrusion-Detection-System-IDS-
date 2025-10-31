import java.io.*;
import java.nio.file.*;
import java.security.*;

public class FileMonitor {
    private Path filePath;

    public FileMonitor(String path) {
        filePath = Paths.get(path);
    }

    public void checkFileIntegrity(String expectedHash) throws Exception {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        byte[] fileBytes = Files.readAllBytes(filePath);
        byte[] hash = digest.digest(fileBytes);
        StringBuilder sb = new StringBuilder();
        for (byte b : hash) sb.append(String.format("%02x", b));

        if (!sb.toString().equals(expectedHash)) {
            LoggerUtil.logAlert("File integrity compromised: " + filePath);
        }
    }
}
