package com.codenbugs.wallet.globalCost.application.ports.input;

import com.codenbugs.wallet.globalCost.domain.model.GlobalCostDomainEntity;

public interface FindingGlobalCostCinemaInputPort {
    GlobalCostDomainEntity findingGlobalCost();
}
