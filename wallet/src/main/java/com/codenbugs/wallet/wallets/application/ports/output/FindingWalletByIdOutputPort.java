package com.codenbugs.wallet.wallets.application.ports.output;

import com.codenbugs.wallet.wallets.domain.model.WalletDomainEntity;

import java.util.Optional;
import java.util.UUID;

public interface FindingWalletByIdOutputPort {
    Optional<WalletDomainEntity> findWalletById(UUID id);
}
