package com.codenbugs.wallet.transacctions.application.ports.output;

import com.codenbugs.wallet.transacctions.domain.models.TransactionDomainEntity;

import java.util.List;
import java.util.UUID;

public interface FindingAllTransactionsByWalletIdOutputPort {
    List<TransactionDomainEntity> findAllTransactionsByWalletId(UUID walletId);
}
