package transactions.audit;

import java.util.ArrayList;
import java.util.List;

public class AuditService {
    private static List<String> records = new ArrayList<>();

    public static void record(String message, String user) {
        records.add(user + ": " + message);
    }

    public static List<String> getRecords() {
        return new ArrayList<>(records); // ترجع نسخة لتجنب التعديل الخارجي
    }
    private static List<AuditLog> logs = new ArrayList<>();



    public static List<AuditLog> getLogs() {
        return logs;
    }
}
