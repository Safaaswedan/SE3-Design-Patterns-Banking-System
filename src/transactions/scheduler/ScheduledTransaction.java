package transactions.scheduler;

import transactions.Transaction;
import java.time.LocalDate;

public class ScheduledTransaction {
    private Transaction transaction;
    private LocalDate executionDate;
    private boolean recurring;

    public ScheduledTransaction(Transaction tx, LocalDate date, boolean recurring) {
        this.transaction = tx;
        this.executionDate = date;
        this.recurring = recurring;
    }

    public boolean shouldExecute(LocalDate today) {
        return executionDate.equals(today);
    }

    public Transaction getTransaction() {
        return transaction;
    }
}
