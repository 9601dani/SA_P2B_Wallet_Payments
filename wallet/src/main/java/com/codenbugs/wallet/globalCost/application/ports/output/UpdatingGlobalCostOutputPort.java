package com.codenbugs.wallet.globalCost.application.ports.output;

import com.codenbugs.wallet.globalCost.domain.model.GlobalCostDomainEntity;

import java.util.UUID;

public interface UpdatingGlobalCostOutputPort {
    GlobalCostDomainEntity update(UUID id, GlobalCostDomainEntity globalCostDomainEntity);
}
