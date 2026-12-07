package mptc.seangleng.ecommerce.payment.port.output;

import mptc.seangleng.ecommerce.payment.entity.CreditHistory;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CreditHistoryRepository {
    CreditHistory save(CreditHistory creditHistory);

    Optional<List<CreditHistory>> findByCustomerId(UUID customerId);
}
