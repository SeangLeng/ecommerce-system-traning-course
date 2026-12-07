package mptc.seangleng.ecommerce.payment.messaging.listener;

import lombok.extern.slf4j.Slf4j;
import mptc.seangleng.ecommerce.order.ecommerce.valueobject.PaymentStatus;
import mptc.seangleng.ecommerce.order.messaging.consumer.RocketMQConsumer;
import mptc.seangleng.ecommerce.order.messaging.model.PaymentRequestModel;
import mptc.seangleng.ecommerce.payment.messaging.mapper.PaymentMessagingMapper;
import mptc.seangleng.ecommerce.payment.port.input.message.PaymentRequestMessageListener;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;
import tools.jackson.databind.json.JsonMapper;

@RocketMQMessageListener(
        topic = "ecommerce_order",
        consumerGroup = "${spring.application.name}-group"
)
@Slf4j
@Component
public class PaymentRequestRocketMQListener extends RocketMQConsumer<PaymentRequestModel> {

    private final PaymentRequestMessageListener paymentRequestMessageListener;
    private final PaymentMessagingMapper paymentMessagingMapper;

    protected PaymentRequestRocketMQListener(JsonMapper jsonMapper,
                                             PaymentRequestMessageListener paymentRequestMessageListener,
                                             PaymentMessagingMapper paymentMessagingMapper) {
        super(jsonMapper);
        this.paymentRequestMessageListener = paymentRequestMessageListener;
        this.paymentMessagingMapper = paymentMessagingMapper;
    }

    @Override
    protected void handle(Message<PaymentRequestModel> message) {
        PaymentRequestModel paymentRequestModel = message.getPayload();
        log.info("Received payment request: {}", paymentRequestModel);

        if (paymentRequestModel.paymentStatus() == PaymentStatus.PENDING) {
            log.info("Start completePayment with orderId: {}", paymentRequestModel.orderId());
            paymentRequestMessageListener.completePayment(
                    paymentMessagingMapper.toCreatePaymentCommand(paymentRequestModel)
            );
        } else if (paymentRequestModel.paymentStatus() == PaymentStatus.CANCELLED) {
            log.info("Start cancelPayment with orderId: {}", paymentRequestModel.orderId());
            paymentRequestMessageListener.cancelPayment(
                    paymentMessagingMapper.toCreatePaymentCommand(paymentRequestModel)
            );
        }
    }
}
