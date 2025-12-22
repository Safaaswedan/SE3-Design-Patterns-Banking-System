package notifications;

public class EmailNotifier implements NotificationObserver {
    @Override
    public void notify(String message) {
        System.out.println("Email sent: " + message);
    }
}
