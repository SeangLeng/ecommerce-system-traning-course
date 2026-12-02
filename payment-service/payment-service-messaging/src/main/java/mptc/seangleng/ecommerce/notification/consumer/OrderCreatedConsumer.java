package mptc.seangleng.ecommerce.notification.consumer;

import lombok.extern.slf4j.Slf4j;
import mptc.seangleng.ecommerce.order.messaging.consumer.RocketMQConsumer;
import mptc.seangleng.ecommerce.order.messaging.model.PaymentRequestModel;
import org.apache.rocketmq.common.message.MessageConst;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;
import tools.jackson.databind.json.JsonMapper;

@Slf4j
@Component
@RocketMQMessageListener(
        topic = "ecommerce_order",
        consumerGroup = "${spring.application.name}-group"
)
public class OrderCreatedConsumer extends RocketMQConsumer<PaymentRequestModel> {

    protected OrderCreatedConsumer(JsonMapper jsonMapper) {
        super(jsonMapper);
    }

    @Override
    protected void handle(Message<PaymentRequestModel> message) {
        log.info("Received message: {}", message);
        log.info("Headers KEYS: {}", message.getHeaders().get(MessageConst.PROPERTY_KEYS));
        log.info("Headers TAGS: {}", message.getHeaders().get(MessageConst.PROPERTY_TAGS));
        PaymentRequestModel paymentRequestModel = message.getPayload();
        log.info("Payload: {}", paymentRequestModel.orderId());
        log.info("Payload: {}", paymentRequestModel.customerId());
    }
}