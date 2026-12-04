package mptc.seangleng.ecommerce.order.messaging.model;

import lombok.Builder;
import mptc.seangleng.ecommerce.order.ecommerce.valueobject.PaymentStatus;

import java.math.BigDecimal;

@Builder
public record PaymentRequestModel(
        String orderId,
        String customerId,
        PaymentStatus paymentStatus,
        BigDecimal price
) {
}
