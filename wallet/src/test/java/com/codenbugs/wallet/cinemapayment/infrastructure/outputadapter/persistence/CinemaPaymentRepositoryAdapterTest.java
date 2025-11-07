package com.codenbugs.wallet.cinemapayment.infrastructure.outputadapter.persistence;

import com.codenbugs.wallet.cinemapayment.application.ports.output.FindingAllPaymentsByCinemaIdOutputPort;
import com.codenbugs.wallet.cinemapayment.application.ports.output.StoringCinemaPaymentInputPort;
import com.codenbugs.wallet.cinemapayment.domain.CinemaPaymentDomainEntity;
import com.codenbugs.wallet.cinemapayment.infrastructure.outputadapter.persistence.mapper.CinemaPaymentPersistenceMapper;
import com.codenbugs.wallet.cinemapayment.infrastructure.outputadapter.persistence.repository.CinemaPaymentDBRepository;
import com.codenbugs.wallet.cinemapayment.infrastructure.outputadapter.persistence.entity.CinemaPaymentDBEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class CinemaPaymentRepositoryAdapterTest {
    private CinemaPaymentDBRepository cinemaPaymentDBRepository;
    private CinemaPaymentPersistenceMapper cinemaPaymentPersistenceMapper;
    private CinemaPaymentRepositoryAdapter adapter;

    @BeforeEach
    void setUp() {
        cinemaPaymentDBRepository = mock(CinemaPaymentDBRepository.class);
        cinemaPaymentPersistenceMapper = mock(CinemaPaymentPersistenceMapper.class);
        adapter = new CinemaPaymentRepositoryAdapter(cinemaPaymentDBRepository, cinemaPaymentPersistenceMapper);
    }

    @Test
    void shouldSaveCinemaPaymentSuccessfully() {
        // Arrange
        UUID cinemaId = UUID.randomUUID();
        LocalDate startDate = LocalDate.now();
        LocalDate endDate = startDate.plusDays(2);
        CinemaPaymentDomainEntity domainEntity = new CinemaPaymentDomainEntity(cinemaId, startDate, endDate);

        CinemaPaymentDBEntity dbEntity = new CinemaPaymentDBEntity();

        when(cinemaPaymentPersistenceMapper.toDBEntity(domainEntity)).thenReturn(dbEntity);
        when(cinemaPaymentDBRepository.save(dbEntity)).thenReturn(dbEntity);

        // Act
        adapter.saveCinemaPayment(domainEntity);

        // Assert
        verify(cinemaPaymentPersistenceMapper, times(1)).toDBEntity(domainEntity);
        verify(cinemaPaymentDBRepository, times(1)).save(dbEntity);
    }

}
