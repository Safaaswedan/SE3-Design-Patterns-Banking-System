package accounts.decorators;

import accounts.Account;

public class OverdraftProtection extends AccountDecorator {

    private double limit;

    public OverdraftProtection(Account account, double limit) {
        super(account); // يربط مع الحساب الأصلي
        this.limit = limit;
    }

    @Override
    public void displayInfo() {
        super.displayInfo(); // يعرض معلومات الحساب الأصلي
        System.out.println("Overdraft limit: " + limit);
    }

    // مثال على تعديل سلوك السحب
    @Override
    public void withdraw(double amount) {
        if (amount <= getBalance() + limit) {
            wrappedAccount.withdraw(amount);
        } else {
            System.out.println("Cannot withdraw: exceeds overdraft limit");
        }
    }
}
