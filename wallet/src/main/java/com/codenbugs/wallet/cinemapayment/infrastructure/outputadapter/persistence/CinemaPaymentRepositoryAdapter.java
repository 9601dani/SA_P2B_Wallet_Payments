package com.codenbugs.wallet.cinemapayment.infrastructure.outputadapter.persistence;

import com.codenbugs.wallet.cinemapayment.application.ports.output.FindingAllPaymentsByCinemaIdOutputPort;
import com.codenbugs.wallet.cinemapayment.application.ports.output.StoringCinemaPaymentInputPort;
import com.codenbugs.wallet.cinemapayment.domain.CinemaPaymentDomainEntity;
import com.codenbugs.wallet.cinemapayment.infrastructure.outputadapter.persistence.mapper.CinemaPaymentPersistenceMapper;
import com.codenbugs.wallet.cinemapayment.infrastructure.outputadapter.persistence.repository.CinemaPaymentDBRepository;
import com.codenbugs.wallet.common.infrastructure.annotation.PersistenceAdapter;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@PersistenceAdapter
@RequiredArgsConstructor
public class CinemaPaymentRepositoryAdapter implements StoringCinemaPaymentInputPort, FindingAllPaymentsByCinemaIdOutputPort {

    private final CinemaPaymentDBRepository cinemaPaymentDBRepository;
    private final CinemaPaymentPersistenceMapper cinemaPaymentPersistenceMapper;

    @Override
    @Transactional
    public void saveCinemaPayment(CinemaPaymentDomainEntity cinemaPayment) {
        var cinemaPaymentJpaEntity = cinemaPaymentPersistenceMapper.toDBEntity(cinemaPayment);
        cinemaPaymentDBRepository.save(cinemaPaymentJpaEntity);
    }

    @Override
    public List<CinemaPaymentDomainEntity> findAllPaymentsByCinemaId(UUID cinemaId) {
        return cinemaPaymentDBRepository.findAllByCinemaIdOrderByCreatedAtDesc(cinemaId).stream()
                .map(cinemaPaymentPersistenceMapper::toDomainEntity)
                .toList();
    }
}
