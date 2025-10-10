package com.codenbugs.wallet.wallets.infraestructure.persistence.repository;

import com.codenbugs.wallet.wallets.infraestructure.persistence.entity.walletDBEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface walletDBRepository extends JpaRepository<walletDBEntity, UUID> {


}
