package com.codenbugs.wallet.wallets.application.ports.output;

import com.codenbugs.wallet.transacctions.domain.models.TransactionDomainEntity;

public interface BillNotificationEventPort {
    void billNotificationEvent(TransactionDomainEntity transactionDomainEntity);
}
