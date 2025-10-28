package com.codenbugs.wallet.transacctions.infrastructure.outputadapter.persistence.mapper;

import com.codenbugs.wallet.transacctions.domain.models.TransactionDomainEntity;
import com.codenbugs.wallet.transacctions.infrastructure.outputadapter.persistence.entity.TransactionDBEntity;
import org.springframework.stereotype.Component;

@Component
public class TransactionPersistenceMapper {

    public TransactionDBEntity toDbEntity(TransactionDomainEntity domainEntity) {
        if (domainEntity == null) {
            return null;
        }

        return TransactionDBEntity.builder()
                .walletId(domainEntity.getWalletId())
                .amount(domainEntity.getAmount())
                .transactionType(domainEntity.getTransactionType())
                .transactionDate(domainEntity.getTransactionDate())
                .description(domainEntity.getDescription())
                .build();
    }

    public  TransactionDomainEntity toDomainEntity(TransactionDBEntity domainEntity) {
        if (domainEntity == null) {
            return null;
        }

        return new TransactionDomainEntity(domainEntity.getId(),
                domainEntity.getWalletId(),
                domainEntity.getAmount(),
                domainEntity.getTransactionType(),
                domainEntity.getDescription(),
                domainEntity.getTransactionDate());
    }
}
