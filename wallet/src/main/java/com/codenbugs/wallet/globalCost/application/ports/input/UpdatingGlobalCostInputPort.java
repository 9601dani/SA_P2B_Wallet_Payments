package com.codenbugs.wallet.globalCost.application.ports.input;

import com.codenbugs.wallet.globalCost.application.usecase.updateglobalcost.UpdateGlobalCostDto;
import com.codenbugs.wallet.globalCost.domain.model.GlobalCostDomainEntity;

import java.util.UUID;

public interface UpdatingGlobalCostInputPort {
    GlobalCostDomainEntity updateGlobalCost(UUID id, UpdateGlobalCostDto updateGlobalCostDto);
}
