package accounts.decorators;

import accounts.Account;

public class InsuranceFeature extends AccountDecorator {

    public InsuranceFeature(Account account) {
        super(account);
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Account Insurance Enabled");
    }
}
