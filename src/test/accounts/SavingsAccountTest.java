package test.accounts;

import accounts.SavingsAccount;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SavingsAccountTest {

    @Test
    void deposit_increases_balance() {
        SavingsAccount sa = new SavingsAccount("SA-1", 1000);
        sa.deposit(500);
        assertEquals(1500, sa.getBalance());
    }

    @Test
    void withdraw_decreases_balance() {
        SavingsAccount sa = new SavingsAccount("SA-1", 1000);
        sa.withdraw(400);
        assertEquals(600, sa.getBalance());
    }
}
