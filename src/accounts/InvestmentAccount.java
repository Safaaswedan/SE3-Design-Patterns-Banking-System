package accounts;

public class InvestmentAccount extends Account {
    private String investmentType;

    public InvestmentAccount(String id, double balance, String investmentType) {
        super(id, balance);
        this.investmentType = investmentType;
    }

    @Override
    public void displayInfo() {
        System.out.println("InvestmentAccount: " + accountId + " | Balance: " + balance + " | Type: " + investmentType);
    }
}
