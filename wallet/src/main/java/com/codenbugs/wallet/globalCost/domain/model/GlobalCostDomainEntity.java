package com.codenbugs.wallet.globalCost.domain.model;

import com.codenbugs.wallet.common.application.exception.InvalidPropertyEntityDomain;
import com.codenbugs.wallet.common.domain.annotations.DomainEntity;
import com.codenbugs.wallet.globalCost.domain.enums.TypeCost;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.UUID;

@DomainEntity
@Getter
public class GlobalCostDomainEntity {
    private UUID id;
    private final TypeCost typeCost;
    private final BigDecimal cost;

    public GlobalCostDomainEntity(UUID id, TypeCost typeCost,  BigDecimal cost) {
        this.id = id;
        this.typeCost = typeCost;
        this.cost = cost;
    }

    public GlobalCostDomainEntity(TypeCost typeCost,  BigDecimal cost) {
        this.typeCost = typeCost;
        this.cost = cost;
        this.validate();
    }

    private void validate(){
        // costo mayor a cero
        if (this.cost == null || this.cost.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidPropertyEntityDomain("Costo por dia del Cine, debe ser mayor a cero");
        }
    }
}
