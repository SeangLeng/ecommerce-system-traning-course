package mptc.seangleng.ecommerce.order.port.output.repository;

import mptc.seangleng.ecommerce.order.entity.Business;

import java.util.Optional;
import java.util.UUID;

public interface BusinessRepository {
    Optional<Business> findBusinessById(UUID id);

    Optional<Business> findBusiness(Business business);
}
