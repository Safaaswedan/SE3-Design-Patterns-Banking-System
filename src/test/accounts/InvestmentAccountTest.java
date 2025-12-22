package test.accounts;

import accounts.InvestmentAccount;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InvestmentAccountTest {

    @Test
    void deposit_increases_balance() {
        InvestmentAccount ia = new InvestmentAccount("IA-1", 5000, "Stocks");
        ia.deposit(2000);
        assertEquals(7000, ia.getBalance());
    }

    @Test
    void withdraw_decreases_balance() {
        InvestmentAccount ia = new InvestmentAccount("IA-1", 5000, "Stocks");
        ia.withdraw(1500);
        assertEquals(3500, ia.getBalance());
    }
}
