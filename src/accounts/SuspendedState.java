package accounts;

public class SuspendedState implements AccountState {

    @Override
    public void deposit(Account acc, double amount) {
        acc.balance += amount;
        System.out.println("Deposited " + amount + " during suspension | New Balance: " + acc.balance);
    }

    @Override
    public void withdraw(Account acc, double amount) {
        System.out.println("Cannot withdraw: Account is suspended.");
    }

    @Override
    public String getStateName() {
        return "Suspended";
    }
}
