package mptc.seangleng.ecommerce.payment.messaging.listener;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import mptc.seangleng.ecommerce.payment.messaging.mapper.PaymentMessagingMapper;
import mptc.seangleng.ecommerce.payment.event.PaymentCompletedEvent;
import mptc.seangleng.ecommerce.payment.port.input.message.PaymentCompletedMessagePublisher;
import mptc.seangleng.ecommerce.rocketmq.model.PaymentResponseModel;
import mptc.seangleng.ecommerce.rocketmq.producer.RocketMQProducer;
import org.apache.rocketmq.common.message.MessageConst;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@RequiredArgsConstructor
public class PaymentCompletedRocketMQPublisher implements PaymentCompletedMessagePublisher {

    private final PaymentMessagingMapper paymentMessagingMapper;
    private final RocketMQProducer rocketMQProducer;

    @Override
    public void publish(PaymentCompletedEvent domainEvent) {
        PaymentResponseModel paymentResponseModel = paymentMessagingMapper.toPaymentResponseModel(domainEvent);
        log.info("Publishing payment completed event for order ID: {}", paymentResponseModel.orderId());
        Message<PaymentResponseModel> msgPayload = MessageBuilder.withPayload(paymentResponseModel)
                .setHeader(MessageConst.PROPERTY_TAGS, "completed")
                .setHeader(MessageConst.PROPERTY_KEYS, paymentResponseModel.paymentId())
                .build();
        rocketMQProducer.send("ecommerce_payment", "completed", msgPayload);
    }
}