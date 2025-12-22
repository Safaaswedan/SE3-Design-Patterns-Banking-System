package test.transactions;

import accounts.SavingsAccount;
import org.junit.jupiter.api.Test;
import transactions.AutoApprovalHandler;
import transactions.DepositTransaction;
import transactions.ManagerApprovalHandler;

import static org.junit.jupiter.api.Assertions.*;

class ApprovalHandlerTest {

    @Test
    void testAutoApprovalForSmallAmount() {
        SavingsAccount account = new SavingsAccount("ACC-1", 500);

        DepositTransaction tx = new DepositTransaction(200, account);

        AutoApprovalHandler auto = new AutoApprovalHandler();
        ManagerApprovalHandler manager = new ManagerApprovalHandler();

        auto.setNext(manager);

        auto.approve(tx);

        // 500 + 200 = 700
        assertEquals(700, account.getBalance());
    }
//اختبار ManagerApprovalHandler
    @Test
    void testManagerApprovalForLargeAmount() {
        SavingsAccount account = new SavingsAccount("ACC-2", 1000);

        DepositTransaction tx = new DepositTransaction(2000, account);

        AutoApprovalHandler auto = new AutoApprovalHandler();
        ManagerApprovalHandler manager = new ManagerApprovalHandler();

        auto.setNext(manager);

        auto.approve(tx);

        // 1000 + 2000 = 3000
        assertEquals(3000, account.getBalance());
    }
//اختبار الرفض (مبلغ أكبر من 10000)
@Test
void testTransactionRejected() {
    SavingsAccount account = new SavingsAccount("ACC-3", 1000);

    DepositTransaction tx = new DepositTransaction(20000, account);

    AutoApprovalHandler auto = new AutoApprovalHandler();
    ManagerApprovalHandler manager = new ManagerApprovalHandler();

    auto.setNext(manager);

    auto.approve(tx);
    assertEquals(1000, account.getBalance());
}

}
