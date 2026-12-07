package mptc.seangleng.ecommerce.payment.port.output;

import mptc.seangleng.ecommerce.payment.entity.Payment;

import java.util.Optional;
import java.util.UUID;

public interface PaymentRepository {
    Payment savePayment(Payment payment);

    Optional<Payment> findByOrderId(UUID orderId);
}
