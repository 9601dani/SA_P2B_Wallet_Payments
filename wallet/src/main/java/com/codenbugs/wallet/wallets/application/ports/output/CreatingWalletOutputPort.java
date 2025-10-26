package com.codenbugs.wallet.wallets.application.ports.output;

import com.codenbugs.wallet.wallets.domain.model.WalletDomainEntity;

public interface CreatingWalletOutputPort {
    void createWallet(WalletDomainEntity domainEntity);
}
