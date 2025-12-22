package accounts;

public class SavingsAccount extends Account {

    public SavingsAccount(String id, double balance) {
        super(id, balance);
    }

    @Override
    public void displayInfo() {
        System.out.println("SavingsAccount: " + accountId + " | Balance: " + balance);
    }
}
