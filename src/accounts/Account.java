package accounts;

import notifications.AccountNotifier;
import notifications.Observer;

public abstract class Account {
    protected String accountId;
    protected double balance;

    // State Pattern
    protected AccountState state = new ActiveState();

    // Notification system
    private final AccountNotifier notifier = new AccountNotifier();

    public Account(String id, double balance) {
        this.accountId = id;
        this.balance = balance;
    }

    // Getters
    public String getAccountId() { return accountId; }
    public double getBalance() { return balance; }
    public String getState() { return state.getStateName(); }

    // State Pattern
    public void setState(AccountState state) {
        this.state = state;
        System.out.println("Account state changed to: " + state.getStateName());
        notifyObservers("Account state changed to: " + state.getStateName());
    }

    // Deposit / Withdraw باستخدام State Pattern + Notifications
    public void deposit(double amount) {
        state.deposit(this, amount); // State Pattern
        notifyObservers("Deposited " + amount + ". New balance: " + balance);
        if (amount > 1000) {
            notifyObservers("Large transaction alert: " + amount);
        }
    }

    public void withdraw(double amount) {
        state.withdraw(this, amount); // State Pattern
        notifyObservers("Withdrawn " + amount + ". New balance: " + balance);
        if (amount > 1000) {
            notifyObservers("Large transaction alert: " + amount);
        }
    }

    // Notification methods
    public void addObserver(Observer o) {
        notifier.addObserver(o);
    }

    public void removeObserver(Observer o) {
        notifier.removeObserver(o);
    }

    protected void notifyObservers(String message) {
        notifier.notifyAll(message);
    }

    // Abstract display method
    public abstract void displayInfo();
}
