package com.codenbugs.wallet.globalCost.infrastructure.outputadapter.persistence.mapper;

import com.codenbugs.wallet.globalCost.domain.model.GlobalCostDomainEntity;
import com.codenbugs.wallet.globalCost.infrastructure.outputadapter.persistence.entity.GlobalCostDBEntity;
import org.springframework.stereotype.Component;

@Component
public class GlobalCostMapperPersistence {
    public GlobalCostDomainEntity toDomain(GlobalCostDBEntity globalCostDBEntity) {
        if (globalCostDBEntity == null) {
            return null;
        }

        return new GlobalCostDomainEntity(globalCostDBEntity.getId(),
                globalCostDBEntity.getTypeCost(),
                globalCostDBEntity.getCost());
    }
}
