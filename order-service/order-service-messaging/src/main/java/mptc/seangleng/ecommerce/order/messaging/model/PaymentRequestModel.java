package mptc.seangleng.ecommerce.order.messaging.model;

import lombok.Builder;

@Builder
public record PaymentRequestModel(
        String orderId,
        String customerId
) {
}
