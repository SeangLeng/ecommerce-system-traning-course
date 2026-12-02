package mptc.seangleng.ecommerce.order.port.output.publisher;


import mptc.seangleng.ecommerce.order.ecommerce.event.publisher.DomainEventPublisher;
import mptc.seangleng.ecommerce.order.event.OrderCreatedEvent;

public interface OrderCreatedMessagePublisher
        extends DomainEventPublisher<OrderCreatedEvent> {

}
