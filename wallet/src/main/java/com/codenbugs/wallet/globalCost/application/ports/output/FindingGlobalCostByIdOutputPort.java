package com.codenbugs.wallet.globalCost.application.ports.output;

import com.codenbugs.wallet.globalCost.domain.model.GlobalCostDomainEntity;

import java.util.Optional;
import java.util.UUID;

public interface FindingGlobalCostByIdOutputPort {
    Optional<GlobalCostDomainEntity> findingGlobalCostById(UUID id);
}
