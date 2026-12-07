package mptc.seangleng.ecommerce.order.messaging.mapper;

import mptc.seangleng.ecommerce.order.dto.CancelOrderPaymentCommand;
import mptc.seangleng.ecommerce.order.dto.CompleteOrderPaymentCommand;
import mptc.seangleng.ecommerce.order.ecommerce.valueobject.PaymentStatus;
import mptc.seangleng.ecommerce.rocketmq.model.PaymentResponseModel;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OrderMessagingMapper {

    CompleteOrderPaymentCommand paymentResponseModelToCompleteOrderPaymentCommand(
            PaymentResponseModel paymentResponseModel);

    CancelOrderPaymentCommand paymentResponseModelToCancelOrderPaymentCommand(
            PaymentResponseModel paymentResponseModel);

    default PaymentStatus map(mptc.seangleng.ecommerce.rocketmq.model.PaymentStatus paymentStatus) {
        return paymentStatus == null ? null : PaymentStatus.valueOf(paymentStatus.name());
    }
}
