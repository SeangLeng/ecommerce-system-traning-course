package mptc.seangleng.ecommerce.order.messaging.publisher;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import mptc.seangleng.ecommerce.order.ecommerce.valueobject.PaymentStatus;
import mptc.seangleng.ecommerce.order.event.OrderCreatedEvent;
import mptc.seangleng.ecommerce.order.messaging.model.PaymentRequestModel;
import mptc.seangleng.ecommerce.order.port.output.publisher.OrderCreatedMessagePublisher;
import mptc.seangleng.ecommerce.rocketmq.producer.RocketMQProducer;
import org.apache.rocketmq.common.message.MessageConst;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class OrderCreatedRocketMQPublisher implements OrderCreatedMessagePublisher {

    private final RocketMQProducer rocketMQProducer;

    @Override
    public void publish(OrderCreatedEvent domainEvent) {
        String orderId = domainEvent.getOrder().getId().value().toString();
        log.info("Order created with id: {}", orderId);

        // Map domain event to rocketmq message (contract model)
        PaymentRequestModel paymentRequestModel = PaymentRequestModel.builder()
                .orderId(orderId)
                .customerId(domainEvent.getOrder().getCustomerId().value().toString())
                .paymentStatus(PaymentStatus.PENDING)
                .price(domainEvent.getOrder().getPrice().amount())
                .build();
        Message<PaymentRequestModel> message = MessageBuilder.withPayload(paymentRequestModel)
                .setHeader(MessageConst.PROPERTY_TAGS, "created")
                .setHeader(MessageConst.PROPERTY_KEYS, orderId)
                .build();

        // Send message
        rocketMQProducer.send("ecommerce_order", "created", message);
    }
}
