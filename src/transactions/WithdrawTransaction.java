package transactions;

import accounts.Account;

public class WithdrawTransaction extends Transaction {

    public WithdrawTransaction(double amount, Account source) {
        super(amount, source, null);
    }

    @Override
    public void execute() {
        source.withdraw(amount);
        System.out.println("Withdrawal executed: " + amount);
    }
}
