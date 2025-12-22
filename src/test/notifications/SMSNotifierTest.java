package test.notifications;

import notifications.SMSNotifier;
import org.junit.jupiter.api.Test;

class SMSNotifierTest {

    @Test
    void test_sms_notifier() {
        SMSNotifier sn = new SMSNotifier();
        sn.notify("Test SMS");
        // تحقق من الطباعة في الكونسول
    }
}
