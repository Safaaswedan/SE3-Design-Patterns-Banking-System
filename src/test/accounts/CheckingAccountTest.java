package test.accounts;

import accounts.CheckingAccount;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CheckingAccountTest {

    @Test
    void deposit_increases_balance() {
        CheckingAccount ca = new CheckingAccount("CA-1", 2000);
        ca.deposit(1000);
        assertEquals(3000, ca.getBalance());
    }

    @Test
    void withdraw_decreases_balance() {
        CheckingAccount ca = new CheckingAccount("CA-1", 2000);
        ca.withdraw(500);
        assertEquals(1500, ca.getBalance());
    }
}
