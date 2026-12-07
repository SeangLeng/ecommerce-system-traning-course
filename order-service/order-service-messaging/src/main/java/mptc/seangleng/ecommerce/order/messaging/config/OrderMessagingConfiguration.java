package mptc.seangleng.ecommerce.order.messaging.config;

import mptc.seangleng.ecommerce.order.port.output.repository.OrderRepository;
import mptc.seangleng.ecommerce.order.service.OrderDomainService;
import mptc.seangleng.ecommerce.order.usecase.CancelOrderPaymentUseCase;
import mptc.seangleng.ecommerce.order.usecase.CompleteOrderPaymentUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OrderMessagingConfiguration {

    @Bean
    public CompleteOrderPaymentUseCase completeOrderPaymentUseCase(OrderRepository orderRepository,
                                                                   OrderDomainService orderDomainService) {
        return new CompleteOrderPaymentUseCase(orderRepository, orderDomainService);
    }

    @Bean
    public CancelOrderPaymentUseCase cancelOrderPaymentUseCase(OrderRepository orderRepository,
                                                               OrderDomainService orderDomainService) {
        return new CancelOrderPaymentUseCase(orderRepository, orderDomainService);
    }
}
