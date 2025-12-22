package transactions;

import accounts.Account;

public abstract class Transaction {

    protected double amount;
    protected Account source;
    protected Account destination;

    public Transaction(double amount, Account source, Account destination) {
        this.amount = amount;
        this.source = source;
        this.destination = destination;
    }

    public double getAmount() {
        return amount;
    }

    public abstract void execute();
}
