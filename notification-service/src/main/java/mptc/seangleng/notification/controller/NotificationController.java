package mptc.seangleng.notification.controller;

import lombok.RequiredArgsConstructor;
import mptc.seangleng.ecommerce.rocketmq.producer.RocketMQProducer;
import mptc.seangleng.notification.dto.NotificationDto;
import org.apache.rocketmq.common.message.MessageConst;
import org.apache.rocketmq.spring.core.RocketMQTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/notifications")
@RequiredArgsConstructor
public class NotificationController {
    private final RocketMQProducer rocketMQProducer;

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/send")
    public NotificationDto send(@RequestBody NotificationDto notification) {
        notification.setKey(UUID.randomUUID().toString());
        Message<NotificationDto> message = MessageBuilder.withPayload(notification)
                .setHeader(MessageConst.PROPERTY_KEYS, notification.getKey())
                .setHeader(MessageConst.PROPERTY_TAGS, "created")
                .build();
        rocketMQProducer.send("ecommerce_notification", "created", message);
        return notification;
    }
}
