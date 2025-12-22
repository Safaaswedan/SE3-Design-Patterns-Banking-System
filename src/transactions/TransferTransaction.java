package transactions;

import accounts.Account;

public class TransferTransaction extends Transaction {

    public TransferTransaction(double amount, Account source, Account destination) {
        super(amount, source, destination);
    }

    @Override
    public void execute() {
        source.withdraw(amount);
        destination.deposit(amount);
        System.out.println("Transfer executed: " + amount);
    }
}
