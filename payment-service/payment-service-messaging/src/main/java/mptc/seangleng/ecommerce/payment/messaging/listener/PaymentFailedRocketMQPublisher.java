package mptc.seangleng.ecommerce.payment.messaging.listener;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import mptc.seangleng.ecommerce.payment.messaging.mapper.PaymentMessagingMapper;
import mptc.seangleng.ecommerce.payment.event.PaymentFailedEvent;
import mptc.seangleng.ecommerce.payment.port.input.message.PaymentFailedMessagePublisher;
import mptc.seangleng.ecommerce.rocketmq.model.PaymentResponseModel;
import mptc.seangleng.ecommerce.rocketmq.producer.RocketMQProducer;
import org.apache.rocketmq.common.message.MessageConst;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@RequiredArgsConstructor
public class PaymentFailedRocketMQPublisher implements PaymentFailedMessagePublisher {

    private final PaymentMessagingMapper paymentMessagingMapper;
    private final RocketMQProducer rocketMQProducer;

    @Override
    public void publish(PaymentFailedEvent domainEvent) {
        PaymentResponseModel paymentResponseModel = paymentMessagingMapper.toPaymentResponseModel(domainEvent);
        log.info("Publishing payment failed event for order ID: {}", paymentResponseModel.orderId());
        Message<PaymentResponseModel> msgPayload = MessageBuilder.withPayload(paymentResponseModel)
                .setHeader(MessageConst.PROPERTY_TAGS, "failed")
                .setHeader(MessageConst.PROPERTY_KEYS, paymentResponseModel.paymentId())
                .build();
        rocketMQProducer.send("ecommerce_payment", "failed", msgPayload);
    }
}
