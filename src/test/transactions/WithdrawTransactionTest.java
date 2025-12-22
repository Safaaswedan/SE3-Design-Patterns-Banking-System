package test.transactions;


import accounts.SavingsAccount;
import org.junit.jupiter.api.Test;
import transactions.WithdrawTransaction;

import static org.junit.jupiter.api.Assertions.*;

class WithdrawTransactionTest {

    @Test
    void testWithdrawReducesBalance() {
        SavingsAccount account = new SavingsAccount("ACC-1", 1000);

        WithdrawTransaction tx = new WithdrawTransaction(300, account);
        tx.execute();

        assertEquals(700, account.getBalance());
    }
}
