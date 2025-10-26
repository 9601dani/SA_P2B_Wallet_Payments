package com.codenbugs.wallet.globalCost.infrastructure.inputadapter.dto;

import com.codenbugs.wallet.globalCost.application.usecase.createglobalcost.CreateGlobalCostDto;
import com.codenbugs.wallet.globalCost.application.usecase.updateglobalcost.UpdateGlobalCostDto;
import com.codenbugs.wallet.globalCost.domain.enums.TypeCost;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record GlobalCostCinemaResquestDto (
        @NotNull(message = "El tipo de costo no puede ser nulo")
        TypeCost typeCost,
        
        @NotNull(message = "El costo no puede ser nulo")
        @DecimalMin(value = "0.01", message = "El costo debe ser mayor a cero")
        BigDecimal cost
)
{
    public CreateGlobalCostDto  toDomain() {
        return new CreateGlobalCostDto(typeCost, cost);
    }

    public UpdateGlobalCostDto toUpdateDomain(){
        return new UpdateGlobalCostDto(typeCost, cost);
    }
}
