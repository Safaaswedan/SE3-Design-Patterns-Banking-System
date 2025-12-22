package transactions;

public class ManagerApprovalHandler extends ApprovalHandler {

    @Override
    public void approve(Transaction tx) {
        if (tx.getAmount() > 1000 && tx.getAmount() <= 10000) {
            System.out.println("Manager approved transaction: " + tx.getAmount());
            tx.execute();
        } else if (next != null) {
            next.approve(tx);
        } else {
            System.out.println("Transaction rejected: " + tx.getAmount());
        }
    }
}
