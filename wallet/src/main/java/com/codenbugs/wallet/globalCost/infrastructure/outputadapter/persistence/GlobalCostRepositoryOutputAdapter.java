package com.codenbugs.wallet.globalCost.infrastructure.outputadapter.persistence;

import com.codenbugs.wallet.common.infrastructure.annotation.PersistenceAdapter;
import com.codenbugs.wallet.globalCost.application.ports.output.FindingGlobalCostOutputPort;
import com.codenbugs.wallet.globalCost.domain.enums.TypeCost;
import com.codenbugs.wallet.globalCost.domain.model.GlobalCostDomainEntity;
import com.codenbugs.wallet.globalCost.infrastructure.outputadapter.persistence.mapper.GlobalCostMapperPersistence;
import com.codenbugs.wallet.globalCost.infrastructure.outputadapter.persistence.repository.GlobalCostDBRepository;
import lombok.RequiredArgsConstructor;

import java.util.Optional;

@PersistenceAdapter
@RequiredArgsConstructor
public class GlobalCostRepositoryOutputAdapter implements FindingGlobalCostOutputPort {

    private final GlobalCostDBRepository globalCostDBRepository;
    private final GlobalCostMapperPersistence globalCostMapperPersistence;

    @Override
    public Optional<GlobalCostDomainEntity> findingGlobalCost(TypeCost typeCost) {
        return globalCostDBRepository.findTopByTypeCostOrderByCreatedAtDesc(typeCost)
                .map(globalCostMapperPersistence::toDomain);
    }
}
