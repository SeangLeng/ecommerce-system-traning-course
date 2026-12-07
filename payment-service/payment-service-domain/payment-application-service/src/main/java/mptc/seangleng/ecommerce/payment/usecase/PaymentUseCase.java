package mptc.seangleng.ecommerce.payment.usecase;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import mptc.seangleng.ecommerce.payment.dto.CreatePaymentCommand;
import mptc.seangleng.ecommerce.payment.entity.CreditEntry;
import mptc.seangleng.ecommerce.payment.entity.CreditHistory;
import mptc.seangleng.ecommerce.payment.entity.Payment;
import mptc.seangleng.ecommerce.payment.event.PaymentCancelledEvent;
import mptc.seangleng.ecommerce.payment.event.PaymentCompletedEvent;
import mptc.seangleng.ecommerce.payment.event.PaymentEvent;
import mptc.seangleng.ecommerce.payment.event.PaymentFailedEvent;
import mptc.seangleng.ecommerce.payment.exception.PaymentDomainException;
import mptc.seangleng.ecommerce.payment.mapper.PaymentDomainMapper;
import mptc.seangleng.ecommerce.payment.port.input.message.PaymentCancelledMessagePublisher;
import mptc.seangleng.ecommerce.payment.port.input.message.PaymentCompletedMessagePublisher;
import mptc.seangleng.ecommerce.payment.port.input.message.PaymentFailedMessagePublisher;
import mptc.seangleng.ecommerce.payment.port.input.message.PaymentRequestMessageListener;
import mptc.seangleng.ecommerce.payment.port.output.CreditEntryRepository;
import mptc.seangleng.ecommerce.payment.port.output.CreditHistoryRepository;
import mptc.seangleng.ecommerce.payment.port.output.PaymentRepository;
import mptc.seangleng.ecommerce.payment.service.PaymentDomainService;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@Slf4j
@RequiredArgsConstructor
public class PaymentUseCase implements PaymentRequestMessageListener {
    private final PaymentDomainService paymentDomainService;
    private final PaymentDomainMapper paymentDomainMapper;
    private final CreditEntryRepository creditEntryRepository;
    private final CreditHistoryRepository creditHistoryRepository;
    private final PaymentRepository paymentRepository;
    private final PaymentCompletedMessagePublisher paymentCompletedMessagePublisher;
    private final PaymentCancelledMessagePublisher paymentCancelledMessagePublisher;
    private final PaymentFailedMessagePublisher paymentFailedMessagePublisher;

    @Override
    public void completePayment(CreatePaymentCommand createPaymentCommand) {
        log.info("Start completePayment use case with orderId: {}", createPaymentCommand.orderId());

        Payment payment = paymentDomainMapper.createPaymentCommandToPayment(createPaymentCommand);

        CreditEntry creditEntry = creditEntryRepository.findByCustomerId(payment.getCustomerId())
                .orElseThrow(() -> new PaymentDomainException("Credit entry not found for customer"));

        List<CreditHistory> creditHistories = creditHistoryRepository.findByCustomerId(payment.getCustomerId().value())
                .orElseThrow(() -> new PaymentDomainException("Credit history not found for customer"));

        creditHistories.forEach(creditHistory -> log.info("Credit {} history: {}",
                creditHistory.getTransactionType(),
                creditHistory.getAmount().amount()));

        List<String> failureMessages = new ArrayList<>();
        PaymentEvent paymentEvent = paymentDomainService.validateAndInitiatePayment(payment, creditEntry,
                creditHistories, failureMessages);
        log.info("Payment event: {}", paymentEvent);

        // start saving into database
        paymentRepository.savePayment(payment);
        if (failureMessages.isEmpty()) {
            creditEntryRepository.save(creditEntry);
            creditHistoryRepository.save(creditHistories.getLast());
        }

        publishPaymentEvent(paymentEvent);
    }


    @Override
    public void cancelPayment(CreatePaymentCommand cancelPaymentCommand) {
        log.info("Start cancelPayment use case with orderId: {}", cancelPaymentCommand.orderId());

        Payment payment = paymentRepository.findByOrderId(cancelPaymentCommand.orderId())
                .orElseThrow(() -> new PaymentDomainException("Payment not found for orderId: " + cancelPaymentCommand.orderId()));

        CreditEntry creditEntry = creditEntryRepository.findByCustomerId(payment.getCustomerId())
                .orElseThrow(() -> new PaymentDomainException("Credit entry not found for customer"));

        List<CreditHistory> creditHistories = creditHistoryRepository.findByCustomerId(payment.getCustomerId().value())
                .orElseThrow(() -> new PaymentDomainException("Credit history not found for customer"));

        List<String> failureMessages = new ArrayList<>();

        PaymentEvent paymentEvent = paymentDomainService.validateAndCancelPayment(payment, creditEntry, creditHistories, failureMessages);
        log.info("Payment event: {}", paymentEvent);

        // start saving into database
        paymentRepository.savePayment(payment);
        if (failureMessages.isEmpty()) {
            creditEntryRepository.save(creditEntry);
            creditHistoryRepository.save(creditHistories.getLast());
        }

        publishPaymentEvent(paymentEvent);
    }

    private void publishPaymentEvent(PaymentEvent paymentEvent) {
        switch (paymentEvent) {
            case PaymentCompletedEvent completed -> paymentCompletedMessagePublisher.publish(completed);
            case PaymentCancelledEvent cancelled -> paymentCancelledMessagePublisher.publish(cancelled);
            case PaymentFailedEvent failed -> paymentFailedMessagePublisher.publish(failed);
            default -> throw new PaymentDomainException(
                    "Unexpected payment event: " + paymentEvent.getClass().getName());
        }
    }
}
