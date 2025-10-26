package com.codenbugs.wallet.wallets.application.ports.output;

import com.codenbugs.wallet.wallets.domain.enums.WalletTargetType;
import com.codenbugs.wallet.wallets.domain.model.WalletDomainEntity;

import java.util.Optional;
import java.util.UUID;

public interface FindingWalletByOwnerIdAndOwnerTypeOutputPort {
    Optional<WalletDomainEntity> findByOwnerIdAndOwnerType(
            UUID ownerId,
            WalletTargetType ownerType
    );
}
