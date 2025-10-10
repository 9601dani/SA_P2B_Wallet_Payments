package com.codenbugs.wallet.transacctions.infraestructure.persistence.repository;

import com.codenbugs.wallet.transacctions.infraestructure.persistence.entity.transactionDBEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface transactionDBRepository extends JpaRepository<transactionDBEntity, UUID> {


}
