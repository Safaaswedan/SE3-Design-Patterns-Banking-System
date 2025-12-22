package test.transactions;

import accounts.SavingsAccount;
import org.junit.jupiter.api.Test;
import transactions.DepositTransaction;

import static org.junit.jupiter.api.Assertions.*;

class DepositTransactionTest {

    @Test
    void execute_deposit_transaction() {
        SavingsAccount sa = new SavingsAccount("SA-1", 1000);
        DepositTransaction t = new DepositTransaction(500, sa);
        t.execute();
        assertEquals(1500, sa.getBalance());
    }
}
