package accounts;

public class LoanAccount extends Account {
    private final double interestRate;

    public LoanAccount(String id, double balance, double interestRate) {
        super(id, balance);
        this.interestRate = interestRate;
    }

    @Override
    public void displayInfo() {
        System.out.println("LoanAccount: " + accountId + " | Balance: " + balance + " | Rate: " + interestRate);
    }
}
