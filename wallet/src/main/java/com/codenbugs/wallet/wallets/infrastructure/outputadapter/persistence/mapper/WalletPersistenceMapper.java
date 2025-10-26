package com.codenbugs.wallet.wallets.infrastructure.outputadapter.persistence.mapper;

import com.codenbugs.wallet.wallets.domain.model.WalletDomainEntity;
import com.codenbugs.wallet.wallets.infrastructure.outputadapter.persistence.entity.WalletDBEntity;
import org.springframework.stereotype.Component;

@Component
public class WalletPersistenceMapper {

    public WalletDBEntity toDBEntity(WalletDomainEntity domainEntity) {
        if (domainEntity == null) {
            return null;
        }

        return WalletDBEntity.builder()
                .ownerType(domainEntity.getOwnerType())
                .ownerId(domainEntity.getOwnerId())
                .balance(domainEntity.getBalance())
                .build();
    }

    public WalletDomainEntity toDomainEntity(WalletDBEntity domainEntity) {
        if (domainEntity == null) {
            return null;
        }

        return new WalletDomainEntity(
                domainEntity.getId(),
                domainEntity.getOwnerType(),
                domainEntity.getOwnerId(),
                domainEntity.getBalance()
        );
    }
}
