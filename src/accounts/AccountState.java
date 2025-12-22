package accounts;

public interface AccountState {
    void deposit(Account acc, double amount);
    void withdraw(Account acc, double amount);
    String getStateName();
}
