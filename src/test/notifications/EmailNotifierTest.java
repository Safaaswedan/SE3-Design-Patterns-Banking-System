package test.notifications;


import notifications.EmailNotifier;
import org.junit.jupiter.api.Test;

class EmailNotifierTest {

    @Test
    void test_email_notifier() {
        EmailNotifier en = new EmailNotifier();
        en.notify("Test Email");
        // هنا نتحقق من الطباعة في الكونسول
    }
}

