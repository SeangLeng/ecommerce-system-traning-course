package mptc.seangleng.ecommerce.payment.port.input.message;

import mptc.seangleng.ecommerce.order.ecommerce.event.publisher.DomainEventPublisher;
import mptc.seangleng.ecommerce.payment.event.PaymentFailedEvent;

public interface PaymentFailedMessagePublisher extends DomainEventPublisher<PaymentFailedEvent> {
}
