package com.codenbugs.wallet.wallets.infrastructure.outputadapter.persistence;

import com.codenbugs.wallet.common.infrastructure.annotation.PersistenceAdapter;
import com.codenbugs.wallet.wallets.application.ports.output.*;
import com.codenbugs.wallet.wallets.domain.enums.WalletTargetType;
import com.codenbugs.wallet.wallets.domain.model.WalletDomainEntity;
import com.codenbugs.wallet.wallets.infrastructure.outputadapter.persistence.entity.WalletDBEntity;
import com.codenbugs.wallet.wallets.infrastructure.outputadapter.persistence.mapper.WalletPersistenceMapper;
import com.codenbugs.wallet.wallets.infrastructure.outputadapter.persistence.repository.WalletDBRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

@PersistenceAdapter
@RequiredArgsConstructor
public class WallerRepositoryOutputAdapter implements CreatingWalletOutputPort, FindingWalletByOwnerIdAndOwnerTypeOutputPort,
        FindingWalletByOwnerIdOutputPort, UpdateBalanceWalletOutputPort, FindingWalletByIdOutputPort {

    private final WalletDBRepository walletDBRepository;
    private final WalletPersistenceMapper walletPersistenceMapper;

    @Override
    @Transactional
    public void createWallet(WalletDomainEntity domainEntity) {
        WalletDBEntity dbEntity = walletPersistenceMapper.toDBEntity(domainEntity);
        walletDBRepository.save(dbEntity);
    }

    @Override
    public Optional<WalletDomainEntity> findByOwnerIdAndOwnerType(UUID ownerId, WalletTargetType ownerType) {
        return walletDBRepository
                .findByOwnerIdAndOwnerType(ownerId, ownerType)
                .map(walletPersistenceMapper::toDomainEntity);
    }

    @Override
    public Optional<WalletDomainEntity> findWalletByOwnerId(UUID ownerId) {
        return walletDBRepository
                .findByOwnerId(ownerId)
                .map(walletPersistenceMapper::toDomainEntity);
    }

    @Override
    @Transactional
    public void updateBalanceWallet(UUID walletId, BigDecimal newBalance) {
        WalletDBEntity walletDBEntity = walletDBRepository.findById(walletId)
                .orElseThrow(() -> new IllegalArgumentException("Cartera no encontrada: " + walletId));
        walletDBEntity.setBalance(newBalance);
        walletDBRepository.save(walletDBEntity);
    }

    @Override
    public Optional<WalletDomainEntity> findWalletById(UUID id) {
        return walletDBRepository
                .findById(id)
                .map(walletPersistenceMapper::toDomainEntity);
    }
}
