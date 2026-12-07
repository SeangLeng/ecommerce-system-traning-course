package mptc.seangleng.ecommerce.payment.persistence.adapter;

import lombok.RequiredArgsConstructor;
import mptc.seangleng.ecommerce.payment.entity.CreditHistory;
import mptc.seangleng.ecommerce.payment.persistence.entity.CreditHistoryEntity;
import mptc.seangleng.ecommerce.payment.persistence.mapper.CreditHistoryPersistenceMapper;
import mptc.seangleng.ecommerce.payment.persistence.repository.CreditHistoryJpaRepository;
import mptc.seangleng.ecommerce.payment.port.output.CreditHistoryRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class CreditHistoryRepositoryAdapter implements CreditHistoryRepository {
    private final CreditHistoryJpaRepository creditHistoryJpaRepository;
    private final CreditHistoryPersistenceMapper creditHistoryPersistenceMapper;

    @Override
    public CreditHistory save(CreditHistory creditHistory) {
        CreditHistoryEntity creditHistoryEntity =
                creditHistoryPersistenceMapper.creditHistoryToCreditHistoryEntity(creditHistory);
        CreditHistoryEntity savedCreditHistoryEntity = creditHistoryJpaRepository.save(creditHistoryEntity);
        return creditHistoryPersistenceMapper.creditHistoryEntityToCreditHistory(savedCreditHistoryEntity);
    }

    @Override
    public Optional<List<CreditHistory>> findByCustomerId(UUID customerId) {
        List<CreditHistory> creditHistories = creditHistoryJpaRepository.findByCustomerId(customerId).stream()
                .map(creditHistoryPersistenceMapper::creditHistoryEntityToCreditHistory)
                .collect(Collectors.toCollection(ArrayList::new));
        if (creditHistories.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(creditHistories);
    }
}
