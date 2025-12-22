package transactions;

public class AutoApprovalHandler extends ApprovalHandler {

    @Override
    public void approve(Transaction tx) {
        if (tx.getAmount() <= 1000) {
            System.out.println("Auto-approved transaction: " + tx.getAmount());
            tx.execute();
        } else if (next != null) {
            next.approve(tx);
        }
    }
}
