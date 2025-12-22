/*package banking_system;

import accounts.Account;
import accounts.AccountGroup;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

public class DashboardController {

    private BankFacade bank;
    private VBox view;

    private ListView<String> accountListView;
    private ListView<String> notificationsView;

    public DashboardController(BankFacade bank) {
        this.bank = bank;
        view = new VBox(10);
        view.setPadding(new Insets(15));

        Label lbl = new Label("Bank Dashboard");

        accountListView = new ListView<>();
        notificationsView = new ListView<>();

        Button refreshBtn = new Button("Refresh Accounts");
        refreshBtn.setOnAction(e -> updateAccounts());

        Button depositBtn = new Button("Deposit 500 to SA-1");
        depositBtn.setOnAction(e -> {
            Account sa = bank.getAccounts().get(0); // SA-1
            bank.processTransaction(new transactions.DepositTransaction(500, sa));
            updateNotifications();
            updateAccounts();
        });

        view.getChildren().addAll(lbl, refreshBtn, depositBtn,
                new Label("Accounts:"), accountListView,
                new Label("Notifications:"), notificationsView);

        updateAccounts();
        updateNotifications();
    }

    public VBox getView() {
        return view;
    }

    private void updateAccounts() {
        accountListView.getItems().clear();
        for (Account acc : bank.getAccounts()) {
            if (acc instanceof AccountGroup) {
                accountListView.getItems().add("Group: " + ((AccountGroup) acc).getName());
            } else {
                accountListView.getItems().add(acc.getAccountId() + " | Balance: " + acc.getBalance());
            }
        }
    }

    private void updateNotifications() {
        notificationsView.getItems().clear();
        bank.getAccounts().forEach(acc -> {
            notificationsView.getItems().add("Account: " + acc.getAccountId() + " | State: " + acc.getState());
        });
    }
}
*/