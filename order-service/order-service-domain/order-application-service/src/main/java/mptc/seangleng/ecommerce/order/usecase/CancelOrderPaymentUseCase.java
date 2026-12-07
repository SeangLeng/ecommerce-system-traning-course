package mptc.seangleng.ecommerce.order.usecase;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import mptc.seangleng.ecommerce.order.dto.CancelOrderPaymentCommand;
import mptc.seangleng.ecommerce.order.ecommerce.valueobject.OrderId;
import mptc.seangleng.ecommerce.order.ecommerce.valueobject.OrderStatus;
import mptc.seangleng.ecommerce.order.entity.Order;
import mptc.seangleng.ecommerce.order.event.OrderCancelledEvent;
import mptc.seangleng.ecommerce.order.exception.OrderDomainException;
import mptc.seangleng.ecommerce.order.port.output.repository.OrderRepository;
import mptc.seangleng.ecommerce.order.service.OrderDomainService;

import java.util.UUID;

@Slf4j
@RequiredArgsConstructor
public class CancelOrderPaymentUseCase {
    private final OrderRepository orderRepository;
    private final OrderDomainService orderDomainService;

    public void execute(CancelOrderPaymentCommand cancelOrderPaymentCommand) {
        log.info("Cancel order payment for order id: {}", cancelOrderPaymentCommand.orderId());
        Order order = orderRepository.findById(new OrderId(UUID.fromString(cancelOrderPaymentCommand.orderId())).value())
                .orElseThrow(() -> new OrderDomainException("Order could not be found!"));

        if (order.getOrderStatus() == OrderStatus.PAID) {
            OrderCancelledEvent orderCancelledEvent = orderDomainService.cancelOrderPayment(
                    order, cancelOrderPaymentCommand.failureMessages());
            log.info("Order cancel initiated: {}", orderCancelledEvent);
        } else {
            orderDomainService.cancelOrder(order, cancelOrderPaymentCommand.failureMessages());
            log.info("Order cancelled after payment status {}", cancelOrderPaymentCommand.paymentStatus());
        }

        orderRepository.saveOrder(order);
    }
}
