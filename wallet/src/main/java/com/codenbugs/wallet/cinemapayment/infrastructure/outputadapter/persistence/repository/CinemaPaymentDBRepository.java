package com.codenbugs.wallet.cinemapayment.infrastructure.outputadapter.persistence.repository;

import com.codenbugs.wallet.cinemapayment.infrastructure.outputadapter.persistence.entity.CinemaPaymentDBEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface CinemaPaymentDBRepository extends JpaRepository<CinemaPaymentDBEntity, UUID> {
    List<CinemaPaymentDBEntity> findAllByCinemaIdOrderByCreatedAtDesc(UUID cinemaId);
}
