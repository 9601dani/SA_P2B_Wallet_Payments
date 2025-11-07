package com.codenbugs.wallet.wallets.application.ports.output;

import com.codenbugs.wallet.transacctions.domain.models.TransactionDomainEntity;
import com.codenbugs.wallet.wallets.domain.model.WalletDomainEntity;

public interface WalletPaymentEventPort {
    void publishWalletPaymentCompleted(TransactionDomainEntity transaction, WalletDomainEntity wallet);

}
