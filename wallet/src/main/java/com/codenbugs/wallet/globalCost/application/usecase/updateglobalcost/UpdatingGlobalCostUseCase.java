package com.codenbugs.wallet.globalCost.application.usecase.updateglobalcost;

import com.codenbugs.wallet.common.application.annotations.UseCase;
import com.codenbugs.wallet.common.application.exception.EntityNotFount;
import com.codenbugs.wallet.globalCost.application.ports.input.FindingGlobalCostCinemaInputPort;
import com.codenbugs.wallet.globalCost.application.ports.input.UpdatingGlobalCostInputPort;
import com.codenbugs.wallet.globalCost.application.ports.output.FindingGlobalCostByIdOutputPort;
import com.codenbugs.wallet.globalCost.application.ports.output.StoringGlobalCostOutputPort;
import com.codenbugs.wallet.globalCost.application.ports.output.UpdatingGlobalCostOutputPort;
import com.codenbugs.wallet.globalCost.domain.model.GlobalCostDomainEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;

import java.util.UUID;

@UseCase
@Validated
@RequiredArgsConstructor
public class UpdatingGlobalCostUseCase implements UpdatingGlobalCostInputPort {

    private final FindingGlobalCostByIdOutputPort findingGlobalCostByIdOutputPort;
    private final UpdatingGlobalCostOutputPort updatingGlobalCostOutputPort;
    @Override
    public GlobalCostDomainEntity updateGlobalCost(UUID id, UpdateGlobalCostDto dto) {

        GlobalCostDomainEntity domain = dto.toDomain();

        //validaciones
        GlobalCostDomainEntity currentGlobalCost = findingGlobalCostByIdOutputPort.findingGlobalCostById(id)
                .orElseThrow(() -> new EntityNotFount("Costos no encontado para actualizar, Id: " + id));

        return updatingGlobalCostOutputPort.update(id, domain);
    }
}
