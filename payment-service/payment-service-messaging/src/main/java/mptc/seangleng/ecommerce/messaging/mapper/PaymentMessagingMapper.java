package mptc.seangleng.ecommerce.messaging.mapper;

import mptc.seangleng.ecommerce.order.messaging.model.PaymentRequestModel;
import mptc.seangleng.ecommerce.payment.dto.CreatePaymentCommand;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PaymentMessagingMapper {
    CreatePaymentCommand toCreatePaymentCommand(PaymentRequestModel createPaymentCommand);
}
