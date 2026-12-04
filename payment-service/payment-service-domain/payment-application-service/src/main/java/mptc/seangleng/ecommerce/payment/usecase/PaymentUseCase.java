package mptc.seangleng.ecommerce.payment.usecase;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import mptc.seangleng.ecommerce.payment.dto.CreatePaymentCommand;
import mptc.seangleng.ecommerce.payment.port.input.message.PaymentRequestMessageListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@RequiredArgsConstructor
public class PaymentUseCase implements PaymentRequestMessageListener {
    @Override
    public void completePayment(CreatePaymentCommand createPaymentCommand) {
        log.info("Received complete payment command: {}", createPaymentCommand);
    }

    @Override
    public void cancelPayment(CreatePaymentCommand cancelPaymentCommand) {
        log.info("Received cancel payment command: {}", cancelPaymentCommand);
    }
}
