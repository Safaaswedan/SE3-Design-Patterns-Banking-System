package accounts;

public class ClosedState implements AccountState {

    @Override
    public void deposit(Account acc, double amount) {
        System.out.println("Cannot deposit: Account is closed permanently.");
    }

    @Override
    public void withdraw(Account acc, double amount) {
        System.out.println("Cannot withdraw: Account is closed permanently.");
    }

    @Override
    public String getStateName() {
        return "Closed";
    }
}
