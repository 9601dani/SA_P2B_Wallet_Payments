package com.codenbugs.wallet.globalCost.application.usecase.findbyid;

import com.codenbugs.wallet.common.application.annotations.UseCase;
import com.codenbugs.wallet.common.application.exception.EntityNotFount;
import com.codenbugs.wallet.globalCost.application.ports.input.FindingGlobalCostByIdInputPort;
import com.codenbugs.wallet.globalCost.application.ports.output.FindingGlobalCostByIdOutputPort;
import com.codenbugs.wallet.globalCost.domain.model.GlobalCostDomainEntity;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@UseCase
@RequiredArgsConstructor
public class FindingGlobalCostByIdUseCase implements FindingGlobalCostByIdInputPort {

    private final FindingGlobalCostByIdOutputPort findingGlobalCostByIdOutputPort;

    @Override
    public GlobalCostDomainEntity findingGlobalCostById(UUID id){
        return findingGlobalCostByIdOutputPort.findingGlobalCostById(id)
                .orElseThrow(()-> new EntityNotFount("Costos Globales sin Cine registrado"));
    }
}
