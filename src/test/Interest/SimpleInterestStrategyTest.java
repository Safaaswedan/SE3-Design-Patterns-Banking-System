package test.Interest;

import Interest.SimpleInterestStrategy;
import accounts.SavingsAccount;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SimpleInterestStrategyTest {

    @Test
    void test_simple_interest() {
        SavingsAccount sa = new SavingsAccount("SA-1", 1000);
        SimpleInterestStrategy strategy = new SimpleInterestStrategy();
        double interest = strategy.calculate(sa.getBalance());
        assertEquals(30, interest); // 5% على سبيل المثال
    }
}
