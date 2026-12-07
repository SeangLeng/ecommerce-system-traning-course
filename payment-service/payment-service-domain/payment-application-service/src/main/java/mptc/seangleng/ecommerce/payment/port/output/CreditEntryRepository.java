package mptc.seangleng.ecommerce.payment.port.output;

import mptc.seangleng.ecommerce.order.ecommerce.valueobject.CustomerId;
import mptc.seangleng.ecommerce.payment.entity.CreditEntry;

import java.util.Optional;

public interface CreditEntryRepository {
    Optional<CreditEntry> findByCustomerId(CustomerId customerId);

    CreditEntry save(CreditEntry creditEntry);
}
