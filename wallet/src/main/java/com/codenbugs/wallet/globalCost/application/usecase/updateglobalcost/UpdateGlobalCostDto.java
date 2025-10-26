package com.codenbugs.wallet.globalCost.application.usecase.updateglobalcost;

import com.codenbugs.wallet.globalCost.domain.enums.TypeCost;
import com.codenbugs.wallet.globalCost.domain.model.GlobalCostDomainEntity;
import lombok.AllArgsConstructor;
import lombok.Value;

import java.math.BigDecimal;

@Value
@AllArgsConstructor
public class UpdateGlobalCostDto{
    TypeCost typeCost;
    BigDecimal cost;

    public GlobalCostDomainEntity toDomain(){
        return new GlobalCostDomainEntity(typeCost, cost);
    }
}
