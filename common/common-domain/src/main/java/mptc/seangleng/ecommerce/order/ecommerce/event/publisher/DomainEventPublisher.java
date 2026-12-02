package mptc.seangleng.ecommerce.order.ecommerce.event.publisher;

import mptc.seangleng.ecommerce.order.ecommerce.event.DomainEvent;

public interface DomainEventPublisher<T extends DomainEvent> {
    void publish(T domainEvent);
}
