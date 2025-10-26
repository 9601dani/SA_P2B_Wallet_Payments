package com.codenbugs.wallet.transacctions.application.ports.input;

import com.codenbugs.wallet.transacctions.domain.models.TransactionDomainEntity;

import java.util.List;
import java.util.UUID;

public interface ListAllTransactionsByWalletIdInputPort {
    List<TransactionDomainEntity> listAllTransactionsByWalletId(UUID walletId);
}
