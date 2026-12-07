package mptc.seangleng.ecommerce.order.dto;

import lombok.Builder;
import mptc.seangleng.ecommerce.order.ecommerce.valueobject.PaymentStatus;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Builder
public record CompleteOrderPaymentCommand(
        String paymentId,
        String orderId,
        String customerId,
        BigDecimal price,
        PaymentStatus paymentStatus,
        Instant createdAt,
        List<String> failureMessages
) {
}
