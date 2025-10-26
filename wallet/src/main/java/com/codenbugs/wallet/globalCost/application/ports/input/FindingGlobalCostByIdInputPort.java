package com.codenbugs.wallet.globalCost.application.ports.input;

import com.codenbugs.wallet.globalCost.domain.model.GlobalCostDomainEntity;

import java.util.UUID;

public interface FindingGlobalCostByIdInputPort {
    GlobalCostDomainEntity findingGlobalCostById(UUID id);
}
