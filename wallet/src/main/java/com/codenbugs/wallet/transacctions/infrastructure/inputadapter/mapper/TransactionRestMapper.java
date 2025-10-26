package com.codenbugs.wallet.transacctions.infrastructure.inputadapter.mapper;

import com.codenbugs.wallet.transacctions.domain.models.TransactionDomainEntity;
import com.codenbugs.wallet.transacctions.infrastructure.inputadapter.dto.TransactionResponseDto;
import org.springframework.stereotype.Component;

@Component
public class TransactionRestMapper {

    public TransactionResponseDto toResponseDto(TransactionDomainEntity domainEntity){
        if(domainEntity == null){
            return null;
        }

        return TransactionResponseDto.builder()
                .id(domainEntity.getId())
                .walletId(domainEntity.getWalletId())
                .amount(domainEntity.getAmount())
                .transactionType(domainEntity.getTransactionType().name())
                .description(domainEntity.getDescription())
                .transactionDate(domainEntity.getTransactionDate())
                .build();

    }
}
