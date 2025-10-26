package com.codenbugs.wallet.globalCost.application.ports.output;

import com.codenbugs.wallet.globalCost.domain.model.GlobalCostDomainEntity;

public interface StoringGlobalCostOutputPort {
    GlobalCostDomainEntity saveGlobalCost(GlobalCostDomainEntity globalCostDomainEntity);
}
