package mptc.seangleng.ecommerce.order.port.output.repository;

import mptc.seangleng.ecommerce.order.entity.Order;

import java.util.Optional;
import java.util.UUID;

public interface OrderRepository {
    Order saveOrder(Order order);
    Optional<Order> findById(UUID id);
}
