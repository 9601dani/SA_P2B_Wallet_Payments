package com.codenbugs.wallet.transacctions.application.ports.output;

import com.codenbugs.wallet.transacctions.domain.models.TransactionDomainEntity;

public interface CreatingTransactionOutputPort {
    void createTransaction(TransactionDomainEntity domainEntity);
}
