package mptc.seangleng.ecommerce.payment.port.input.message;

import mptc.seangleng.ecommerce.payment.dto.CreatePaymentCommand;

public interface PaymentRequestMessageListener {
    void completePayment(CreatePaymentCommand createPaymentCommand);
    void cancelPayment(CreatePaymentCommand cancelPaymentCommand);
}
