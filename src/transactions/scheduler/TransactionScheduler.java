package transactions.scheduler;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TransactionScheduler {

    private List<ScheduledTransaction> scheduled = new ArrayList<>();

    public void add(ScheduledTransaction tx) {
        scheduled.add(tx);
    }

    public void runDaily() {
        LocalDate today = LocalDate.now();
        for (ScheduledTransaction s : scheduled) {
            if (s.shouldExecute(today)) {
                s.getTransaction().execute();
            }
        }
    }
}
