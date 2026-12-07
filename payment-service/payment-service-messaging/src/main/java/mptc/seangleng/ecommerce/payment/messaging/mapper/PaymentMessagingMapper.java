package mptc.seangleng.ecommerce.payment.messaging.mapper;

import mptc.seangleng.ecommerce.order.messaging.model.PaymentRequestModel;
import mptc.seangleng.ecommerce.payment.dto.CreatePaymentCommand;
import mptc.seangleng.ecommerce.payment.event.PaymentEvent;
import mptc.seangleng.ecommerce.rocketmq.model.PaymentResponseModel;
import mptc.seangleng.ecommerce.rocketmq.model.PaymentStatus;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PaymentMessagingMapper {
    CreatePaymentCommand toCreatePaymentCommand(PaymentRequestModel createPaymentCommand);

    default PaymentResponseModel toPaymentResponseModel(PaymentEvent domainEvent) {
        return PaymentResponseModel.builder()
                .paymentId(domainEvent.getPayment().getId().value().toString())
                .orderId(domainEvent.getPayment().getOrderId().value().toString())
                .customerId(domainEvent.getPayment().getCustomerId().value().toString())
                .price(domainEvent.getPayment().getPrice().amount())
                .paymentStatus(PaymentStatus.valueOf(domainEvent.getPayment().getPaymentStatus().name()))
                .createdAt(domainEvent.getPayment().getCreatedAt().toInstant())
                .failureMessages(domainEvent.getFailureMessages())
                .build();
    }
}
