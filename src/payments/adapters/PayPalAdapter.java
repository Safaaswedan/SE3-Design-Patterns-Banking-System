package payments.adapters;

import payments.PaymentGateway;
import external.PayPalService;

public class PayPalAdapter implements PaymentGateway {

    private PayPalService payPalService = new PayPalService();

    @Override
    public void pay(double amount) {
        payPalService.sendPayment(amount);
    }
}
