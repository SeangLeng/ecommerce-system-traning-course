package mptc.seangleng.ecommerce.order.usecase;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import mptc.seangleng.ecommerce.order.dto.CompleteOrderPaymentCommand;
import mptc.seangleng.ecommerce.order.ecommerce.valueobject.OrderId;
import mptc.seangleng.ecommerce.order.entity.Order;
import mptc.seangleng.ecommerce.order.event.OrderPaidEvent;
import mptc.seangleng.ecommerce.order.exception.OrderDomainException;
import mptc.seangleng.ecommerce.order.port.output.repository.OrderRepository;
import mptc.seangleng.ecommerce.order.service.OrderDomainService;

import java.util.UUID;

@Slf4j
@RequiredArgsConstructor
public class CompleteOrderPaymentUseCase {
    private final OrderRepository orderRepository;
    private final OrderDomainService orderDomainService;

    public void execute(CompleteOrderPaymentCommand completeOrderPaymentCommand) {
        log.info("Complete order payment");
        Order order = orderRepository.findById(new OrderId(UUID.fromString(completeOrderPaymentCommand.orderId())).value())
                .orElseThrow(() -> new OrderDomainException("Order could not be found!"));
        OrderPaidEvent orderPaidEvent = orderDomainService.payOrder(order);
        log.info("Order paid event: {}", orderPaidEvent);
        orderRepository.saveOrder(order);
    }
}
