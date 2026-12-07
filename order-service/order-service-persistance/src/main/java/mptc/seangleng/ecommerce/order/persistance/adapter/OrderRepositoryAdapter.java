package mptc.seangleng.ecommerce.order.persistance.adapter;

import lombok.RequiredArgsConstructor;
import mptc.seangleng.ecommerce.order.persistance.entity.OrderEntity;
import mptc.seangleng.ecommerce.order.persistance.mapper.OrderPersistenceMapper;
import mptc.seangleng.ecommerce.order.persistance.repository.OrderJpaRepository;
import mptc.seangleng.ecommerce.order.port.output.repository.OrderRepository;
import mptc.seangleng.ecommerce.order.entity.Order;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class OrderRepositoryAdapter implements OrderRepository {
    private final OrderJpaRepository orderJpaRepository;
    private final OrderPersistenceMapper orderPersistenceMapper;

    @Override
    public Order saveOrder(Order order) {
        OrderEntity orderEntity = orderPersistenceMapper.orderToOrderEntity(order);
        if (orderEntity.getId() != null && orderJpaRepository.existsById(orderEntity.getId())) {
            orderEntity.setNewEntity(false);
        }
        OrderEntity saveOrder = orderJpaRepository.save(orderEntity);
        return orderPersistenceMapper.orderEntityToOrder(saveOrder);
    }

    @Override
    public Optional<Order> findById(UUID id) {
        return orderJpaRepository.findById(id)
                .map(orderPersistenceMapper::orderEntityToOrder);
    }
}
