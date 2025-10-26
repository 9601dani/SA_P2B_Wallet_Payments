package com.codenbugs.wallet.transacctions.infrastructure.outputadapter.persistence.repository;

import com.codenbugs.wallet.transacctions.infrastructure.outputadapter.persistence.entity.TransactionDBEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface TransactionDBRepository extends JpaRepository<TransactionDBEntity, UUID> {
    List<TransactionDBEntity> findAllByWalletId(UUID walletId);
}
