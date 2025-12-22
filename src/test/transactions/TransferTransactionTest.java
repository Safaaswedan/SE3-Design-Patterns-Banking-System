package test.transactions;

import accounts.SavingsAccount;
import accounts.CheckingAccount;
import org.junit.jupiter.api.Test;
import transactions.TransferTransaction;

import static org.junit.jupiter.api.Assertions.*;

class TransferTransactionTest {

    @Test
    void execute_transfer_transaction() {
        SavingsAccount sa = new SavingsAccount("SA-1", 2000);
        CheckingAccount ca = new CheckingAccount("CA-1", 1000);
        TransferTransaction t = new TransferTransaction(500, sa, ca);
        t.execute();
        assertEquals(1500, sa.getBalance());
        assertEquals(1500, ca.getBalance());
    }
}
