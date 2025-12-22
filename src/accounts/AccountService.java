package accounts;

import java.util.HashMap;
import java.util.Map;

public class AccountService {

    private Map<String, Account> accounts = new HashMap<>();

    // إنشاء حساب
    public Account createAccount(Account account) {
        accounts.put(account.getAccountId(), account);
        System.out.println("Account created: " + account.getAccountId());
        return account;
    }

    // تعديل حساب (تغيير الحالة مثلاً)
    public void updateAccountState(String accountId, AccountState newState) {
        Account acc = accounts.get(accountId);
        if (acc != null) {
            acc.setState(newState);
            System.out.println("Account state updated: " + accountId);
        }
    }

    // إغلاق حساب
    public void closeAccount(String accountId) {
        Account acc = accounts.get(accountId);
        if (acc != null) {
            acc.setState(new ClosedState());
            System.out.println("Account closed: " + accountId);
        }
    }

    public Account getAccount(String accountId) {
        return accounts.get(accountId);
    }
}
