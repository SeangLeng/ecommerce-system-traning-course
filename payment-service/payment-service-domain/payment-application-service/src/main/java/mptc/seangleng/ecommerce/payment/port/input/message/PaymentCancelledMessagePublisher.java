package mptc.seangleng.ecommerce.payment.port.input.message;

import mptc.seangleng.ecommerce.order.ecommerce.event.publisher.DomainEventPublisher;
import mptc.seangleng.ecommerce.payment.event.PaymentCancelledEvent;

public interface PaymentCancelledMessagePublisher extends DomainEventPublisher<PaymentCancelledEvent> {
}
