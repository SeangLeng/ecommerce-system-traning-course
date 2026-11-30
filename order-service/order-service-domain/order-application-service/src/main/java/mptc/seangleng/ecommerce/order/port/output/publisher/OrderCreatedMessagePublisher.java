package mptc.seangleng.ecommerce.order.port.output.publisher;

import mptc.seangleng.ecommerce.order.event.OrderCreatedEvent;

public interface OrderCreatedMessagePublisher {
    void publish(OrderCreatedEvent event);
}
