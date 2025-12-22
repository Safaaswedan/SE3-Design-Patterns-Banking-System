package accounts;

public class CheckingAccount extends Account {

    public CheckingAccount(String id, double balance) {
        super(id, balance);
    }

    @Override
    public void displayInfo() {
        System.out.println("CheckingAccount: " + accountId + " | Balance: " + balance);
    }
}
