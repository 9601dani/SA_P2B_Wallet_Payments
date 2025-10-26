package com.codenbugs.wallet.globalCost.application.usecase;

import com.codenbugs.wallet.common.application.annotations.UseCase;
import com.codenbugs.wallet.common.application.exception.EntityNotFount;
import com.codenbugs.wallet.globalCost.application.ports.input.FindingGlobalCostAdsInputPort;
import com.codenbugs.wallet.globalCost.application.ports.output.FindingGlobalCostOutputPort;
import com.codenbugs.wallet.globalCost.domain.enums.TypeCost;
import com.codenbugs.wallet.globalCost.domain.model.GlobalCostDomainEntity;
import lombok.RequiredArgsConstructor;

@UseCase
@RequiredArgsConstructor
public class FindingGlobalCostAdsUseCase implements FindingGlobalCostAdsInputPort {

    private final FindingGlobalCostOutputPort findingGlobalCostOutputPort;

    @Override
    public GlobalCostDomainEntity findingGlobalCost() {
        return findingGlobalCostOutputPort.findingGlobalCost(TypeCost.AD_BLOCK).
                orElseThrow(() -> new EntityNotFount("No se ha configurado el costo global de Anuncios"));
    }
}
