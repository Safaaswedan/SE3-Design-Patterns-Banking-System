package accounts;

import java.util.ArrayList;
import java.util.List;

public class AccountGroup extends Account {

    private final List<Account> accounts = new ArrayList<>();

    public AccountGroup(String id) {
        super(id, 0);
    }
    public String getName() {
        return accountId;
    }
    public void addAccount(Account acc) {
        accounts.add(acc);
    }

    public void removeAccount(Account acc) {
        accounts.remove(acc);
    }

    @Override
    public double getBalance() {
        return accounts.stream().mapToDouble(Account::getBalance).sum();
    }

    @Override
    public void displayInfo() {
        System.out.println("Account Group: " + accountId);
        for (Account a : accounts) {
            a.displayInfo();
        }
    }
}
