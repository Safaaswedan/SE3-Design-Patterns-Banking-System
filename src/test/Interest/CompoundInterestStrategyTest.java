package test.Interest;

import Interest.CompoundInterestStrategy;
import accounts.SavingsAccount;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CompoundInterestStrategyTest {

    @Test
    void test_compound_interest() {
        SavingsAccount sa = new SavingsAccount("SA-1", 1000);
        CompoundInterestStrategy strategy = new CompoundInterestStrategy();
        double interest = strategy.calculate(sa.getBalance());
        assertTrue(interest > 0);
    }
}
