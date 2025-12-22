package test;

import accounts.SavingsAccount;
import accounts.CheckingAccount;
import Interest.SimpleInterestStrategy;
import banking_system.BankFacade;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BankFacadeTest {

    @Test
    void test_calculate_interest() {
        BankFacade bank = new BankFacade();
        SavingsAccount sa = new SavingsAccount("SA-1", 1000);
        SimpleInterestStrategy strategy = new SimpleInterestStrategy();
        double interest = bank.calculateInterest(strategy, sa);
        assertEquals(30, interest);
    }

    @Test
    void test_notify_all() {
        BankFacade bank = new BankFacade();
        bank.addNotifier(message -> System.out.println("Notified: " + message));
        bank.notifyAll("Test Notification");
    }
}
