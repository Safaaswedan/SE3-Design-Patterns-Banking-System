package test.notifications;

import notifications.AccountNotifier;
import notifications.EmailNotifier;
import notifications.Observer;
import notifications.SMSNotifier;
import org.junit.jupiter.api.Test;


import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;

class AccountNotifierTest {

    @Test
    void testNotifyAllCallsObservers() {
        AccountNotifier notifier = new AccountNotifier();

        // إنشاء Mock Observer
        Observer mockObserver1 = mock(Observer.class);
        Observer mockObserver2 = mock(Observer.class);

        notifier.addObserver(mockObserver1);
        notifier.addObserver(mockObserver2);

        notifier.notifyAll("Test message");

        // تحقق أن update تم استدعاؤه لكل Observer
        verify(mockObserver1, times(1)).update("Test message");
        verify(mockObserver2, times(1)).update("Test message");
    }
}
