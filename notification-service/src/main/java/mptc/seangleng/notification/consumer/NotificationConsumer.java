package mptc.seangleng.notification.consumer;

import lombok.extern.slf4j.Slf4j;
import mptc.seangleng.notification.dto.NotificationDto;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.apache.rocketmq.spring.core.RocketMQListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@RocketMQMessageListener(
        topic = "ecommerce_notification",
        consumerGroup = "${spring.application.name}-group"
)
public class NotificationConsumer implements RocketMQListener<NotificationDto> {
    @Override
    public void onMessage(NotificationDto message) {
        log.info("Received notification: {} = {}", message.getKey(), message.getMessage());
    }
}
