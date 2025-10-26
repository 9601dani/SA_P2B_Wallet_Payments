package com.codenbugs.wallet.globalCost.application.ports.input;

import com.codenbugs.wallet.globalCost.application.usecase.createglobalcost.CreateGlobalCostDto;
import com.codenbugs.wallet.globalCost.domain.model.GlobalCostDomainEntity;
import jakarta.validation.Valid;

public interface CreatingGlobalCostInputPort {
    GlobalCostDomainEntity createGlobalCost(@Valid CreateGlobalCostDto createGlobalCostDto);
}
