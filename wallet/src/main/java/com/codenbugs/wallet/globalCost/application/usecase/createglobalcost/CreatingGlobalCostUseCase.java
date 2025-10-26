package com.codenbugs.wallet.globalCost.application.usecase.createglobalcost;

import com.codenbugs.wallet.common.application.annotations.UseCase;
import com.codenbugs.wallet.globalCost.application.ports.input.CreatingGlobalCostInputPort;
import com.codenbugs.wallet.globalCost.application.ports.output.StoringGlobalCostOutputPort;
import com.codenbugs.wallet.globalCost.domain.model.GlobalCostDomainEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

@UseCase
@Validated
@RequiredArgsConstructor
public class CreatingGlobalCostUseCase implements CreatingGlobalCostInputPort {

    private final StoringGlobalCostOutputPort storingGlobalCostOutputPort;

    @Override
    @Transactional
    public GlobalCostDomainEntity createGlobalCost(CreateGlobalCostDto dto) {

        GlobalCostDomainEntity domain = dto.toDomain();

        return storingGlobalCostOutputPort.saveGlobalCost(domain);
    }
}
