package com.codenbugs.wallet.wallets.application.ports.input;

import com.codenbugs.wallet.wallets.domain.model.WalletDomainEntity;

import java.util.UUID;

public interface FindingWalletByOwnerIdInputPort {
    WalletDomainEntity findWalletByOwnerId(UUID ownerId);
}
