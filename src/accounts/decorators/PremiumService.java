package accounts.decorators;

import accounts.Account;

public class PremiumService extends AccountDecorator {

    public PremiumService(Account account) {
        super(account);
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Premium Service Enabled");
    }
}
