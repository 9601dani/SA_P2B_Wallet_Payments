package com.codenbugs.wallet.cinemapayment.application.usecase.list;

import com.codenbugs.wallet.cinemapayment.application.ports.output.FindingAllPaymentsByCinemaIdOutputPort;
import com.codenbugs.wallet.cinemapayment.domain.CinemaPaymentDomainEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class ListAllPaymentsByCinemaIdUseCaseTest {
    @Mock
    private FindingAllPaymentsByCinemaIdOutputPort findingAllPaymentsByCinemaIdOutputPort;

    @InjectMocks
    private ListAllPaymentsByCinemaIdUseCase listAllPaymentsByCinemaIdUseCase;

    private UUID cinemaId;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        cinemaId = UUID.randomUUID();
    }

    @Test
    void shouldReturnListOfPaymentsForCinema() {
        // Arrange
        var payment1 = new CinemaPaymentDomainEntity(
                cinemaId,
                5,
                LocalDate.now(),
                LocalDate.now().plusDays(5),
                BigDecimal.valueOf(500)
        );
        var payment2 = new CinemaPaymentDomainEntity(
                cinemaId,
                3,
                LocalDate.now().minusDays(10),
                LocalDate.now().minusDays(7),
                BigDecimal.valueOf(300)
        );
        List<CinemaPaymentDomainEntity> expectedList = List.of(payment1, payment2);

        when(findingAllPaymentsByCinemaIdOutputPort.findAllPaymentsByCinemaId(cinemaId))
                .thenReturn(expectedList);

        // Act
        var result = listAllPaymentsByCinemaIdUseCase.listAllPaymentsByCinemaId(cinemaId);

        // Assert
        assertEquals(expectedList, result);
        verify(findingAllPaymentsByCinemaIdOutputPort, times(1))
                .findAllPaymentsByCinemaId(cinemaId);
    }

    @Test
    void shouldReturnEmptyListWhenNoPaymentsExist() {
        // Arrange
        when(findingAllPaymentsByCinemaIdOutputPort.findAllPaymentsByCinemaId(any(UUID.class)))
                .thenReturn(List.of());

        // Act
        var result = listAllPaymentsByCinemaIdUseCase.listAllPaymentsByCinemaId(cinemaId);

        // Assert
        assertEquals(0, result.size());
        verify(findingAllPaymentsByCinemaIdOutputPort, times(1))
                .findAllPaymentsByCinemaId(cinemaId);
    }
}
