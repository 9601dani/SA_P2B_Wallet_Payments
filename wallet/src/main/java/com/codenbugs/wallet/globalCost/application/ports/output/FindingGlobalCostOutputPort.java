package com.codenbugs.wallet.globalCost.application.ports.output;

import com.codenbugs.wallet.globalCost.domain.enums.TypeCost;
import com.codenbugs.wallet.globalCost.domain.model.GlobalCostDomainEntity;

import java.util.Optional;

public interface FindingGlobalCostOutputPort {
   Optional<GlobalCostDomainEntity> findingGlobalCost(TypeCost typeCost);
}
