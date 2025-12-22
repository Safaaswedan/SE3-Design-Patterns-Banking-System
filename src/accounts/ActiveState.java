package accounts;

public class ActiveState implements AccountState {
    @Override
    public void deposit(Account account, double amount) {
        account.balance += amount; // تعديل الرصيد مباشرة
        System.out.println("Auto-approved transaction: " + amount);
    }

    @Override
    public void withdraw(Account account, double amount) {
        if (account.getBalance() >= amount) {
            account.balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    @Override
    public String getStateName() {
        return "Active";
    }
}

