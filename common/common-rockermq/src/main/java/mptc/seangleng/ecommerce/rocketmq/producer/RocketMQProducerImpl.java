package mptc.seangleng.ecommerce.rocketmq.producer;

import lombok.RequiredArgsConstructor;
import org.apache.rocketmq.spring.core.RocketMQTemplate;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RocketMQProducerImpl implements RocketMQProducer {
    private final RocketMQTemplate rocketMQTemplate;

    @Override
    public void send(String topic, String tag, Message<?> message) {
        rocketMQTemplate.send(
                String.format("%s:%s", topic, tag),
                message
        );
    }
}
