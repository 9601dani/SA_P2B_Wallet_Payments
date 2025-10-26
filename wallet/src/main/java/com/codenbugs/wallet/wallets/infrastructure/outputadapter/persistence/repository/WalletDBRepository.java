package com.codenbugs.wallet.wallets.infrastructure.outputadapter.persistence.repository;

import com.codenbugs.wallet.wallets.domain.enums.WalletTargetType;
import com.codenbugs.wallet.wallets.infrastructure.outputadapter.persistence.entity.WalletDBEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface WalletDBRepository extends JpaRepository<WalletDBEntity, UUID> {
    Optional<WalletDBEntity> findByOwnerIdAndOwnerType(UUID ownerId, WalletTargetType ownerType);
    Optional<WalletDBEntity> findByOwnerId(UUID ownerId);
}
