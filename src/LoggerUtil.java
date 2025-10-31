import java.io.*;
import java.util.*;

public class LoggerUtil {
    private static final String LOG_FILE = "alerts.log";

    public static void logAlert(String message) {
        try (FileWriter fw = new FileWriter(LOG_FILE, true)) {
            fw.write(new Date() + " - " + message + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
