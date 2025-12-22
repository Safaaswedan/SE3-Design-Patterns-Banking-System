package transactions.audit;

import java.time.LocalDateTime;

public class AuditLog {
    private String action;
    private LocalDateTime time;
    private String user;

    public AuditLog(String action, String user) {
        this.action = action;
        this.user = user;
        this.time = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return time + " | " + user + " | " + action;
    }
}
