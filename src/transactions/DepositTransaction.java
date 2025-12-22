package transactions;

import accounts.Account;

public class DepositTransaction extends Transaction {

    public DepositTransaction(double amount, Account destination) {
        super(amount, null, destination);
    }

    @Override
    public void execute() {
        destination.deposit(amount);
        System.out.println("Deposit executed: " + amount);
    }
}
