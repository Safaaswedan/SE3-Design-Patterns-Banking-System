package banking_system;

import accounts.*;
import Interest.*;
import notifications.*;
import transactions.*;
import users.Role;
import users.User;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        BankFacade bank = new BankFacade();

        // =========================
        // Users
        // =========================
        User customer = new User("Ali", Role.CUSTOMER);
        User teller = new User("Sara", Role.TELLER);
        User managerUser = new User("Ahmed", Role.MANAGER);
        User admin = new User("Admin", Role.ADMIN);

        // =========================
        // Notifiers (Observer Pattern)
        // =========================
        bank.addNotifier(new EmailNotifier());
        bank.addNotifier(new SMSNotifier());

        // =========================
        // Accounts
        // =========================
        SavingsAccount sa = new SavingsAccount("SA-1", 5000);
        CheckingAccount ca = new CheckingAccount("CA-1", 2000);
        InvestmentAccount ia = new InvestmentAccount("IA-1", 15000, "Stocks");
        LoanAccount la = new LoanAccount("LA-1", 10000, 5.5);

        AccountGroup family = new AccountGroup("FamilyGroup");
        family.addAccount(sa);
        family.addAccount(ca);
        family.addAccount(ia);
        family.addAccount(la);

        System.out.println("=== Initial Account Info ===");
        family.displayInfo();

        // =========================
        // Interest calculation (Strategy Pattern)
        // =========================
        InterestStrategy simple = new SimpleInterestStrategy();
        InterestStrategy compound = new CompoundInterestStrategy();

        System.out.println("\n=== Interest Calculation ===");
        System.out.println("Simple interest on SA-1: " + bank.calculateInterest(simple, sa));
        System.out.println("Compound interest on IA-1: " + bank.calculateInterest(compound, ia));

        // =========================
        // Transactions (Chain of Responsibility)
        // =========================
        System.out.println("\n=== Processing Transactions ===");
        Transaction t1 = new DepositTransaction(500, sa);
        Transaction t2 = new WithdrawTransaction(1000, ca);
        Transaction t3 = new TransferTransaction(3000, sa, ia);
        Transaction t4 = new WithdrawTransaction(12000, la); // should require manager approval

        List<Transaction> transactions = List.of(t1, t2, t3, t4);
        for (Transaction tx : transactions) {
            bank.processTransaction(tx);
        }

        // =========================
        // Account States demo
        // =========================
        System.out.println("\n=== Testing Account States ===");
        sa.setState(new FrozenState());
        System.out.println("Trying to deposit 100 to frozen SA-1:");
        sa.deposit(100); // should fail

        sa.setState(new ActiveState());
        System.out.println("Depositing 100 to active SA-1:");
        sa.deposit(100); // should succeed

        la.setState(new SuspendedState());
        System.out.println("Trying to withdraw 500 from suspended LA-1:");
        la.withdraw(500); // should fail

        // =========================
        // Role-based access demo
        // =========================
        System.out.println("\n=== Role-based Access Demo ===");

        if (customer.getRole() == Role.CUSTOMER) {
            System.out.println(customer.getName() + " deposits 200 to SA-1");
            sa.deposit(200);
        }

        if (teller.getRole() == Role.TELLER) {
            System.out.println(teller.getName() + " views all accounts:");
            family.displayInfo();
        }

        if (managerUser.getRole() == Role.MANAGER) {
            System.out.println(managerUser.getName() + " views audit log:");
            bank.getAuditLog().forEach(System.out::println);
        }

        if (admin.getRole() == Role.ADMIN) {
            System.out.println(admin.getName() + " generates daily report:");
            generateDailyReport(family, bank.getAuditLog());
        }

        // =========================
        // Final Account Balances
        // =========================
        System.out.println("\n=== Final Account Balances ===");
        family.displayInfo();
    }

    // =========================
    // Example Daily Report
    // =========================
    private static void generateDailyReport(AccountGroup group, List<String> auditLog) {
        System.out.println("\n--- Daily Report ---");
        System.out.println("Accounts Summary:");
        group.displayInfo();

        System.out.println("\nTransactions:");
        for (String entry : auditLog) {
            System.out.println(entry);
        }
        System.out.println("--- End of Report ---");
    }
}
