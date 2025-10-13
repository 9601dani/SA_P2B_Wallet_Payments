package com.codenbugs.wallet.globalCost.infrastructure.inputadapter.mapper;

import com.codenbugs.wallet.globalCost.domain.model.GlobalCostDomainEntity;
import com.codenbugs.wallet.globalCost.infrastructure.inputadapter.dto.GlobalCostCinemaResponseDto;
import org.springframework.stereotype.Component;

@Component
public class GlobalCostRestMapper {

    public GlobalCostCinemaResponseDto toResponseDto(GlobalCostDomainEntity domainEntity){
        if(domainEntity == null){
            return null;
        }

        return GlobalCostCinemaResponseDto.builder()
                .id(domainEntity.getId())
                .cost(domainEntity.getCost())
                .build();

    }
}
