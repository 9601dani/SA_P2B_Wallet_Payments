package com.codenbugs.wallet.wallets.infrastructure.inputadapter.mapper;

import com.codenbugs.wallet.wallets.domain.model.WalletDomainEntity;
import com.codenbugs.wallet.wallets.infrastructure.inputadapter.dto.WalletResponseDto;
import org.springframework.stereotype.Component;

@Component
public class WalletRestMapper {

    public WalletResponseDto toResponseDto(WalletDomainEntity domainEntity) {
        if (domainEntity == null) {
            return null;
        }

        return WalletResponseDto.builder()
                .id(domainEntity.getId())
                .ownerType(domainEntity.getOwnerType().name())
                .ownerId(domainEntity.getOwnerId())
                .balance(domainEntity.getBalance())
                .build();

    }
}
