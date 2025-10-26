package com.codenbugs.wallet.globalCost.application.usecase.createglobalcost;

import com.codenbugs.wallet.globalCost.domain.enums.TypeCost;
import com.codenbugs.wallet.globalCost.domain.model.GlobalCostDomainEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Value;

import java.math.BigDecimal;

@Value
@AllArgsConstructor
public class CreateGlobalCostDto{
    TypeCost typeCost;
    BigDecimal cost;

    public GlobalCostDomainEntity toDomain(){
        return new GlobalCostDomainEntity(typeCost, cost);
    }
}
