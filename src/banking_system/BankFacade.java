package banking_system;

import accounts.*;
import Interest.InterestStrategy;
import accounts.decorators.InsuranceFeature;
import accounts.decorators.OverdraftProtection;
import accounts.decorators.PremiumService;
import notifications.NotificationObserver;
import payments.PaymentGateway;
import payments.adapters.PayPalAdapter;
import transactions.*;
import transactions.audit.AuditService;

import java.util.ArrayList;
import java.util.List;
import accounts.SavingsAccount;
import accounts.decorators.OverdraftProtection;
public class BankFacade {

    private List<NotificationObserver> observers = new ArrayList<>();
    private List<Account> accounts = new ArrayList<>();

    public void addNotifier(NotificationObserver obs) {
        observers.add(obs);
    }

    public void notifyAll(String message) {
        for (NotificationObserver o : observers) o.notify(message);
    }

    public void processTransaction(Transaction tx) {
        ApprovalHandler auto = new AutoApprovalHandler();
        ApprovalHandler manager = new ManagerApprovalHandler();
        auto.setNext(manager);

        auto.approve(tx);

        // تسجيل في Audit Log
        AuditService.record("Transaction: " + tx.getClass().getSimpleName() +
                " Amount: " + tx.getAmount(), "SYSTEM");

        notifyAll("Transaction processed: " + tx.getAmount());
    }

    public double calculateInterest(InterestStrategy strategy, Account acc) {
        return strategy.calculate(acc.getBalance());
    }

    public void addAccount(Account acc) {
        accounts.add(acc);
    }

    public List<Account> getAccounts() {
        return accounts;
    }
    public List<String> getAuditLog() {
        return AuditService.getRecords();
    }
    public void createSampleAccounts() {
        SavingsAccount sa = new SavingsAccount("SA-1", 5000);
        CheckingAccount ca = new CheckingAccount("CA-1", 2000);
        LoanAccount la = new LoanAccount("LA-1", 10000,20);
        InvestmentAccount ia = new InvestmentAccount("IA-1", 15000, "Stocks");


        AccountGroup family = new AccountGroup("FamilyGroup");
        family.addAccount(sa);
        family.addAccount(ca);

        addAccount(sa);
        addAccount(ca);
        addAccount(la);
        addAccount(ia);
        addAccount(family);


        PaymentGateway gateway = new PayPalAdapter();
        gateway.pay(500);


        Account protectedSa = new OverdraftProtection(sa, 500);

        Account acc = new SavingsAccount("SA-1", 1000);

        acc = new OverdraftProtection(acc, 500);
        acc = new PremiumService(acc);
        acc = new InsuranceFeature(acc);

        acc.displayInfo();
        acc.withdraw(1300); // مسموح
        acc.withdraw(2000);

    }
}
